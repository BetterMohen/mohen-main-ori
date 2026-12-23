package com.mohen.edu.main.board;

/* JADX INFO: loaded from: classes.dex */
public class StarBoardItem extends SuperBoardItem {
    private boolean isAllowEdit;
    private int star;

    public StarBoardItem(int i, int i2, boolean z) {
        setType(2);
        setOrder(i);
        this.star = i2;
        this.isAllowEdit = z;
    }

    public int getStar() {
        return this.star;
    }

    public void setStar(int i) {
        this.star = i;
    }

    public boolean isAllowEdit() {
        return this.isAllowEdit;
    }

    public void setAllowEdit(boolean z) {
        this.isAllowEdit = z;
    }
}
