package com.mohen.edu.main.bean;

import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.SystemPropertiesUtil;

/* JADX INFO: loaded from: classes.dex */
public class VersionInfoBean {
    private String apps;
    private String broadcast;
    private String deviceType;
    private String errorBook;
    private String everydayTest;
    private String launcher;
    private String learnCircle;
    private String mindManager;
    private String store;
    private String tiantiance;
    private String videoPlayer;

    public String getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public String getLauncher() {
        return this.launcher;
    }

    public void setLauncher(String str) {
        this.launcher = str;
    }

    public String getBroadcast() {
        return this.broadcast;
    }

    public void setBroadcast(String str) {
        this.broadcast = str;
    }

    public String getEverydayTest() {
        return this.everydayTest;
    }

    public void setEverydayTest(String str) {
        this.everydayTest = str;
    }

    public String getStore() {
        return this.store;
    }

    public void setStore(String str) {
        this.store = str;
    }

    public String getApps() {
        return this.apps;
    }

    public void setApps(String str) {
        this.apps = str;
    }

    public String getVideoPlayer() {
        return this.videoPlayer;
    }

    public void setVideoPlayer(String str) {
        this.videoPlayer = str;
    }

    public String getLearnCircle() {
        return this.learnCircle;
    }

    public void setLearnCircle(String str) {
        this.learnCircle = str;
    }

    public String getErrorBook() {
        return this.errorBook;
    }

    public void setErrorBook(String str) {
        this.errorBook = str;
    }

    public String getMindManager() {
        return this.mindManager;
    }

    public void setMindManager(String str) {
        this.mindManager = str;
    }

    public String getTiantiance() {
        return this.tiantiance;
    }

    public void setTiantiance(String str) {
        this.tiantiance = str;
    }

    public static String getDeviceHardwareInfo() {
        String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
        if (systemPropString.equals(DevicesModel._FOXCONN_4_4_SIGN)) {
            return "富士康4.4平板";
        }
        if (systemPropString.equals(DevicesModel._DONGXIANG_4_2_SIGN)) {
            return "动向4.2平板";
        }
        if (systemPropString.equals("")) {
            return "动向4.4平板";
        }
        if (systemPropString.equals(DevicesModel._DONGXIANG_5_1_SIGN)) {
            return "动向5.1平板";
        }
        if (systemPropString.equals(DevicesModel._HUARUIAN_7_1_SIGN)) {
            return "华瑞安7.1平板";
        }
        return systemPropString.equals(DevicesModel._LENOVO_TB_SIGN) ? "联想9.0平板" : "";
    }
}
