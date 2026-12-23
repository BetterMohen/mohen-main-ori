package com.mohen.edu.main.lesson.note;

/* JADX INFO: loaded from: classes.dex */
public class LessonNoteEntity {
    private String courseName;
    private boolean isLoading;
    private String lastChangedDate;
    private int pageNumber;

    public LessonNoteEntity(String str, int i, String str2, boolean z) {
        this.courseName = str;
        this.pageNumber = i;
        this.lastChangedDate = str2;
        this.isLoading = z;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public int getPageNumber() {
        return this.pageNumber;
    }

    public void setPageNumber(int i) {
        this.pageNumber = i;
    }

    public String getLastChangedDate() {
        return this.lastChangedDate;
    }

    public void setLastChangedDate(String str) {
        this.lastChangedDate = str;
    }

    public boolean isLoading() {
        return this.isLoading;
    }

    public void setLoading(boolean z) {
        this.isLoading = z;
    }
}
