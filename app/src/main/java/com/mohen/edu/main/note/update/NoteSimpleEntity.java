package com.mohen.edu.main.note.update;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class NoteSimpleEntity {
    private boolean allowDelete;
    private boolean isChecked;
    private int pageNumber;
    private Bitmap thrumb;
    private String thrumbPath;

    public NoteSimpleEntity() {
    }

    public NoteSimpleEntity(int i, String str, Bitmap bitmap, boolean z, boolean z2) {
        this.pageNumber = i;
        this.thrumbPath = str;
        this.thrumb = bitmap;
        this.isChecked = z;
        this.allowDelete = z2;
    }

    public int getPageNumber() {
        return this.pageNumber;
    }

    public void setPageNumber(int i) {
        this.pageNumber = i;
    }

    public String getThrumbPath() {
        return this.thrumbPath;
    }

    public void setThrumbPath(String str) {
        this.thrumbPath = str;
    }

    public Bitmap getThrumb() {
        return this.thrumb;
    }

    public void setThrumb(Bitmap bitmap) {
        this.thrumb = bitmap;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public boolean isAllowDelete() {
        return this.allowDelete;
    }

    public void setAllowDelete(boolean z) {
        this.allowDelete = z;
    }
}
