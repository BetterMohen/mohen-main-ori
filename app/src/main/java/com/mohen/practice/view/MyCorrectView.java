package com.mohen.practice.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.util.Arrays;
import java.util.List;
import org.opencv.core.Point;

/* JADX INFO: loaded from: classes2.dex */
public class MyCorrectView extends SurfaceView implements View.OnClickListener, SurfaceHolder.Callback, Runnable {
    public static final int PAPER_HEIGHT = 297;
    public static final int PAPER_WIDTH = 210;
    private static final int RAD = 5;
    private Bitmap bitmap;
    private int bitmapOffsetX;
    private int bitmapOffsetY;
    private int bitmapViewHeight;
    private int bitmapViewWidth;
    private Canvas canvas;
    private int curChangeIndex;
    private int drawState;
    private Point endPoint;
    private int index;
    private Point initPoint;
    private boolean initRect;
    private boolean isRunning;
    private Context mContext;
    private int maxHeight;
    private int maxWidth;
    private Paint paint;
    private Path path;
    private Point[] points;
    private Bitmap saveBitmap;
    private SurfaceHolder sh;
    private Point startPoint;
    private String userKey;

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    public void setIsRunning(boolean b) {
        this.isRunning = b;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public void setSize(int maxWidth, int maxHeight) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        Log.d("johnson", "maxWidth = " + maxWidth + ", maxHeight = " + maxHeight);
    }

    public MyCorrectView(Context context) {
        super(context);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[4];
        this.drawState = 0;
        this.index = -1;
        this.initRect = false;
        this.curChangeIndex = -1;
        this.mContext = context;
        init();
    }

