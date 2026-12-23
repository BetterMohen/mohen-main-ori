package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class TestSubmitUser {
    private String userKey;
    private String userName;
    private String userNumber;

    public TestSubmitUser(String userKey, String userNumber, String userName) {
        this.userKey = userKey;
        this.userNumber = userNumber;
        this.userName = userName;
    }

    public String getUserKey() {
        return this.userKey;
    }

    public void setUserKey(String userKey) {
        this.userKey = userKey;
    }

    public String getUserNumber() {
        return this.userNumber;
    }

    public void setUserNumber(String userNumber) {
        this.userNumber = userNumber;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
