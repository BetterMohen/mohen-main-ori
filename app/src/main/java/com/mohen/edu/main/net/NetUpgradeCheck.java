package com.mohen.edu.main.net;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.util.MD5Utils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NetUpgradeCheck {
    public static final String BASE_PATH = "/sdcard/mohen/";
    public static final int MSG_NEXT = 0;
    private JSONArray array;
    private String baseUrl;
    private UpgradeCheckCallback mCallback;
    private Context mContext;
    private String moduleInfo;
    private String root;
    private int index = -1;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.net.NetUpgradeCheck.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                NetUpgradeCheck.access$008(NetUpgradeCheck.this);
                if (NetUpgradeCheck.this.index >= NetUpgradeCheck.this.array.size()) {
                    if (NetUpgradeCheck.this.mCallback != null) {
                        NetUpgradeCheck.this.mCallback.CheckAll();
                    }
                } else {
                    NetUpgradeCheck netUpgradeCheck = NetUpgradeCheck.this;
                    netUpgradeCheck.checkFileStatus(netUpgradeCheck.array.getJSONObject(NetUpgradeCheck.this.index));
                }
            }
        }
    };

    public interface UpgradeCheckCallback {
        void CheckAll();

        void downloadFail(String str, String str2);

        void downloadProgress(String str, int i);

        void downloadSuccess(String str);

        void existNotNeedDownload(String str);

        void startDownload(String str);
    }

    static /* synthetic */ int access$008(NetUpgradeCheck netUpgradeCheck) {
        int i = netUpgradeCheck.index;
        netUpgradeCheck.index = i + 1;
        return i;
    }

    public void setUpgradeCheckCallback(UpgradeCheckCallback upgradeCheckCallback) {
        this.mCallback = upgradeCheckCallback;
    }

    public NetUpgradeCheck(Context context, String str, String str2, String str3) {
        this.mContext = context;
        this.moduleInfo = str;
        this.root = str2;
        this.baseUrl = str3;
    }

    public void checkUpgrade() {
        try {
            JSONArray array = JSONArray.parseArray(this.moduleInfo);
            this.array = array;
            this.index = 0;
            checkFileStatus(array.getJSONObject(0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkFileStatus(JSONObject jSONObject) {
        String str;
        try {
            String string = jSONObject.getString("n");
            String string2 = jSONObject.getString("m");
            String strReplace = string.substring(0, string.lastIndexOf("\\")).replace("\\", "/");
            String strSubstring = string.contains("\\") ? string.substring(string.lastIndexOf("\\") + 1, string.length()) : string;
            if (!strReplace.equalsIgnoreCase("")) {
                str = "/sdcard/mohen/" + this.root + strReplace;
            } else {
                str = "/sdcard/mohen/" + this.root;
            }
            Log.d("johnson", "saveDir is " + str);
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            executeDownload(str, strSubstring, string2, string);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void executeDownload(String str, String str2, String str3, String str4) {
        final File file = new File(str + "/" + str2);
        Log.d("johnson", "file is " + file.getPath());
        MD5Utils mD5Utils = new MD5Utils();
        boolean z = true;
        if (file.exists()) {
            String fileMD5 = mD5Utils.getFileMD5(file.getPath());
            Log.d("johnson", "file md5 is " + fileMD5 + ", md5 is " + str3);
            if (fileMD5.equalsIgnoreCase(str3)) {
                UpgradeCheckCallback upgradeCheckCallback = this.mCallback;
                if (upgradeCheckCallback != null) {
                    upgradeCheckCallback.existNotNeedDownload(file.getPath());
                }
                this.mHandler.sendEmptyMessage(0);
                z = false;
            }
        }
        if (z) {
            UpgradeCheckCallback upgradeCheckCallback2 = this.mCallback;
            if (upgradeCheckCallback2 != null) {
                upgradeCheckCallback2.startDownload(file.getPath());
            }
            PRDownloader.download(this.baseUrl + "?" + getDownloadParams(str4), str, str2).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.net.NetUpgradeCheck.3
                @Override // com.downloader.OnProgressListener
                public void onProgress(Progress progress) {
                    int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                    if (NetUpgradeCheck.this.mCallback != null) {
                        NetUpgradeCheck.this.mCallback.downloadProgress(file.getPath(), i);
                    }
                }
            }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.net.NetUpgradeCheck.2
                @Override // com.downloader.OnDownloadListener
                public void onDownloadComplete() {
                    if (NetUpgradeCheck.this.mCallback != null) {
                        NetUpgradeCheck.this.mCallback.downloadSuccess(file.getPath());
                    }
                    NetUpgradeCheck.this.mHandler.sendEmptyMessage(0);
                }

                @Override // com.downloader.OnDownloadListener
                public void onError(Error error) {
                    if (NetUpgradeCheck.this.mCallback != null) {
                        NetUpgradeCheck.this.mCallback.downloadFail(file.getPath(), error.getServerErrorMessage());
                    }
                }
            });
        }
    }

    private String getDownloadParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Load");
        requestParams.put("mode", NetConfig.DOWNLOAD_MODE_VALUE);
        requestParams.put(NetConfig.ROOT_KEY, this.root);
        requestParams.put("path", str);
        return requestParams.toString();
    }
}
