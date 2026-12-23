package org.mozilla.geckoview;

import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public interface WebNotificationDelegate {
    @WrapForJNI
    default void onCloseNotification(WebNotification webNotification) {
    }

    @WrapForJNI
    default void onShowNotification(WebNotification webNotification) {
    }
}
