package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Subscriber;
import p030rx.observers.SerializedSubscriber;

/* JADX INFO: loaded from: classes3.dex */
public final class OperatorSerialize<T> implements Observable.Operator<T, T> {

    static final class Holder {
        static final OperatorSerialize<Object> INSTANCE = new OperatorSerialize<>();

        Holder() {
        }
    }

    public static <T> OperatorSerialize<T> instance() {
        return (OperatorSerialize<T>) Holder.INSTANCE;
    }

    OperatorSerialize() {
    }

    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(final Subscriber<? super T> subscriber) {
        return new SerializedSubscriber(new Subscriber<T>(subscriber) { // from class: rx.internal.operators.OperatorSerialize.1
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
        });
    }
}
