package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class PracticeOfficialData implements BaseColumns {
    public static final String CONTENT = "content";
    public static final String COURSE = "course";
    public static final String CREATE_TABLE = "create table practice_official(_id text,uid text,date text,course text,name text,type integer,content text);";
    public static final String DATE = "date";
    public static final String ID = "_id";
    public static final String NAME = "name";
    public static final int STATUS_SUBMITED = 1;
    public static final int STATUS_UNSUBMIT = 0;
    public static final String TABLE_NAME = "practice_official";
    public static final String TYPE = "type";
    public static final int TYPE_EXERISE = 25;
    public static final int TYPE_MANAGER = 51;
    public static final String UID = "uid";
    private String content;
    private String course;
    private int date;
    private String id;
    private String name;
    private int type;
    private String uid;

    public PracticeOfficialData() {
    }

    public PracticeOfficialData(String str, String str2, int i, String str3, String str4, int i2, String str5) {
        this.id = str;
        this.uid = str2;
        this.date = i;
        this.course = str3;
        this.name = str4;
        this.type = i2;
        this.content = str5;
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

    public int getDate() {
        return this.date;
    }

    public void setDate(int i) {
        this.date = i;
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

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }
}
