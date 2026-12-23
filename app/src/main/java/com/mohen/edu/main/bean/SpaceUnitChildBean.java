package com.mohen.edu.main.bean;

/* JADX INFO: loaded from: classes.dex */
public class SpaceUnitChildBean {
    private String absolutePath;
    private String dirDesc;
    private String dirPath;
    private double dirSize;
    private String fileName;
    private double fileSize;
    private boolean isCheck;
    private boolean viewCheckBox;

    public SpaceUnitChildBean(String str, double d, String str2, String str3, String str4, double d2, boolean z, boolean z2) {
        this.fileName = str;
        this.fileSize = d;
        this.absolutePath = str2;
        this.dirDesc = str3;
        this.dirPath = str4;
        this.dirSize = d2;
        this.isCheck = z;
        this.viewCheckBox = z2;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public double getFileSize() {
        return this.fileSize;
    }

    public void setFileSize(double d) {
        this.fileSize = d;
    }

    public String getAbsolutePath() {
        return this.absolutePath;
    }

    public void setAbsolutePath(String str) {
        this.absolutePath = str;
    }

    public String getDirDesc() {
        return this.dirDesc;
    }

    public void setDirDesc(String str) {
        this.dirDesc = str;
    }

    public String getDirPath() {
        return this.dirPath;
    }

    public void setDirPath(String str) {
        this.dirPath = str;
    }

    public double getDirSize() {
        return this.dirSize;
    }

    public void setDirSize(double d) {
        this.dirSize = d;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public boolean isViewCheckBox() {
        return this.viewCheckBox;
    }

    public void setViewCheckBox(boolean z) {
        this.viewCheckBox = z;
    }
}
