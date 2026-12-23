package com.google.zxing.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class BitmapUtil {
    public static Bitmap decodeUri(Context context, Uri uri, int maxWidth, int maxHeight) throws Throwable {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        readBitmapScale(context, uri, options);
        for (int i2 = 0; i2 < Integer.MAX_VALUE && ((options.outWidth / i > maxWidth && options.outWidth / i > ((double) maxWidth) * 1.4d) || (options.outHeight / i > maxHeight && options.outHeight / i > ((double) maxHeight) * 1.4d)); i2++) {
            i++;
        }
        options.inSampleSize = i;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        try {
            return readBitmapData(context, uri, options);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static void readBitmapScale(Context context, Uri uri, BitmapFactory.Options options) throws Throwable {
        StringBuilder sb;
        if (uri == null) {
            return;
        }
        String scheme = uri.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                e = e;
                                sb = new StringBuilder();
                                Log.e("readBitmapScale", sb.append("Unable to close content: ").append(uri).toString(), e);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        inputStream = inputStreamOpenInputStream;
                        Log.w("readBitmapScale", "Unable to open content: " + uri, e);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                sb = new StringBuilder();
                                Log.e("readBitmapScale", sb.append("Unable to close content: ").append(uri).toString(), e);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpenInputStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e4) {
                                Log.e("readBitmapScale", "Unable to close content: " + uri, e4);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } else if ("android.resource".equals(scheme)) {
            Log.e("readBitmapScale", "Unable to close content: " + uri);
        } else {
            Log.e("readBitmapScale", "Unable to close content: " + uri);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static Bitmap readBitmapData(Context context, Uri uri, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                Log.e("readBitmapData", "Unable to close content: " + uri, e);
                            }
                        }
                        return bitmapDecodeStream;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpenInputStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e2) {
                                Log.e("readBitmapData", "Unable to close content: " + uri, e2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    Log.e("readBitmapData", "Unable to open content: " + uri, e);
                    if (inputStreamOpenInputStream == null) {
                        return null;
                    }
                    try {
                        inputStreamOpenInputStream.close();
                        return null;
                    } catch (IOException e4) {
                        Log.e("readBitmapData", "Unable to close content: " + uri, e4);
                        return null;
                    }
                }
            } catch (Exception e5) {
                e = e5;
                inputStreamOpenInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } else {
            if ("android.resource".equals(scheme)) {
                Log.e("readBitmapData", "Unable to close content: " + uri);
                return null;
            }
            Log.e("readBitmapData", "Unable to close content: " + uri);
            return null;
        }
    }
}
