package com.mohen.edu.main.bean;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PhotoBean {
    private String bigUrl;
    private String fid;
    private File file;
    private String id;
    private boolean isChecked;
    private boolean isSync;
    private String md5;
    private String path;
    private String syncTime;
    private String url;
    private String uuid;

    public PhotoBean() {
    }

    public PhotoBean(String str, String str2, boolean z, File file, String str3, String str4, String str5, String str6, boolean z2, String str7) {
        this.id = str;
        this.path = str2;
        this.file = file;
        this.isChecked = z;
        this.url = str3;
        this.bigUrl = str4;
        this.md5 = str5;
        this.uuid = str6;
        this.isSync = z2;
        this.syncTime = str7;
    }

    public PhotoBean(String str, String str2, boolean z, File file, String str3, String str4, String str5, String str6, boolean z2, String str7, String str8) {
        this.id = str;
        this.path = str2;
        this.isChecked = z;
        this.file = file;
        this.url = str3;
        this.bigUrl = str4;
        this.md5 = str5;
        this.uuid = str6;
        this.isSync = z2;
        this.syncTime = str7;
        this.fid = str8;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public File getFile() {
        return this.file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getBigUrl() {
        return this.bigUrl;
    }

    public void setBigUrl(String str) {
        this.bigUrl = str;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public boolean isSync() {
        return this.isSync;
    }

    public void setSync(boolean z) {
        this.isSync = z;
    }

    public String getSyncTime() {
        return this.syncTime;
    }

    public void setSyncTime(String str) {
        this.syncTime = str;
    }

    public String getFid() {
        return this.fid;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public String toString() {
        return "PhotoBean{id='" + this.id + "', path='" + this.path + "', isChecked=" + this.isChecked + ", file=" + this.file + ", url='" + this.url + "', md5='" + this.md5 + "', uuid='" + this.uuid + "', isSync=" + this.isSync + ", syncTime='" + this.syncTime + "', fid='" + this.fid + "'}";
    }
}
