package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Subscriber;
import p030rx.exceptions.Exceptions;
import p030rx.functions.Func0;
import p030rx.observers.Subscribers;

/* JADX INFO: loaded from: classes3.dex */
public final class OnSubscribeDefer<T> implements Observable.OnSubscribe<T> {
    final Func0<? extends Observable<? extends T>> observableFactory;

    public OnSubscribeDefer(Func0<? extends Observable<? extends T>> func0) {
        this.observableFactory = func0;
    }

    @Override // p030rx.functions.Action1
    public void call(Subscriber<? super T> subscriber) {
        try {
            this.observableFactory.call().unsafeSubscribe(Subscribers.wrap(subscriber));
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }
}
