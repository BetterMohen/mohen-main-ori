package p030rx.internal.util;

import p030rx.Observer;
import p030rx.Subscriber;

/* JADX INFO: loaded from: classes3.dex */
public final class ObserverSubscriber<T> extends Subscriber<T> {
    final Observer<? super T> observer;

    public ObserverSubscriber(Observer<? super T> observer) {
        this.observer = observer;
    }

    @Override // p030rx.Observer
    public void onNext(T t) {
        this.observer.onNext(t);
    }

    @Override // p030rx.Observer
    public void onError(Throwable th) {
        this.observer.onError(th);
    }

    @Override // p030rx.Observer
    public void onCompleted() {
        this.observer.onCompleted();
    }
}
