package com.mohen.edu.main.vote;

/* JADX INFO: loaded from: classes2.dex */
public class VoteResultItemEntity {
    private boolean isMyChoice;
    private String itemName;
    private String itemPercent;
    private int itemProgress;
    private int itemVoteCount;

    public VoteResultItemEntity() {
    }

    public VoteResultItemEntity(String str, int i, int i2, String str2, boolean z) {
        this.itemName = str;
        this.itemVoteCount = i;
        this.itemProgress = i2;
        this.itemPercent = str2;
        this.isMyChoice = z;
    }

    public String getItemName() {
        return this.itemName;
    }

    public void setItemName(String str) {
        this.itemName = str;
    }

    public int getItemVoteCount() {
        return this.itemVoteCount;
    }

    public void setItemVoteCount(int i) {
        this.itemVoteCount = i;
    }

    public int getItemProgress() {
        return this.itemProgress;
    }

    public void setItemProgress(int i) {
        this.itemProgress = i;
    }

    public String getItemPercent() {
        return this.itemPercent;
    }

    public void setItemPercent(String str) {
        this.itemPercent = str;
    }

    public boolean isMyChoice() {
        return this.isMyChoice;
    }

    public void setMyChoice(boolean z) {
        this.isMyChoice = z;
    }
}
