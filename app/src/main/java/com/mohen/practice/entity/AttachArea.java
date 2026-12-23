package com.mohen.practice.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class AttachArea implements Serializable {
    public int ID;
    public int Type;
    public String cfg = "";
    public String Name = "";
    public ORect Rt = new ORect();

    public String getCfg() {
        return this.cfg;
    }

    public void setCfg(String cfg) {
        this.cfg = cfg;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public ORect getRt() {
        return this.Rt;
    }

    public void setRt(ORect rt) {
        this.Rt = rt;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int type) {
        this.Type = type;
    }

    public int getID() {
        return this.ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
