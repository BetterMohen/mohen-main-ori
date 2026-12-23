package org.mozilla.geckoview;

import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoVRManager {
    private static long mExternalContext;

    private GeckoVRManager() {
    }

    @WrapForJNI
    private static synchronized long getExternalContext() {
        return mExternalContext;
    }

    public static synchronized void setExternalContext(long j) {
        mExternalContext = j;
    }
}
