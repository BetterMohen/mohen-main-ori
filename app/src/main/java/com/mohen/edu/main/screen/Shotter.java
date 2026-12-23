package com.mohen.edu.main.screen;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.view.AnswerRectInputView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Shotter {
    private ImageReader mImageReader;
    private MediaProjection mMediaProjection;
    private OnShotListener mOnShotListener;
    private final SoftReference<Context> mRefContext;
    private VirtualDisplay mVirtualDisplay;
    private String mLocalUrl = "";
    int i = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.screen.Shotter.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Log.d("johnson", Thread.currentThread().getName() + "handler will execute capture");
                Shotter.this.executeCapture();
                Shotter.this.i++;
                if (Shotter.this.i != 10) {
                    Shotter.this.mHandler.sendEmptyMessageDelayed(0, 700L);
                }
            }
        }
    };

    public interface OnShotListener {
        void onFinish(String str);
    }

    public Shotter(Context context, Intent intent) {
        this.mRefContext = new SoftReference<>(context);
        if (Build.VERSION.SDK_INT >= 21) {
            this.mMediaProjection = getMediaProjectionManager().getMediaProjection(-1, intent);
            this.mImageReader = ImageReader.newInstance(1920, AnswerRectInputView._MAX_HEIGHT_XKP, 1, 1);
        }
    }

    private void virtualDisplay() {
        this.mVirtualDisplay = this.mMediaProjection.createVirtualDisplay("screen-mirror", getScreenWidth(), getScreenHeight(), Resources.getSystem().getDisplayMetrics().densityDpi, 16, this.mImageReader.getSurface(), null, null);
        Log.d("johnson", Thread.currentThread().getName() + "virtualDisplay mVirtualDisplay is " + this.mVirtualDisplay);
    }

    public void startScreenShot(OnShotListener onShotListener, String str) {
        this.mLocalUrl = str;
        startScreenShot(onShotListener);
    }

    public void startScreenShot(OnShotListener onShotListener) {
        this.mOnShotListener = onShotListener;
        if (Build.VERSION.SDK_INT >= 21) {
            this.mHandler.sendEmptyMessage(0);
        }
    }

    public void startOneScreenShot(OnShotListener onShotListener) {
        this.mOnShotListener = onShotListener;
        executeCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeCapture() {
        virtualDisplay();
        new Thread(new ExecuteRunnable(this.mImageReader.acquireLatestImage())).start();
    }

    public class SaveTask extends AsyncTask<Image, Void, Bitmap> {
        public SaveTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Bitmap doInBackground(Image... imageArr) {
            File file;
            Log.d("johnson", Thread.currentThread().getName() + "SaveTask doInBackground params is " + imageArr + ",params.length is " + imageArr.length + ",params[0] is " + imageArr[0]);
            if (imageArr != null && imageArr.length >= 1 && imageArr[0] != null) {
                Image image = imageArr[0];
                int width = image.getWidth();
                int height = image.getHeight();
                Image.Plane[] planes = image.getPlanes();
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((planes[0].getRowStride() - (pixelStride * width)) / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width, height);
                image.close();
                if (bitmapCreateBitmap2 != null) {
                    try {
                        Shotter.this.mLocalUrl = Environment.getExternalStorageDirectory() + "/screenshort/" + System.currentTimeMillis() + PracticeHelper.FORMAT_ANSWER_INPUT;
                        file = new File(Shotter.this.mLocalUrl);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        bitmapCreateBitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                        file = null;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        file = null;
                    }
                } else {
                    file = null;
                }
                if (file != null) {
                    return bitmapCreateBitmap2;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            Log.d("johnson", Thread.currentThread().getName() + "SaveTask onPostExecute");
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            if (Shotter.this.mVirtualDisplay != null) {
                Log.d("johnson", Thread.currentThread().getName() + "virtual display release");
                Shotter.this.mVirtualDisplay.release();
            }
            if (Shotter.this.mOnShotListener != null) {
                Shotter.this.mOnShotListener.onFinish(Shotter.this.mLocalUrl);
            }
        }
    }

    public class ExecuteRunnable implements Runnable {
        private Image image;

        public ExecuteRunnable(Image image) {
            this.image = image;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapCreateBitmap;
            Image image = this.image;
            if (image != null) {
                int width = image.getWidth();
                int height = this.image.getHeight();
                Image.Plane[] planes = this.image.getPlanes();
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((planes[0].getRowStride() - (pixelStride * width)) / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap2.copyPixelsFromBuffer(buffer);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, width, height);
                this.image.close();
                if (bitmapCreateBitmap != null) {
                    try {
                        Shotter.this.mLocalUrl = Environment.getExternalStorageDirectory() + "/screenshort/" + System.currentTimeMillis() + PracticeHelper.FORMAT_ANSWER_INPUT;
                        File file = new File(Shotter.this.mLocalUrl);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            } else {
                bitmapCreateBitmap = null;
            }
            if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
            if (Shotter.this.mVirtualDisplay != null) {
                Log.d("johnson", Thread.currentThread().getName() + "virtual display release");
                Shotter.this.mVirtualDisplay.release();
            }
            if (Shotter.this.mOnShotListener != null) {
                Shotter.this.mOnShotListener.onFinish(Shotter.this.mLocalUrl);
            }
        }
    }

    private MediaProjectionManager getMediaProjectionManager() {
        return (MediaProjectionManager) getContext().getSystemService("media_projection");
    }

    private Context getContext() {
        return this.mRefContext.get();
    }

    private int getScreenWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    private int getScreenHeight() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }
}
