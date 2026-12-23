package com.mohen.edu.main.database.entity;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class UserPhoneInfo {
    public static final String CREATE_TABLE = "create table if not exists user_phone_info(id text,account text,domain_id text,user_number text,type integer,white_number text,white_call text,back1 text,back2 text);";
    public static final String PHONE_TABLE = "user_phone_info";
    public static final int TYPE_MESSAGE = 1;
    public static final int TYPE_PHONE = 0;
    public static final String _BACK_1 = "back1";
    public static final String _BACK_2 = "back2";
    public static final String _DOMAIN_ID = "domain_id";
    public static final String _ID = "id";
    public static final String _USER_ACCOUNT = "account";
    public static final String _USER_NUMBER = "user_number";
    public static final String _WHITE_CALL = "white_call";
    public static final String _WHITE_NUMBER = "white_number";
    public static final String _WHITE_TYPE = "type";
    private String account;
    private String back1;
    private String back2;
    private String domainId;
    private String userNumber;
    private String whiteCall;
    private String whiteNumber;
    private int whiteType;
    public static final String userPhoneContent = "content://com.mohen.edu.main.provider.USER_PHONE_CONTENTPROVIDER/user_phone_info";
    public static final Uri CONTENT_URI = Uri.parse(userPhoneContent);

    public String getAccount() {
        return this.account;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public String getDomainId() {
        return this.domainId;
    }

    public void setDomainId(String str) {
        this.domainId = str;
    }

    public String getUserNumber() {
        return this.userNumber;
    }

    public void setUserNumber(String str) {
        this.userNumber = str;
    }

    public int getWhiteType() {
        return this.whiteType;
    }

    public void setWhiteType(int i) {
        this.whiteType = i;
    }

    public String getWhiteNumber() {
        return this.whiteNumber;
    }

    public void setWhiteNumber(String str) {
        this.whiteNumber = str;
    }

    public String getWhiteCall() {
        return this.whiteCall;
    }

    public void setWhiteCall(String str) {
        this.whiteCall = str;
    }

    public String getBack1() {
        return this.back1;
    }

    public void setBack1(String str) {
        this.back1 = str;
    }

    public String getBack2() {
        return this.back2;
    }

    public void setBack2(String str) {
        this.back2 = str;
    }
}
