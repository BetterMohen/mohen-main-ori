package com.mohen.edu.main.vote;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VoteEntity {
    public static final int _VOTE_END = 2;
    public static final int _VOTE_UNVISIBLE = 0;
    public static final int _VOTING = 1;
    private String describe;
    private String id;
    private int status;
    private String subject;
    private List<VoteItemEntity> voteItemList;
    private int voteLimit;
    private String voteTime;

    public VoteEntity() {
    }

    public VoteEntity(String str, String str2, String str3, int i, int i2, String str4, List<VoteItemEntity> list) {
        this.id = str;
        this.subject = str2;
        this.describe = str3;
        this.voteLimit = i;
        this.status = i2;
        this.voteTime = str4;
        this.voteItemList = list;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setSubject(String str) {
        this.subject = str;
    }

    public String getDescribe() {
        return this.describe;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public int getVoteLimit() {
        return this.voteLimit;
    }

    public void setVoteLimit(int i) {
        this.voteLimit = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getVoteTime() {
        return this.voteTime;
    }

    public void setVoteTime(String str) {
        this.voteTime = str;
    }

    public List<VoteItemEntity> getVoteItemList() {
        return this.voteItemList;
    }

    public void setVoteItemList(List<VoteItemEntity> list) {
        this.voteItemList = list;
    }
}
