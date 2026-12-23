package com.loopj.android.http;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes.dex */
public class TextHttpResponseHandler extends AsyncHttpResponseHandler {
    private static final String LOG_TAG = "TextHttpResponseHandler";

    public void onFailure(String str, Throwable th) {
    }

    public TextHttpResponseHandler() {
        this("UTF-8");
    }

    public TextHttpResponseHandler(String str) {
        setCharset(str);
    }

    public void onFailure(int i, Header[] headerArr, String str, Throwable th) {
        onFailure(str, th);
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int i, Header[] headerArr, String str) {
        onSuccess(i, str);
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(int i, Header[] headerArr, byte[] bArr) {
        String str;
        if (bArr == null) {
            str = null;
        } else {
            try {
                str = new String(bArr, getCharset());
            } catch (UnsupportedEncodingException e) {
                Log.v(LOG_TAG, "String encoding failed, calling onFailure(int, Header[], String, Throwable)");
                onFailure(0, headerArr, (String) null, e);
                return;
            }
        }
        onSuccess(i, headerArr, str);
    }

    @Override // com.loopj.android.http.AsyncHttpResponseHandler
    public void onFailure(int i, Header[] headerArr, byte[] bArr, Throwable th) {
        String str;
        if (bArr == null) {
            str = null;
        } else {
            try {
                str = new String(bArr, getCharset());
            } catch (UnsupportedEncodingException e) {
                Log.v(LOG_TAG, "String encoding failed, calling onFailure(int, Header[], String, Throwable)");
                onFailure(0, headerArr, (String) null, e);
                return;
            }
        }
        onFailure(i, headerArr, str, th);
    }
}
