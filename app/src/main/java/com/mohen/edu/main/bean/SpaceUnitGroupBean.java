package com.mohen.edu.main.bean;

/* JADX INFO: loaded from: classes.dex */
public class SpaceUnitGroupBean {
    private boolean isExpand;
    private boolean showOperation;
    private boolean showProgress;
    private String title;

    public SpaceUnitGroupBean(String str, boolean z, boolean z2, boolean z3) {
        this.title = str;
        this.isExpand = z;
        this.showOperation = z2;
        this.showProgress = z3;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean isExpand() {
        return this.isExpand;
    }

    public void setExpand(boolean z) {
        this.isExpand = z;
    }

    public boolean isShowOperation() {
        return this.showOperation;
    }

    public void setShowOperation(boolean z) {
        this.showOperation = z;
    }

    public boolean isShowProgress() {
        return this.showProgress;
    }

    public void setShowProgress(boolean z) {
        this.showProgress = z;
    }
}
