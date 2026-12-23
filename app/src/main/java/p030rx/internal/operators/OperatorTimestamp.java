package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Scheduler;
import p030rx.Subscriber;
import p030rx.schedulers.Timestamped;

/* JADX INFO: loaded from: classes3.dex */
public final class OperatorTimestamp<T> implements Observable.Operator<Timestamped<T>, T> {
    final Scheduler scheduler;

    public OperatorTimestamp(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(final Subscriber<? super Timestamped<T>> subscriber) {
        return new Subscriber<T>(subscriber) { // from class: rx.internal.operators.OperatorTimestamp.1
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
                subscriber.onNext(new Timestamped(OperatorTimestamp.this.scheduler.now(), t));
            }
        };
    }
}
