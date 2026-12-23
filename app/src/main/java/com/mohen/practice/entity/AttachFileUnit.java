package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class AttachFileUnit {
    private String id;
    private String info;
    private String md5;
    private String name;
    private int order;
    private String path;

    public AttachFileUnit() {
    }

    public AttachFileUnit(String id, String md5, String name, int order, String info, String path) {
        this.id = id;
        this.md5 = md5;
        this.name = name;
        this.order = order;
        this.info = info;
        this.path = path;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getInfo() {
        return this.info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
