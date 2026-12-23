package p030rx;

import p030rx.functions.Cancellable;

/* JADX INFO: loaded from: classes3.dex */
public interface CompletableEmitter {
    void onCompleted();

    void onError(Throwable th);

    void setCancellation(Cancellable cancellable);

    void setSubscription(Subscription subscription);
}
