package p030rx.internal.operators;

import p030rx.Subscriber;
import p030rx.plugins.RxJavaHooks;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DeferredScalarSubscriberSafe<T, R> extends DeferredScalarSubscriber<T, R> {
    protected boolean done;

    public DeferredScalarSubscriberSafe(Subscriber<? super R> subscriber) {
        super(subscriber);
    }

    @Override // p030rx.internal.operators.DeferredScalarSubscriber, p030rx.Observer
    public void onError(Throwable th) {
        if (!this.done) {
            this.done = true;
            super.onError(th);
        } else {
            RxJavaHooks.onError(th);
        }
    }

    @Override // p030rx.internal.operators.DeferredScalarSubscriber, p030rx.Observer
    public void onCompleted() {
        if (this.done) {
            return;
        }
        this.done = true;
        super.onCompleted();
    }
}
