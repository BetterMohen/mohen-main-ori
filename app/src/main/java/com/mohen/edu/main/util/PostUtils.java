package com.mohen.edu.main.util;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class PostUtils {
    private ExecutePostResult mExecute;

    public interface ExecutePostResult {
        void postFail(String str);

        void postSuccess(String str);
    }

    public void setExecutePostResult(ExecutePostResult executePostResult) {
        this.mExecute = executePostResult;
    }

    public void submitPostData(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.PostUtils.1
            @Override // java.lang.Runnable
            public void run() {
                byte[] bytes = str2.toString().getBytes();
                try {
                    URL url = new URL(str);
                    Log.d("johnson", "submit crash log url is " + url.toString());
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                    httpURLConnection.getOutputStream().write(bytes);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        PostUtils.this.mExecute.postFail(responseCode + "");
                    } else {
                        PostUtils.this.mExecute.postSuccess(PostUtils.this.dealResponseResult(httpURLConnection.getInputStream()));
                    }
                } catch (IOException e) {
                    PostUtils.this.mExecute.postFail(e.getMessage().toString());
                }
            }
        }).start();
    }

    public String dealResponseResult(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
