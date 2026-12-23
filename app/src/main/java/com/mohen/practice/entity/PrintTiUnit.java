package com.mohen.practice.entity;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PrintTiUnit {
    private List<AttachEntity> attachList;
    private int height;
    private String knowledge;
    private List<PrintTiRectUnit> rectUnits;
    private int tiId;
    private int width;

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

    public List<PrintTiRectUnit> getRectUnits() {
        return this.rectUnits;
    }

    public void setRectUnits(List<PrintTiRectUnit> rectUnits) {
        this.rectUnits = rectUnits;
    }

    public List<AttachEntity> getAttachList() {
        return this.attachList;
    }

    public void setAttachList(List<AttachEntity> attachList) {
        this.attachList = attachList;
    }

    public String getKnowledge() {
        return this.knowledge;
    }

    public void setKnowledge(String knowledge) {
        this.knowledge = knowledge;
    }
}
