package com.mohen.edu.main.database.entity;

/* JADX INFO: loaded from: classes.dex */
public class WebUser {
    private String className;
    private String name;
    private String number;

    public WebUser(String str, String str2, String str3) {
        this.name = str;
        this.number = str2;
        this.className = str3;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public String getClassName() {
        return this.className;
    }

    public void setClassName(String str) {
        this.className = str;
    }
}
