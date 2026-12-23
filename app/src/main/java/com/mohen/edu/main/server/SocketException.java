package com.mohen.edu.main.server;

/* JADX INFO: loaded from: classes.dex */
public class SocketException extends Exception {
    private static final long serialVersionUID = 1;
    private int statusCode;

    public SocketException(String str) {
        super(str);
        this.statusCode = -1;
    }

    public SocketException(Exception exc) {
        super(exc);
        this.statusCode = -1;
    }

    public SocketException(String str, int i) {
        super(str);
        this.statusCode = i;
    }

    public SocketException(String str, Exception exc) {
        super(str, exc);
        this.statusCode = -1;
    }

    public SocketException(String str, Exception exc, int i) {
        super(str, exc);
        this.statusCode = i;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
