package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapUtil {
    public static final int _DEF_NOTE_THRUMB_HEIGHT = 96;
    public static final int _DEF_NOTE_THRUMB_WIDTH = 156;
    public static final int _DEF_PICTURE_MAX_WIDTH = 1000;
    public static final int _MAX_PRACTICE_PIC_HEIGHT = 1200;
    public static final int _MAX_PRACTICE_PIC_HEIGHT_C5E = 800;
    public static final int _MAX_PRACTICE_PIC_WIDTH = 1920;
    public static final int _MAX_PRACTICE_PIC_WIDTH_C5E = 1280;
    private static Map<String, SoftReference<Bitmap>> imageCache = new HashMap();

    public interface DealBitmapCallback {
        void done(Bitmap bitmap);
    }

    public static void addBitmapToCache(String path) {
        imageCache.put(path, new SoftReference<>(BitmapFactory.decodeFile(path)));
    }

    public static Bitmap getBitmapByPath(String path) {
        SoftReference<Bitmap> softReference = imageCache.get(path);
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public static Bitmap getPictureThrumb(String path, int width, int height) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.outWidth = width;
        options.outHeight = height;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(path, options);
    }

    public static Bitmap getScaleBitmap(String path, int width, int height) {
        Log.d("johnson", "getScaleBitmap path is " + path);
        Log.d("johnson", "getScaleBitmap width = " + width + ", height = " + height);
        new BitmapFactory.Options().inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
        saveBitmap("/sdcard/mohen/john.png", bitmapDecodeFile);
        if (bitmapDecodeFile == null) {
            return null;
        }
        if (bitmapDecodeFile.getWidth() <= width && bitmapDecodeFile.getHeight() <= height) {
            Matrix matrix = new Matrix();
            matrix.postScale(1.0f, 1.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
            saveBitmap("/sdcard/mohen/test.png", bitmapCreateBitmap);
            return createEmptyBitmap(bitmapCreateBitmap, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        }
        float width2 = width / bitmapDecodeFile.getWidth();
        float height2 = height / bitmapDecodeFile.getHeight();
        Matrix matrix2 = new Matrix();
        if (width2 >= height2) {
            matrix2.postScale(height2, height2);
        } else {
            matrix2.postScale(width2, width2);
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix2, true);
        bitmapDecodeFile.recycle();
        return createEmptyBitmap(bitmapCreateBitmap2, bitmapCreateBitmap2.getWidth(), bitmapCreateBitmap2.getHeight());
    }

    public static Bitmap getPracticeBitmap(Bitmap bitmap) {
        return (bitmap.getWidth() >= 1920 || bitmap.getHeight() >= 1200) ? getScaleBitmap(bitmap, 1920, 1200) : bitmap;
    }

    public static Bitmap getPracticeBitmapC5E(Bitmap bitmap) {
        return (bitmap.getWidth() >= 1280 || bitmap.getHeight() >= 800) ? getScaleBitmap(bitmap, 1280, 800) : bitmap;
    }

    public static Bitmap getScaleBimtap(String path) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
        if (bitmapDecodeFile == null) {
            return null;
        }
        float width = 1000.0f / bitmapDecodeFile.getWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(width, width);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        bitmapDecodeFile.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap getScaleBitmap(Bitmap bitmap) {
        float width = 1000.0f / bitmap.getWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(width, width);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap getScaleSizeBitmap(String path, int maxWidth, int maxHeight) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
        if (bitmapDecodeFile == null) {
            return null;
        }
        if (bitmapDecodeFile.getWidth() <= maxWidth && bitmapDecodeFile.getHeight() <= maxHeight) {
            return bitmapDecodeFile;
        }
        float width = maxWidth / bitmapDecodeFile.getWidth();
        float height = maxHeight / bitmapDecodeFile.getHeight();
        Matrix matrix = new Matrix();
        if (width >= height) {
            matrix.postScale(height, height);
        } else {
            matrix.postScale(width, width);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        bitmapDecodeFile.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap getScaleBitmap(Bitmap bitmap, int width, int height) {
        float width2 = width / bitmap.getWidth();
        float height2 = height / bitmap.getHeight();
        Matrix matrix = new Matrix();
        if (width2 >= height2) {
            matrix.postScale(height2, height2);
        } else {
            matrix.postScale(width2, width2);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        Log.d("johnson", "init bitmap width is " + bitmap.getWidth() + ",height is " + bitmap.getHeight());
        Log.d("johnson", "result bitmap width is " + bitmapCreateBitmap.getWidth() + ",height is " + bitmapCreateBitmap.getHeight());
        return createEmptyBitmap(bitmapCreateBitmap, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
    }

    public static Bitmap createEmptyBitmap(Bitmap source, int width, int height) {
        if (source == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setColor(-1);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        new Canvas(bitmapCreateBitmap).drawBitmap(source, 0.0f, 0.0f, (Paint) null);
        Log.d("johnson", "bitmap width = " + width + ", height = " + height);
        saveBitmap("/sdcard/mohen/thrumb.png", bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public static Bitmap captureBitmap(int offsetX, int offsetY, int width, int height, Bitmap source) {
        saveBitmap("/sdcard/test.png", source);
        if (source == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setColor(-1);
        new Canvas(bitmapCreateBitmap).drawBitmap(source, offsetX, offsetY, paint);
        return bitmapCreateBitmap;
    }

    public static void storeImageToSDCARD(Bitmap colorImage, String path, String name) {
        File file = new File(path);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, name);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                colorImage.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Log.d("johnson", "has write test.jpg to sdcard");
    }

    public static void storeBitmap(String path, Bitmap bitmap) {
        File file = new File(path);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void keepBitmap(String path, Bitmap bitmap) {
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveBitmap(String path, Bitmap bitmap) {
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveBitmap(String path, Bitmap bitmap, int width, int height) {
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        Bitmap scaleBitmap = getScaleBitmap(bitmap, width, height);
        saveBitmap(path, scaleBitmap);
        if (scaleBitmap == null || scaleBitmap.isRecycled()) {
            return;
        }
        scaleBitmap.recycle();
    }

    public static void saveBitmapCompress(String path, Bitmap bitmap) {
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 40, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveBitmapByScale(String path, Bitmap srcBitmap, int scaleWidth, int scaleHeight) {
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setScale(scaleWidth / width, scaleHeight / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(srcBitmap, 0, 0, width, height, matrix, true);
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!srcBitmap.isRecycled()) {
            srcBitmap.recycle();
        }
        if (bitmapCreateBitmap.isRecycled()) {
            return;
        }
        bitmapCreateBitmap.recycle();
    }

    public static void saveDrawableResource(Context context, String name, int resource) {
        Bitmap bitmap = ((BitmapDrawable) context.getResources().getDrawable(resource)).getBitmap();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(name));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static byte[] bitmapToBytes(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap convertToBitmap(String path) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        BitmapFactory.decodeFile(path, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        options.inJustDecodeBounds = false;
        options.inSampleSize = (int) Math.min(0.0f, 0.0f);
        WeakReference weakReference = new WeakReference(BitmapFactory.decodeFile(path, options));
        if (weakReference.get() == null) {
            return null;
        }
        return Bitmap.createScaledBitmap((Bitmap) weakReference.get(), ((Bitmap) weakReference.get()).getWidth(), ((Bitmap) weakReference.get()).getHeight(), true);
    }

    public static Bitmap convertToBitmap(String path, float scale) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        BitmapFactory.decodeFile(path, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        options.inJustDecodeBounds = false;
        options.inSampleSize = (int) scale;
        WeakReference weakReference = new WeakReference(BitmapFactory.decodeFile(path, options));
        if (weakReference.get() == null) {
            return null;
        }
        return Bitmap.createScaledBitmap((Bitmap) weakReference.get(), ((Bitmap) weakReference.get()).getWidth(), ((Bitmap) weakReference.get()).getHeight(), true);
    }

    public static byte[] mergeBitmap(String firstFile, String secondFile) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(firstFile);
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(secondFile);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), bitmapDecodeFile.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapDecodeFile, new Matrix(), null);
        canvas.drawBitmap(bitmapDecodeFile2, 0.0f, 0.0f, (Paint) null);
        if (!bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        if (!bitmapDecodeFile2.isRecycled()) {
            bitmapDecodeFile2.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static byte[] cropBitmap(byte[] data, int width, int height) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(data, 0, data.length);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, bitmapDecodeByteArray.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, (Paint) null);
        if (!bitmapDecodeByteArray.isRecycled()) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static byte[] mergeHomeworkBitmap(String firstFile, String secondFile, int offsetX, int offsetY) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(firstFile);
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(secondFile);
        boolean z = bitmapDecodeFile2.getWidth() + offsetX > bitmapDecodeFile.getWidth();
        boolean z2 = bitmapDecodeFile2.getHeight() + offsetY > bitmapDecodeFile.getHeight();
        if (z && z2) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile2.getWidth() + offsetX, bitmapDecodeFile2.getHeight() + offsetY, bitmapDecodeFile.getConfig());
        } else if (z) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile2.getWidth() + offsetX, bitmapDecodeFile.getHeight(), bitmapDecodeFile.getConfig());
        } else if (z2) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile.getWidth(), bitmapDecodeFile2.getHeight() + offsetY, bitmapDecodeFile.getConfig());
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), bitmapDecodeFile.getConfig());
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapDecodeFile, new Matrix(), null);
        canvas.drawBitmap(bitmapDecodeFile2, offsetX, offsetY, (Paint) null);
        if (!bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        if (!bitmapDecodeFile2.isRecycled()) {
            bitmapDecodeFile2.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static Bitmap getFitSampleBitmap(String file_path, int width, int height) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file_path, options);
        options.inSampleSize = getFitInSampleSize(width, height, options);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file_path, options);
    }

    public static int getFitInSampleSize(int reqWidth, int reqHeight, BitmapFactory.Options options) {
        if (options.outWidth > reqWidth || options.outHeight > reqHeight) {
            return Math.min(Math.round(options.outWidth / reqWidth), Math.round(options.outHeight / reqHeight));
        }
        return 1;
    }

    public static byte[] compressBitmap(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap convert2Gray(Bitmap bitmap) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint paint = new Paint();
        paint.setColorFilter(colorMatrixColorFilter);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static void setImageLayer(ImageView view) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        view.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static void rebackImageLayer(ImageView view) {
        view.clearColorFilter();
    }

    public static int readPictureDegree(String path) {
        int i;
        try {
            int attributeInt = new ExifInterface(path).getAttributeInt("Orientation", 1);
            Log.e("TAG", "原图被旋转角度： ========== " + attributeInt);
            if (attributeInt == 3) {
                i = 180;
            } else if (attributeInt == 6) {
                i = 90;
            } else {
                if (attributeInt != 8) {
                    return 0;
                }
                i = 270;
            }
            return i;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap rotaingImageView(int angle, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        Log.e("TAG", "angle===" + angle);
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError unused) {
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = bitmap;
        }
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static void savePracticeBitmap(String path, Bitmap srcBitmap, int RectWidth, int minWidth) {
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        Matrix matrix = new Matrix();
        if (RectWidth < minWidth) {
            if (width < minWidth) {
                matrix.setScale(1.0f, 1.0f);
            } else {
                float f = minWidth / width;
                matrix.setScale(f, f);
            }
        } else if (width < RectWidth) {
            matrix.setScale(1.0f, 1.0f);
        } else {
            float f2 = RectWidth / width;
            matrix.setScale(f2, f2);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(srcBitmap, 0, 0, width, height, matrix, true);
        File file = new File(path);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (bitmapCreateBitmap.isRecycled()) {
            return;
        }
        bitmapCreateBitmap.recycle();
    }

    public static Bitmap stringToBitmap(String string) {
        try {
            byte[] bArrDecode = Base64.decode(string, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap decodeFile(String file) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 >= i3) {
            i = i2 / 200;
        } else {
            i = i3 / 200;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = false;
        options2.inSampleSize = i;
        return BitmapFactory.decodeFile(file, options2);
    }

    public static int getBitmapWidth(String file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file, options).getWidth();
    }

    public static int getBitmapHeight(String file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(file, options).getHeight();
    }

    public static Bitmap textToBitmap(String text, float textSize) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        Log.d("johnson", "rect width is " + rect.width() + ", text length is " + text.length());
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-16777216);
        textPaint.setTextSize(textSize);
        StaticLayout staticLayout = new StaticLayout(text, textPaint, rect.width() + (((text.length() % 5) + 1) * 50), Layout.Alignment.ALIGN_NORMAL, 1.3f, 0.0f, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(staticLayout.getWidth() + 20, staticLayout.getHeight() + 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(10.0f, 10.0f);
        canvas.drawColor(-1);
        staticLayout.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static void dealBitmap(String path, Bitmap bitmap, DealBitmapCallback mCallback) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            if (mCallback != null) {
                mCallback.done(getScaleBitmap(bitmap, 1920, 1200));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
