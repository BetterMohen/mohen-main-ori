package com.mohen.edu.main.sync.write;

/* JADX INFO: loaded from: classes2.dex */
public class GroupMember {
    private int account;
    private String id;
    private int index;
    private String name;
    private String number;
    private Role role;
    private int score;

    enum Role {
        grouper,
        member
    }

    public GroupMember(Role role, int i, String str, int i2, String str2, int i3, String str3) {
        this.role = role;
        this.score = i;
        this.id = str;
        this.account = i2;
        this.number = str2;
        this.index = i3;
        this.name = str3;
    }

    public Role getRole() {
        return this.role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public int getAccount() {
        return this.account;
    }

    public void setAccount(int i) {
        this.account = i;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
