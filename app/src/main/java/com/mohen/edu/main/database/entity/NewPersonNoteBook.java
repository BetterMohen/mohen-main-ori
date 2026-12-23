package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewPersonNoteBook implements BaseColumns {
    public static final String CREATE_TABLE = "create table new_person_note(id text,uuid text,userid text,course text,name text,type integer,sync integer);";
    public static final String TABLE_NAME = "new_person_note";
    public static final String _COURSE = "course";
    public static final String _ID = "id";
    public static final String _NAME = "name";
    public static final String _SYNC = "sync";
    public static final int _SYNC_NO = 0;
    public static final int _SYNC_OK = 1;
    public static final String _TYPE = "type";
    public static final String _USERID = "userid";
    public static final String _UUID = "uuid";
    private String course;
    private String id;
    private String name;
    private int sync;
    private int type;
    private String userId;
    private String uuid;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String str) {
        this.course = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public String getUuid() {
        return this.uuid;
    }
}
