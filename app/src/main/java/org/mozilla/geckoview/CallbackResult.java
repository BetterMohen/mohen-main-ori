package org.mozilla.geckoview;

import org.mozilla.gecko.util.EventCallback;

/* JADX INFO: loaded from: classes3.dex */
abstract class CallbackResult<T> extends GeckoResult<T> implements EventCallback {
    CallbackResult() {
    }

    @Override // org.mozilla.gecko.util.EventCallback
    public void sendError(Object obj) {
        completeExceptionally(obj != null ? new Exception(obj.toString()) : new UnknownError());
    }
}
