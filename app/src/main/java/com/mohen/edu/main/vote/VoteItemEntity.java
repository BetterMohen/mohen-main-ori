package com.mohen.edu.main.vote;

/* JADX INFO: loaded from: classes2.dex */
public class VoteItemEntity {
    private int count;
    private String describe;
    private int index;
    private String md5;
    private int myVoteCount;
    private String name;
    private String picId;

    public VoteItemEntity() {
    }

    public VoteItemEntity(int i, String str, String str2, String str3, String str4, int i2, int i3) {
        this.index = i;
        this.describe = str;
        this.name = str2;
        this.picId = str3;
        this.md5 = str4;
        this.myVoteCount = i2;
        this.count = i3;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public String getDescribe() {
        return this.describe;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPicId() {
        return this.picId;
    }

    public void setPicId(String str) {
        this.picId = str;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getMyVoteCount() {
        return this.myVoteCount;
    }

    public void setMyVoteCount(int i) {
        this.myVoteCount = i;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }
}
