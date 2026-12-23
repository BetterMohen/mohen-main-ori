package com.mohen.edu.main.composition;

import android.widget.ImageView;
import com.mohen.ink.InkView;

/* JADX INFO: loaded from: classes.dex */
public class CompositionBlock {
    private int mBackgroundSign;
    private ImageView mImageView;
    private int mLocusSign;
    private InkView surface;
    private String uuid;

    public InkView getSurface() {
        return this.surface;
    }

    public void setSurface(InkView inkView) {
        this.surface = inkView;
    }

    public ImageView getmImageView() {
        return this.mImageView;
    }

    public void setmImageView(ImageView imageView) {
        this.mImageView = imageView;
    }

    public int getmBackgroundSign() {
        return this.mBackgroundSign;
    }

    public void setmBackgroundSign(int i) {
        this.mBackgroundSign = i;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public int getmLocusSign() {
        return this.mLocusSign;
    }

    public void setmLocusSign(int i) {
        this.mLocusSign = i;
    }
}
