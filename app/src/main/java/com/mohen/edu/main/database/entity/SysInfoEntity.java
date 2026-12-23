package com.mohen.edu.main.database.entity;

import android.net.Uri;
import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class SysInfoEntity implements BaseColumns {
    public static final String CREATE_TABLE = "create table if not exists sys_info_data(_id text,data text);";
    public static final String TABLE_NAME = "sys_info_data";
    public static final String _DATA = "data";
    public static final String _ID = "_id";
    private String data;
    public static final String actionContent = "content://com.mohen.edu.main.provider.SYSINFO_CONTENTPROVIDER/sys_info_data";
    public static final Uri CONTENT_URI = Uri.parse(actionContent);

    public SysInfoEntity() {
    }

    public SysInfoEntity(String str) {
        this.data = str;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
