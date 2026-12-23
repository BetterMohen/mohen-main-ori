package com.mohen.practice.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes2.dex */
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

    public CrashLog(String uuid, String msg, String md5, int status) {
        this.uuid = uuid;
        this.msg = msg;
        this.md5 = md5;
        this.status = status;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
