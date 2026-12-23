package com.ebensz.widget.inkBrowser.domImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class Serializer {
    protected int mNativeSerializer;

    private static native void native_attribute(int i, int i2, byte b);

    private static native void native_attribute(int i, int i2, double d);

    private static native void native_attribute(int i, int i2, float f);

    private static native void native_attribute(int i, int i2, int i3);

    private static native void native_attribute(int i, int i2, short s);

    private static native void native_attribute(int i, int i2, byte[] bArr);

    private static native void native_attribute(int i, int i2, double[] dArr);

    private static native void native_attribute(int i, int i2, float[] fArr);

    private static native void native_attribute(int i, int i2, int[] iArr);

    private static native void native_attribute(int i, int i2, short[] sArr);

    private static native void native_endDocument(int i);

    private static native void native_endTag(int i, int i2);

    private static native byte[] native_getBuffer(int i);

    private static native void native_releaseSerializer(int i);

    private static native void native_reset(int i);

    private static native void native_startDocument(int i);

    private static native void native_startTag(int i, int i2);

    public void reset() {
        native_reset(this.mNativeSerializer);
    }

    public void startDocument() {
        native_startDocument(this.mNativeSerializer);
    }

    public void endDocument() {
        native_endDocument(this.mNativeSerializer);
    }

    public void startTag(int i) {
        native_startTag(this.mNativeSerializer, i);
    }

    public void endTag(int i) {
        native_endTag(this.mNativeSerializer, i);
    }

    public void attribute(int i, byte b) {
        native_attribute(this.mNativeSerializer, i, b);
    }

    public void attribute(int i, short s) {
        native_attribute(this.mNativeSerializer, i, s);
    }

    public void attribute(int i, int i2) {
        native_attribute(this.mNativeSerializer, i, i2);
    }

    public void attribute(int i, float f) {
        native_attribute(this.mNativeSerializer, i, f);
    }

    public void attribute(int i, double d) {
        native_attribute(this.mNativeSerializer, i, d);
    }

    public void attribute(int i, byte[] bArr) {
        native_attribute(this.mNativeSerializer, i, bArr);
    }

    public void attribute(int i, short[] sArr) {
        native_attribute(this.mNativeSerializer, i, sArr);
    }

    public void attribute(int i, int[] iArr) {
        native_attribute(this.mNativeSerializer, i, iArr);
    }

    public void attribute(int i, float[] fArr) {
        native_attribute(this.mNativeSerializer, i, fArr);
    }

    public void attribute(int i, double[] dArr) {
        native_attribute(this.mNativeSerializer, i, dArr);
    }

    public byte[] getBuffer() {
        return native_getBuffer(this.mNativeSerializer);
    }

    protected void finalize() throws Throwable {
        native_releaseSerializer(this.mNativeSerializer);
        super.finalize();
    }
}
