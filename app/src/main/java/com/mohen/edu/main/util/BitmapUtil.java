package com.mohen.edu.main.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.util.Log;
import android.widget.ImageView;
import com.mohen.edu.main.PaddleActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.ContentParser;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapUtil {
    public static final int _DEF_NOTE_THRUMB_HEIGHT = 96;
    public static final int _DEF_NOTE_THRUMB_WIDTH = 156;
    private static int _DEF_PHOTO_HEIGHT = 728;
    private static int _DEF_PHOTO_WIDTH = 1250;
    private static Map<String, SoftReference<Bitmap>> imageCache;

    static {
        set_DEF_PHOTO_WIDTH(MoHenApplication.getWindowScreenSize()[0]);
        set_DEF_PHOTO_HEIGHT(MoHenApplication.getWindowScreenSize()[1]);
        imageCache = new HashMap();
    }

    public static void addBitmapToCache(String str) {
        imageCache.put(str, new SoftReference<>(BitmapFactory.decodeFile(str)));
    }

    public static Bitmap getBitmapByPath(String str) {
        SoftReference<Bitmap> softReference = imageCache.get(str);
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public static Bitmap getSolidScaleBitmap(Bitmap bitmap, int i, int i2) {
        float width = i / bitmap.getWidth();
        float height = i2 / bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(width, height);
        return createEmptyBitmap(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), i, i2);
    }

    public static Bitmap getScaleBitmap(String str, int i, int i2) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            return null;
        }
        float width = i / bitmapDecodeFile.getWidth();
        float height = i2 / bitmapDecodeFile.getHeight();
        Matrix matrix = new Matrix();
        if (width >= height) {
            matrix.postScale(height, height);
        } else {
            matrix.postScale(width, width);
        }
        return createEmptyBitmap(Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true), i, i2);
    }

    public static Bitmap limitBitmapSize(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 1000 && height <= 800) {
            return bitmap;
        }
        float f = width;
        float f2 = height;
        float fMin = Math.min(1000 / f, 800 / f2);
        return Bitmap.createScaledBitmap(bitmap, (int) (f * fMin), (int) (f2 * fMin), true);
    }

    public static Bitmap getScaleSizeBitmap(String str, int i, int i2) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            return null;
        }
        if (bitmapDecodeFile.getWidth() <= i && bitmapDecodeFile.getHeight() <= i2) {
            return bitmapDecodeFile;
        }
        float width = i / bitmapDecodeFile.getWidth();
        float height = i2 / bitmapDecodeFile.getHeight();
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

    public static Bitmap getScaleBitmap(Bitmap bitmap, int i, int i2) {
        float width = i / bitmap.getWidth();
        float height = i2 / bitmap.getHeight();
        Matrix matrix = new Matrix();
        if (width >= height) {
            matrix.postScale(height, height);
        } else {
            matrix.postScale(width, width);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        bitmap.recycle();
        Log.d("johnson", "init bitmap width is " + bitmap.getWidth() + ",height is " + bitmap.getHeight());
        Log.d("johnson", "result bitmap width is " + bitmapCreateBitmap.getWidth() + ",height is " + bitmapCreateBitmap.getHeight());
        return createEmptyBitmap(bitmapCreateBitmap, i, i2);
    }

    public static Bitmap getScaleBitmap(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap createEmptyBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setColor(-1);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap rotate(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.setRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap captureBitmap(int i, int i2, int i3, int i4, Bitmap bitmap) {
        saveBitmap("/sdcard/test.png", bitmap);
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setColor(-1);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, i, i2, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap transferPracticeBitmap(String str, int i) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile.getWidth() <= i) {
            return bitmapDecodeFile;
        }
        float width = i / bitmapDecodeFile.getWidth();
        Matrix matrix = new Matrix();
        matrix.postScale(width, width);
        return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
    }

    public static void storeImageToSDCARD(Bitmap bitmap, String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, str2);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Log.d("johnson", "has write test.jpg to sdcard");
    }

    public static void storeBitmap(String str, Bitmap bitmap) {
        File file = new File(str);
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

    public static void saveBitmap(String str, Bitmap bitmap) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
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

    public static void saveDrawableResource(Context context, String str, int i) {
        Bitmap bitmap = ((BitmapDrawable) context.getResources().getDrawable(i)).getBitmap();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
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

    public static Bitmap convertToBitmap(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        BitmapFactory.decodeFile(str, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        options.inJustDecodeBounds = false;
        options.inSampleSize = (int) Math.min(0.0f, 0.0f);
        WeakReference weakReference = new WeakReference(BitmapFactory.decodeFile(str, options));
        if (weakReference.get() == null) {
            return null;
        }
        return Bitmap.createScaledBitmap((Bitmap) weakReference.get(), ((Bitmap) weakReference.get()).getWidth(), ((Bitmap) weakReference.get()).getHeight(), true);
    }

    public static byte[] mergeBitmap(String str, String str2) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str2);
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

    public static byte[] cropBitmap(byte[] bArr, int i, int i2) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, bitmapDecodeByteArray.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, (Paint) null);
        if (!bitmapDecodeByteArray.isRecycled()) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static void mergeHomeworkBitmap(byte[] bArr, byte[] bArr2, int i, int i2, int i3, String str, Handler handler) {
        Bitmap bitmapCreateBitmap;
        if (bArr == null) {
            if (bArr2 != null) {
                FileUtil.saveByteToFile(bArr2, ContentParser.getAnswerCardItemThrumbName(i3, str));
            }
        } else if (bArr2 == null) {
            if (bArr != null) {
                FileUtil.saveByteToFile(bArr, ContentParser.getAnswerItemCorrectThrumbName(i3, str));
            }
        } else if (bArr != null && bArr2 != null) {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
            boolean z = bitmapDecodeByteArray2.getWidth() + i > bitmapDecodeByteArray.getWidth();
            boolean z2 = bitmapDecodeByteArray2.getHeight() + i2 > bitmapDecodeByteArray.getHeight();
            if (z && z2) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray2.getWidth() + i, bitmapDecodeByteArray2.getHeight() + i2, bitmapDecodeByteArray.getConfig());
            } else if (z) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray2.getWidth() + i, bitmapDecodeByteArray.getHeight(), bitmapDecodeByteArray.getConfig());
            } else if (z2) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray2.getHeight() + i2, bitmapDecodeByteArray.getConfig());
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), bitmapDecodeByteArray.getConfig());
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawBitmap(bitmapDecodeByteArray, new Matrix(), null);
            canvas.drawBitmap(bitmapDecodeByteArray2, i, i2, (Paint) null);
            if (!bitmapDecodeByteArray.isRecycled()) {
                bitmapDecodeByteArray.recycle();
            }
            if (!bitmapDecodeByteArray2.isRecycled()) {
                bitmapDecodeByteArray2.recycle();
            }
            FileUtil.saveByteToFile(bitmapToBytes(bitmapCreateBitmap), ContentParser.getAnswerItemCombineThrumbName(i3, str));
        }
        handler.sendEmptyMessage(3);
    }

    public static byte[] mergeHomeworkBitmap(String str, String str2, int i, int i2) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), bitmapDecodeFile.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapDecodeFile, new Matrix(), null);
        canvas.drawBitmap(bitmapDecodeFile2, i, i2, (Paint) null);
        if (bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        if (bitmapDecodeFile2.isRecycled()) {
            bitmapDecodeFile2.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static byte[] cropLocusThrumb(String str, int i, int i2, int i3, int i4) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, bitmapDecodeFile.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeFile, i3, i4, (Paint) null);
        if (!bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        return bitmapToBytes(bitmapCreateBitmap);
    }

    public static Bitmap getFitSampleBitmap(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = getFitInSampleSize(i, i2, options);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static int getFitInSampleSize(int i, int i2, BitmapFactory.Options options) {
        if (options.outWidth > i || options.outHeight > i2) {
            return Math.min(Math.round(options.outWidth / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }

    public static byte[] compressBitmap(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static int get_DEF_PHOTO_WIDTH() {
        return _DEF_PHOTO_WIDTH;
    }

    public static void set_DEF_PHOTO_WIDTH(int i) {
        _DEF_PHOTO_WIDTH = i;
    }

    public static int get_DEF_PHOTO_HEIGHT() {
        return _DEF_PHOTO_HEIGHT;
    }

    public static void set_DEF_PHOTO_HEIGHT(int i) {
        _DEF_PHOTO_HEIGHT = i;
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

    public static void setImageLayer(ImageView imageView) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static void rebackImageLayer(ImageView imageView) {
        imageView.clearColorFilter();
    }

    public static Bitmap getPictureThrumb(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.outWidth = i;
        options.outHeight = i2;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static int getBitmapWidth(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options).getWidth();
    }

    public static int getBitmapHeight(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options).getHeight();
    }

    public static byte[] scaleBitmapToSend(String str) {
        File file = new File(str);
        int length = (int) (file.length() / 1024);
        Log.d(PaddleActivity.TAG, "photo knumber is " + length + "k");
        if (length > 500) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = (50000 / length) - 5;
            Log.d(PaddleActivity.TAG, "quality is " + i);
            bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        return FileUtil.getBytesFromFile(file);
    }
}
