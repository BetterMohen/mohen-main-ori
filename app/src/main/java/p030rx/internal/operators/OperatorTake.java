package p030rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import p030rx.Observable;
import p030rx.Producer;
import p030rx.Subscriber;
import p030rx.plugins.RxJavaHooks;

/* JADX INFO: loaded from: classes3.dex */
public final class OperatorTake<T> implements Observable.Operator<T, T> {
    final int limit;

    public OperatorTake(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("limit >= 0 required but it was " + i);
        }
        this.limit = i;
    }

    /* JADX INFO: renamed from: rx.internal.operators.OperatorTake$1 */
    class C28051 extends Subscriber<T> {
        boolean completed;
        int count;
        final /* synthetic */ Subscriber val$child;

        C28051(Subscriber subscriber) {
            this.val$child = subscriber;
        }

        @Override // p030rx.Observer
        public void onCompleted() {
            if (this.completed) {
                return;
            }
            this.completed = true;
            this.val$child.onCompleted();
        }

        @Override // p030rx.Observer
        public void onError(Throwable th) {
            if (!this.completed) {
                this.completed = true;
                try {
                    this.val$child.onError(th);
                    return;
                } finally {
                    unsubscribe();
                }
            }
            RxJavaHooks.onError(th);
        }

        @Override // p030rx.Observer
        public void onNext(T t) {
            if (isUnsubscribed()) {
                return;
            }
            int i = this.count;
            this.count = i + 1;
            if (i < OperatorTake.this.limit) {
                boolean z = this.count == OperatorTake.this.limit;
                this.val$child.onNext(t);
                if (!z || this.completed) {
                    return;
                }
                this.completed = true;
                try {
                    this.val$child.onCompleted();
                } finally {
                    unsubscribe();
                }
            }
        }

        @Override // p030rx.Subscriber, p030rx.observers.AssertableSubscriber
        public void setProducer(final Producer producer) {
            this.val$child.setProducer(new Producer() { // from class: rx.internal.operators.OperatorTake.1.1
                final AtomicLong requested = new AtomicLong(0);

                @Override // p030rx.Producer
                public void request(long j) {
                    long j2;
                    long jMin;
                    if (j <= 0 || C28051.this.completed) {
                        return;
                    }
                    do {
                        j2 = this.requested.get();
                        jMin = Math.min(j, ((long) OperatorTake.this.limit) - j2);
                        if (jMin == 0) {
                            return;
                        }
                    } while (!this.requested.compareAndSet(j2, j2 + jMin));
                    producer.request(jMin);
                }
            });
        }
    }

    @Override // p030rx.functions.Func1
    public Subscriber<? super T> call(Subscriber<? super T> subscriber) {
        C28051 c28051 = new C28051(subscriber);
        if (this.limit == 0) {
            subscriber.onCompleted();
            c28051.unsubscribe();
        }
        subscriber.add(c28051);
        return c28051;
    }
}
