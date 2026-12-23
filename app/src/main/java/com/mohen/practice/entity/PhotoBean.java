package com.mohen.practice.entity;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoBean {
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

    public PhotoBean(String id, String path, boolean isChecked, File file, String url, String md5, String uuid, boolean isSync, String syncTime) {
        this.id = id;
        this.path = path;
        this.file = file;
        this.isChecked = isChecked;
        this.url = url;
        this.md5 = md5;
        this.uuid = uuid;
        this.isSync = isSync;
        this.syncTime = syncTime;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean isChecked) {
        this.isChecked = isChecked;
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

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public boolean isSync() {
        return this.isSync;
    }

    public void setSync(boolean isSync) {
        this.isSync = isSync;
    }

    public String getSyncTime() {
        return this.syncTime;
    }

    public void setSyncTime(String syncTime) {
        this.syncTime = syncTime;
    }
}
