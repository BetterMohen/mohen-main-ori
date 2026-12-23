package p030rx.internal.operators;

import p030rx.Observable;
import p030rx.Producer;
import p030rx.Scheduler;
import p030rx.Subscriber;
import p030rx.functions.Action0;
import p030rx.subscriptions.Subscriptions;

/* JADX INFO: loaded from: classes3.dex */
public class OperatorUnsubscribeOn<T> implements Observable.Operator<T, T> {
    final Scheduler scheduler;

    public OperatorUnsubscribeOn(Scheduler scheduler) {
        this.scheduler = scheduler;
    }

    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(final Subscriber<? super T> subscriber) {
        final Subscriber<T> subscriber2 = new Subscriber<T>() { // from class: rx.internal.operators.OperatorUnsubscribeOn.1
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

            @Override // p030rx.Subscriber, p030rx.observers.AssertableSubscriber
            public void setProducer(Producer producer) {
                subscriber.setProducer(producer);
            }
        };
        subscriber.add(Subscriptions.create(new Action0() { // from class: rx.internal.operators.OperatorUnsubscribeOn.2
            @Override // p030rx.functions.Action0
            public void call() {
                final Scheduler.Worker workerCreateWorker = OperatorUnsubscribeOn.this.scheduler.createWorker();
                workerCreateWorker.schedule(new Action0() { // from class: rx.internal.operators.OperatorUnsubscribeOn.2.1
                    @Override // p030rx.functions.Action0
                    public void call() {
                        subscriber2.unsubscribe();
                        workerCreateWorker.unsubscribe();
                    }
                });
            }
        }));
        return subscriber2;
    }
}
