package com.mohen.webview.library;

import android.content.Context;
import android.util.Log;
import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoRuntimeSettings;

/* JADX INFO: loaded from: classes2.dex */
final class GeckoRuntimeHolder {
    private static final String TAG = "MohenWebView";
    private static GeckoRuntime sRuntime;

    private GeckoRuntimeHolder() {
    }

    static synchronized GeckoRuntime get(Context context) {
        if (sRuntime == null) {
            sRuntime = GeckoRuntime.create(context.getApplicationContext(), new GeckoRuntimeSettings.Builder().javaScriptEnabled(true).consoleOutput(true).allowInsecureConnections(0).fontInflation(false).automaticFontSizeAdjustment(false).fontSizeFactor(1.0f).displayDensityOverride(1.0f).build());
            Log.i(TAG, "GeckoRuntime 已创建");
        }
        return sRuntime;
    }
}
