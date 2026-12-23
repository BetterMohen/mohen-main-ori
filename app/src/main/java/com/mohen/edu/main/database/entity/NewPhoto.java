package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewPhoto implements BaseColumns {
    public static final String CREATE_TABLE = "create table new_photo(uuid text,photoId text,userId text,path text,url text,md5 text,thrumbPath text,sync integer,createTime text,syncTime text);";
    public static final String PHOTO_CREATE_TIME = "createTime";
    public static final String PHOTO_ID = "photoId";
    public static final String PHOTO_MD5 = "md5";
    public static final String PHOTO_PATH = "path";
    public static final String PHOTO_SYNC = "sync";
    public static final String PHOTO_SYNC_TIME = "syncTime";
    public static final String PHOTO_THRUMB = "thrumbPath";
    public static final String PHOTO_URL = "url";
    public static final String PHOTO_UUID = "uuid";
    public static final String TABLE_NAME = "new_photo";
    public static final String USER_ID = "userId";
    public static final int _SYNC_NO = 0;
    public static final int _SYNC_OK = 1;
    private String bigUrl;
    private String createTime;
    private String md5;
    private String path;
    private String photoId;
    private int sync;
    private String syncTime;
    private String thrumbPath;
    private String url;
    private String userId;
    private String uuid;

    public NewPhoto() {
    }

    public NewPhoto(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10) {
        this.uuid = str;
        this.photoId = str2;
        this.userId = str3;
        this.path = str4;
        this.url = str5;
        this.bigUrl = str6;
        this.md5 = str7;
        this.thrumbPath = str8;
        this.sync = i;
        this.createTime = str9;
        this.syncTime = str10;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String getPhotoId() {
        return this.photoId;
    }

    public void setPhotoId(String str) {
        this.photoId = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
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

    public String getThrumbPath() {
        return this.thrumbPath;
    }

    public void setThrumbPath(String str) {
        this.thrumbPath = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getSyncTime() {
        return this.syncTime;
    }

    public void setSyncTime(String str) {
        this.syncTime = str;
    }
}
