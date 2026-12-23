package com.mohen.edu.main.database.entity;

/* JADX INFO: loaded from: classes.dex */
public class NoteRestoreEntity {
    private String course;
    private boolean existLocus;
    private boolean existPic;
    private int order;
    private String path;
    private String personType;
    private int syncStatus;

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String str) {
        this.course = str;
    }

    public String getPersonType() {
        return this.personType;
    }

    public void setPersonType(String str) {
        this.personType = str;
    }

    public int getSyncStatus() {
        return this.syncStatus;
    }

    public void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public boolean isExistPic() {
        return this.existPic;
    }

    public void setExistPic(boolean z) {
        this.existPic = z;
    }

    public boolean isExistLocus() {
        return this.existLocus;
    }

    public void setExistLocus(boolean z) {
        this.existLocus = z;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }
}
