package com.mohen.edu.main.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.itextpdf.text.pdf.PdfBoolean;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.http.HttpHeaders;

/* JADX INFO: loaded from: classes2.dex */
public class ServerFileUtil {
    public static final int MSG_DOWNLOAD_FAIL = 1;
    public static final int MSG_DOWNLOAD_SUCCESS = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.util.ServerFileUtil.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                if (ServerFileUtil.this.mListener != null) {
                    ServerFileUtil.this.mListener.checkFileFail((String) message.obj);
                }
            } else if (message.what == 0 && ServerFileUtil.this.mListener != null) {
                ServerFileUtil.this.mListener.checkFileSuccess();
            }
            super.handleMessage(message);
        }
    };
    private CheckFileListener mListener;
    private String md5;
    private String path;
    private String url;

    public interface CheckFileListener {
        void checkFileFail(String str);

        void checkFileSuccess();
    }

    public ServerFileUtil(String str, String str2, String str3) {
        this.url = str;
        this.md5 = str2;
        this.path = str3;
    }

    public void setCheckFileListener(CheckFileListener checkFileListener) {
        this.mListener = checkFileListener;
    }

    public void checkFile(boolean z) {
        if (this.url.contains("000000000000000000000000")) {
            this.mListener.checkFileSuccess();
            return;
        }
        if (new File(this.path).exists()) {
            if (this.md5.equalsIgnoreCase(new MD5Utils().getFileMD5(this.path))) {
                this.mListener.checkFileSuccess();
                return;
            } else {
                downloadFile(this.url, this.path, z);
                return;
            }
        }
        downloadFile(this.url, this.path, z);
    }

    private void downloadFile(final String str, final String str2, final boolean z) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.ServerFileUtil.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                System.setProperty("http.keepAlive", PdfBoolean.FALSE);
                try {
                    if (str.contains("000000000000000000000000")) {
                        Message message = new Message();
                        message.what = 1;
                        message.obj = "server no this file";
                        ServerFileUtil.this.mHandler.sendMessage(message);
                        return;
                    }
                    URL url = new URL(str);
                    Log.d("johnson", "download url is " + str);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Content-type", "text/html");
                    httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "utf-8");
                    httpURLConnection.setRequestProperty("contentType", "utf-8");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        FileOutputStream fileOutputStream = new FileOutputStream(str2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i);
                            }
                        }
                        inputStream.close();
                        fileOutputStream.close();
                        Log.d("johnson", "download file success " + str2);
                        if (!z) {
                            if (ServerFileUtil.this.mListener != null) {
                                ServerFileUtil.this.mListener.checkFileSuccess();
                            }
                        } else {
                            Message message2 = new Message();
                            message2.what = 0;
                            ServerFileUtil.this.mHandler.sendMessage(message2);
                        }
                        httpURLConnection.disconnect();
                        return;
                    }
                    if (!z) {
                        if (ServerFileUtil.this.mListener != null) {
                            ServerFileUtil.this.mListener.checkFileFail("server error:" + responseCode);
                        }
                    } else {
                        Message message3 = new Message();
                        message3.what = 1;
                        message3.obj = "server error:" + responseCode;
                        ServerFileUtil.this.mHandler.sendMessage(message3);
                    }
                    httpURLConnection.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        if (ServerFileUtil.this.mListener != null) {
                            ServerFileUtil.this.mListener.checkFileFail(e.toString());
                        }
                    } else {
                        Message message4 = new Message();
                        message4.what = 1;
                        message4.obj = e.toString();
                        ServerFileUtil.this.mHandler.sendMessage(message4);
                    }
                }
            }
        }).start();
    }
}
