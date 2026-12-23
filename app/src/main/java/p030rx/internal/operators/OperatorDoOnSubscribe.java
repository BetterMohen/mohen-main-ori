package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Subscriber;
import p030rx.functions.Action0;
import p030rx.observers.Subscribers;

/* JADX INFO: loaded from: classes3.dex */
public class OperatorDoOnSubscribe<T> implements Observable.Operator<T, T> {
    private final Action0 subscribe;

    public OperatorDoOnSubscribe(Action0 action0) {
        this.subscribe = action0;
    }

    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        this.subscribe.call();
        return Subscribers.wrap(subscriber);
    }
}
