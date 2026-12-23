package com.mohen.edu.main.net;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class WebUnit implements Serializable {
    public static final int RESULT_FAIL = -1;
    public static final int RESULT_PROGRESS = 0;
    public static final int RESULT_SUCCESS = 1;
    private String data;
    private Object info;
    private int progress;
    private int result;

    public WebUnit(int i, int i2, Object obj, String str) {
        this.result = i;
        this.progress = i2;
        this.info = obj;
        this.data = str;
    }

    public int getResult() {
        return this.result;
    }

    public void setResult(int i) {
        this.result = i;
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int i) {
        this.progress = i;
    }

    public Object getInfo() {
        return this.info;
    }

    public void setInfo(Object obj) {
        this.info = obj;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
