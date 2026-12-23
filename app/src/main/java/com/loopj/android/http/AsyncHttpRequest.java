package com.loopj.android.http;

import android.util.Log;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes.dex */
class AsyncHttpRequest implements Runnable {
    private final AbstractHttpClient client;
    private final HttpContext context;
    private int executionCount;
    private final HttpUriRequest request;
    private final ResponseHandlerInterface responseHandler;

    public AsyncHttpRequest(AbstractHttpClient abstractHttpClient, HttpContext httpContext, HttpUriRequest httpUriRequest, ResponseHandlerInterface responseHandlerInterface) {
        this.client = abstractHttpClient;
        this.context = httpContext;
        this.request = httpUriRequest;
        this.responseHandler = responseHandlerInterface;
    }

    @Override // java.lang.Runnable
    public void run() {
        ResponseHandlerInterface responseHandlerInterface = this.responseHandler;
        if (responseHandlerInterface != null) {
            responseHandlerInterface.sendStartMessage();
        }
        try {
            makeRequestWithRetries();
        } catch (IOException e) {
            if (this.responseHandler != null) {
                this.responseHandler.sendFailureMessage(0, null, null, e);
            }
        }
        ResponseHandlerInterface responseHandlerInterface2 = this.responseHandler;
        if (responseHandlerInterface2 != null) {
            responseHandlerInterface2.sendFinishMessage();
        }
    }

    private void makeRequest() throws IOException {
        ResponseHandlerInterface responseHandlerInterface;
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        if (this.request.getURI().getScheme() == null) {
            throw new MalformedURLException("No valid URI scheme was provided");
        }
        HttpResponse httpResponseExecute = this.client.execute(this.request, this.context);
        if (Thread.currentThread().isInterrupted() || (responseHandlerInterface = this.responseHandler) == null) {
            return;
        }
        responseHandlerInterface.sendResponseMessage(httpResponseExecute);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0009 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private void makeRequestWithRetries() throws IOException {
        IOException iOException;
        boolean zRetryRequest;
        ResponseHandlerInterface responseHandlerInterface;
        HttpRequestRetryHandler httpRequestRetryHandler = this.client.getHttpRequestRetryHandler();
        IOException e = null;
        boolean zRetryRequest2 = true;
        while (zRetryRequest2) {
            try {
                try {
                    try {
                        makeRequest();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        try {
                            int i = this.executionCount + 1;
                            this.executionCount = i;
                            zRetryRequest2 = httpRequestRetryHandler.retryRequest(e, i, this.context);
                            if (!zRetryRequest2) {
                            }
                        } catch (Exception e3) {
                            Log.e("AsyncHttpRequest", "Unhandled exception origin cause", e3);
                            throw new IOException("Unhandled exception: " + e3.getMessage());
                        }
                    }
                } catch (NullPointerException e4) {
                    iOException = new IOException("NPE in HttpClient: " + e4.getMessage());
                    int i2 = this.executionCount + 1;
                    this.executionCount = i2;
                    zRetryRequest = httpRequestRetryHandler.retryRequest(iOException, i2, this.context);
                    IOException iOException2 = iOException;
                    zRetryRequest2 = zRetryRequest;
                    e = iOException2;
                    if (!zRetryRequest2) {
                    }
                }
            } catch (UnknownHostException e5) {
                iOException = new IOException("UnknownHostException exception: " + e5.getMessage());
                if (this.executionCount > 0) {
                    int i3 = this.executionCount + 1;
                    this.executionCount = i3;
                    if (httpRequestRetryHandler.retryRequest(iOException, i3, this.context)) {
                        zRetryRequest = true;
                    } else {
                        zRetryRequest = false;
                    }
                } else {
                    zRetryRequest = false;
                }
                IOException iOException3 = iOException;
                zRetryRequest2 = zRetryRequest;
                e = iOException3;
                if (!zRetryRequest2 && (responseHandlerInterface = this.responseHandler) != null) {
                    responseHandlerInterface.sendRetryMessage();
                }
            }
        }
    }
}
