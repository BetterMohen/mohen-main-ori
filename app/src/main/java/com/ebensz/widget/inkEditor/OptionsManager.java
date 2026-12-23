package com.ebensz.widget.inkEditor;

/* JADX INFO: loaded from: classes.dex */
public class OptionsManager {
    private float mSrokeWidth = 1.0f;
    private float mShapeWidth = 1.0f;
    private int mTextSize = 20;
    private int mTextStyle = 0;

    public OptionsManager(InkContext inkContext) {
    }

    public void setSrokeWidth(float f) {
        this.mSrokeWidth = f;
    }

    public float getSrokeWidth() {
        return this.mSrokeWidth;
    }

    public float getShapeWidth() {
        return this.mShapeWidth;
    }

    public void setTextSize(int i) {
        this.mTextSize = i;
    }

    public int getTextSize() {
        return this.mTextSize;
    }

    public int getTextStyle() {
        return this.mTextStyle;
    }

    public void setBoldText(boolean z) {
        if (z) {
            this.mTextStyle |= 1;
        } else {
            this.mTextStyle &= -2;
        }
    }

    public void setItalicText(boolean z) {
        if (z) {
            this.mTextStyle |= 2;
        } else {
            this.mTextStyle &= -3;
        }
    }
}
