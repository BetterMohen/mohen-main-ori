package com.mohen.edu.main.action;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ActionEntity implements Serializable {
    public static final int DEFAULT_COUNT = 1;
    private static final long serialVersionUID = 1;
    private String cfg;
    private String kid;
    private String name;
    private String sid;
    private int type;
    private int v1;
    private int v2;

    public ActionEntity() {
    }

    public ActionEntity(String str, int i, int i2, String str2, String str3, int i3, String str4) {
        this.name = str;
        this.v1 = i;
        this.v2 = i2;
        this.kid = str2;
        this.sid = str3;
        this.type = i3;
        this.cfg = str4;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getV1() {
        return this.v1;
    }

    public void setV1(int i) {
        this.v1 = i;
    }

    public int getV2() {
        return this.v2;
    }

    public void setV2(int i) {
        this.v2 = i;
    }

    public String getKid() {
        return this.kid;
    }

    public void setKid(String str) {
        this.kid = str;
    }

    public String getSid() {
        return this.sid;
    }

    public void setSid(String str) {
        this.sid = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getCfg() {
        return this.cfg;
    }

    public void setCfg(String str) {
        this.cfg = str;
    }
}
