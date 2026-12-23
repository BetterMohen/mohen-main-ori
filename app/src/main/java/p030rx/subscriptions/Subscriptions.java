package p030rx.subscriptions;

import java.util.concurrent.Future;
import p030rx.Subscription;
import p030rx.functions.Action0;

/* JADX INFO: loaded from: classes3.dex */
public final class Subscriptions {
    private static final Unsubscribed UNSUBSCRIBED = new Unsubscribed();

    private Subscriptions() {
        throw new IllegalStateException("No instances!");
    }

    public static Subscription empty() {
        return BooleanSubscription.create();
    }

    public static Subscription unsubscribed() {
        return UNSUBSCRIBED;
    }

    public static Subscription create(Action0 action0) {
        return BooleanSubscription.create(action0);
    }

    public static Subscription from(Future<?> future) {
        return new FutureSubscription(future);
    }

    static final class FutureSubscription implements Subscription {

        /* JADX INFO: renamed from: f */
        final Future<?> f1885f;

        public FutureSubscription(Future<?> future) {
            this.f1885f = future;
        }

        @Override // p030rx.Subscription
        public void unsubscribe() {
            this.f1885f.cancel(true);
        }

        @Override // p030rx.Subscription
        public boolean isUnsubscribed() {
            return this.f1885f.isCancelled();
        }
    }

    public static CompositeSubscription from(Subscription... subscriptionArr) {
        return new CompositeSubscription(subscriptionArr);
    }

    static final class Unsubscribed implements Subscription {
        @Override // p030rx.Subscription
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p030rx.Subscription
        public void unsubscribe() {
        }

        Unsubscribed() {
        }
    }
}
