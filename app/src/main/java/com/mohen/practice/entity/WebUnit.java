package com.mohen.practice.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class WebUnit implements Serializable {
    public static final int RESULT_FAIL = -1;
    public static final int RESULT_PROGRESS = 0;
    public static final int RESULT_SUCCESS = 1;
    private String data;
    private Object info;
    private int progress;
    private int result;

    public WebUnit(int result, int progress, Object info, String data) {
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

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
