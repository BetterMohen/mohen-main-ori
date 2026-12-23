package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class GridItem {
    private String path;
    private boolean showDelete;

    public GridItem(String path) {
        this.path = path;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public boolean isShowDelete() {
        return this.showDelete;
    }

    public void setShowDelete(boolean showDelete) {
        this.showDelete = showDelete;
    }
}
