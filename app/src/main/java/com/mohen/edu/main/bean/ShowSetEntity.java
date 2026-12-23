package com.mohen.edu.main.bean;

/* JADX INFO: loaded from: classes.dex */
public class ShowSetEntity {
    private String clsName;
    private boolean controlUse;
    private boolean local;
    private String moduleName;
    private String pkgName;

    public boolean isLocal() {
        return this.local;
    }

    public void setLocal(boolean z) {
        this.local = z;
    }

    public boolean isControlUse() {
        return this.controlUse;
    }

    public void setControlUse(boolean z) {
        this.controlUse = z;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public void setPkgName(String str) {
        this.pkgName = str;
    }

    public String getClsName() {
        return this.clsName;
    }

    public void setClsName(String str) {
        this.clsName = str;
    }
}
