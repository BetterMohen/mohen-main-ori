package com.mohen.edu.main.note;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class NoteItem implements Serializable {
    public static final int _NOTE_COMPOSITION = 16;
    public static final String _NOTE_DEFAULT_NAME = "default";
    public static final int _NOTE_DIARY = 18;
    public static final int _NOTE_ERROR = 10;
    public static final int _NOTE_GOOD = 20;
    public static final int _NOTE_LESSON = 12;
    public static final int _NOTE_PERSON = 14;
    public static final int _NOTE_SINGLE_BLANK = 2;
    public static final int _NOTE_SINGLE_ENGLISH = 0;
    public static final int _NOTE_SINGLE_LINE = 1;
    public static final int _NOTE_SINGLE_TIAN = 3;
    private static final long serialVersionUID = 1;
    private String course;
    private boolean isNeedCheck;
    private boolean isSelected;
    private boolean isShowProgress;
    private String noteName;
    private int pageNumber;
    private String parentId;
    private String pid;
    private int singleNoteType;
    private int sync;
    private String uuid;

    public NoteItem() {
    }

    public NoteItem(String str, String str2, String str3, int i, int i2, String str4, String str5, int i3, boolean z, boolean z2, boolean z3) {
        this.parentId = str;
        this.course = str2;
        this.noteName = str3;
        this.pageNumber = i;
        this.singleNoteType = i2;
        this.pid = str4;
        this.uuid = str5;
        this.sync = i3;
        this.isShowProgress = z;
        this.isNeedCheck = z2;
        this.isSelected = z3;
    }

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public String getNoteName() {
        return this.noteName;
    }

    public int getSingleNoteType() {
        return this.singleNoteType;
    }

    public String getPid() {
        return this.pid;
    }

    public void setPid(String str) {
        this.pid = str;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String str) {
        this.course = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public void setNoteName(String str) {
        this.noteName = str;
    }

    public void setSingleNoteType(int i) {
        this.singleNoteType = i;
    }

    public boolean isShowProgress() {
        return this.isShowProgress;
    }

    public void setShowProgress(boolean z) {
        this.isShowProgress = z;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public boolean isNeedCheck() {
        return this.isNeedCheck;
    }

    public void setNeedCheck(boolean z) {
        this.isNeedCheck = z;
    }

    public int getPageNumber() {
        return this.pageNumber;
    }

    public void setPageNumber(int i) {
        this.pageNumber = i;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
