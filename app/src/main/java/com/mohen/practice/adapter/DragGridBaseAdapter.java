package com.mohen.practice.adapter;

/* JADX INFO: loaded from: classes2.dex */
public interface DragGridBaseAdapter {
    void removeItem(int removePosition);

    void reorderItems(int oldPosition, int newPosition);

    void setHideItem(int hidePosition);
}
