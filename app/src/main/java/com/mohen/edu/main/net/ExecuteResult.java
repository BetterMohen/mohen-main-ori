package com.mohen.edu.main.net;

/* JADX INFO: loaded from: classes.dex */
public class ExecuteResult {
    String data;
    int result;

    public ExecuteResult() {
    }

    public ExecuteResult(int i, String str) {
        this.result = i;
        this.data = str;
    }

    public int getResult() {
        return this.result;
    }

    public void setResult(int i) {
        this.result = i;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
