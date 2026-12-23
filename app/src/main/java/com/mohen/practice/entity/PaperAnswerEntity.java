package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class PaperAnswerEntity {
    private int height;
    private boolean isSubjecitve;
    private String order;
    private int width;
    private int x;
    private int y;

    public PaperAnswerEntity(String order, boolean isSubjecitve, int x, int y, int width, int height) {
        this.order = order;
        this.isSubjecitve = isSubjecitve;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public String getOrder() {
        return this.order;
    }

    public void setOrder(String order) {
        this.order = order;
    }

    public boolean isSubjecitve() {
        return this.isSubjecitve;
    }

    public void setSubjecitve(boolean subjecitve) {
        this.isSubjecitve = subjecitve;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
