package p030rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import p030rx.Subscription;
import p030rx.exceptions.Exceptions;
import p030rx.functions.Cancellable;
import p030rx.plugins.RxJavaHooks;

/* JADX INFO: loaded from: classes3.dex */
public final class CancellableSubscription extends AtomicReference<Cancellable> implements Subscription {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableSubscription(Cancellable cancellable) {
        super(cancellable);
    }

    @Override // p030rx.Subscription
    public boolean isUnsubscribed() {
        return get() == null;
    }

    @Override // p030rx.Subscription
    public void unsubscribe() {
        Cancellable andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Exception e) {
            Exceptions.throwIfFatal(e);
            RxJavaHooks.onError(e);
        }
    }
}
