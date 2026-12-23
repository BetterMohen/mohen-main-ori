package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class WebSingle {
    public static final int RESULT_FAIL = -1;
    public static final int RESULT_PROGRESS = 0;
    public static final int RESULT_SUCCESS = 1;
    private Object data;
    private Object info;
    private int progress;
    private int result;

    public WebSingle(int result, int progress, Object info, Object data) {
        this.result = result;
        this.progress = progress;
        this.info = info;
        this.data = data;
    }

    public int getResult() {
        return this.result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public Object getInfo() {
        return this.info;
    }

    public void setInfo(Object info) {
        this.info = info;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
