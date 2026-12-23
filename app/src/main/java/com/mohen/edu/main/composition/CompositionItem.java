package com.mohen.edu.main.composition;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class CompositionItem implements Serializable {
    private static final long serialVersionUID = 1;
    private String createTime;
    private String id;
    private String md5;
    private String name;
    private String noteId;
    private int sync;
    private String uuid;

    public CompositionItem() {
    }

    public CompositionItem(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.noteId = str;
        this.name = str3;
        this.uuid = str4;
        this.id = str5;
        this.md5 = str6;
        this.sync = i;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getSync() {
        return this.sync;
    }

    public void setSync(int i) {
        this.sync = i;
    }
}
