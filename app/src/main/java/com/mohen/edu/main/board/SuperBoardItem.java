package com.mohen.edu.main.board;

/* JADX INFO: loaded from: classes.dex */
public class SuperBoardItem {
    public static final int TYPE_OBJECTIVE = 0;
    public static final int TYPE_STAR = 2;
    public static final int TYPE_SUBJECTIVE = 1;
    private int Order;
    private int type;

    public int getOrder() {
        return this.Order;
    }

    public void setOrder(int i) {
        this.Order = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
