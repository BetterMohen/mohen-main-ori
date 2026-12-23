package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class CrashLog implements BaseColumns {
    public static final String CRASH_LOG_TITLE = "mohen";
    public static final String CREATE_TABLE = "create table crashLog(uuid text,msg text,md5 text,status integer);";
    public static final String MD5 = "md5";
    public static final String MSG = "msg";
    public static final String STATUS = "status";
    public static final int STATUS_NO = 0;
    public static final int STATUS_OK = 1;
    public static final String TABLE_NAME = "crashLog";
    public static final String UUID = "uuid";
    private String md5;
    private String msg;
    private int status;
    private String uuid;

    public CrashLog() {
    }

    public CrashLog(String str, String str2, String str3, int i) {
        this.uuid = str;
        this.msg = str2;
        this.md5 = str3;
        this.status = i;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
