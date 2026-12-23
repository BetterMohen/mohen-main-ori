package com.czt.mp3recorder.util;

/* JADX INFO: loaded from: classes.dex */
public class LameUtil {
    public static native void close();

    public static native int encode(short[] bufferLeft, short[] bufferRight, int samples, byte[] mp3buf);

    public static native int flush(byte[] mp3buf);

    public static native void init(int inSamplerate, int inChannel, int outSamplerate, int outBitrate, int quality);

    static {
        System.loadLibrary("mp3lame");
    }
}
