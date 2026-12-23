package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public interface Value {
    public static final int TYPE_BOOLEAN = 0;
    public static final int TYPE_BOOLEAN_ARRAY = 8;
    public static final int TYPE_BYTE = 1;
    public static final int TYPE_BYTE_ARRAY = 9;
    public static final int TYPE_CHAR = 2;
    public static final int TYPE_CHAR_ARRAY = 10;
    public static final int TYPE_DOUBLE = 7;
    public static final int TYPE_DOUBLE_ARRAY = 15;
    public static final int TYPE_FLOAT = 6;
    public static final int TYPE_FLOAT_ARRAY = 14;
    public static final int TYPE_INT = 4;
    public static final int TYPE_INT_ARRAY = 12;
    public static final int TYPE_LONG = 5;
    public static final int TYPE_LONG_ARRAY = 13;
    public static final int TYPE_SHORT = 3;
    public static final int TYPE_SHORT_ARRAY = 11;
    public static final int TYPE_STRING = 16;

    boolean[] getBooleanArrayValue();

    boolean getBooleanValue();

    byte[] getByteArrayValue();

    byte getByteValue();

    char[] getCharArrayValue();

    char getCharValue();

    double[] getDoubleArrayValue();

    double getDoubleValue();

    float[] getFloatArrayValue();

    float getFloatValue();

    int[] getIntArrayValue();

    int getIntValue();

    long[] getLongArrayValue();

    long getLongValue();

    short[] getShortArrayValue();

    short getShortValue();

    String getStringValue();

    int getValueType();

    void setBooleanArrayValue(boolean[] zArr);

    void setBooleanValue(boolean z);

    void setByteArrayValue(byte[] bArr);

    void setByteValue(byte b);

    void setCharArrayValue(char[] cArr);

    void setCharValue(char c);

    void setDoubleArrayValue(double[] dArr);

    void setDoubleValue(double d);

    void setFloatArrayValue(float[] fArr);

    void setFloatValue(float f);

    void setIntArrayValue(int[] iArr);

    void setIntValue(int i);

    void setLongArrayValue(long[] jArr);

    void setLongValue(long j);

    void setShortArrayValue(short[] sArr);

    void setShortValue(short s);

    void setStringValue(String str);
}
