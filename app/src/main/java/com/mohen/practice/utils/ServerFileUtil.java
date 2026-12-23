package com.mohen.practice.utils;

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
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.ServerFileUtil.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                if (ServerFileUtil.this.mListener != null) {
                    ServerFileUtil.this.mListener.checkFileFail((String) msg.obj);
                }
            } else if (msg.what == 0 && ServerFileUtil.this.mListener != null) {
                ServerFileUtil.this.mListener.checkFileSuccess();
            }
            super.handleMessage(msg);
        }
    };
    private CheckFileListener mListener;
    private String md5;
    private String path;
    private String url;

    public interface CheckFileListener {
        void checkFileFail(String reason);

        void checkFileSuccess();
    }

    public ServerFileUtil(String url, String md5, String path) {
        this.url = url;
        this.md5 = md5;
        this.path = path;
    }

    public void setCheckFileListener(CheckFileListener mListener) {
        this.mListener = mListener;
    }

    public void checkFile(boolean direct) {
        if (this.url.contains("000000000000000000000000")) {
            this.mListener.checkFileSuccess();
            return;
        }
        if (new File(this.path).exists()) {
            if (this.md5.equalsIgnoreCase(new MD5Utils().getFileMD5(this.path))) {
                this.mListener.checkFileSuccess();
                return;
            } else {
                downloadFile(this.url, this.path, direct);
                return;
            }
        }
        downloadFile(this.url, this.path, direct);
    }

    private void downloadFile(final String fileUrl, final String storePath, final boolean direct) {
        new Thread(new Runnable() { // from class: com.mohen.practice.utils.ServerFileUtil.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                System.setProperty("http.keepAlive", PdfBoolean.FALSE);
                try {
                    if (fileUrl.contains("000000000000000000000000")) {
                        Message message = new Message();
                        message.what = 1;
                        message.obj = "server no this file";
                        ServerFileUtil.this.mHandler.sendMessage(message);
                        return;
                    }
                    URL url = new URL(fileUrl);
                    Log.d("johnson", "download url is " + fileUrl);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Content-type", "text/html");
                    httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "utf-8");
                    httpURLConnection.setRequestProperty("contentType", "utf-8");
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        FileOutputStream fileOutputStream = new FileOutputStream(storePath);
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
                        Log.d("johnson", "download file success " + storePath);
                        if (!direct) {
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
                    if (!direct) {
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
                    if (!direct) {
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
