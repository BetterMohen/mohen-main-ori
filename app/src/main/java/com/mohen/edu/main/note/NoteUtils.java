package com.mohen.edu.main.note;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class NoteUtils {
    private static final int background_height = 727;
    private static final int background_width = 1250;

    public static boolean isExistCourse(Context context, String str) {
        for (String str2 : context.getResources().getStringArray(R.array.course_array)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isExistCourseNote(Context context, String str) {
        for (String str2 : context.getResources().getStringArray(R.array.course_array)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    public static int getNoteDrawable(Context context, String str, int i) {
        TypedArray typedArrayObtainTypedArray;
        String[] stringArray = context.getResources().getStringArray(R.array.course_array);
        if (i == 14) {
            typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.person_note_course_background);
        } else {
            typedArrayObtainTypedArray = (i == 12 || i == 10 || i == 20) ? context.getResources().obtainTypedArray(R.array.lesson_note_course_background) : null;
        }
        if (typedArrayObtainTypedArray != null) {
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = typedArrayObtainTypedArray.getResourceId(i2, 0);
            }
            typedArrayObtainTypedArray.recycle();
            for (int i3 = 0; i3 < stringArray.length; i3++) {
                if (str.equalsIgnoreCase(stringArray[i3])) {
                    return iArr[i3];
                }
            }
        }
        if (i == 14) {
            return R.drawable.classnotes_icon_default;
        }
        if (i == 12 || i == 10 || i == 20) {
            return R.drawable.classnotes_icon_biology;
        }
        return -1;
    }

    public static Drawable getSvgBackground(Context context, int i, int i2, Bitmap bitmap) {
        if (i != 10 && i != 12) {
            if (i == 14) {
                if (i2 == 0) {
                    return context.getResources().getDrawable(R.drawable.englist_note_background);
                }
                if (i2 == 1) {
                    return context.getResources().getDrawable(R.drawable.line_note_background);
                }
                if (i2 == 2) {
                    return context.getResources().getDrawable(R.drawable.blank_note_background);
                }
                return null;
            }
            if (i != 20) {
                return null;
            }
        }
        return new BitmapDrawable(ruleBitmap(bitmap));
    }

    public static Bitmap ruleBitmap(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(background_width, background_height, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public static Bitmap newRuleBitmap(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1280, 728, Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        canvas.restore();
        return bitmapCreateBitmap;
    }
}
