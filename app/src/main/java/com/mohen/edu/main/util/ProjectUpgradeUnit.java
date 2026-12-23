package com.mohen.edu.main.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class ProjectUpgradeUnit implements Serializable {
    public static final int _STATUS_DOWNLOADING = 2;
    public static final int _STATUS_DOWNLOAD_FAIL = 4;
    public static final int _STATUS_DOWNLOAD_SUCCESS = 3;
    public static final int _STATUS_HAS_CHECKED = 1;
    public static final int _STATUS_INIT = 0;
    public static final int _STATUS_INSTALLING = 5;
    public static final int _STATUS_INSTALL_FAIL = 7;
    public static final int _STATUS_INSTALL_SUCCESS = 6;
    private static final long serialVersionUID = 1;
    private boolean isCheck;
    private boolean isInstall;
    private boolean isNeedUpdate;
    private String newVersionCode;
    private String packageName;
    private String progressOrInstallDesc;
    private String projectName;
    private long size;
    private int status;
    private String urlParams;
    private String urlPre;
    private String versionCode;
    private String versionName;

    public ProjectUpgradeUnit() {
    }

    public ProjectUpgradeUnit(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, String str6, String str7, int i, long j) {
        this.projectName = str;
        this.packageName = str2;
        this.versionCode = str3;
        this.versionName = str5;
        this.isInstall = z;
        this.isNeedUpdate = z2;
        this.isCheck = z3;
        this.urlPre = str6;
        this.urlParams = str7;
        this.status = i;
        this.size = j;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public void setProjectName(String str) {
        this.projectName = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(String str) {
        this.versionCode = str;
    }

    public String getNewVersionCode() {
        return this.newVersionCode;
    }

    public void setNewVersionCode(String str) {
        this.newVersionCode = str;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public boolean isInstall() {
        return this.isInstall;
    }

    public void setInstall(boolean z) {
        this.isInstall = z;
    }

    public boolean isNeedUpdate() {
        return this.isNeedUpdate;
    }

    public void setNeedUpdate(boolean z) {
        this.isNeedUpdate = z;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getUrlParams() {
        return this.urlParams;
    }

    public void setUrlParams(String str) {
        this.urlParams = str;
    }

    public String getUrlPre() {
        return this.urlPre;
    }

    public void setUrlPre(String str) {
        this.urlPre = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public String getProgressOrInstallDesc() {
        return this.progressOrInstallDesc;
    }

    public void setProgressOrInstallDesc(String str) {
        this.progressOrInstallDesc = str;
    }

    public String toString() {
        return "ProjectUpgradeUnit{projectName='" + this.projectName + "', packageName='" + this.packageName + "', versionCode='" + this.versionCode + "', newVersionCode='" + this.newVersionCode + "', versionName='" + this.versionName + "', isInstall=" + this.isInstall + ", isNeedUpdate=" + this.isNeedUpdate + ", isCheck=" + this.isCheck + ", status=" + this.status + ", urlParams='" + this.urlParams + "', urlPre='" + this.urlPre + "', progressOrInstallDesc='" + this.progressOrInstallDesc + "', size=" + this.size + '}';
    }
}
