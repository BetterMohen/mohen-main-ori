package com.mohen.practice.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class PrintTiRectUnit implements Serializable {
    private static final long serialVersionUID = 10000;
    private int cost;
    private int height;
    private int offsetX;
    private int offsetY;
    private int rectId;
    private int showHeight;
    private int showWidth;
    private int sid;
    private int tiId;
    private int type;
    private int width;
    private int backStyle = 1;
    private int answerType = 1;

    public int getTiId() {
        return this.tiId;
    }

    public void setTiId(int tiId) {
        this.tiId = tiId;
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

    public int getOffsetX() {
        return this.offsetX;
    }

    public void setOffsetX(int offsetX) {
        this.offsetX = offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public void setOffsetY(int offsetY) {
        this.offsetY = offsetY;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getRectId() {
        return this.rectId;
    }

    public void setRectId(int rectId) {
        this.rectId = rectId;
    }

    public int getSid() {
        return this.sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public int getCost() {
        return this.cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getBackStyle() {
        return this.backStyle;
    }

    public void setBackStyle(int backStyle) {
        this.backStyle = backStyle;
    }

    public int getShowWidth() {
        return this.showWidth;
    }

    public void setShowWidth(int showWidth) {
        this.showWidth = showWidth;
    }

    public int getShowHeight() {
        return this.showHeight;
    }

    public void setShowHeight(int showHeight) {
        this.showHeight = showHeight;
    }

    public int getAnswerType() {
        return this.answerType;
    }

    public void setAnswerType(int answerType) {
        this.answerType = answerType;
    }
}
