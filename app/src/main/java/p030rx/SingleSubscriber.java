package p030rx;

import p030rx.internal.util.SubscriptionList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SingleSubscriber<T> implements Subscription {

    /* JADX INFO: renamed from: cs */
    private final SubscriptionList f1843cs = new SubscriptionList();

    public abstract void onError(Throwable th);

    public abstract void onSuccess(T t);

    public final void add(Subscription subscription) {
        this.f1843cs.add(subscription);
    }

    @Override // p030rx.Subscription
    public final void unsubscribe() {
        this.f1843cs.unsubscribe();
    }

    @Override // p030rx.Subscription
    public final boolean isUnsubscribed() {
        return this.f1843cs.isUnsubscribed();
    }
}
