package com.mohen.edu.main.note;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class CourseNoteItem {
    public static final int FLAG_HAVE_DRAWABLE = 0;
    public static final int FLAG_HAVE_NOT_DRAWABLE = 1;
    private String courseId;
    private String courseName;
    private Drawable drawable;
    private int flag;
    private boolean isShowProgress;

    public CourseNoteItem(Drawable drawable, String str, String str2, int i, boolean z) {
        this.drawable = drawable;
        this.courseId = str;
        this.courseName = str2;
        this.flag = i;
        this.isShowProgress = z;
    }

    public int getFlag() {
        return this.flag;
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public boolean isShowProgress() {
        return this.isShowProgress;
    }

    public void setShowProgress(boolean z) {
        this.isShowProgress = z;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }
}
