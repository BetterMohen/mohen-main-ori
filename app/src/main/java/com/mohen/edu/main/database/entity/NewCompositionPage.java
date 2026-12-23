package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;

/* JADX INFO: loaded from: classes.dex */
public class NewCompositionPage implements BaseColumns {
    public static final String CREATE_TABLE = "create table new_composition_page(note_id text,uid text,local_create_time text,sync_create_time text,previous_id text,name text,uuid text,id text,md5 text,sync integer,background integer);";
    public static final String TABLE_NAME = "new_composition_page";
    public static final String _BACKGROUND = "background";
    public static final int _HAS_LOCUS = 1;
    public static final String _ID = "id";
    public static final String _LOCAL_CREATE_TIME = "local_create_time";
    public static final String _MD5 = "md5";
    public static final String _NAME = "name";
    public static final String _NOTE_ID = "note_id";
    public static final String _PREVIOUS_ID = "previous_id";
    public static final String _SYNC = "sync";
    public static final String _SYNC_CREATE_TIME = "sync_create_time";
    public static final int _SYNC_NO = 0;
    public static final int _SYNC_OK = 1;
    public static final String _UID = "uid";
    public static final String _UUID = "uuid";
    public static final int _WITHOUT_BACKGROUND = 0;
    public static final int _WITHOUT_LOCUS = 0;
    public static final int _WITH_BACKGROUND = 1;
    private int background;
    private String id;
    private String localCreateTime;
    private String md5;
    private String name;
    private String noteId;
    private String previousId;
    private int sync;
    private String syncCreateTime;
    private String uid;
    private String uuid;

    public NewCompositionPage() {
    }

    public NewCompositionPage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2) {
        this.noteId = str;
        this.uid = str2;
        this.localCreateTime = str3;
        this.syncCreateTime = str4;
        this.previousId = str5;
        this.name = str6;
        this.uuid = str7;
        this.id = str8;
        this.md5 = str9;
        this.sync = i;
        this.background = i2;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getLocalCreateTime() {
        return this.localCreateTime;
    }

    public void setLocalCreateTime(String str) {
        this.localCreateTime = str;
    }

    public String getSyncCreateTime() {
        return this.syncCreateTime;
    }

    public void setSyncCreateTime(String str) {
        this.syncCreateTime = str;
    }

    public String getPreviousId() {
        return this.previousId;
    }

    public void setPreviousId(String str) {
        this.previousId = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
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

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public int getBackground() {
        return this.background;
    }

    public void setBackground(int i) {
        this.background = i;
    }
}
