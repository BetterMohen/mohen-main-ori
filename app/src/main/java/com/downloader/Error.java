package com.downloader;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Error {
    private Throwable connectionException;
    private Map<String, List<String>> headerFields;
    private boolean isConnectionError;
    private boolean isServerError;
    private int responseCode;
    private String serverErrorMessage;

    public boolean isServerError() {
        return this.isServerError;
    }

    public void setServerError(boolean serverError) {
        this.isServerError = serverError;
    }

    public boolean isConnectionError() {
        return this.isConnectionError;
    }

    public void setConnectionError(boolean connectionError) {
        this.isConnectionError = connectionError;
    }

    public void setServerErrorMessage(String serverErrorMessage) {
        this.serverErrorMessage = serverErrorMessage;
    }

    public String getServerErrorMessage() {
        return this.serverErrorMessage;
    }

    public void setHeaderFields(Map<String, List<String>> headerFields) {
        this.headerFields = headerFields;
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headerFields;
    }

    public void setConnectionException(Throwable connectionException) {
        this.connectionException = connectionException;
    }

    public Throwable getConnectionException() {
        return this.connectionException;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}
