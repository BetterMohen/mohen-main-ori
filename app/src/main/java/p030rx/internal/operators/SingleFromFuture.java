package p030rx.internal.operators;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p030rx.Single;
import p030rx.SingleSubscriber;
import p030rx.exceptions.Exceptions;
import p030rx.subscriptions.Subscriptions;

/* JADX INFO: loaded from: classes3.dex */
public final class SingleFromFuture<T> implements Single.OnSubscribe<T> {
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;

    public SingleFromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.future = future;
        this.timeout = j;
        this.unit = timeUnit;
    }

    @Override // p030rx.functions.Action1
    public void call(SingleSubscriber<? super T> singleSubscriber) {
        T t;
        Future<? extends T> future = this.future;
        singleSubscriber.add(Subscriptions.from(future));
        try {
            long j = this.timeout;
            if (j == 0) {
                t = future.get();
            } else {
                t = future.get(j, this.unit);
            }
            singleSubscriber.onSuccess(t);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            singleSubscriber.onError(th);
        }
    }
}
