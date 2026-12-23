package com.mohen.edu.main.vote;

/* JADX INFO: loaded from: classes2.dex */
public class VoteSingleItem {
    private String fid;
    private boolean isCheck;
    private String name;
    private int order;

    public VoteSingleItem(int i, String str, String str2, boolean z) {
        this.order = i;
        this.name = str;
        this.fid = str2;
        this.isCheck = z;
    }

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getFid() {
        return this.fid;
    }

    public void setFid(String str) {
        this.fid = str;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }
}
