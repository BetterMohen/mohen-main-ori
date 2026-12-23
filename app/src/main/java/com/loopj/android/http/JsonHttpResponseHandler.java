package com.loopj.android.http;

import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.apache.http.Header;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes.dex */
public class JsonHttpResponseHandler extends TextHttpResponseHandler {
    private static final String LOG_TAG = "JsonHttpResponseHandler";

    public void onSuccess(JSONArray jSONArray) {
    }

    public void onSuccess(JSONObject jSONObject) {
    }

    public JsonHttpResponseHandler() {
        super("UTF-8");
    }

    public JsonHttpResponseHandler(String str) {
        super(str);
    }

    public void onSuccess(int i, Header[] headerArr, JSONObject jSONObject) {
        onSuccess(i, jSONObject);
    }

    public void onSuccess(int i, JSONObject jSONObject) {
        onSuccess(jSONObject);
    }

    public void onSuccess(int i, Header[] headerArr, JSONArray jSONArray) {
        onSuccess(i, jSONArray);
    }

    public void onSuccess(int i, JSONArray jSONArray) {
        onSuccess(jSONArray);
    }

    public void onFailure(Throwable th, JSONObject jSONObject) {
        onFailure(th);
    }

    public void onFailure(int i, Throwable th, JSONObject jSONObject) {
        onFailure(th, jSONObject);
    }

    public void onFailure(int i, Header[] headerArr, Throwable th, JSONObject jSONObject) {
        onFailure(i, th, jSONObject);
    }

    public void onFailure(Throwable th, JSONArray jSONArray) {
        onFailure(th);
    }

    public void onFailure(int i, Throwable th, JSONArray jSONArray) {
        onFailure(th, jSONArray);
    }

    public void onFailure(int i, Header[] headerArr, Throwable th, JSONArray jSONArray) {
        onFailure(i, th, jSONArray);
    }

    @Override // com.loopj.android.http.TextHttpResponseHandler, com.loopj.android.http.AsyncHttpResponseHandler
    public void onSuccess(final int i, final Header[] headerArr, final String str) {
        if (i != 204) {
            new Thread(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Object response = JsonHttpResponseHandler.this.parseResponse(str);
                        JsonHttpResponseHandler.this.postRunnable(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Object obj = response;
                                if (obj instanceof JSONObject) {
                                    JsonHttpResponseHandler.this.onSuccess(i, headerArr, (JSONObject) response);
                                    return;
                                }
                                if (obj instanceof JSONArray) {
                                    JsonHttpResponseHandler.this.onSuccess(i, headerArr, (JSONArray) response);
                                    return;
                                }
                                if (obj instanceof String) {
                                    JsonHttpResponseHandler.this.onSuccess(i, headerArr, (String) response);
                                    return;
                                }
                                JsonHttpResponseHandler.this.onFailure(new JSONException("Unexpected type " + response.getClass().getName()), (JSONObject) null);
                            }
                        });
                    } catch (JSONException e) {
                        JsonHttpResponseHandler.this.postRunnable(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                JsonHttpResponseHandler.this.onFailure(e, (JSONObject) null);
                            }
                        });
                    }
                }
            }).start();
        } else {
            onSuccess(i, headerArr, new JSONObject());
        }
    }

    @Override // com.loopj.android.http.TextHttpResponseHandler
    public void onFailure(final int i, final Header[] headerArr, final String str, final Throwable th) {
        if (str != null) {
            new Thread(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Object response = JsonHttpResponseHandler.this.parseResponse(str);
                        JsonHttpResponseHandler.this.postRunnable(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Object obj = response;
                                if (obj instanceof JSONObject) {
                                    JsonHttpResponseHandler.this.onFailure(i, headerArr, th, (JSONObject) response);
                                    return;
                                }
                                if (obj instanceof JSONArray) {
                                    JsonHttpResponseHandler.this.onFailure(i, headerArr, th, (JSONArray) response);
                                    return;
                                }
                                if (obj instanceof String) {
                                    JsonHttpResponseHandler.this.onFailure(i, headerArr, th, (String) response);
                                    return;
                                }
                                JsonHttpResponseHandler.this.onFailure(new JSONException("Unexpected type " + response.getClass().getName()), (JSONObject) null);
                            }
                        });
                    } catch (JSONException e) {
                        JsonHttpResponseHandler.this.postRunnable(new Runnable() { // from class: com.loopj.android.http.JsonHttpResponseHandler.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                JsonHttpResponseHandler.this.onFailure(i, headerArr, e, (JSONObject) null);
                            }
                        });
                    }
                }
            }).start();
            return;
        }
        Log.v(LOG_TAG, "response body is null, calling onFailure(Throwable, JSONObject)");
        onFailure(i, headerArr, th, (JSONObject) null);
    }

    protected Object parseResponse(String str) throws JSONException {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        Object objNextValue = (strTrim.startsWith(LatexConstant.Brace_Left) || strTrim.startsWith(LatexConstant.Bracket_Left)) ? new JSONTokener(strTrim).nextValue() : null;
        return objNextValue == null ? strTrim : objNextValue;
    }
}
