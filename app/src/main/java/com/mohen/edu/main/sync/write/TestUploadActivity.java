package com.mohen.edu.main.sync.write;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.response.JSONDataFlag;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class TestUploadActivity extends BaseActivity {
    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_upload_layout);
        ((Button) findViewById(R.id.btnDownload)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.sync.write.TestUploadActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PRDownloader.download("http://192.168.60.57:8080/download/?" + TestUploadActivity.this.getDownloadParams().toString(), "/sdcard/mohen/", "test.png").build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.sync.write.TestUploadActivity.1.2
                    @Override // com.downloader.OnProgressListener
                    public void onProgress(Progress progress) {
                        Log.d("johnson", "download progress is " + ((int) ((progress.currentBytes * 100) / progress.totalBytes)) + "%");
                    }
                }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.sync.write.TestUploadActivity.1.1
                    @Override // com.downloader.OnDownloadListener
                    public void onDownloadComplete() {
                        Log.d("johnson", "download file success");
                    }

                    @Override // com.downloader.OnDownloadListener
                    public void onError(Error error) {
                        Log.d("johnson", "download file error:" + error.toString());
                    }
                });
            }
        });
    }

    private RequestParams getPramas(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "scan");
        requestParams.put("mode", "submitPaper");
        requestParams.put("schoolRange", "wlxx");
        return requestParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RequestParams getDownloadParams() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", JSONDataFlag.JSON_STU_SCHOOL);
        requestParams.put("mode", "downloadSchoolLogo");
        requestParams.put("schoolId", "62e385930aa5a3287c840879");
        return requestParams;
    }

    private void submitPostData(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.sync.write.TestUploadActivity.2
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
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                    httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=utf-8");
                    httpURLConnection.getOutputStream().write(bytes);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        byte[] bArr = new byte[200];
                        while (inputStream.read(bArr) != -1) {
                            Log.d("johnson", "submit success:" + new String(bArr));
                        }
                        return;
                    }
                    Log.d("johnson", "submit fail");
                } catch (IOException e) {
                    e.printStackTrace();
                    Log.d("johnson", "submit exception");
                }
            }
        }).start();
    }
}
