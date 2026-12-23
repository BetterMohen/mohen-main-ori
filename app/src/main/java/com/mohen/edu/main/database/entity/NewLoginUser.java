package com.mohen.edu.main.database.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class NewLoginUser implements Serializable {
    private static final long serialVersionUID = 10005;
    private String domain;
    private String number;
    private String password;

    public NewLoginUser(String str, String str2, String str3) {
        this.domain = str;
        this.number = str2;
        this.password = str3;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
