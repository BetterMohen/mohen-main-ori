package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewCompositionBook implements BaseColumns {
    public static final String CREATE_TABLE = "create table new_composition_book(parentId text,id text,uid text,uuid text,course text,name text,type integer,sync integer);";
    public static final String TABLE_NAME = "new_composition_book";
    public static final String _COURSE = "course";
    public static final String _ID = "id";
    public static final String _NAME = "name";
    public static final String _PARENT_ID = "parentId";
    public static final String _SYNC = "sync";
    public static final int _SYNC_NO = 0;
    public static final int _SYNC_OK = 1;
    public static final String _TYPE = "type";
    public static final String _UID = "uid";
    public static final String _UUID = "uuid";
    private String course;
    private String id;
    private String name;
    private String parentId;
    private int sync;
    private int type;
    private String uid;
    private String uuid;

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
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
