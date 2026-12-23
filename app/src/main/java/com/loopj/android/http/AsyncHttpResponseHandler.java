package com.loopj.android.http;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URI;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.util.ByteArrayBuffer;

/* JADX INFO: loaded from: classes.dex */
public class AsyncHttpResponseHandler implements ResponseHandlerInterface {
    protected static final int BUFFER_SIZE = 4096;
    public static final String DEFAULT_CHARSET = "UTF-8";
    protected static final int FAILURE_MESSAGE = 1;
    protected static final int FINISH_MESSAGE = 3;
    private static final String LOG_TAG = "AsyncHttpResponseHandler";
    protected static final int PROGRESS_MESSAGE = 4;
    protected static final int RETRY_MESSAGE = 5;
    protected static final int START_MESSAGE = 2;
    protected static final int SUCCESS_MESSAGE = 0;
    private Handler handler;
    private String responseCharset = "UTF-8";
    private Boolean useSynchronousMode = false;
    private URI requestURI = null;
    private Header[] requestHeaders = null;

    @Deprecated
    public void onFailure(Throwable th) {
    }

    public void onFinish() {
    }

    public void onProgress(int i, int i2) {
    }

    public void onRetry() {
    }

    public void onStart() {
    }

    @Deprecated
    public void onSuccess(String str) {
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public URI getRequestURI() {
        return this.requestURI;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public Header[] getRequestHeaders() {
        return this.requestHeaders;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setRequestURI(URI uri) {
        this.requestURI = uri;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setRequestHeaders(Header[] headerArr) {
        this.requestHeaders = headerArr;
    }

    static class ResponderHandler extends Handler {
        private final WeakReference<AsyncHttpResponseHandler> mResponder;

        ResponderHandler(AsyncHttpResponseHandler asyncHttpResponseHandler) {
            this.mResponder = new WeakReference<>(asyncHttpResponseHandler);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AsyncHttpResponseHandler asyncHttpResponseHandler = this.mResponder.get();
            if (asyncHttpResponseHandler != null) {
                asyncHttpResponseHandler.handleMessage(message);
            }
        }
    }

    public boolean getUseSynchronousMode() {
        return this.useSynchronousMode.booleanValue();
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setUseSynchronousMode(boolean z) {
        this.useSynchronousMode = Boolean.valueOf(z);
    }

    public void setCharset(String str) {
        this.responseCharset = str;
    }

    public String getCharset() {
        String str = this.responseCharset;
        return str == null ? "UTF-8" : str;
    }

    public AsyncHttpResponseHandler() {
        if (Looper.myLooper() != null) {
            this.handler = new ResponderHandler(this);
        }
    }

    @Deprecated
    public void onSuccess(int i, Header[] headerArr, String str) {
        onSuccess(i, str);
    }

    @Deprecated
    public void onSuccess(int i, String str) {
        onSuccess(str);
    }

    public void onSuccess(int i, Header[] headerArr, byte[] bArr) {
        String str;
        if (bArr == null) {
            str = null;
        } else {
            try {
                str = new String(bArr, getCharset());
            } catch (UnsupportedEncodingException e) {
                Log.e(LOG_TAG, e.toString());
                onFailure(i, headerArr, e, (String) null);
                return;
            }
        }
        onSuccess(i, headerArr, str);
    }

    @Deprecated
    public void onFailure(Throwable th, String str) {
        onFailure(th);
    }

    @Deprecated
    public void onFailure(int i, Throwable th, String str) {
        onFailure(th, str);
    }

    @Deprecated
    public void onFailure(int i, Header[] headerArr, Throwable th, String str) {
        onFailure(i, th, str);
    }

    public void onFailure(int i, Header[] headerArr, byte[] bArr, Throwable th) {
        String str;
        if (bArr == null) {
            str = null;
        } else {
            try {
                str = new String(bArr, getCharset());
            } catch (UnsupportedEncodingException e) {
                Log.e(LOG_TAG, e.toString());
                onFailure(i, headerArr, e, (String) null);
                return;
            }
        }
        onFailure(i, headerArr, th, str);
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendProgressMessage(int i, int i2) {
        sendMessage(obtainMessage(4, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendSuccessMessage(int i, Header[] headerArr, byte[] bArr) {
        sendMessage(obtainMessage(0, new Object[]{Integer.valueOf(i), headerArr, bArr}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendFailureMessage(int i, Header[] headerArr, byte[] bArr, Throwable th) {
        sendMessage(obtainMessage(1, new Object[]{Integer.valueOf(i), headerArr, bArr, th}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendStartMessage() {
        sendMessage(obtainMessage(2, null));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendFinishMessage() {
        sendMessage(obtainMessage(3, null));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendRetryMessage() {
        sendMessage(obtainMessage(5, null));
    }

    protected void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            Object[] objArr = (Object[]) message.obj;
            if (objArr != null && objArr.length >= 3) {
                onSuccess(((Integer) objArr[0]).intValue(), (Header[]) objArr[1], (byte[]) objArr[2]);
                return;
            } else {
                Log.e(LOG_TAG, "SUCCESS_MESSAGE didn't got enough params");
                return;
            }
        }
        if (i == 1) {
            Object[] objArr2 = (Object[]) message.obj;
            if (objArr2 != null && objArr2.length >= 4) {
                onFailure(((Integer) objArr2[0]).intValue(), (Header[]) objArr2[1], (byte[]) objArr2[2], (Throwable) objArr2[3]);
                return;
            } else {
                Log.e(LOG_TAG, "FAILURE_MESSAGE didn't got enough params");
                return;
            }
        }
        if (i == 2) {
            onStart();
            return;
        }
        if (i == 3) {
            onFinish();
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            onRetry();
            return;
        }
        Object[] objArr3 = (Object[]) message.obj;
        if (objArr3 != null && objArr3.length >= 2) {
            try {
                onProgress(((Integer) objArr3[0]).intValue(), ((Integer) objArr3[1]).intValue());
                return;
            } catch (Throwable th) {
                Log.e(LOG_TAG, "custom onProgress contains an error", th);
                return;
            }
        }
        Log.e(LOG_TAG, "PROGRESS_MESSAGE didn't got enough params");
    }

    protected void sendMessage(Message message) {
        if (getUseSynchronousMode() || this.handler == null) {
            handleMessage(message);
        } else {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            this.handler.sendMessage(message);
        }
    }

    protected void postRunnable(Runnable runnable) {
        if (runnable != null) {
            this.handler.post(runnable);
        }
    }

    protected Message obtainMessage(int i, Object obj) {
        Handler handler = this.handler;
        if (handler != null) {
            return handler.obtainMessage(i, obj);
        }
        Message messageObtain = Message.obtain();
        if (messageObtain != null) {
            messageObtain.what = i;
            messageObtain.obj = obj;
        }
        return messageObtain;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void sendResponseMessage(HttpResponse httpResponse) throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        StatusLine statusLine = httpResponse.getStatusLine();
        byte[] responseData = getResponseData(httpResponse.getEntity());
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        if (statusLine.getStatusCode() >= 300) {
            sendFailureMessage(statusLine.getStatusCode(), httpResponse.getAllHeaders(), responseData, new HttpResponseException(statusLine.getStatusCode(), statusLine.getReasonPhrase()));
        } else {
            sendSuccessMessage(statusLine.getStatusCode(), httpResponse.getAllHeaders(), responseData);
        }
    }

    byte[] getResponseData(HttpEntity httpEntity) throws IOException {
        InputStream content;
        if (httpEntity == null || (content = httpEntity.getContent()) == null) {
            return null;
        }
        long contentLength = httpEntity.getContentLength();
        if (contentLength > 2147483647L) {
            throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
        }
        if (contentLength < 0) {
            contentLength = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        try {
            int i = (int) contentLength;
            ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(i);
            try {
                byte[] bArr = new byte[4096];
                int i2 = 0;
                while (true) {
                    int i3 = content.read(bArr);
                    if (i3 == -1 || Thread.currentThread().isInterrupted()) {
                        break;
                    }
                    i2 += i3;
                    byteArrayBuffer.append(bArr, 0, i3);
                    sendProgressMessage(i2, i);
                }
                content.close();
                return byteArrayBuffer.toByteArray();
            } catch (Throwable th) {
                content.close();
                throw th;
            }
        } catch (OutOfMemoryError unused) {
            System.gc();
            throw new IOException("File too large to fit into available memory");
        }
    }
}
