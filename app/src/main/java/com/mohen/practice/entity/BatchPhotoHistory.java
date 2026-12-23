package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class BatchPhotoHistory {
    private String from;
    private int position;
    private String to;

    public BatchPhotoHistory() {
    }

    public BatchPhotoHistory(String from, String to, int position) {
        this.from = from;
        this.to = to;
        this.position = position;
    }

    public String getFrom() {
        return this.from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return this.to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
