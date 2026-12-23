package org.mozilla.gecko;

import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
class ScreenManagerHelper {
    @WrapForJNI(dispatchTo = "gecko", stubName = "RefreshScreenInfo")
    private static native void nativeRefreshScreenInfo();

    ScreenManagerHelper() {
    }

    public static void refreshScreenInfo() {
        if (GeckoThread.isRunning()) {
            nativeRefreshScreenInfo();
        }
    }
}
