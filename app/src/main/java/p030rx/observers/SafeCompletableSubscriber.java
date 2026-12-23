package p030rx.observers;

import p030rx.CompletableSubscriber;
import p030rx.Subscription;
import p030rx.exceptions.CompositeException;
import p030rx.exceptions.Exceptions;
import p030rx.exceptions.OnCompletedFailedException;
import p030rx.exceptions.OnErrorFailedException;
import p030rx.plugins.RxJavaHooks;

/* JADX INFO: loaded from: classes3.dex */
public final class SafeCompletableSubscriber implements CompletableSubscriber, Subscription {
    final CompletableSubscriber actual;
    boolean done;

    /* JADX INFO: renamed from: s */
    Subscription f1882s;

    public SafeCompletableSubscriber(CompletableSubscriber completableSubscriber) {
        this.actual = completableSubscriber;
    }

    @Override // p030rx.CompletableSubscriber
    public void onCompleted() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.actual.onCompleted();
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            throw new OnCompletedFailedException(th);
        }
    }

    @Override // p030rx.CompletableSubscriber
    public void onError(Throwable th) {
        if (this.done) {
            RxJavaHooks.onError(th);
            return;
        }
        this.done = true;
        try {
            this.actual.onError(th);
        } catch (Throwable th2) {
            Exceptions.throwIfFatal(th2);
            throw new OnErrorFailedException(new CompositeException(th, th2));
        }
    }

    @Override // p030rx.CompletableSubscriber
    public void onSubscribe(Subscription subscription) {
        this.f1882s = subscription;
        try {
            this.actual.onSubscribe(this);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            subscription.unsubscribe();
            onError(th);
        }
    }

    @Override // p030rx.Subscription
    public void unsubscribe() {
        this.f1882s.unsubscribe();
    }

    @Override // p030rx.Subscription
    public boolean isUnsubscribed() {
        return this.done || this.f1882s.isUnsubscribed();
    }
}
