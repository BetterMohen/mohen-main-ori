package com.mohen.edu.main.person.note;

/* JADX INFO: loaded from: classes.dex */
public class PersonNoteEntity {
    private String courseName;
    private boolean isLoading;
    private int noteNumber;

    public PersonNoteEntity(String str, int i, boolean z) {
        this.courseName = str;
        this.noteNumber = i;
        this.isLoading = z;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public int getNoteNumber() {
        return this.noteNumber;
    }

    public void setNoteNumber(int i) {
        this.noteNumber = i;
    }

    public boolean isLoading() {
        return this.isLoading;
    }

    public void setLoading(boolean z) {
        this.isLoading = z;
    }
}
