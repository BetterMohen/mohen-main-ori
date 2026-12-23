package com.mohen.edu.main.login;

import android.util.Log;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppHelper {
    public static final String BASE_URL = "http://ti.mo-hen.com/";
    public static final String ICON_NAME = "application.png";
    public static final String PATH_DIR = "/sdcard/mohen/";
    public static final String WEN_XUE_URL = "https://www.mo-hen.com/wenxue/web/index.html";
    public static final String WEN_XUE_URL_DEBUG = "https://www.mo-hen.com/keyrinrin/ttt.html";
    private String appName;
    private String data;
    private String iconAddress;
    private String netAddress;

    public interface DownloadCallback {
        void downloadIconFail(String str);

        void downloadIconSuccess(String str);
    }

    public interface TokenCallback {
        void makeTokenFail(String str);

        void makeTokenSuccess(String str);
    }

    public AppHelper(String str) {
        this.data = str;
        if (str == null || str.trim().equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.netAddress = jSONObject.getString("v1");
            this.iconAddress = jSONObject.getString("v2");
            this.appName = jSONObject.getString(ServerConfigInfo.CONFIG_DESC);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isDefineApplication() {
        String functionApplication = MoHenApplication.moHenSelf.getFunctionApplication();
        if (functionApplication != null && !functionApplication.trim().equals("")) {
            try {
                String string = new JSONObject(functionApplication).getString("v1");
                return (string == null || string.equals("")) ? false : true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public void downloadIcon(final DownloadCallback downloadCallback) {
        String str = BASE_URL + getIconAddress();
        Log.d("johnson", "icon url is " + str);
        PRDownloader.download(str, "/sdcard/mohen/", ICON_NAME).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.login.AppHelper.2
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.login.AppHelper.1
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadIconSuccess("/sdcard/mohen/application.png");
                }
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadIconFail(error.toString());
                }
            }
        });
    }

    public String getNetAddress() {
        String functionApplication = MoHenApplication.moHenSelf.getFunctionApplication();
        if (functionApplication != null && !functionApplication.trim().equals("")) {
            try {
                return new JSONObject(functionApplication).getString("v1");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public String getIconAddress() {
        String functionApplication = MoHenApplication.moHenSelf.getFunctionApplication();
        if (functionApplication != null && !functionApplication.trim().equals("")) {
            try {
                return new JSONObject(functionApplication).getString("v2");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public String getAppName() {
        String functionApplication = MoHenApplication.moHenSelf.getFunctionApplication();
        if (functionApplication != null && !functionApplication.trim().equals("")) {
            try {
                return new JSONObject(functionApplication).getString(ServerConfigInfo.CONFIG_DESC);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private RequestParams getMakeTokenParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.add("cmd", "School");
        requestParams.add("mode", "getMyToken");
        requestParams.add("key", str);
        return requestParams;
    }

    public void makeToke(String str, final TokenCallback tokenCallback) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getMakeTokenParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.login.AppHelper.3
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                Log.d("johnson", "send identity success, content is " + str2);
                TokenCallback tokenCallback2 = tokenCallback;
                if (tokenCallback2 != null) {
                    tokenCallback2.makeTokenSuccess(str2);
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                TokenCallback tokenCallback2 = tokenCallback;
                if (tokenCallback2 != null) {
                    tokenCallback2.makeTokenFail(str2);
                }
            }
        });
    }
}
