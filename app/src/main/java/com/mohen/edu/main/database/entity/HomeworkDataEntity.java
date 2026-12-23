package com.mohen.edu.main.database.entity;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HomeworkDataEntity {
    private int date;
    private List<PracticeOfficialData> singleData;

    public HomeworkDataEntity(int i, List<PracticeOfficialData> list) {
        this.date = i;
        this.singleData = list;
    }

    public int getDate() {
        return this.date;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public List<PracticeOfficialData> getSingleData() {
        return this.singleData;
    }

    public void setSingleData(List<PracticeOfficialData> list) {
        this.singleData = list;
    }
}
