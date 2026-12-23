package com.mohen.practice.entity;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectBean {
    private int position;
    private RectF rect;
    private int sid;
    private int tiId;

    public AnswerRectBean() {
    }

    public AnswerRectBean(int tiId, int position, int sid, RectF rect) {
        this.tiId = tiId;
        this.position = position;
        this.sid = sid;
        this.rect = rect;
    }

    public int getTiId() {
        return this.tiId;
    }

    public void setTiId(int tiId) {
        this.tiId = tiId;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getSid() {
        return this.sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public RectF getRect() {
        return this.rect;
    }

    public void setRect(RectF rect) {
        this.rect = rect;
    }
}
