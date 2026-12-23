package com.mohen.edu.main.sync.write;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GroupMemberInfo {
    private String groupName;
    private int groupOrder;
    private List<GroupMember> memberList = new ArrayList();

    public List<GroupMember> getMemberList() {
        return this.memberList;
    }

    public void setMemberList(List<GroupMember> list) {
        this.memberList = list;
    }

    public int getGroupOrder() {
        return this.groupOrder;
    }

    public void setGroupOrder(int i) {
        this.groupOrder = i;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void addMember(GroupMember groupMember) {
        this.memberList.add(groupMember);
    }

    public void removeMember(GroupMember groupMember) {
        this.memberList.remove(groupMember);
    }

    public void clearMemberList() {
        this.memberList.clear();
    }
}
