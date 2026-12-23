package com.mohen.edu.main.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.ResourceSharedActivity;
import com.mohen.edu.main.ViewPictureActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.net.WebUnit;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.protocol.HTTP;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public class SharedJsBridge {
    public static final String PATH = "/sdcard/mohen/";
    private Activity activity;
    private Context mContext;
    private Map<String, Integer> progressMap = new HashMap();
    private String name = null;

    public SharedJsBridge(Activity activity, Context context) {
        this.activity = activity;
        this.mContext = context;
    }

    @JavascriptInterface
    public void callApplication(String str) {
        Log.d("johnson", "json is " + str);
        try {
            JSONObject object = JSONObject.parseObject(str);
            String string = object.getString("cmd");
            String string2 = object.getString("mode");
            if (string.equals("File")) {
                if (string2.equals("isLoadFile")) {
                    object.getJSONObject("info").getJSONObject("fileInfo").getString("_id");
                    String string3 = object.getJSONObject("info").getJSONObject("fileInfo").getString("MD5");
                    String string4 = object.getJSONObject("info").getJSONObject("fileInfo").getString("name");
                    this.name = string4;
                    String string5 = object.getString("callback");
                    boolean zIsFileExist = isFileExist(string4, string3);
                    Log.d("johnson", "file exist is " + zIsFileExist);
                    ((ResourceSharedActivity) this.activity).callJs(string5, getWebJsonString(new WebUnit(0, 0, Boolean.valueOf(zIsFileExist), null)), "");
                } else if (string2.equals("loadFile")) {
                    downloadFile(object.getString("callback"), object.getJSONObject("info").getString("cmd"), object.getJSONObject("info").getString("mode"), object.getJSONObject("info").getString("id"), object.getJSONObject("info").getString("key"), object.getJSONObject("info").getString("devID"));
                } else if (string2.equals("openFile")) {
                    object.getJSONObject("info").getJSONObject("fileInfo").getString("_id");
                    openFile(object.getJSONObject("info").getJSONObject("fileInfo").getString("name"));
                }
            } else if (string.equals("Tools") && string2.equals("closeWeb")) {
                closeWeb();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isFileExist(String str, String str2) {
        File file = new File("/sdcard/mohen/" + str);
        return file.exists() && new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(str2);
    }

    private void downloadFile(final String str, String str2, String str3, final String str4, String str5, String str6) {
        if (CdnUtils.isUseOldDownload()) {
            String downloadUrl = getDownloadUrl(str2, str3, str4, str5, str6);
            Log.d("johnson", "ResourceShared download url is " + downloadUrl);
            executeDownload(downloadUrl, str4, this.name, str);
            return;
        }
        CdnUtils.getCommonDownloadUrl(str2, str3, str4, str5, str6, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.SharedJsBridge.1
            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
            public void getCdnUrlSuccess(String str7) {
                Log.d("johnson", "ResourceShared download url is " + str7);
                SharedJsBridge sharedJsBridge = SharedJsBridge.this;
                sharedJsBridge.executeDownload(str7, str4, sharedJsBridge.name, str);
            }

            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
            public void getCdnUrlFail(final String str7) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.SharedJsBridge.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(MoHenApplication.getContext(), str7, 0).show();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDownload(String str, final String str2, String str3, final String str4) {
        PRDownloader.download(str, "/sdcard/mohen/", str3).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.core.SharedJsBridge.3
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                Log.d("johnson", "download file progress is " + i);
                if (i - SharedJsBridge.this.getSubmitProgress(str2) >= 2) {
                    ((ResourceSharedActivity) SharedJsBridge.this.activity).callJs(str4, SharedJsBridge.getWebJsonString(new WebUnit(0, i, str2, null)), "");
                    SharedJsBridge.this.progressMap.put(str2, Integer.valueOf(i));
                }
                if (i == 100) {
                    ((ResourceSharedActivity) SharedJsBridge.this.activity).callJs(str4, SharedJsBridge.getWebJsonString(new WebUnit(0, i, str2, null)), "");
                    SharedJsBridge.this.progressMap.put(str2, 0);
                    SharedJsBridge.this.progressMap.remove(str2);
                }
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.core.SharedJsBridge.2
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                ((ResourceSharedActivity) SharedJsBridge.this.activity).callJs(str4, SharedJsBridge.getWebJsonString(new WebUnit(1, 0, str2, null)), "");
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                ((ResourceSharedActivity) SharedJsBridge.this.activity).callJs(str4, SharedJsBridge.getWebJsonString(new WebUnit(0, 0, error.getServerErrorMessage(), null)), "");
            }
        });
    }

    private String getDownloadUrl(String str, String str2, String str3, String str4, String str5) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", str);
        requestParams.put("mode", str2);
        requestParams.put("id", str3);
        requestParams.put("key", str4);
        requestParams.put("devID", str5);
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    private void openFile(String str) {
        File file = new File("/sdcard/mohen/" + str);
        if (file.exists()) {
            openFileByApplication(file, str);
        }
    }

    private void closeWeb() {
        ((ResourceSharedActivity) this.mContext).finish();
    }

    public static String getWebJsonString(WebUnit webUnit) {
        try {
            return Base64.encodeToString(JSONObject.toJSONString(webUnit).getBytes(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private void openFileByApplication(File file, String str) {
        try {
            Log.d("johnson", "file name is " + str);
            String mIMEType = MimeTypesTools.getMIMEType(str);
            Log.d("johnson", "file type is " + mIMEType);
            if (MimeTypesTools.isAudioType(mIMEType)) {
                mIMEType = MimeTypes.VIDEO_MP4;
            }
            if (mIMEType.contains("video")) {
                Log.d("johnson", "video~");
                ComponentName componentName = new ComponentName("com.mohen.edu.videoplayer", "com.mohen.edu.videoplayer.MainActivity");
                Intent intent = new Intent();
                intent.setComponent(componentName);
                intent.setFlags(268435456);
                intent.putExtra("videoPath", file.getPath());
                this.mContext.startActivity(intent);
                return;
            }
            if (mIMEType.contains(TtmlNode.TAG_IMAGE)) {
                Intent intent2 = new Intent();
                intent2.setClass(this.mContext, ViewPictureActivity.class);
                intent2.putExtra("path", file.getPath());
                this.mContext.startActivity(intent2);
                return;
            }
            Intent intent3 = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent3.setFlags(268435456);
            Uri uri = UriUtils.getUri(this.mContext, intent3, file);
            intent3.setAction(UpgradeConfig._INSTALL_ACTION);
            if (mIMEType == null || mIMEType.trim().length() == 0) {
                mIMEType = HTTP.PLAIN_TEXT_TYPE;
            }
            Log.d("johnson", "file type is " + mIMEType);
            intent3.setDataAndType(uri, mIMEType);
            this.mContext.startActivity(intent3);
        } catch (Exception e) {
            e.printStackTrace();
            MoHenApplication.moHenSelf.showToast("没有应用程序可以打开此文件");
        }
    }

    public int getSubmitProgress(String str) {
        if (this.progressMap.containsKey(str)) {
            return this.progressMap.get(str).intValue();
        }
        return 0;
    }
}
