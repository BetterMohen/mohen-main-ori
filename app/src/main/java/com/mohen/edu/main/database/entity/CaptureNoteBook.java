package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoteBook implements BaseColumns {
    public static final String CREATE_TABLE = "create table capture_note(id text,userId text,course text,courseId text);";
    public static final String TABLE_NAME = "capture_note";
    public static final String _COURSE = "course";
    public static final String _COURSE_ID = "courseId";
    public static final String _ID = "id";
    public static final String _USER_ID = "userId";
    private String course;
    private String courseId;
    private String id;
    private String userId;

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

    public String getCourseId() {
        return this.courseId;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }
}