    public MyCorrectView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isRunning = true;
        this.bitmap = null;
        this.points = new Point[4];
        this.drawState = 0;
        this.index = -1;
        this.initRect = false;
        this.curChangeIndex = -1;
        this.mContext = context;
        init();
    }

    private void init() {
        this.paint = new Paint();
        SurfaceHolder holder = getHolder();
        this.sh = holder;
        holder.addCallback(this);
        this.startPoint = new Point();
        this.endPoint = new Point();
        this.path = new Path();
        setFocusable(true);
    }

    public void setInitChoosePoint(Point one, Point two, Point three, Point four) {
        double width = this.maxWidth / this.bitmap.getWidth();
        double height = this.maxHeight / this.bitmap.getHeight();
        this.points[0] = new Point(one.x * width, one.y * height);
        this.points[1] = new Point(two.x * width, two.y * height);
        this.points[2] = new Point(three.x * width, three.y * height);
        this.points[3] = new Point(four.x * width, four.y * height);
        Log.d("johnson", "point one x = " + (one.x * width) + ", y = " + (one.y * height));
        Log.d("johnson", "point two x = " + (two.x * width) + ", y = " + (two.y * height));
        Log.d("johnson", "point three x = " + (three.x * width) + ", y = " + (three.y * height));
        Log.d("johnson", "point four x = " + (four.x * width) + ", y = " + (four.y * height));
        this.initRect = true;
    }

    public void setEdgePoints(Point[] points) {
        this.points = points;
    }

    public List<Point> getEdgePoints() {
        return Arrays.asList(this.points);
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
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.initRect) {
                        Point[] pointArr = this.points;
                        pointArr[0] = this.initPoint;
                        pointArr[1] = new Point((int) event.getX(), this.initPoint.y);
                        this.points[2] = new Point(this.initPoint.x, (int) event.getY());
                        this.points[3] = new Point((int) event.getX(), (int) event.getY());
                    } else if (this.index != -1) {
                        Log.d("johnson", "drawState is " + this.drawState);
                        if (this.drawState == 3) {
                            int x = ((int) event.getX()) - ((int) this.startPoint.x);
                            double d = x;
                            double y = ((int) event.getY()) - ((int) this.startPoint.y);
                            this.points[0] = new Point(this.points[0].x + d, this.points[0].y + y);
                            this.points[1] = new Point(this.points[1].x + d, this.points[1].y + y);
                            this.points[2] = new Point(this.points[2].x + d, this.points[2].y + y);
                            this.points[3] = new Point(this.points[3].x + d, this.points[3].y + y);
                            this.startPoint = new Point((int) event.getX(), (int) event.getY());
                        } else {
                            Log.d("johnson", "drawState is " + this.drawState + ", curChangeIndex is " + this.curChangeIndex);
                            int i = this.curChangeIndex;
                            Point[] pointArr2 = this.points;
                            if (i < pointArr2.length && i >= 0) {
                                pointArr2[i] = new Point((int) event.getX(), (int) event.getY());
                            }
                        }
                    }
                }
            } else if (!this.initRect) {
                reCorrectPoints();
                this.initRect = true;
            } else if (this.index != -1) {
                if (this.drawState == 3) {
                    this.drawState = 1;
                } else {
                    this.drawState = 1;
                    int i2 = this.curChangeIndex;
                    if (i2 == 0) {
                        this.points[0] = new Point((int) event.getX(), (int) event.getY());
                    } else if (i2 == 1) {
                        this.points[1] = new Point((int) event.getX(), (int) event.getY());
                    } else if (i2 == 2) {
                        this.points[2] = new Point((int) event.getX(), (int) event.getY());
                    } else if (i2 == 3) {
                        this.points[3] = new Point((int) event.getX(), (int) event.getY());
                    }
                    reCorrectPoints();
                }
            }
        } else if (!this.initRect) {
            this.initPoint = new Point((int) event.getX(), (int) event.getY());
        } else {
            Point point = new Point((int) event.getX(), (int) event.getY());
            this.index = checkDownpoint(point);
            Log.d("johnson", "point down index = " + this.index + ", drawState is " + this.drawState);
            int i3 = this.index;
            if (i3 != -1) {
                if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 3) {
                    this.startPoint = this.points[3 - i3];
                    this.curChangeIndex = i3;
                    this.drawState = 1;
                } else if (i3 == 8) {
                    this.drawState = 3;
                    this.startPoint = point;
                }
            }
        }
        return true;
    }

    private int checkDownpoint(Point downPoint) {
        int i = 0;
        while (true) {
            Point[] pointArr = this.points;
            if (i >= pointArr.length) {
                return isInside(pointArr[0], pointArr[1], pointArr[2], pointArr[3], downPoint) ? 8 : -1;
            }
            if (getPointDis(pointArr[i], downPoint) < 15) {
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
                    Matrix matrix = new Matrix();
                    float width = this.maxWidth / this.bitmap.getWidth();
                    float height = this.maxHeight / this.bitmap.getHeight();
                    if (width >= height) {
                        width = height;
                    }
                    matrix.postScale(width, width);
                    matrix.postTranslate((this.maxWidth - (this.bitmap.getWidth() * width)) / 2.0f, (this.maxHeight - (this.bitmap.getHeight() * width)) / 2.0f);
                    this.canvas.drawBitmap(this.bitmap, matrix, null);
                    setBitmapViewWidth((int) (this.bitmap.getWidth() * width));
                    setBitmapViewHeight((int) (this.bitmap.getHeight() * width));
                    setBitmapOffsetX((int) ((this.maxWidth - (this.bitmap.getWidth() * width)) / 2.0f));
                    setBitmapOffsetY(((int) (this.maxHeight - (this.bitmap.getHeight() * width))) / 2);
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
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            this.isRunning = false;
        }
        return super.onKeyDown(keyCode, event);
    }

    private int getPointDis(Point point1, Point point2) {
        return (int) Math.sqrt(Math.pow(((int) point1.x) - ((int) point2.x), 2.0d) + Math.pow(((int) point1.y) - ((int) point2.y), 2.0d));
    }

    private void reCorrectPoints() {
        Point[] pointArr = new Point[this.points.length];
        int i = 0;
        while (true) {
            Point[] pointArr2 = this.points;
            if (i < pointArr2.length) {
                pointArr[i] = new Point(this.points[i].x, this.points[i].y);
                i++;
            } else {
                pointArr2[0] = getFirstPoint(pointArr);
                this.points[1] = getSecondPoint(pointArr);
                this.points[2] = getThirdPoint(pointArr);
                this.points[3] = getForthPoint(pointArr);
                return;
            }
        }
    }

    private Point getFirstPoint(Point[] points) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(0.0d, 0.0d));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point getSecondPoint(Point[] points) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(this.maxWidth, 0.0d));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point getThirdPoint(Point[] points) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(0.0d, this.maxHeight));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point getForthPoint(Point[] points) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(this.maxWidth, this.maxHeight));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    public List<Point> getCurSetRange() {
        reCorrectPoints();
        return Arrays.asList(this.points);
    }

    public static boolean isInside(Point a2, Point b, Point c, Point d, Point p) {
        return ((triangleArea(a2, b, p) + triangleArea(a2, c, p)) + triangleArea(c, d, p)) + triangleArea(b, d, p) == triangleArea(a2, b, c) + triangleArea(b, c, d);
    }

    private static double triangleArea(Point a2, Point b, Point c) {
        return Math.abs(((((((a2.x * b.y) + (b.x * c.y)) + (c.x * a2.y)) - (b.x * a2.y)) - (c.x * b.y)) - (a2.x * c.y)) / 2.0d);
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
}
