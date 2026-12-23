package com.mohen.edu.main.bean;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GroupScoreItem {
    private List<PersonScoreItem> groupMembers;
    private String groupName;
    private String id;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public List<PersonScoreItem> getGroupMembers() {
        return this.groupMembers;
    }

    public void setGroupMembers(List<PersonScoreItem> list) {
        this.groupMembers = list;
    }
}
