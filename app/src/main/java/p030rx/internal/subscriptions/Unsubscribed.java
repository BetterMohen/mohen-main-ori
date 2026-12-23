package p030rx.internal.subscriptions;

import p030rx.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public enum Unsubscribed implements Subscription {
    INSTANCE;

    @Override // p030rx.Subscription
    public boolean isUnsubscribed() {
        return true;
    }

    @Override // p030rx.Subscription
    public void unsubscribe() {
    }
}
