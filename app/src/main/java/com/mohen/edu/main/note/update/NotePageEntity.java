package com.mohen.edu.main.note.update;

/* JADX INFO: loaded from: classes.dex */
public class NotePageEntity {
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

    public NotePageEntity() {
    }

    public NotePageEntity(String str, String str2, String str3, String str4, String str5, long j, int i, int i2, String str6, String str7, int i3, String str8) {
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

    public String getNoteUUID() {
        return this.noteUUID;
    }

    public void setNoteUUID(String str) {
        this.noteUUID = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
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
