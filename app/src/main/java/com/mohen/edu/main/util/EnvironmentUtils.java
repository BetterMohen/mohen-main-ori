package com.mohen.edu.main.util;

import android.content.Context;
import android.util.Log;
import com.mohen.edu.main.server.CommandService;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class EnvironmentUtils {

    public interface CheckConnectionCallback {
        void restartCommandService();

        void wifiException();

        void wifiOk();
    }

    public interface EnvironmentCallback {
        void checkWifiPortalError(String str);

        void checkWifiPortalStart();

        void wifiSetPortal(boolean z);
    }

    public void checkWifiPortal(final EnvironmentCallback environmentCallback) {
        if (environmentCallback != null) {
            environmentCallback.checkWifiPortalStart();
        }
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.EnvironmentUtils.1
            /* JADX WARN: Code duplicated, block: B:29:0x0075  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v5, types: [java.net.HttpURLConnection] */
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                Throwable th;
                IOException e;
                HttpURLConnection httpURLConnection;
                HttpURLConnection r0 = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL("http://captive.apple.com/generate_204").openConnection();
                        try {
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setConnectTimeout(10000);
                            httpURLConnection.setReadTimeout(10000);
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.getInputStream();
                            int responseCode = httpURLConnection.getResponseCode();
                            Log.d("johnson", "response is " + responseCode);
                            if (responseCode == 302) {
                                EnvironmentCallback environmentCallback2 = environmentCallback;
                                if (environmentCallback2 != null) {
                                    environmentCallback2.wifiSetPortal(true);
                                }
                            } else {
                                EnvironmentCallback environmentCallback3 = environmentCallback;
                                if (environmentCallback3 != null) {
                                    environmentCallback3.wifiSetPortal(false);
                                }
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            EnvironmentCallback environmentCallback4 = environmentCallback;
                            if (environmentCallback4 != null) {
                                environmentCallback4.checkWifiPortalError(e.getMessage());
                            }
                            if (httpURLConnection == null) {
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (r0 != null) {
                            r0.disconnect();
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    httpURLConnection = null;
                } catch (Throwable th3) {
                    th = th3;
                    r0 = null;
                    if (r0 != null) {
                        r0.disconnect();
                    }
                    throw th;
                }
                httpURLConnection.disconnect();
            }
        }).start();
    }

    public static void oneKeyCheck(Context context, CheckConnectionCallback checkConnectionCallback) {
        if (!ToolsUtil.networkIsAvaliable(context)) {
            if (checkConnectionCallback != null) {
                checkConnectionCallback.wifiException();
            }
        } else {
            if (checkConnectionCallback != null) {
                checkConnectionCallback.wifiOk();
            }
            IntentUtil.resetService(context, "com.mohen.edu.main.server.CommandService", CommandService.class);
            if (checkConnectionCallback != null) {
                checkConnectionCallback.restartCommandService();
            }
        }
    }
}
