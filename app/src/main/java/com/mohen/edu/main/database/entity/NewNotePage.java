package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewNotePage implements BaseColumns {
    public static final String CREATE_TABLE = "create table new_note_page(user_id text,page integer,uuid text,id text,course text,note text,time long,type integer,singleType integer,note_id text,note_uuid text,sync integer,content text,back_up_one text,back_up_two text,back_up_three text);";
    public static final String TABLE_NAME = "new_note_page";
    public static final String _BACK_UP_ONE = "back_up_one";
    public static final String _BACK_UP_THREE = "back_up_three";
    public static final String _BACK_UP_TWO = "back_up_two";
    public static final String _CONTENT = "content";
    public static final String _COURSE = "course";
    public static final String _ID = "id";
    public static final String _NOTE = "note";
    public static final String _NOTE_ID = "note_id";
    public static final String _NOTE_UUID = "note_uuid";
    public static final String _PAGE = "page";
    public static final String _SINGLE_TYPE = "singleType";
    public static final String _SYNC = "sync";
    public static final int _SYNC_NO = 0;
    public static final int _SYNC_OK = 1;
    public static final String _TIME = "time";
    public static final String _TYPE = "type";
    public static final String _USER_ID = "user_id";
    public static final String _UUID = "uuid";
    private String backUpOne;
    private String backUpThree;
    private String backUpTwo;
    private String content;
    private String course;
    private String id;
    private String note;
    private String noteId;
    private String noteUUID;
    private int pageNumber;
    private int singleType;
    private int sync;
    private long time;
    private int type;
    private String userId;
    private String uuid;

    public NewNotePage() {
        this.userId = "";
        this.pageNumber = 0;
        this.uuid = "";
        this.id = "";
        this.course = "";
        this.note = "";
        this.time = 0L;
        this.type = 0;
        this.singleType = 0;
        this.noteId = "";
        this.noteUUID = "";
        this.sync = 0;
        this.content = "";
        this.backUpOne = "";
        this.backUpTwo = "";
        this.backUpThree = "";
    }

    public NewNotePage(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, String str6, String str7, int i3, String str8) {
        this.pageNumber = 0;
        this.backUpOne = "";
        this.backUpTwo = "";
        this.backUpThree = "";
        this.userId = str;
        this.uuid = str2;
        this.id = str3;
        this.course = str4;
        this.note = str5;
        this.time = j;
        this.type = i;
        this.singleType = i2;
        this.noteId = str6;
        this.noteUUID = str7;
        this.sync = i3;
        this.content = str8;
    }

    public NewNotePage(String str, int i, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, int i4, String str8, String str9, String str10, String str11) {
        this.time = 0L;
        this.userId = str;
        this.pageNumber = i;
        this.uuid = str2;
        this.id = str3;
        this.course = str4;
        this.note = str5;
        this.type = i2;
        this.singleType = i3;
        this.noteId = str6;
        this.noteUUID = str7;
        this.sync = i4;
        this.content = str8;
        this.backUpOne = str9;
        this.backUpTwo = str10;
        this.backUpThree = str11;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public int getPageNumber() {
        return this.pageNumber;
    }

    public void setPageNumber(int i) {
        this.pageNumber = i;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String str) {
        this.course = str;
    }

    public String getNote() {
        return this.note;
    }

    public void setNote(String str) {
        this.note = str;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getSingleType() {
        return this.singleType;
    }

    public void setSingleType(int i) {
        this.singleType = i;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public String getNoteUUID() {
        return this.noteUUID;
    }

    public void setNoteUUID(String str) {
        this.noteUUID = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getBackUpOne() {
        return this.backUpOne;
    }

    public void setBackUpOne(String str) {
        this.backUpOne = str;
    }

    public String getBackUpTwo() {
        return this.backUpTwo;
    }

    public void setBackUpTwo(String str) {
        this.backUpTwo = str;
    }

    public String getBackUpThree() {
        return this.backUpThree;
    }

    public void setBackUpThree(String str) {
        this.backUpThree = str;
    }
}
