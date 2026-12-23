package com.ebensz.widget.inkBrowser.domImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Parser {
    public static final int ATTRIBUTE = 5;
    public static final int END_DOCUMENT = 2;
    public static final int END_TAG = 4;
    public static final int ERROR = 6;
    public static final int START_DOCUMENT = 1;
    public static final int START_TAG = 3;
    protected int mNativeParser;

    private static native byte[] native_getByteArrayValue(int i);

    private static native byte native_getByteValue(int i);

    private static native double[] native_getDoubleArrayValue(int i);

    private static native double native_getDoubleValue(int i);

    private static native int native_getEventType(int i);

    private static native float[] native_getFloatArrayValue(int i);

    private static native float native_getFloatValue(int i);

    private static native int[] native_getIntArrayValue(int i);

    private static native int native_getIntValue(int i);

    private static native int native_getName(int i);

    private static native short[] native_getShortArrayValue(int i);

    private static native short native_getShortValue(int i);

    private static native int native_next(int i);

    private static native void native_offsetPathData(int i, float f, float f2);

    private static native void native_releaseParser(int i);

    private static native void native_releasePathData(int i);

    private static native void native_reset(int i);

    private static native void native_setInput(int i, byte[] bArr);

    public void reset() {
        native_reset(this.mNativeParser);
    }

    public void setInput(byte[] bArr) {
        native_setInput(this.mNativeParser, bArr);
    }

    public int getEventType() {
        return native_getEventType(this.mNativeParser);
    }

    public int next() {
        return native_next(this.mNativeParser);
    }

    public int getName() {
        return native_getName(this.mNativeParser);
    }

    public byte getByteValue() {
        return native_getByteValue(this.mNativeParser);
    }

    public short getShortValue() {
        return native_getShortValue(this.mNativeParser);
    }

    public int getIntValue() {
        return native_getIntValue(this.mNativeParser);
    }

    public float getFloatValue() {
        return native_getFloatValue(this.mNativeParser);
    }

    public double getDoubleValue() {
        return native_getDoubleValue(this.mNativeParser);
    }

    public byte[] getByteArrayValue() {
        return native_getByteArrayValue(this.mNativeParser);
    }

    public short[] getShortArrayValue() {
        return native_getShortArrayValue(this.mNativeParser);
    }

    public int[] getIntArrayValue() {
        return native_getIntArrayValue(this.mNativeParser);
    }

    public float[] getFloatArrayValue() {
        return native_getFloatArrayValue(this.mNativeParser);
    }

    public double[] getDoubleArrayValue() {
        return native_getDoubleArrayValue(this.mNativeParser);
    }

    protected void finalize() throws Throwable {
        native_releaseParser(this.mNativeParser);
        super.finalize();
    }

    public static void releasePathData(int i) {
        native_releasePathData(i);
    }

    public static void offsetPathData(int i, float f, float f2) {
        native_offsetPathData(i, f, f2);
    }
}
