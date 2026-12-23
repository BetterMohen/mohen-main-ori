package com.mohen.practice.utils;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.mohen.practice.MyApplication;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.NetJSBridge;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadUtils {
    public static final int TIME = 500;
    private DownloadCallback mCallback;
    private int progress = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.DownloadUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what != 0 || DownloadUtils.this.getProgress() >= 100 || DownloadUtils.this.mCallback == null) {
                return;
            }
            DownloadUtils.this.mCallback.downloadProgress(DownloadUtils.this.getProgress());
            DownloadUtils.this.mHandler.sendEmptyMessageDelayed(0, 500L);
        }
    };

    public interface DownloadCallback {
        void downloadFail(String error);

        void downloadProgress(int progress);

        void downloadSuccess(String path);
    }

    public void setDownloadCallback(DownloadCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void download(final String url, final String md5, final String fileMD5) {
        String baseUrl;
        File file = new File(NetJSBridge.PATH_METE + md5);
        if (file.exists() && new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(fileMD5)) {
            DownloadCallback downloadCallback = this.mCallback;
            if (downloadCallback != null) {
                downloadCallback.downloadSuccess(NetJSBridge.PATH_METE + md5);
                return;
            }
            return;
        }
        Log.d("johnson", "debug url is " + MyApplication.getDebugUrl());
        if (Config.debug) {
            baseUrl = MyApplication.getDebugUrl();
        } else {
            baseUrl = MyApplication.getBaseUrl();
        }
        PRDownloader.download(baseUrl + "?" + url, NetJSBridge.PATH_METE, md5).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.practice.utils.DownloadUtils.3
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                DownloadUtils.this.setProgress((int) ((progress.currentBytes * 100) / progress.totalBytes));
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.practice.utils.DownloadUtils.2
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download complete");
                if (DownloadUtils.this.mCallback != null) {
                    DownloadUtils.this.mCallback.downloadSuccess(NetJSBridge.PATH_METE + md5);
                }
                DownloadUtils.this.mHandler.removeMessages(0);
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                Log.d("johnson", "download error");
                if (DownloadUtils.this.mCallback != null) {
                    DownloadUtils.this.mCallback.downloadFail(error.getServerErrorMessage());
                }
                DownloadUtils.this.mHandler.removeMessages(0);
            }
        });
        this.mHandler.sendEmptyMessageDelayed(0, 500L);
    }

    public void myDownload(String url, final String md5, final String fileMD5, final DownloadCallback mCallback) {
        StringBuilder sb;
        String baseUrl;
        StringBuilder sb2;
        String baseUrl2;
        File file = new File(NetJSBridge.PATH_METE + md5);
        if (file.exists() && new MD5Utils().getFileMD5(file.getPath()).equalsIgnoreCase(fileMD5)) {
            if (mCallback != null) {
                mCallback.downloadSuccess(NetJSBridge.PATH_METE + md5);
                return;
            }
            return;
        }
        StringBuilder sbAppend = new StringBuilder().append("download url is ");
        if (Config.debug) {
            sb = new StringBuilder();
            baseUrl = MyApplication.getDebugUrl();
        } else {
            sb = new StringBuilder();
            baseUrl = MyApplication.getBaseUrl();
        }
        Log.d("johnson", sbAppend.append(sb.append(baseUrl).append("?").append(url).toString()).toString());
        if (Config.debug) {
            sb2 = new StringBuilder();
            baseUrl2 = MyApplication.getDebugUrl();
        } else {
            sb2 = new StringBuilder();
            baseUrl2 = MyApplication.getBaseUrl();
        }
        PRDownloader.download(sb2.append(baseUrl2).append("?").append(url).toString(), NetJSBridge.PATH_METE, md5).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.practice.utils.DownloadUtils.5
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                DownloadUtils.this.setProgress((int) ((progress.currentBytes * 100) / progress.totalBytes));
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.practice.utils.DownloadUtils.4
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download complete");
                DownloadCallback downloadCallback = mCallback;
                if (downloadCallback != null) {
                    downloadCallback.downloadSuccess(NetJSBridge.PATH_METE + md5);
                }
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                Log.d("johnson", "download error");
                DownloadCallback downloadCallback = mCallback;
                if (downloadCallback != null) {
                    downloadCallback.downloadFail(error.getServerErrorMessage());
                }
            }
        });
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }
}
