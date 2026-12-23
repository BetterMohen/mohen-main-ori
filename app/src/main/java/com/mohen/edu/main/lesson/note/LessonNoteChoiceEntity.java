package com.mohen.edu.main.lesson.note;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class LessonNoteChoiceEntity implements Serializable {
    private static final long serialVersionUID = 1;
    private String bitmapPath;
    private String content;
    private String date;
    private String knowledge;
    private String noteId;
    private int number;

    public LessonNoteChoiceEntity() {
    }

    public LessonNoteChoiceEntity(int i, String str, String str2, String str3, String str4, String str5) {
        this.number = i;
        this.date = str;
        this.bitmapPath = str2;
        this.knowledge = str3;
        this.noteId = str4;
        this.content = str5;
    }

    public int getNumber() {
        return this.number;
    }

    public void setNumber(int i) {
        this.number = i;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public String getBitmapPath() {
        return this.bitmapPath;
    }

    public void setBitmapPath(String str) {
        this.bitmapPath = str;
    }

    public String getKnowledge() {
        return this.knowledge;
    }

    public void setKnowledge(String str) {
        this.knowledge = str;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }
}
