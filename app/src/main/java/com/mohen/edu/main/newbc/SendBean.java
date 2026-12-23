package com.mohen.edu.main.newbc;

/* JADX INFO: loaded from: classes.dex */
public class SendBean {
    private String color;
    private String random;
    private int sequence;

    public SendBean(int i, String str, String str2) {
        this.sequence = i;
        this.color = str;
        this.random = str2;
    }

    public int getSequence() {
        return this.sequence;
    }

    public void setSequence(int i) {
        this.sequence = i;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public String getRandom() {
        return this.random;
    }

    public void setRandom(String str) {
        this.random = str;
    }
}
