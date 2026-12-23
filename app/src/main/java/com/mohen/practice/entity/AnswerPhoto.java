package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerPhoto {
    private int curHeight;
    private int curWidth;
    private boolean isCheck;
    private String name;
    private String path;

    public AnswerPhoto() {
    }

    public AnswerPhoto(String name, String path, boolean isCheck) {
        this.name = name;
        this.path = path;
        this.isCheck = isCheck;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean isCheck) {
        this.isCheck = isCheck;
    }

    public int getCurWidth() {
        return this.curWidth;
    }

    public void setCurWidth(int curWidth) {
        this.curWidth = curWidth;
    }

    public int getCurHeight() {
        return this.curHeight;
    }

    public void setCurHeight(int curHeight) {
        this.curHeight = curHeight;
    }
}
