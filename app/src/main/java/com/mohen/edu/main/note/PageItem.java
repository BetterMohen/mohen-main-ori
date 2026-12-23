package com.mohen.edu.main.note;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class PageItem implements Serializable {
    private static final long serialVersionUID = 1;
    private String course;
    private String id;
    private String note;
    private String noteId;
    private int pageNumber;
    private int singleType;
    private int sync;
    private int type;
    private String uuid;

    public PageItem() {
    }

    public PageItem(int i, String str, String str2, String str3, String str4, int i2, int i3, String str5, int i4) {
        this.pageNumber = i;
        this.uuid = str;
        this.id = str2;
        this.course = str3;
        this.note = str4;
        this.type = i2;
        this.singleType = i3;
        this.noteId = str5;
        this.sync = i4;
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
}
