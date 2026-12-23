package com.tianshaokai.mathkeyboard.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.Base64;
import com.tianshaokai.mathkeyboard.adapter.LineAnswer;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapUtil {

    public interface BitmapCallback {
        void onError(String errMsg);

        void onLoadBitmap(Bitmap bitmap);
    }

    public interface LineAnswerCallback {
        void onMakeLineAnswerAchieve(String file);
    }

    public static void asyncLoadBitmap(Context context, final String filePath, final BitmapCallback callback) {
        asyncLoadBitmap(filePath, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context), false, callback);
    }

    public static void asyncLoadBitmap(Context context, final String filePath, boolean hdMode, final BitmapCallback callback) {
        asyncLoadBitmap(filePath, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context), hdMode, callback);
    }

    public static void asyncLoadBitmap(final String filePath, final int reqWidth, final int reqHeight, final boolean hdMode, final BitmapCallback callback) {
        Flowable.create(new FlowableOnSubscribe<Bitmap>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.3
            public void subscribe(FlowableEmitter<Bitmap> bitmap) throws Exception {
                bitmap.onNext(BitmapUtil.loadBitmap(filePath, reqWidth, reqHeight, hdMode));
            }
        }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Bitmap>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.1
            public void accept(Bitmap bitmap) throws Exception {
                BitmapCallback bitmapCallback = callback;
                if (bitmapCallback != null) {
                    bitmapCallback.onLoadBitmap(bitmap);
                }
            }
        }, new Consumer<Throwable>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.2
            public void accept(Throwable e) throws Exception {
                BitmapCallback bitmapCallback = callback;
                if (bitmapCallback != null) {
                    bitmapCallback.onError(e.getMessage());
                }
            }
        });
    }

    public static void asyncLoadBitmap(Context context, int res, final BitmapCallback callback) {
        asyncLoadBitmap(context, res, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context), callback);
    }

    public static void asyncLoadBitmap(final Context context, final int res, final int reqWidth, final int reqHeight, final BitmapCallback callback) {
        Flowable.create(new FlowableOnSubscribe<Bitmap>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.6
            public void subscribe(FlowableEmitter<Bitmap> bitmap) throws Exception {
                bitmap.onNext(BitmapUtil.loadBitmap(context, res, reqWidth, reqHeight));
            }
        }, BackpressureStrategy.BUFFER).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Bitmap>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.4
            public void accept(Bitmap bitmap) throws Exception {
                BitmapCallback bitmapCallback = callback;
                if (bitmapCallback != null) {
                    bitmapCallback.onLoadBitmap(bitmap);
                }
            }
        }, new Consumer<Throwable>() { // from class: com.tianshaokai.mathkeyboard.utils.BitmapUtil.5
            public void accept(Throwable e) throws Exception {
                BitmapCallback bitmapCallback = callback;
                if (bitmapCallback != null) {
                    bitmapCallback.onError(e.getMessage());
                }
            }
        });
    }

    public static Bitmap loadBitmap(Context context, String filePath) {
        return loadBitmap(filePath, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context), false);
    }

    public static Bitmap loadBitmap(Context context, String filePath, boolean hdMode) {
        return loadBitmap(filePath, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context), hdMode);
    }

    public static Bitmap loadBitmap(String filePath, int reqWidth, int reqHeight, boolean hdMode) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (hdMode) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        } else {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        if (filePath.matches("data:image.*base64.*")) {
            byte[] bArrDecode = Base64.decode(filePath.replaceAll("data:image.*base64", ""), 0);
            BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
        }
        BitmapFactory.decodeFile(filePath, options);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(filePath, options);
    }

    public static Bitmap loadBitmap(Context context, int res) {
        return loadBitmap(context, res, DisplayUtils.getScreenWidth(context), DisplayUtils.getScreenHeight(context));
    }

    public static Bitmap loadBitmap(Context context, int res, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        BitmapFactory.decodeResource(context.getResources(), res, options);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(context.getResources(), res, options);
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i = options.outHeight;
        int i2 = options.outWidth;
        if (i <= reqHeight && i2 <= reqWidth) {
            return 1;
        }
        int iRound = Math.round(i / reqHeight);
        int iRound2 = Math.round(i2 / reqWidth);
        return iRound > iRound2 ? iRound : iRound2;
    }

    public static Bitmap scaleImage(Bitmap resource, int reqWidth, int reqHeight) {
        return scaleImage(resource, reqWidth, reqHeight, -1.0f, true);
    }

    public static Bitmap scaleImage(Bitmap resource, int reqWidth, int reqHeight, boolean isRecycleSrc) {
        return scaleImage(resource, reqWidth, reqHeight, -1.0f, isRecycleSrc);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    public static Bitmap scaleImage(Bitmap resource, int reqWidth, int reqHeight, float maxScale, boolean isRecycleSrc) {
        float f;
        float f2;
        Bitmap bitmapCreateBitmap;
        if (resource == null || resource.isRecycled()) {
            return null;
        }
        int width = resource.getWidth();
        int height = resource.getHeight();
        float fMin = 1.0f;
        if (width <= reqWidth || height > reqHeight) {
            if (height > reqHeight && width <= reqWidth) {
                f = reqHeight * 1.0f;
                f2 = height;
            } else if (height > reqHeight && width > reqWidth) {
                fMin = Math.min((reqHeight * 1.0f) / height, (reqWidth * 1.0f) / width);
            } else if (height < reqHeight && width < reqWidth) {
                fMin = Math.min((reqHeight * 1.0f) / height, (reqWidth * 1.0f) / width);
            }
            if (maxScale != -1.0f || fMin <= maxScale) {
                maxScale = fMin;
            }
            Matrix matrix = new Matrix();
            matrix.postScale(maxScale, maxScale);
            bitmapCreateBitmap = Bitmap.createBitmap(resource, 0, 0, width, height, matrix, true);
            if (bitmapCreateBitmap.equals(resource) && isRecycleSrc) {
                resource.recycle();
            }
            return bitmapCreateBitmap;
        }
        f = reqWidth * 1.0f;
        f2 = width;
        fMin = f / f2;
        if (maxScale != -1.0f) {
            maxScale = fMin;
        } else {
            maxScale = fMin;
        }
        Matrix matrix2 = new Matrix();
        matrix2.postScale(maxScale, maxScale);
        bitmapCreateBitmap = Bitmap.createBitmap(resource, 0, 0, width, height, matrix2, true);
        if (bitmapCreateBitmap.equals(resource)) {
            return bitmapCreateBitmap;
        }
        resource.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap rotateBitmap(Bitmap srcBitmap, float degrees) {
        if (srcBitmap == null || srcBitmap.isRecycled()) {
            return null;
        }
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postRotate(degrees, width / 2, height / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(srcBitmap, 0, 0, width, height, matrix, false);
        if (bitmapCreateBitmap.equals(srcBitmap)) {
            return bitmapCreateBitmap;
        }
        srcBitmap.recycle();
        return bitmapCreateBitmap;
    }

    public static Bitmap drawBgBitmap(int color, Bitmap originBitmap) {
        Paint paint = new Paint();
        paint.setColor(color);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originBitmap.getWidth(), originBitmap.getHeight(), originBitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRect(0.0f, 0.0f, originBitmap.getWidth(), originBitmap.getHeight(), paint);
        canvas.drawBitmap(originBitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static void saveBitmap(String path, Bitmap bitmap) {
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

    public static String makeLineAnswerBitmap(String md5, List<LineAnswer> lineAnswers) {
        if (lineAnswers.size() != 0) {
            int size = lineAnswers.size();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            int width = 0;
            int height = 0;
            for (int i = 0; i < size; i++) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(lineAnswers.get(i).getThrumbPath(), options);
                if (bitmapDecodeFile == null) {
                    return "";
                }
                if (width < bitmapDecodeFile.getWidth()) {
                    width = bitmapDecodeFile.getWidth();
                }
                height += bitmapDecodeFile.getHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, BitmapFactory.decodeFile(lineAnswers.get(0).getThrumbPath()).getConfig());
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int height2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(lineAnswers.get(i2).getThrumbPath());
                canvas.drawBitmap(bitmapDecodeFile2, 0.0f, height2, (Paint) null);
                height2 += bitmapDecodeFile2.getHeight();
                if (bitmapDecodeFile2 != null && !bitmapDecodeFile2.isRecycled()) {
                    bitmapDecodeFile2.recycle();
                }
            }
            saveBitmap("/sdcard/mohen/practice/" + md5, bitmapCreateBitmap);
        }
        return "/sdcard/mohen/practice/" + md5;
    }

    public static void makeLineAnswerBitmap(String md5, List<LineAnswer> lineAnswers, LineAnswerCallback mCallback) {
        if (lineAnswers.size() != 0) {
            int size = lineAnswers.size();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            int width = 0;
            int height = 0;
            for (int i = 0; i < size; i++) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(lineAnswers.get(i).getThrumbPath(), options);
                if (bitmapDecodeFile == null && mCallback != null) {
                    mCallback.onMakeLineAnswerAchieve("");
                }
                if (width < bitmapDecodeFile.getWidth()) {
                    width = bitmapDecodeFile.getWidth();
                }
                height += bitmapDecodeFile.getHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, BitmapFactory.decodeFile(lineAnswers.get(0).getThrumbPath()).getConfig());
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            int height2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(lineAnswers.get(i2).getThrumbPath());
                canvas.drawBitmap(bitmapDecodeFile2, 0.0f, height2, (Paint) null);
                height2 += bitmapDecodeFile2.getHeight();
                if (bitmapDecodeFile2 != null && !bitmapDecodeFile2.isRecycled()) {
                    bitmapDecodeFile2.recycle();
                }
            }
            saveBitmap("/sdcard/mohen/practice/" + md5, bitmapCreateBitmap);
        }
        if (mCallback != null) {
            mCallback.onMakeLineAnswerAchieve("/sdcard/mohen/practice/" + md5);
        }
    }
}
