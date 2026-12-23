package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Subscriber;

/* JADX INFO: loaded from: classes3.dex */
public final class OperatorAsObservable<T> implements Observable.Operator<T, T> {
    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        return subscriber;
    }

    static final class Holder {
        static final OperatorAsObservable<Object> INSTANCE = new OperatorAsObservable<>();

        Holder() {
        }
    }

    public static <T> OperatorAsObservable<T> instance() {
        return (OperatorAsObservable<T>) Holder.INSTANCE;
    }

    OperatorAsObservable() {
    }
}
