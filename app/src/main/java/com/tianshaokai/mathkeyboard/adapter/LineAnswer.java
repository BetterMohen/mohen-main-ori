package com.tianshaokai.mathkeyboard.adapter;

/* JADX INFO: loaded from: classes2.dex */
public class LineAnswer {
    private boolean isSelect;
    private String locusPath;
    private String random;
    private String thrumbPath;

    public LineAnswer(String thrumbPath, String locusPath, boolean isSelect, String random) {
        this.thrumbPath = thrumbPath;
        this.locusPath = locusPath;
        this.isSelect = isSelect;
        this.random = random;
    }

    public String getThrumbPath() {
        return this.thrumbPath;
    }

    public void setThrumbPath(String thrumbPath) {
        this.thrumbPath = thrumbPath;
    }

    public String getLocusPath() {
        return this.locusPath;
    }

    public void setLocusPath(String locusPath) {
        this.locusPath = locusPath;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean select) {
        this.isSelect = select;
    }

    public String getRandom() {
        return this.random;
    }

    public void setRandom(String random) {
        this.random = random;
    }
}
