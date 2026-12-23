package com.mohen.edu.main.vote;

/* JADX INFO: loaded from: classes2.dex */
public class VoteUserEntity {
    private String userId;
    private String userKey;
    private String userName;

    public VoteUserEntity() {
    }

    public VoteUserEntity(String str, String str2, String str3) {
        this.userId = str;
        this.userKey = str2;
        this.userName = str3;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserKey() {
        return this.userKey;
    }

    public void setUserKey(String str) {
        this.userKey = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }
}
