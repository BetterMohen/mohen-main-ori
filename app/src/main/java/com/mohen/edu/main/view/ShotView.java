package com.mohen.edu.main.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.ScreenOnlyShowLandScapeActivity;
import com.mohen.edu.main.ScreenOnlyShowPortraitActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.error.note.CaptureNoteActivity;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.Calc;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IDUtils;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ShotView extends SurfaceView implements View.OnClickListener, SurfaceHolder.Callback, Runnable {
    private static final int RAD = 5;
    private Bitmap bitmap;
    private Canvas canvas;
    private int drawState;
    private Point endPoint;
    private int index;
    private boolean isRunning;
    private Context mContext;
    private Paint paint;
    private Path path;
    private Point[] points;
    private PopupWindow popupWindow;
    private Rect rect;
    private Bitmap saveBitmap;
    private SurfaceHolder sh;
    private Point startPoint;
    private String userKey;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    public void setIsRunning(boolean z) {
        this.isRunning = z;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public ShotView(Context context) {
        super(context);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[8];
        this.drawState = 0;
        this.index = -1;
        this.mContext = context;
        init();
    }

    public ShotView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[8];
        this.drawState = 0;
        this.index = -1;
        this.mContext = context;
        init();
    }

    private void init() {
        this.paint = new Paint();
        SurfaceHolder holder = getHolder();
        this.sh = holder;
        holder.addCallback(this);
        this.rect = new Rect();
        this.startPoint = new Point();
        this.endPoint = new Point();
        this.path = new Path();
        setFocusable(true);
    }

    private void initPopupWindow() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.popwindow_confirm, (ViewGroup) null);
        viewInflate.findViewById(R.id.iv_shot_back).setOnClickListener(this);
        viewInflate.findViewById(R.id.iv_shot_cancel).setOnClickListener(this);
        viewInflate.findViewById(R.id.iv_shot_ok).setOnClickListener(this);
        viewInflate.findViewById(R.id.iv_shot_gallery).setOnClickListener(this);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
        this.popupWindow = popupWindow;
        popupWindow.setOutsideTouchable(true);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        new Thread(this).start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.isRunning = false;
        try {
            Thread.sleep(300L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iMax;
        int i;
        int iMax2;
        int action = motionEvent.getAction();
        if (action == 0) {
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            int iCheckDownpoint = checkDownpoint(point);
            this.index = iCheckDownpoint;
            if (this.drawState != 1 || iCheckDownpoint == -1) {
                this.startPoint = point;
            } else if (iCheckDownpoint == 0 || iCheckDownpoint == 2 || iCheckDownpoint == 5 || iCheckDownpoint == 7) {
                this.startPoint = this.points[7 - iCheckDownpoint];
            } else if (iCheckDownpoint == 1 || iCheckDownpoint == 3 || iCheckDownpoint == 4 || iCheckDownpoint == 6) {
                this.drawState = 2;
            } else if (iCheckDownpoint == 8) {
                this.drawState = 3;
                this.startPoint = point;
            }
            this.path.moveTo(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            this.drawState = 1;
            PopupWindow popupWindow = this.popupWindow;
            if (popupWindow != null) {
                if (popupWindow.isShowing()) {
                    this.popupWindow.dismiss();
                }
                this.popupWindow = null;
            }
            initPopupWindow();
            this.popupWindow.showAtLocation(this, 51, this.rect.right, this.rect.bottom);
        } else if (action == 2) {
            this.path.lineTo(motionEvent.getX(), motionEvent.getY());
            this.endPoint.x = (int) motionEvent.getX();
            this.endPoint.y = ((int) motionEvent.getY()) - 50;
            int iMin = 0;
            if (this.endPoint.y < 0) {
                this.endPoint.y = 0;
            }
            int i2 = this.drawState;
            if (i2 == 0 || i2 == 1) {
                this.rect.set(Math.min(this.startPoint.x, this.endPoint.x), Math.min(this.startPoint.y, this.endPoint.y), Math.max(this.startPoint.x, this.endPoint.x), Math.max(this.startPoint.y, this.endPoint.y));
            } else if (i2 == 2) {
                int i3 = this.index;
                if (i3 == 1 || i3 == 6) {
                    iMin = this.points[i3 - 1].y >= 0 ? this.points[this.index - 1].y : 0;
                    iMax = this.points[this.index + 1].y;
                    i = iMin;
                    iMin = Math.min(this.points[7 - this.index].x, this.endPoint.x);
                    iMax2 = Math.max(this.points[7 - this.index].x, this.endPoint.x);
                } else if (i3 == 3 || i3 == 4) {
                    int i4 = this.points[i3 - 2].x;
                    iMax2 = this.points[this.index + 2].x;
                    iMin = Math.min(this.points[7 - this.index].y, this.endPoint.y) >= 0 ? Math.min(this.points[7 - this.index].y, this.endPoint.y) : 0;
                    iMax = Math.max(this.points[7 - this.index].y, this.endPoint.y);
                    int i5 = iMin;
                    iMin = i4;
                    i = i5;
                } else {
                    i = 0;
                    iMax2 = 0;
                    iMax = 0;
                }
                this.rect.set(iMin, i, iMax2, iMax);
            } else if (i2 == 3) {
                int i6 = this.endPoint.x - this.startPoint.x;
                int i7 = this.endPoint.y - this.startPoint.y;
                if (this.rect.left > 0 && this.rect.right < getWidth() && this.rect.top > 0 && this.rect.bottom < getHeight()) {
                    if (this.rect.left + i6 > 0 && this.rect.right + i6 < getWidth() && this.rect.top + i7 > 0 && this.rect.bottom + i7 < getHeight()) {
                        this.rect.offset(i6, i7);
                        this.startPoint.x = this.endPoint.x;
                        this.startPoint.y = this.endPoint.y;
                        System.out.println(this.rect);
                    }
                } else {
                    System.out.println(this.rect);
                }
            }
        }
        return true;
    }

    private int checkDownpoint(Point point) {
        int i = 0;
        this.points[0] = new Point(this.rect.left, this.rect.top);
        this.points[1] = new Point(this.rect.left, (this.rect.top + this.rect.bottom) / 2);
        this.points[2] = new Point(this.rect.left, this.rect.bottom);
        this.points[3] = new Point((this.rect.left + this.rect.right) / 2, this.rect.top);
        this.points[4] = new Point((this.rect.left + this.rect.right) / 2, this.rect.bottom);
        this.points[5] = new Point(this.rect.right, this.rect.top);
        this.points[6] = new Point(this.rect.right, (this.rect.top + this.rect.bottom) / 2);
        this.points[7] = new Point(this.rect.right, this.rect.bottom);
        while (true) {
            Point[] pointArr = this.points;
            if (i >= pointArr.length) {
                return (point.x <= this.rect.left || point.x >= this.rect.right || point.y <= this.rect.top || point.y >= this.rect.bottom) ? -1 : 8;
            }
            if (Calc.getPointDis(pointArr[i], point) < 15) {
                return i;
            }
            i++;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.isRunning) {
            drawView();
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void drawView() {
        Canvas canvas;
        try {
            try {
                SurfaceHolder surfaceHolder = this.sh;
                if (surfaceHolder != null) {
                    Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
                    this.canvas = canvasLockCanvas;
                    canvasLockCanvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                    this.canvas.drawBitmap(this.bitmap, 0.0f, 0.0f, (Paint) null);
                    this.paint.setStyle(Paint.Style.STROKE);
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.paint.setColor(-16776961);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.paint.setColor(Color.parseColor("#8f8f8f"));
                    }
                    this.paint.setStrokeWidth(2.0f);
                    this.canvas.drawRect(this.rect, this.paint);
                    this.paint.setStyle(Paint.Style.FILL);
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.paint.setColor(-16711936);
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.paint.setColor(Color.parseColor("#444444"));
                    }
                    this.canvas.drawCircle(this.rect.left, this.rect.top, 5.0f, this.paint);
                    this.canvas.drawCircle(this.rect.left, (this.rect.top + this.rect.bottom) / 2, 5.0f, this.paint);
                    this.canvas.drawCircle(this.rect.left, this.rect.bottom, 5.0f, this.paint);
                    this.canvas.drawCircle((this.rect.left + this.rect.right) / 2, this.rect.top, 5.0f, this.paint);
                    this.canvas.drawCircle((this.rect.left + this.rect.right) / 2, this.rect.bottom, 5.0f, this.paint);
                    this.canvas.drawCircle(this.rect.right, this.rect.top, 5.0f, this.paint);
                    this.canvas.drawCircle(this.rect.right, (this.rect.top + this.rect.bottom) / 2, 5.0f, this.paint);
                    this.canvas.drawCircle(this.rect.right, this.rect.bottom, 5.0f, this.paint);
                }
                canvas = this.canvas;
                if (canvas == null) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                canvas = this.canvas;
                if (canvas == null) {
                    return;
                }
            }
            this.sh.unlockCanvasAndPost(canvas);
        } catch (Throwable th) {
            Canvas canvas2 = this.canvas;
            if (canvas2 != null) {
                this.sh.unlockCanvasAndPost(canvas2);
            }
            throw th;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.isRunning = false;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_shot_back /* 2131231485 */:
                try {
                    ((ScreenOnlyShowLandScapeActivity) getContext()).finish();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    try {
                        ((ScreenOnlyShowPortraitActivity) getContext()).finish();
                        return;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                break;
            case R.id.iv_shot_cancel /* 2131231486 */:
                this.rect.setEmpty();
                invalidate();
                PopupWindow popupWindow = this.popupWindow;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    this.popupWindow = null;
                }
                break;
            case R.id.iv_shot_gallery /* 2131231487 */:
                if (this.rect.width() > 0 && this.rect.height() > 0) {
                    Bitmap bitmap = this.bitmap;
                    if (bitmap == null || bitmap.getWidth() == 0 || this.bitmap.getHeight() == 0) {
                        MoHenApplication.moHenSelf.showToast("截屏出现异常，请重新操作");
                        ((BaseActivity) this.mContext).finish();
                    } else {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.bitmap, this.rect.left, this.rect.top, this.rect.width(), this.rect.height());
                        this.saveBitmap = bitmapCreateBitmap;
                        FileUtil.saveByteToFile(BitmapUtil.bitmapToBytes(bitmapCreateBitmap), Configure.PHOTO_GALLERY_METE + "/" + IDUtils.getSixteenId());
                        MoHenApplication.moHenSelf.showToast("保存图片成功");
                        ((BaseActivity) this.mContext).finish();
                    }
                } else {
                    MoHenApplication.moHenSelf.showToast("截取区域不能为空");
                    ((BaseActivity) this.mContext).finish();
                }
                break;
            case R.id.iv_shot_ok /* 2131231488 */:
                if (this.rect.width() > 0 && this.rect.height() > 0) {
                    Bitmap bitmap2 = this.bitmap;
                    if (bitmap2 == null || bitmap2.getWidth() == 0 || this.bitmap.getHeight() == 0) {
                        MoHenApplication.moHenSelf.showToast("截屏出现异常，请重新操作");
                    } else {
                        this.saveBitmap = Bitmap.createBitmap(this.bitmap, this.rect.left, this.rect.top, this.rect.width(), this.rect.height());
                        switchToCaptureNote();
                    }
                } else {
                    MoHenApplication.moHenSelf.showToast("截取区域不能为空");
                }
                break;
        }
    }

    public String getUserKey() {
        return this.userKey;
    }

    public void setUserKey(String str) {
        this.userKey = str;
    }

    private void switchToCaptureNote() {
        String randomUUID = Configure.getRandomUUID();
        FileUtil.saveByteToFile(BitmapUtil.bitmapToBytes(this.saveBitmap), ContentParser.getCaptureNoteBackground(randomUUID));
        Intent intent = new Intent(this.mContext, (Class<?>) CaptureNoteActivity.class);
        intent.putExtra("position", "-1");
        intent.putExtra("type", 1);
        intent.putExtra("uuid", randomUUID);
        this.mContext.startActivity(intent);
        ((BaseActivity) this.mContext).finish();
    }
}
