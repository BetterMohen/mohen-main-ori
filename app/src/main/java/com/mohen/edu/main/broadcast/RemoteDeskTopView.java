package com.mohen.edu.main.broadcast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.practice.view.AnswerRectInputView;

/* JADX INFO: loaded from: classes.dex */
public class RemoteDeskTopView extends SurfaceView implements SurfaceHolder.Callback {
    private SurfaceHolder Holder;
    Rect allRect;
    private Bitmap bitmap;
    int bitmapWidth;
    Canvas c;
    Canvas canvas;
    Rect chagneRect;
    private Bitmap changBitmap;
    private int[] colors;
    Rect dstRect;
    private int height;
    Rect outRect;
    Rect srcRect;
    private int width;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public RemoteDeskTopView(Context context) {
        super(context);
        this.srcRect = new Rect(0, 0, 0, 0);
        this.outRect = new Rect(0, 0, MoHenApplication.getWindowViewSize()[0], MoHenApplication.getWindowViewSize()[1]);
        this.allRect = new Rect(0, 0, MoHenApplication.getWindowViewSize()[0], MoHenApplication.getWindowViewSize()[1]);
        this.chagneRect = new Rect(0, 0, 16, 16);
        this.dstRect = new Rect(0, 0, 16, 16);
        this.bitmapWidth = 0;
        this.c = null;
        init(context);
    }

    public RemoteDeskTopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.srcRect = new Rect(0, 0, 0, 0);
        this.outRect = new Rect(0, 0, MoHenApplication.getWindowViewSize()[0], MoHenApplication.getWindowViewSize()[1]);
        this.allRect = new Rect(0, 0, MoHenApplication.getWindowViewSize()[0], MoHenApplication.getWindowViewSize()[1]);
        this.chagneRect = new Rect(0, 0, 16, 16);
        this.dstRect = new Rect(0, 0, 16, 16);
        this.bitmapWidth = 0;
        this.c = null;
        init(context);
    }

    private void init(Context context) {
        SurfaceHolder holder = getHolder();
        this.Holder = holder;
        holder.addCallback(this);
        this.width = MoHenApplication.getWindowScreenSize()[0];
        this.height = MoHenApplication.getWindowScreenSize()[1];
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void setImageDataBytes(int i, int i2, int i3, Bitmap bitmap, int i4) {
        Bitmap bitmapCreateBitmap;
        Canvas canvasLockCanvas = this.Holder.lockCanvas();
        if (i == 0) {
            if (this.colors == null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                this.colors = new int[width * height];
                this.bitmapWidth = width;
                this.srcRect.right = width;
                this.srcRect.bottom = height;
                this.outRect.left = (this.allRect.width() - this.srcRect.width()) / 2;
                Rect rect = this.outRect;
                rect.right = rect.left + this.srcRect.width();
                this.outRect.top = (this.allRect.height() - this.srcRect.height()) / 2;
                Rect rect2 = this.outRect;
                rect2.bottom = rect2.top + this.srcRect.height();
                if (this.outRect.top < this.allRect.top) {
                    this.outRect.top = this.allRect.top;
                }
                if (this.outRect.right > this.allRect.right) {
                    this.outRect.right = this.allRect.right;
                }
                if (this.outRect.left < this.allRect.left) {
                    this.outRect.left = this.allRect.left;
                }
                if (this.outRect.bottom > this.allRect.bottom) {
                    this.outRect.bottom = this.allRect.bottom;
                }
                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1920;
                    this.outRect.bottom = 1152;
                } else if (DevicesModel.getDeviceStyle() == 9) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = AnswerRectInputView._MAX_WIDTH_M5;
                    this.outRect.bottom = 1540;
                } else if (DevicesModel.getDeviceStyle() == 7) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1920;
                    this.outRect.bottom = MetaDo.META_SETPIXEL;
                } else if (DevicesModel.getDeviceStyle() == 8) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1920;
                    this.outRect.bottom = 1090;
                } else if (DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1920;
                    this.outRect.bottom = AnswerRectInputView._MAX_HEIGHT_XKP;
                } else if (DevicesModel.getDeviceStyle() == 16) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1839;
                    this.outRect.bottom = 1200;
                } else if (DevicesModel.getDeviceStyle() == 21) {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = 1837;
                    this.outRect.bottom = 1200;
                } else {
                    this.outRect.left = 0;
                    this.outRect.top = 0;
                    this.outRect.right = this.width;
                    this.outRect.bottom = this.height;
                }
            }
            Log.d("johnson", "ourRect right = " + this.outRect.right + ", bottom = " + this.outRect.bottom);
            int i5 = this.bitmapWidth;
            if (i5 > 0 && this.colors.length / i5 > 0 && i5 <= bitmap.getWidth() && this.colors.length / this.bitmapWidth <= bitmap.getHeight()) {
                int[] iArr = this.colors;
                int i6 = this.bitmapWidth;
                bitmap.getPixels(iArr, 0, i6, 0, 0, i6, iArr.length / i6);
                bitmap.recycle();
                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1920, 1152, Bitmap.Config.RGB_565);
                } else if (DevicesModel.getDeviceStyle() == 9) {
                    bitmapCreateBitmap = Bitmap.createBitmap(AnswerRectInputView._MAX_WIDTH_M5, 1540, Bitmap.Config.RGB_565);
                } else if (DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1920, MetaDo.META_SETPIXEL, Bitmap.Config.RGB_565);
                } else if (DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1920, AnswerRectInputView._MAX_HEIGHT_XKP, Bitmap.Config.RGB_565);
                } else if (DevicesModel.getDeviceStyle() == 16) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1839, 1200, Bitmap.Config.RGB_565);
                } else if (DevicesModel.getDeviceStyle() == 21) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1837, 1200, Bitmap.Config.RGB_565);
                } else if (Build.VERSION.SDK_INT == 25) {
                    bitmapCreateBitmap = Bitmap.createBitmap(1920, AnswerRectInputView._MAX_HEIGHT_XKP, Bitmap.Config.RGB_565);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.RGB_565);
                }
                int[] iArr2 = this.colors;
                int i7 = this.bitmapWidth;
                bitmapCreateBitmap.setPixels(iArr2, 0, i7, 0, 0, i7, iArr2.length / i7);
                if (canvasLockCanvas != null) {
                    if (ProtectedEyesUtils.getUIMode() == 1) {
                        canvasLockCanvas.drawBitmap(BitmapUtil.convert2Gray(bitmapCreateBitmap), this.srcRect, this.outRect, (Paint) null);
                    } else {
                        canvasLockCanvas.drawBitmap(bitmapCreateBitmap, this.srcRect, this.outRect, (Paint) null);
                    }
                }
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
            }
        }
        try {
            this.Holder.unlockCanvasAndPost(canvasLockCanvas);
        } catch (Exception unused) {
        }
    }

    private void setSaveBitmap() {
        System.out.println(getBackground());
    }
}
