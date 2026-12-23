package com.mohen.edu.main.database.entity;

import android.net.Uri;
import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class UserAction implements BaseColumns {
    public static final String CREATE_TABLE = "create table if not exists action_data(_id text,name text,v1 integer,v2 integer,kid text,sid text,type integer,cfg text);";
    public static final String TABLE_NAME = "action_data";
    public static final String _CFG = "cfg";
    public static final String _ID = "_id";
    public static final String _KID = "kid";
    public static final String _NAME = "name";
    public static final String _SID = "sid";
    public static final String _TYPE = "type";
    public static final String _V1 = "v1";
    public static final String _V2 = "v2";
    private String cfg;
    private String kid;
    private String name;
    private String sid;
    private int type;
    private int v1;
    private int v2;
    public static final String actionContent = "content://com.mohen.edu.main.provider.ACTION_CONTENTPROVIDER/action_data";
    public static final Uri CONTENT_URI = Uri.parse(actionContent);

    public UserAction() {
    }

    public UserAction(String str, int i, int i2, String str2, String str3, int i3, String str4) {
        this.name = str;
        this.v1 = i;
        this.v2 = i2;
        this.kid = str2;
        this.sid = str3;
        this.type = i3;
        this.cfg = str4;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getV1() {
        return this.v1;
    }

    public void setV1(int i) {
        this.v1 = i;
    }

    public int getV2() {
        return this.v2;
    }

    public void setV2(int i) {
        this.v2 = i;
    }

    public String getKid() {
        return this.kid;
    }

    public void setKid(String str) {
        this.kid = str;
    }

    public String getSid() {
        return this.sid;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getCfg() {
        return this.cfg;
    }

    public void setCfg(String str) {
        this.cfg = str;
    }
}
