package p030rx.subscriptions;

import p030rx.Subscription;
import p030rx.internal.subscriptions.SequentialSubscription;

/* JADX INFO: loaded from: classes3.dex */
public final class MultipleAssignmentSubscription implements Subscription {
    final SequentialSubscription state = new SequentialSubscription();

    @Override // p030rx.Subscription
    public boolean isUnsubscribed() {
        return this.state.isUnsubscribed();
    }

    @Override // p030rx.Subscription
    public void unsubscribe() {
        this.state.unsubscribe();
    }

    public void set(Subscription subscription) {
        if (subscription == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        this.state.replace(subscription);
    }

    public Subscription get() {
        return this.state.current();
    }
}
