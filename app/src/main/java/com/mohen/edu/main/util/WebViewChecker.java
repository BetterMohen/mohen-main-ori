package com.mohen.edu.main.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewChecker {
    private static final String TAG = "johnson";

    public static boolean isWebViewPackageValid(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String[] strArr = {"com.google.android.webview", "com.android.chrome", "com.android.webview"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            try {
                if (packageManager.getApplicationInfo(str, 0).enabled) {
                    Log.i("johnson", "Valid WebView pkg: " + str);
                    return true;
                }
                continue;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static boolean tryCreateWebView(Context context) throws Throwable {
        WebView webView = null;
        try {
            try {
                WebView webView2 = new WebView(context.getApplicationContext());
                try {
                    webView2.getSettings().setJavaScriptEnabled(true);
                    webView2.loadUrl("about:blank");
                    webView2.destroy();
                    return true;
                } catch (Exception e) {
                    e = e;
                    webView = webView2;
                    Log.e("johnson", "create WebView failed", e);
                    if (webView != null) {
                        webView.destroy();
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    webView = webView2;
                    if (webView != null) {
                        webView.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static boolean isSystemWebViewValid(Context context) {
        return isWebViewPackageValid(context) && tryCreateWebView(context);
    }
}
