package com.mohen.edu.main.util;

import android.util.Log;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class CdnDownloadUtils {

    public interface DownloadCallback {
        void downloadFail(String str);

        void downloadProgress(int i);

        void downloadSuccess(String str);
    }

    public static void download(String str, String str2, String str3, String str4, DownloadCallback downloadCallback) {
        File file = new File(str2);
        if (file.exists() && !file.mkdirs() && downloadCallback != null) {
            downloadCallback.downloadFail("要存放的文件目录无法创建");
        }
        File file2 = new File(str2 + "/" + str3);
        if (file2.exists()) {
            if (!new MD5Utils().getFileMD5(file2.getPath()).equalsIgnoreCase(str4)) {
                executeDownload(str, str2, str3, downloadCallback);
                return;
            } else {
                if (downloadCallback != null) {
                    downloadCallback.downloadSuccess(file2.getPath());
                    return;
                }
                return;
            }
        }
        executeDownload(str, str2, str3, downloadCallback);
    }

    private static void executeDownload(String str, final String str2, final String str3, final DownloadCallback downloadCallback) {
        PRDownloader.download(str, str2, str3).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.util.CdnDownloadUtils.2
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                Log.d("johnson", "download progress is " + i + "%");
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadProgress(i);
                }
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.util.CdnDownloadUtils.1
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download file success");
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadSuccess(str2 + "/" + str3);
                }
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                Log.d("johnson", "download file error:" + error.toString());
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadFail(error.getServerErrorMessage());
                }
            }
        });
    }
}
