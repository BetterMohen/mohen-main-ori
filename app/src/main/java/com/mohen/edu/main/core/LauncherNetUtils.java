package com.mohen.edu.main.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import java.io.File;
import org.apache.http.protocol.HTTP;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public class LauncherNetUtils {
    public static final int MSG_FAIL = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.core.LauncherNetUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Toast.makeText(MoHenApplication.getContext(), (String) message.obj, 0).show();
            }
        }
    };

    public interface DownloadCallback {
        void download(boolean z, String str, String str2);

        void downloadStage(int i);
    }

    public static void downloadFile(final String str, String str2, final String str3, String str4, String str5, final DownloadCallback downloadCallback) {
        boolean z;
        final File file = new File(Configure.NET_FILE_PATH + str4);
        if (file.exists()) {
            String fileMD5 = new MD5Utils().getFileMD5(file.getPath());
            Log.d("johnson", "js md5 is " + str2 + ", fileMd5 is " + fileMD5);
            z = !fileMD5.equalsIgnoreCase(str2);
        } else {
            z = true;
        }
        if (!z) {
            if (downloadCallback != null) {
                downloadCallback.download(true, file.getAbsolutePath(), null);
            }
        } else if (CdnUtils.isUseOldDownload()) {
            executeDownload(FileUtil.getFileUrl(str, str5), str, str3, file, downloadCallback);
        } else {
            CdnUtils.getPracticeLocus(str, str5, new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.LauncherNetUtils.2
                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlSuccess(String str6) {
                    LauncherNetUtils.executeDownload(str6, str, str3, file, downloadCallback);
                }

                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                public void getCdnUrlFail(final String str6) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.LauncherNetUtils.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(MoHenApplication.getContext(), str6, 0).show();
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void executeDownload(String str, String str2, String str3, final File file, final DownloadCallback downloadCallback) {
        PRDownloader.download(str, Configure.NET_FILE_PATH, file.getName()).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.core.LauncherNetUtils.4
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                DownloadCallback downloadCallback2 = downloadCallback;
                if (downloadCallback2 != null) {
                    downloadCallback2.downloadStage(i);
                }
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.core.LauncherNetUtils.3
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                downloadCallback.download(false, null, error.getServerErrorMessage());
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                downloadCallback.download(true, file.getAbsolutePath(), null);
            }
        });
    }

    public static void openFile(Context context, String str) {
        try {
            String mIMEType = MimeTypesTools.getMIMEType(str);
            File file = new File(str);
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
                context.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent2.setFlags(268435456);
            Uri uri = UriUtils.getUri(context, intent2, file);
            intent2.setAction(UpgradeConfig._INSTALL_ACTION);
            Log.d("johnson", "file name is " + file.getName());
            Log.d("johnson", "file type is " + mIMEType);
            if (mIMEType == null || mIMEType.trim().length() == 0) {
                mIMEType = HTTP.PLAIN_TEXT_TYPE;
            }
            intent2.setDataAndType(uri, mIMEType);
            context.startActivity(intent2);
        } catch (Exception e) {
            e.printStackTrace();
            MoHenApplication.moHenSelf.showToast("没有应用程序可以打开此文件");
        }
    }
}
