package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class RichFileParserBean {
    private int SID;
    private int id;
    private int index;
    private String name;

    public RichFileParserBean(String name, int id, int index, int SID) {
        this.name = name;
        this.id = id;
        this.index = index;
        this.SID = SID;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getSID() {
        return this.SID;
    }

    public void setSID(int SID) {
        this.SID = SID;
    }
}
