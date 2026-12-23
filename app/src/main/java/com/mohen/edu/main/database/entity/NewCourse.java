package com.mohen.edu.main.database.entity;

import android.net.Uri;
import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewCourse implements BaseColumns {
    public static final String CREATE_TABLE = "create table if not exists course_data(_id text,name text,color text);";
    public static final String TABLE_NAME = "course_data";
    public static final String _COLOR = "color";
    public static final String _ID = "_id";
    public static final String _NAME = "name";
    private String color;
    private String id;
    private String name;
    public static final String userContent = "content://com.mohen.edu.main.provider.COURSE_CONTENTPROVIDER/course_data";
    public static final Uri CONTENT_URI = Uri.parse(userContent);

    public NewCourse() {
    }

    public NewCourse(String str, String str2, String str3) {
        this.id = str;
        this.name = str2;
        this.color = str3;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }
}
