package p030rx.observers;

import p030rx.Observer;
import p030rx.Subscriber;
import p030rx.exceptions.OnErrorNotImplementedException;
import p030rx.functions.Action0;
import p030rx.functions.Action1;

/* JADX INFO: loaded from: classes3.dex */
public final class Subscribers {
    private Subscribers() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Subscriber<T> empty() {
        return from(Observers.empty());
    }

    public static <T> Subscriber<T> from(final Observer<? super T> observer) {
        return new Subscriber<T>() { // from class: rx.observers.Subscribers.1
            @Override // p030rx.Observer
            public void onCompleted() {
                observer.onCompleted();
            }

            @Override // p030rx.Observer
            public void onError(Throwable th) {
                observer.onError(th);
            }

            @Override // p030rx.Observer
            public void onNext(T t) {
                observer.onNext(t);
            }
        };
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1) {
        if (action1 == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        return new Subscriber<T>() { // from class: rx.observers.Subscribers.2
            @Override // p030rx.Observer
            public final void onCompleted() {
            }

            @Override // p030rx.Observer
            public final void onError(Throwable th) {
                throw new OnErrorNotImplementedException(th);
            }

            @Override // p030rx.Observer
            public final void onNext(T t) {
                action1.call(t);
            }
        };
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1, final Action1<Throwable> action2) {
        if (action1 == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (action2 == null) {
            throw new IllegalArgumentException("onError can not be null");
        }
        return new Subscriber<T>() { // from class: rx.observers.Subscribers.3
            @Override // p030rx.Observer
            public final void onCompleted() {
            }

            @Override // p030rx.Observer
            public final void onError(Throwable th) {
                action2.call(th);
            }

            @Override // p030rx.Observer
            public final void onNext(T t) {
                action1.call(t);
            }
        };
    }

    public static <T> Subscriber<T> create(final Action1<? super T> action1, final Action1<Throwable> action2, final Action0 action0) {
        if (action1 == null) {
            throw new IllegalArgumentException("onNext can not be null");
        }
        if (action2 == null) {
            throw new IllegalArgumentException("onError can not be null");
        }
        if (action0 == null) {
            throw new IllegalArgumentException("onComplete can not be null");
        }
        return new Subscriber<T>() { // from class: rx.observers.Subscribers.4
            @Override // p030rx.Observer
            public final void onCompleted() {
                action0.call();
            }

            @Override // p030rx.Observer
            public final void onError(Throwable th) {
                action2.call(th);
            }

            @Override // p030rx.Observer
            public final void onNext(T t) {
                action1.call(t);
            }
        };
    }

    public static <T> Subscriber<T> wrap(final Subscriber<? super T> subscriber) {
        return new Subscriber<T>(subscriber) { // from class: rx.observers.Subscribers.5
            @Override // p030rx.Observer
            public void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // p030rx.Observer
            public void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // p030rx.Observer
            public void onNext(T t) {
                subscriber.onNext(t);
            }
        };
    }
}
