package com.loopj.android.http;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* JADX INFO: loaded from: classes.dex */
public class FileAsyncHttpResponseHandler extends AsyncHttpResponseHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String LOG_TAG = "FileAsyncHttpResponseHandler";
    private File mFile;

    public void onSuccess(File file) {
    }

    public FileAsyncHttpResponseHandler(File file) {
        this.mFile = file;
    }

    public FileAsyncHttpResponseHandler(Context context) {
        this.mFile = getTemporaryFile(context);
    }

    protected File getTemporaryFile(Context context) {
        try {
            return File.createTempFile("temp_", "_handled", context.getCacheDir());
        } catch (Throwable th) {
            Log.e(LOG_TAG, "Cannot create temporary file", th);
            return null;
        }
    }

    protected File getTargetFile() {
        return this.mFile;
    }

    public void onSuccess(int i, File file) {
        onSuccess(file);
    }

    public void onSuccess(int i, Header[] headerArr, File file) {
        onSuccess(i, file);
    }

    public void onFailure(Throwable th, File file) {
        onFailure(th);
    }

    public void onFailure(int i, Throwable th, File file) {
        onFailure(th, file);
    }

    public void onFailure(int i, Header[] headerArr, Throwable th, File file) {
        onFailure(i, th, file);
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onFailure(int i, Header[] headerArr, byte[] bArr, Throwable th) {
        onFailure(i, headerArr, th, getTargetFile());
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int i, Header[] headerArr, byte[] bArr) {
        onSuccess(i, headerArr, getTargetFile());
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    byte[] getResponseData(HttpEntity httpEntity) throws IOException {
        if (httpEntity == null) {
            return null;
        }
        InputStream content = httpEntity.getContent();
        long contentLength = httpEntity.getContentLength();
        FileOutputStream fileOutputStream = new FileOutputStream(getTargetFile());
        if (content == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[4096];
            int i = 0;
            while (true) {
                int i2 = content.read(bArr);
                if (i2 == -1 || Thread.currentThread().isInterrupted()) {
                    break;
                }
                i += i2;
                fileOutputStream.write(bArr, 0, i2);
                sendProgressMessage(i, (int) contentLength);
            }
            content.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            return null;
        } catch (Throwable th) {
            content.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            throw th;
        }
    }
}
