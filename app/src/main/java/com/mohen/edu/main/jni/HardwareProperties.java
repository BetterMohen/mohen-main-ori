package com.mohen.edu.main.jni;

/* JADX INFO: loaded from: classes.dex */
public class HardwareProperties {
    public native String checkHardProperties();

    public native String hardProperties();

    public native byte[] native_screencap();

    static {
        System.loadLibrary("screencap_jni");
    }
}
