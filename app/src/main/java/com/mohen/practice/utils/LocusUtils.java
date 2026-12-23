package com.mohen.practice.utils;

import android.graphics.Color;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class LocusUtils {
    public static final byte[] MOHEN_MAGIC_CODE = {109, 111, 104, 101, 110};

    public static byte[] encodeData(String uid, JSONArray mArray) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(MOHEN_MAGIC_CODE);
            byte[] bArr = new byte[24];
            int length = mArray.length();
            for (int i = 0; i < length; i++) {
                int color = Color.parseColor(mArray.getJSONObject(i).getString("color"));
                byteArrayOutputStream.write(float2Byte(2.0f));
                byteArrayOutputStream.write(int2Byte(color));
                Arrays.fill(bArr, (byte) 0);
                byte[] bytes = uid.getBytes(StandardCharsets.UTF_8);
                if (bytes != null && bytes.length > 0) {
                    System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 24));
                }
                JSONArray jSONArray = mArray.getJSONObject(i).getJSONArray("points");
                int length2 = jSONArray.length();
                byteArrayOutputStream.write(int2Byte(length2));
                byteArrayOutputStream.write(bArr);
                for (int i2 = 0; i2 < length2; i2++) {
                    byteArrayOutputStream.write(float2Byte((float) jSONArray.getJSONObject(i2).getDouble("x")));
                    byteArrayOutputStream.write(float2Byte((float) jSONArray.getJSONObject(i2).getDouble("y")));
                    byteArrayOutputStream.write(float2Byte((float) jSONArray.getJSONObject(i2).getDouble("p")));
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] float2Byte(float value) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putFloat(value);
        return byteBufferAllocate.array();
    }

    public static float byte2Float(byte[] bytes) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getFloat();
    }

    public static byte[] int2Byte(int value) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(value);
        return byteBufferAllocate.array();
    }

    public static int byte2Int(byte[] bytes) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getInt();
    }

    public static byte[] short2Byte(short value) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(value);
        return byteBufferAllocate.array();
    }

    public static short byte2Short(byte[] bytes) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort();
    }

    public static byte[] long2Byte(long value) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putLong(value);
        return byteBufferAllocate.array();
    }

    public static long byte2Long(byte[] bytes) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }
}
