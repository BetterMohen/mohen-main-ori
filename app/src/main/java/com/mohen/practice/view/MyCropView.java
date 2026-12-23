package com.mohen.practice.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.mohen.practice.MyApplication;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.BitmapUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MyCropView extends SurfaceView implements View.OnClickListener, SurfaceHolder.Callback, Runnable {
    private static final int RAD = 5;
    private boolean allowCapture;
    private Bitmap bitmap;
    private int bitmapOffsetX;
    private int bitmapOffsetY;
    private int bitmapViewHeight;
    private int bitmapViewWidth;
    private Canvas canvas;
    private List<Rect> cropList;
    private int drawState;
    private Point endPoint;
    private int index;
    private boolean isRunning;
    private CropImageCallback mCallback;
    private Context mContext;
    private int maxHeight;
    private int maxWidth;
    private boolean newRect;
    private Paint paint;
    private Path path;
    private Point[] points;
    private int radius;
    private Rect rect;
    private SurfaceHolder sh;
    private Point startPoint;

    public interface CropImageCallback {
        void cropAchieve();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    public void setIsRunning(boolean b) {
        this.isRunning = b;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
        Log.d("johnson", "bitmap width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight());
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public void setSize(int maxWidth, int maxHeight) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        Log.d("johnson", "setSize maxWidth = " + maxWidth + ", maxHeight = " + maxHeight);
    }

    public MyCropView(Context context) {
        super(context);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[8];
        this.cropList = new ArrayList();
        this.drawState = 0;
        this.index = -1;
        this.newRect = true;
        this.radius = 10;
        this.allowCapture = false;
        this.mContext = context;
        init();
    }

    public MyCropView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[8];
        this.cropList = new ArrayList();
        this.drawState = 0;
        this.index = -1;
        this.newRect = true;
        this.radius = 10;
        this.allowCapture = false;
        this.mContext = context;
        init();
    }

    public void setCropList(List<RectF> rects) {
        Log.d("johnson", "cropList maxWidth = " + this.maxWidth + ", width = " + this.bitmap.getWidth());
        float bitmapViewWidth = getBitmapViewWidth() / this.bitmap.getWidth();
        float bitmapViewHeight = getBitmapViewHeight() / this.bitmap.getHeight();
        for (int i = 0; i < rects.size(); i++) {
            Rect rect = new Rect();
            rect.set(((int) (rects.get(i).left * bitmapViewWidth)) + getBitmapOffsetX(), (int) ((rects.get(i).top * bitmapViewHeight) + getBitmapOffsetY()), ((int) (rects.get(i).right * bitmapViewWidth)) + getBitmapOffsetX(), (int) ((rects.get(i).bottom * bitmapViewHeight) + getBitmapOffsetY()));
            Log.d("johnson", "source rect left = " + rects.get(i).left + ", top = " + rects.get(i).top + ", right = " + rects.get(i).right + ", bottom = " + rects.get(i).bottom);
            Log.d("johnson", "new rect left = " + rect.left + ", top = " + rect.top + ", right = " + rect.right + ", bottom = " + rect.bottom);
            this.cropList.add(rect);
        }
    }

    private void init() {
        this.cropList.clear();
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

    public void setCropImageCallback(CropImageCallback mCallback) {
        this.mCallback = mCallback;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        new Thread(this).start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        this.isRunning = false;
        try {
            Thread.sleep(300L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int iMax;
        int i;
        int iMax2;
        int iMin = 0;
        if (!this.allowCapture) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            Log.d("johnson", "action down");
            Point point = new Point((int) event.getX(), (int) event.getY());
            LocationPoint locationPointCheckDownpoint = checkDownpoint(point);
            int key = locationPointCheckDownpoint.getKey();
            this.index = key;
            if (key == -100) {
                this.cropList.remove(locationPointCheckDownpoint.getIndex());
                return true;
            }
            if (this.drawState != 1 || key == -1) {
                this.startPoint = point;
            } else if (key == 0 || key == 2 || key == 5 || key == 7) {
                this.startPoint = this.points[7 - key];
            } else if (key == 1 || key == 3 || key == 4 || key == 6) {
                this.drawState = 2;
            } else if (key == 8) {
                this.drawState = 3;
                this.startPoint = point;
            }
            this.path.moveTo(event.getX(), event.getY());
        } else if (action != 1) {
            if (action == 2) {
                Log.d("johnson", "action move");
                if (this.index != -100) {
                    this.path.lineTo(event.getX(), event.getY());
                    this.endPoint.x = (int) event.getX();
                    this.endPoint.y = ((int) event.getY()) - 50;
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
            }
        } else if (this.index != -100) {
            this.path.reset();
            this.drawState = 1;
            if (this.newRect) {
                this.cropList.add(this.rect);
            }
            restore();
        }
        return true;
    }

    private LocationPoint checkDownpoint(Point downPoint) {
        for (int i = 0; i < this.cropList.size(); i++) {
            Rect rect = this.cropList.get(i);
            if (((int) Math.sqrt(Math.pow((rect.right - this.radius) - downPoint.x, 2.0d) + Math.pow((rect.top + this.radius) - downPoint.y, 2.0d))) < this.radius) {
                Log.d("johnson", "yes, you hit delete icon");
                return new LocationPoint(-100, i);
            }
            Rect rect2 = this.cropList.get(i);
            this.points[0] = new Point(rect2.left, rect2.top);
            this.points[1] = new Point(rect2.left, (rect2.top + rect2.bottom) / 2);
            this.points[2] = new Point(rect2.left, rect2.bottom);
            this.points[3] = new Point((rect2.left + rect2.right) / 2, rect2.top);
            this.points[4] = new Point((rect2.left + rect2.right) / 2, rect2.bottom);
            this.points[5] = new Point(rect2.right, rect2.top);
            this.points[6] = new Point(rect2.right, (rect2.top + rect2.bottom) / 2);
            this.points[7] = new Point(rect2.right, rect2.bottom);
            int i2 = 0;
            while (true) {
                Point[] pointArr = this.points;
                if (i2 < pointArr.length) {
                    if (getPointDis(pointArr[i2], downPoint) < 15) {
                        this.rect = this.cropList.get(i);
                        this.newRect = false;
                        return new LocationPoint(i2, 0);
                    }
                    i2++;
                }
            }
            if (downPoint.x > rect2.left && downPoint.x < rect2.right && downPoint.y > rect2.top && downPoint.y < rect2.bottom) {
                this.rect = this.cropList.get(i);
                this.newRect = false;
                return new LocationPoint(8, 0);
            }
        }
        this.newRect = true;
        return new LocationPoint(-1, 0);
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
                if (this.sh != null) {
                    Matrix matrix = new Matrix();
                    float width = this.maxWidth / this.bitmap.getWidth();
                    float height = this.maxHeight / this.bitmap.getHeight();
                    if (width >= height) {
                        width = height;
                    }
                    Rect rect = new Rect();
                    int width2 = (int) ((this.maxWidth - (this.bitmap.getWidth() * width)) / 2.0f);
                    int height2 = ((int) (this.maxHeight - (this.bitmap.getHeight() * width))) / 2;
                    int i = this.maxWidth;
                    int width3 = (int) (i - ((i - (this.bitmap.getWidth() * width)) / 2.0f));
                    int i2 = this.maxHeight;
                    rect.set(width2, height2, width3, (int) (i2 - ((i2 - (this.bitmap.getHeight() * width)) / 2.0f)));
                    Canvas canvasLockCanvas = this.sh.lockCanvas(rect);
                    this.canvas = canvasLockCanvas;
                    canvasLockCanvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                    matrix.postScale(width, width);
                    matrix.postTranslate((this.maxWidth - (this.bitmap.getWidth() * width)) / 2.0f, (this.maxHeight - (this.bitmap.getHeight() * width)) / 2.0f);
                    this.canvas.drawBitmap(this.bitmap, matrix, null);
                    setBitmapViewWidth(rect.width());
                    setBitmapViewHeight(rect.height());
                    setBitmapOffsetX(rect.left);
                    setBitmapOffsetY(rect.top);
                    for (int i3 = 0; i3 < this.cropList.size(); i3++) {
                        this.paint.setStyle(Paint.Style.STROKE);
                        if (MyApplication.getUiMode() == 0) {
                            this.paint.setColor(Color.parseColor("#1DC0FF"));
                        } else if (MyApplication.getUiMode() == 1) {
                            this.paint.setColor(Color.parseColor("#8f8f8f"));
                        }
                        this.paint.setStrokeWidth(2.0f);
                        Rect rect2 = this.cropList.get(i3);
                        this.canvas.drawRect(rect2, this.paint);
                        this.paint.setStyle(Paint.Style.FILL);
                        if (MyApplication.getUiMode() == 0) {
                            this.paint.setColor(-1);
                        } else if (MyApplication.getUiMode() == 1) {
                            this.paint.setColor(Color.parseColor("#444444"));
                        }
                        this.canvas.drawCircle(rect2.left, rect2.top, 5.0f, this.paint);
                        this.canvas.drawCircle(rect2.left, (rect2.top + rect2.bottom) / 2, 5.0f, this.paint);
                        this.canvas.drawCircle(rect2.left, rect2.bottom, 5.0f, this.paint);
                        this.canvas.drawCircle((rect2.left + rect2.right) / 2, rect2.top, 5.0f, this.paint);
                        this.canvas.drawCircle((rect2.left + rect2.right) / 2, rect2.bottom, 5.0f, this.paint);
                        this.canvas.drawCircle(rect2.right, rect2.top, 5.0f, this.paint);
                        this.canvas.drawCircle(rect2.right, (rect2.top + rect2.bottom) / 2, 5.0f, this.paint);
                        this.canvas.drawCircle(rect2.right, rect2.bottom, 5.0f, this.paint);
                        if (rect2.width() > this.radius * 2 && rect2.height() > this.radius * 2) {
                            this.paint.setColor(-1);
                            this.paint.setStyle(Paint.Style.STROKE);
                            Canvas canvas2 = this.canvas;
                            float f = rect2.left + this.radius;
                            int i4 = rect2.top;
                            int i5 = this.radius;
                            canvas2.drawCircle(f, i4 + i5, i5, this.paint);
                            String str = (i3 + 1) + "";
                            int textWidth = getTextWidth(str);
                            int textHeight = getTextHeight(str);
                            this.canvas.drawText(str, rect2.left + (((this.radius * 2) - textWidth) / 2), rect2.top + (((this.radius * 2) - textHeight) / 2) + textHeight, this.paint);
                            Canvas canvas3 = this.canvas;
                            float f2 = rect2.right - this.radius;
                            int i6 = rect2.top;
                            int i7 = this.radius;
                            canvas3.drawCircle(f2, i6 + i7, i7, this.paint);
                            int textWidth2 = getTextWidth("--");
                            this.canvas.drawText("--", (rect2.right - textWidth2) - (((this.radius * 2) - textWidth2) / 2), rect2.top + this.radius, this.paint);
                        }
                    }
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
            Canvas canvas4 = this.canvas;
            if (canvas4 != null) {
                this.sh.unlockCanvasAndPost(canvas4);
            }
            throw th;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            this.isRunning = false;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    public void cropBitmap() {
        CropImageCallback cropImageCallback;
        File file = new File(PracticeHelper.BATCH_METE);
        if (!file.exists()) {
            file.mkdirs();
        } else {
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
        for (int i = 0; i < this.cropList.size(); i++) {
            try {
                try {
                    int bitmapOffsetX = this.cropList.get(i).left < getBitmapOffsetX() ? getBitmapOffsetX() : this.cropList.get(i).left - getBitmapOffsetX();
                    int bitmapOffsetY = this.cropList.get(i).top < getBitmapOffsetY() ? getBitmapOffsetY() : this.cropList.get(i).top - getBitmapOffsetY();
                    int bitmapViewWidth = this.cropList.get(i).right > getBitmapViewWidth() + getBitmapOffsetX() ? getBitmapViewWidth() : this.cropList.get(i).right - getBitmapOffsetX();
                    int bitmapOffsetY2 = this.cropList.get(i).bottom > getBitmapOffsetY() + getBitmapViewHeight() ? getBitmapOffsetY() : this.cropList.get(i).bottom - getBitmapOffsetY();
                    float width = this.bitmap.getWidth() / getBitmapViewWidth();
                    int i2 = (int) ((bitmapViewWidth - bitmapOffsetX) * width);
                    int i3 = (int) ((bitmapOffsetY2 - bitmapOffsetY) * width);
                    if (i2 >= 0 && i3 >= 0) {
                        BitmapUtil.saveBitmapCompress(PracticeHelper.BATCH_METE + i + ".jpg", Bitmap.createBitmap(this.bitmap, (int) (bitmapOffsetX * width), (int) (bitmapOffsetY * width), i2, i3));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    cropImageCallback = this.mCallback;
                    if (cropImageCallback == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                CropImageCallback cropImageCallback2 = this.mCallback;
                if (cropImageCallback2 != null) {
                    cropImageCallback2.cropAchieve();
                }
                throw th;
            }
        }
        cropImageCallback = this.mCallback;
        if (cropImageCallback == null) {
            return;
        }
        cropImageCallback.cropAchieve();
    }

    private int getPointDis(Point point1, Point point2) {
        return (int) Math.sqrt(Math.pow(point1.x - point2.x, 2.0d) + Math.pow(point1.y - point2.y, 2.0d));
    }

    private void restore() {
        this.rect = new Rect();
        int i = 0;
        while (true) {
            Point[] pointArr = this.points;
            if (i >= pointArr.length) {
                return;
            }
            pointArr[i] = new Point(0, 0);
            i++;
        }
    }

    private int getTextWidth(String str) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    private int getTextHeight(String str) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public int getBitmapViewWidth() {
        return this.bitmapViewWidth;
    }

    public void setBitmapViewWidth(int bitmapViewWidth) {
        this.bitmapViewWidth = bitmapViewWidth;
    }

    public int getBitmapViewHeight() {
        return this.bitmapViewHeight;
    }

    public void setBitmapViewHeight(int bitmapViewHeight) {
        this.bitmapViewHeight = bitmapViewHeight;
    }

    public int getBitmapOffsetX() {
        return this.bitmapOffsetX;
    }

    public void setBitmapOffsetX(int bitmapOffsetX) {
        this.bitmapOffsetX = bitmapOffsetX;
    }

    public int getBitmapOffsetY() {
        return this.bitmapOffsetY;
    }

    public void setBitmapOffsetY(int bitmapOffsetY) {
        this.bitmapOffsetY = bitmapOffsetY;
    }

    public void setCaptureStatus(boolean allow) {
        this.allowCapture = allow;
    }

    public boolean getCaptureStatus() {
        return this.allowCapture;
    }

    class LocationPoint {
        int index;
        int key;

        public LocationPoint() {
        }

        public LocationPoint(int key, int index) {
            this.key = key;
            this.index = index;
        }

        public int getKey() {
            return this.key;
        }

        public void setKey(int key) {
            this.key = key;
        }

        public int getIndex() {
            return this.index;
        }

        public void setIndex(int index) {
            this.index = index;
        }
    }

    private void showDialog(final int index) {
        final CommonDialog commonDialog = new CommonDialog(this.mContext, 0);
        commonDialog.setTitle("注意");
        commonDialog.setMessage("是否删除该选框?");
        commonDialog.setPositive("删除");
        commonDialog.setNegtive("取消");
        commonDialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.practice.view.MyCropView.1
            @Override // com.mohen.practice.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                MyCropView.this.cropList.remove(index);
                commonDialog.dismiss();
            }

            @Override // com.mohen.practice.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                commonDialog.dismiss();
            }
        });
        commonDialog.show();
    }
}
