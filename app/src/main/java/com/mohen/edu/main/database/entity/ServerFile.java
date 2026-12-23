package com.mohen.edu.main.database.entity;

/* JADX INFO: loaded from: classes.dex */
public class ServerFile {
    private String fileUrl;
    private String md5;
    private String storePath;

    public ServerFile() {
    }

    public ServerFile(String str, String str2, String str3) {
        this.fileUrl = str;
        this.storePath = str2;
        this.md5 = str3;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public String getStorePath() {
        return this.storePath;
    }

    public void setStorePath(String str) {
        this.storePath = str;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }
}
