package com.mohen.edu.main.bean;

/* JADX INFO: loaded from: classes.dex */
public class RequestCourseBean {
    private String courseName;
    private boolean isRequest;

    public RequestCourseBean() {
    }

    public RequestCourseBean(String str, boolean z) {
        this.courseName = str;
        this.isRequest = z;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public boolean isRequest() {
        return this.isRequest;
    }

    public void setRequest(boolean z) {
        this.isRequest = z;
    }
}
