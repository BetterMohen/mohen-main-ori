package com.ebensz.widget.inkBrowser.bridge;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.ebensz.widget.inkBrowser.dom.BooleanValue;
import com.ebensz.widget.inkBrowser.dom.ByteArrayValue;
import com.ebensz.widget.inkBrowser.dom.CharArrayValue;
import com.ebensz.widget.inkBrowser.dom.FloatArrayValue;
import com.ebensz.widget.inkBrowser.dom.FloatValue;
import com.ebensz.widget.inkBrowser.dom.IntArrayValue;
import com.ebensz.widget.inkBrowser.dom.IntValue;
import com.ebensz.widget.inkBrowser.dom.Value;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SVGUtilities {
    private static Matrix gMatrix;
    private static RectF gRectF;

    public static boolean convertBoolean(Value value, boolean z) {
        return (value == null || value.getValueType() != 0) ? z : value.getBooleanValue();
    }

    public static Value convertBoolean(Boolean bool) {
        BooleanValue booleanValue = new BooleanValue();
        booleanValue.setBooleanValue(bool.booleanValue());
        return booleanValue;
    }

    public static int convertInt(Value value, int i) {
        return (value == null || value.getValueType() != 4) ? i : value.getIntValue();
    }

    public static Value convertInt(int i) {
        IntValue intValue = new IntValue();
        intValue.setIntValue(i);
        return intValue;
    }

    public static float convertFloat(Value value, float f) {
        return (value == null || value.getValueType() != 6) ? f : value.getFloatValue();
    }

    public static Value convertFloat(float f) {
        FloatValue floatValue = new FloatValue();
        floatValue.setFloatValue(f);
        return floatValue;
    }

    public static Matrix convertTransform(Value value) {
        if (value == null || value.getValueType() != 14) {
            return null;
        }
        Matrix tempMatrix = getTempMatrix();
        tempMatrix.setValues(value.getFloatArrayValue());
        return tempMatrix;
    }

    public static Value convertTransform(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        FloatArrayValue floatArrayValue = new FloatArrayValue(9);
        matrix.getValues(floatArrayValue.getFloatArrayValue());
        return floatArrayValue;
    }

    public static RectF convertRectF(Value value) {
        if (value == null || value.getValueType() != 14) {
            return null;
        }
        RectF tempRectF = getTempRectF();
        float[] floatArrayValue = value.getFloatArrayValue();
        tempRectF.set(floatArrayValue[0], floatArrayValue[1], floatArrayValue[2], floatArrayValue[3]);
        return tempRectF;
    }

    public static Value convertRectF(RectF rectF) {
        if (rectF == null) {
            return null;
        }
        FloatArrayValue floatArrayValue = new FloatArrayValue(4);
        float[] floatArrayValue2 = floatArrayValue.getFloatArrayValue();
        floatArrayValue2[0] = rectF.left;
        floatArrayValue2[1] = rectF.top;
        floatArrayValue2[2] = rectF.right;
        floatArrayValue2[3] = rectF.bottom;
        return floatArrayValue;
    }

    public static Paint.Style convertPaintStyle(Value value, Paint.Style style) {
        Paint.Style[] styleArrValues = Paint.Style.values();
        int iConvertInt = convertInt(value, styleArrValues.length);
        return (iConvertInt >= styleArrValues.length || iConvertInt < 0) ? style : styleArrValues[iConvertInt];
    }

    private static RectF getTempRectF() {
        if (gRectF == null) {
            gRectF = new RectF();
        }
        return gRectF;
    }

    private static Matrix getTempMatrix() {
        if (gMatrix == null) {
            gMatrix = new Matrix();
        }
        return gMatrix;
    }

    public static Bitmap convertBitmap(Value value) {
        if (value == null || value.getValueType() != 9) {
            return null;
        }
        byte[] byteArrayValue = value.getByteArrayValue();
        return BitmapFactory.decodeByteArray(byteArrayValue, 0, byteArrayValue.length);
    }

    public static Value convertBitmap(Bitmap bitmap) {
        Bitmap.CompressFormat compressFormat;
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.hasAlpha()) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        bitmap.compress(compressFormat, 80, byteArrayOutputStream);
        ByteArrayValue byteArrayValue = new ByteArrayValue();
        byteArrayValue.setByteArrayValue(byteArrayOutputStream.toByteArray());
        return byteArrayValue;
    }

    public static String convertString(Value value) {
        if (value == null || value.getValueType() != 10) {
            return null;
        }
        return new String(value.getCharArrayValue());
    }

    public static Value convertString(String str) {
        if (str == null) {
            return null;
        }
        CharArrayValue charArrayValue = new CharArrayValue();
        charArrayValue.setCharArrayValue(str.toCharArray());
        return charArrayValue;
    }

    public static int[] convertIntArray(Value value) {
        if (value == null || value.getValueType() != 12) {
            return null;
        }
        return value.getIntArrayValue();
    }

    public static Value convertIntArray(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        IntArrayValue intArrayValue = new IntArrayValue();
        intArrayValue.setIntArrayValue(iArr);
        return intArrayValue;
    }

    public static Value convertFloatArray(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        FloatArrayValue floatArrayValue = new FloatArrayValue();
        floatArrayValue.setFloatArrayValue(fArr);
        return floatArrayValue;
    }
}
