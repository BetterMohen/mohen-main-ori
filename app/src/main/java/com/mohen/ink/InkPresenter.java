package com.mohen.ink;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.Log;
import android.view.MotionEvent;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkPresenter implements InkPlayerListener {
    private static String TAG = "InkPresenter";
    private Bitmap bitmap;
    private Canvas bitmapCanvas;
    private int defaultHeight;
    private int defaultWidth;
    private float height;
    private Bitmap inkAllThrumb;
    private InkPlayer inkPlayer;
    private Bitmap inkThrumbBitmap;
    private Canvas inkThrumbCanvas;
    private SoftReference<InkView> inkView;
    private Paint paint;
    private List<InkPoint> pointCache;
    private int pointID;
    private InkStroke stroke;
    private int strokeColor;
    private float strokeWidth;
    private String userID;
    private float width;
    private InkInputMode inputMode = InkInputMode.INKING;
    private boolean isModified = false;
    private InkStrokeContainer strokeContainer = new InkStrokeContainer();

    @Override // com.mohen.ink.InkPlayerListener
    public void onPlayCanceled(InkPlayer inkPlayer) {
    }

    @Override // com.mohen.ink.InkPlayerListener
    public void onPlayStopped(InkPlayer inkPlayer) {
    }

    public InkView getInkView() {
        return this.inkView.get();
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public void setStrokeWidth(float f) {
        this.strokeWidth = f;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public void setStrokeColor(int i) {
        this.strokeColor = i;
    }

    protected InkPresenter(InkView inkView, int i, int i2) {
        this.inkView = new SoftReference<>(inkView);
        this.defaultWidth = i;
        this.defaultHeight = i2;
        Paint paint = new Paint();
        this.paint = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setAntiAlias(true);
        this.pointCache = new ArrayList();
        this.pointID = -1;
    }

    public InkInputMode getInputMode() {
        return this.inputMode;
    }

    public void setInputMode(InkInputMode inkInputMode) {
        this.inputMode = inkInputMode;
    }

    protected boolean onTouchEvent(MotionEvent motionEvent, InkView.OnDrawListener onDrawListener) {
        InkPoint inkPoint;
        int i;
        List<InkStroke> listClosestStrokes;
        boolean z;
        boolean z2 = false;
        Log.i(TAG, "InkPresenter x: " + motionEvent.getX() + ", y: " + motionEvent.getY() + ",  pressure: " + motionEvent.getPressure() + ", action: " + motionEvent.getAction() + ", id:" + motionEvent.getToolType(0));
        int pointerId = motionEvent.getPointerId(0);
        float x = motionEvent.getX(0);
        float y = motionEvent.getY(0);
        float pressure = motionEvent.getPressure(0);
        InkInputMode inputMode = getInputMode();
        if (inputMode != InkInputMode.NONE) {
            Log.d(TAG, "pressure is " + pressure + ", boolean is " + (pressure <= 0.001f));
            if (pressure <= 0.001f) {
                inkPoint = new InkPoint(x, y, 0.5f);
                Log.d(TAG, "pressure 0.5f p is " + inkPoint.toString());
            } else {
                InkPoint inkPoint2 = new InkPoint(x, y, pressure);
                Log.d(TAG, "pressure p is " + inkPoint2.toString());
                inkPoint = inkPoint2;
            }
            Log.d(TAG, "p is " + inkPoint.toString());
            int action = motionEvent.getAction();
            if (action == 0) {
                if (onDrawListener != null) {
                    onDrawListener.down();
                }
                this.pointID = pointerId;
                this.pointCache.clear();
                this.pointCache.add(inkPoint);
                if (inputMode == InkInputMode.INKING) {
                    InkStroke inkStroke = new InkStroke();
                    this.stroke = inkStroke;
                    String str = this.userID;
                    if (str == null) {
                        str = "";
                    }
                    inkStroke.putMetaInfo(InkStroke.META_INFO_USER_ID, str);
                    this.stroke.setDrawAttributes(new InkDrawAttributes(this.strokeColor, this.strokeWidth));
                    this.stroke.addPoint(inkPoint);
                    this.strokeContainer.addStroke(this.stroke);
                    draw(inkPoint, this.bitmapCanvas, this.paint, this.stroke.getDrawAttributes());
                }
                z2 = true;
            } else if (action == 1 || action == 3 || action == 6) {
                i = this.pointID;
                if (i != -1 && i == pointerId) {
                    if (onDrawListener != null) {
                        if (inputMode == InkInputMode.INKING) {
                            z = true;
                        } else {
                            z = false;
                        }
                        onDrawListener.end(z);
                    }
                    this.pointCache.add(inkPoint);
                    if (inputMode == InkInputMode.INKING) {
                        this.stroke.addPoint(inkPoint);
                        if (this.pointCache.size() >= 2) {
                            draw(this.pointCache.get(0), this.pointCache.get(1), this.bitmapCanvas, this.paint, this.stroke.getDrawAttributes());
                            this.pointCache.remove(0);
                        } else if (this.pointCache.size() == 1) {
                            draw(this.pointCache.get(0), this.bitmapCanvas, this.paint, this.stroke.getDrawAttributes());
                        }
                    } else {
                        listClosestStrokes = this.strokeContainer.closestStrokes(inkPoint);
                        if (listClosestStrokes != null && listClosestStrokes.size() > 0) {
                            this.strokeContainer.eraseStrokes(listClosestStrokes);
                            clearCanvas();
                            drawStrokes();
                        }
                    }
                    this.stroke = null;
                    this.pointID = -1;
                    this.pointCache.clear();
                }
                z2 = true;
            } else if (action == 2) {
                int i2 = this.pointID;
                if (i2 != -1 && i2 == pointerId) {
                    if (onDrawListener != null) {
                        onDrawListener.move();
                    }
                    this.pointCache.add(inkPoint);
                    if (inputMode == InkInputMode.INKING) {
                        this.stroke.addPoint(inkPoint);
                        if (this.pointCache.size() >= 2) {
                            draw(this.pointCache.get(0), this.pointCache.get(1), this.bitmapCanvas, this.paint, this.stroke.getDrawAttributes());
                            this.pointCache.remove(0);
                        }
                    } else {
                        List<InkStroke> listClosestStrokes2 = this.strokeContainer.closestStrokes(inkPoint);
                        if (listClosestStrokes2 != null && listClosestStrokes2.size() > 0) {
                            this.strokeContainer.eraseStrokes(listClosestStrokes2);
                            clearCanvas();
                            drawStrokes();
                        }
                    }
                }
                z2 = true;
            }
        }
        this.isModified = z2;
        return z2;
    }

    public Paint getPaint() {
        return this.paint;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public Bitmap getInkThrumbBitmap(String str) throws Throwable {
        makeInkThrumb(str);
        return this.inkThrumbBitmap;
    }

    public Bitmap getInkThrumbBitmap(byte[] bArr) {
        makeInkThrumb(bArr);
        return this.inkThrumbBitmap;
    }

    public Bitmap getInkThrumbBitmap(byte[] bArr, float f) {
        makeInkThrumb(bArr, f);
        return this.inkThrumbBitmap;
    }

    public Bitmap getInkThrumbBitmap(String str, byte[] bArr, float f, int i, int i2) throws Throwable {
        makeInkThrumb(str, bArr, f, i, i2);
        return this.inkThrumbBitmap;
    }

    public Canvas getBitmapCanvas() {
        return this.bitmapCanvas;
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Log.d("johnson", "onSizeChanged");
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.width = i;
        this.height = i2;
        this.bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Log.d("johnson", "bitmap is " + this.bitmap);
        this.bitmapCanvas = new Canvas(this.bitmap);
        clearCanvas();
        drawStrokes();
    }

    protected void makeInkThrumb(String str) throws Throwable {
        Bitmap bitmap = this.inkAllThrumb;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.inkThrumbBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        List<InkStroke> listDecodeContentsOfFile = InkDataCodec.decodeContentsOfFile(str);
        int[] inkSize = InkDataCodec.getInkSize(str);
        int width = inkSize[2] - inkSize[0];
        int height = inkSize[3] - inkSize[1];
        if (width <= 0 || height <= 0) {
            listDecodeContentsOfFile.clear();
            return;
        }
        Log.d("johnson", "width = " + width + ", height = " + height);
        this.inkAllThrumb = Bitmap.createBitmap(inkSize[2], inkSize[3], Bitmap.Config.ARGB_8888);
        this.inkThrumbCanvas = new Canvas(this.inkAllThrumb);
        for (int i = 0; i < listDecodeContentsOfFile.size(); i++) {
            this.paint.setColor(listDecodeContentsOfFile.get(i).getDrawAttributes().getColor());
            this.paint.setStrokeWidth(listDecodeContentsOfFile.get(i).getDrawAttributes().getStrokeWidth());
            int size = listDecodeContentsOfFile.get(i).getInkPoints().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (size == 1 || i2 == size - 1) {
                    draw(listDecodeContentsOfFile.get(i).getInkPoints().get(i2), this.inkThrumbCanvas, this.paint, listDecodeContentsOfFile.get(i).getDrawAttributes());
                } else {
                    draw(listDecodeContentsOfFile.get(i).getInkPoints().get(i2), listDecodeContentsOfFile.get(i).getInkPoints().get(i2 + 1), this.inkThrumbCanvas, this.paint, listDecodeContentsOfFile.get(i).getDrawAttributes());
                }
            }
        }
        if (inkSize[0] + width <= this.inkAllThrumb.getWidth() && inkSize[1] + height <= this.inkAllThrumb.getHeight()) {
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        } else {
            if (inkSize[0] + width > this.inkAllThrumb.getWidth()) {
                width = this.inkAllThrumb.getWidth() - inkSize[0];
            }
            if (inkSize[1] + height > this.inkAllThrumb.getHeight()) {
                height = this.inkAllThrumb.getHeight() - inkSize[1];
            }
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        }
        listDecodeContentsOfFile.clear();
    }

    protected void makeInkThrumb(byte[] bArr) {
        Bitmap bitmap = this.inkAllThrumb;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.inkThrumbBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        List<InkStroke> listDecodeContentsOfByteArray = InkDataCodec.decodeContentsOfByteArray(bArr);
        int[] inkSize = InkDataCodec.getInkSize(bArr);
        int width = inkSize[2] - inkSize[0];
        int height = inkSize[3] - inkSize[1];
        if (width <= 0 || height <= 0) {
            listDecodeContentsOfByteArray.clear();
            return;
        }
        this.inkAllThrumb = Bitmap.createBitmap(inkSize[2], inkSize[3], Bitmap.Config.ARGB_8888);
        this.inkThrumbCanvas = new Canvas(this.inkAllThrumb);
        for (int i = 0; i < listDecodeContentsOfByteArray.size(); i++) {
            this.paint.setColor(listDecodeContentsOfByteArray.get(i).getDrawAttributes().getColor());
            this.paint.setStrokeWidth(listDecodeContentsOfByteArray.get(i).getDrawAttributes().getStrokeWidth());
            int size = listDecodeContentsOfByteArray.get(i).getInkPoints().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (size == 1 || i2 == size - 1) {
                    draw(listDecodeContentsOfByteArray.get(i).getInkPoints().get(i2), this.inkThrumbCanvas, this.paint, listDecodeContentsOfByteArray.get(i).getDrawAttributes());
                } else {
                    draw(listDecodeContentsOfByteArray.get(i).getInkPoints().get(i2), listDecodeContentsOfByteArray.get(i).getInkPoints().get(i2 + 1), this.inkThrumbCanvas, this.paint, listDecodeContentsOfByteArray.get(i).getDrawAttributes());
                }
            }
        }
        if (inkSize[0] + width <= this.inkAllThrumb.getWidth() && inkSize[1] + height <= this.inkAllThrumb.getHeight()) {
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        } else {
            if (inkSize[0] + width > this.inkAllThrumb.getWidth()) {
                width = this.inkAllThrumb.getWidth() - inkSize[0];
            }
            if (inkSize[1] + height > this.inkAllThrumb.getHeight()) {
                height = this.inkAllThrumb.getHeight() - inkSize[1];
            }
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        }
        listDecodeContentsOfByteArray.clear();
    }

    protected void makeInkThrumb(byte[] bArr, float f) {
        Bitmap bitmap = this.inkAllThrumb;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.inkThrumbBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        List<InkStroke> listDecodeData = InkDataCodec.decodeData(bArr, f);
        int[] inkSize = InkDataCodec.getInkSize(bArr, f);
        int width = inkSize[2] - inkSize[0];
        int height = inkSize[3] - inkSize[1];
        Log.d("johnson", "width is " + width + ", height is " + height);
        if (width <= 0 || height <= 0) {
            listDecodeData.clear();
            return;
        }
        this.inkAllThrumb = Bitmap.createBitmap(inkSize[2], inkSize[3], Bitmap.Config.ARGB_8888);
        this.inkThrumbCanvas = new Canvas(this.inkAllThrumb);
        for (int i = 0; i < listDecodeData.size(); i++) {
            this.paint.setColor(listDecodeData.get(i).getDrawAttributes().getColor());
            this.paint.setStrokeWidth(listDecodeData.get(i).getDrawAttributes().getStrokeWidth());
            int size = listDecodeData.get(i).getInkPoints().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (size == 1 || i2 == size - 1) {
                    draw(listDecodeData.get(i).getInkPoints().get(i2), this.inkThrumbCanvas, this.paint, listDecodeData.get(i).getDrawAttributes());
                } else {
                    draw(listDecodeData.get(i).getInkPoints().get(i2), listDecodeData.get(i).getInkPoints().get(i2 + 1), this.inkThrumbCanvas, this.paint, listDecodeData.get(i).getDrawAttributes());
                }
            }
        }
        if (inkSize[0] + width <= this.inkAllThrumb.getWidth() && inkSize[1] + height <= this.inkAllThrumb.getHeight()) {
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        } else {
            if (inkSize[0] + width > this.inkAllThrumb.getWidth()) {
                width = this.inkAllThrumb.getWidth() - inkSize[0];
            }
            if (inkSize[1] + height > this.inkAllThrumb.getHeight()) {
                height = this.inkAllThrumb.getHeight() - inkSize[1];
            }
            this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, inkSize[0], inkSize[1], width, height);
        }
        listDecodeData.clear();
    }

    protected void makeInkThrumb(String str, byte[] bArr, float f, int i, int i2) throws Throwable {
        int i3;
        int i4;
        Bitmap bitmap = this.inkAllThrumb;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.inkThrumbBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        int[] inkSize = InkDataCodec.getInkSize(str);
        int i5 = 0;
        int i6 = inkSize[2] - inkSize[0];
        int i7 = 1;
        int i8 = inkSize[3] - inkSize[1];
        if (i6 <= 0 || i8 <= 0) {
            return;
        }
        float fMin = 1.0f;
        if (i6 > i || i8 > i2) {
            float f2 = i / i6;
            float f3 = i2 / i8;
            Log.d("johnson", "scaleX = " + f2 + ", scaleY = " + f3);
            fMin = Math.min(f2, f3);
            Log.d("johnson", "curScale is " + fMin);
        }
        List<InkStroke> listDecodeContentsOfFileOffset = InkDataCodec.decodeContentsOfFileOffset(str, fMin, (int) (inkSize[0] * fMin), (int) (inkSize[1] * fMin));
        int[] inkSize2 = InkDataCodec.getInkSize(listDecodeContentsOfFileOffset);
        List<InkStroke> listDecodeData = InkDataCodec.decodeData(bArr);
        int[] inkSize3 = InkDataCodec.getInkSize(listDecodeData);
        int iMax = Math.max(inkSize2[2], inkSize3[2]) - Math.min(inkSize2[0], inkSize3[0]);
        int iMax2 = Math.max(inkSize2[3], inkSize3[3]) - Math.min(inkSize2[1], inkSize3[1]);
        this.inkAllThrumb = Bitmap.createBitmap(Math.max(inkSize2[2], inkSize3[2]), Math.max(inkSize2[3], inkSize3[3]), Bitmap.Config.ARGB_8888);
        this.inkThrumbCanvas = new Canvas(this.inkAllThrumb);
        int i9 = 0;
        while (i9 < listDecodeContentsOfFileOffset.size()) {
            this.paint.setColor(listDecodeContentsOfFileOffset.get(i9).getDrawAttributes().getColor());
            this.paint.setStrokeWidth(listDecodeContentsOfFileOffset.get(i9).getDrawAttributes().getStrokeWidth());
            int i10 = i5;
            for (int size = listDecodeContentsOfFileOffset.get(i9).getInkPoints().size(); i10 < size; size = size) {
                if (size == 1 || i10 == size - 1) {
                    i4 = i10;
                    draw(listDecodeContentsOfFileOffset.get(i9).getInkPoints().get(i4), this.inkThrumbCanvas, this.paint, listDecodeContentsOfFileOffset.get(i9).getDrawAttributes());
                } else {
                    i4 = i10;
                    draw(listDecodeContentsOfFileOffset.get(i9).getInkPoints().get(i10), listDecodeContentsOfFileOffset.get(i9).getInkPoints().get(i10 + 1), this.inkThrumbCanvas, this.paint, listDecodeContentsOfFileOffset.get(i9).getDrawAttributes());
                }
                i10 = i4 + 1;
            }
            i9++;
            i5 = 0;
        }
        int i11 = 0;
        while (i11 < listDecodeData.size()) {
            this.paint.setColor(listDecodeData.get(i11).getDrawAttributes().getColor());
            this.paint.setStrokeWidth(listDecodeData.get(i11).getDrawAttributes().getStrokeWidth());
            int size2 = listDecodeData.get(i11).getInkPoints().size();
            int i12 = 0;
            while (i12 < size2) {
                if (size2 == i7 || i12 == size2 - 1) {
                    i3 = i12;
                    draw(listDecodeData.get(i11).getInkPoints().get(i3), this.inkThrumbCanvas, this.paint, listDecodeData.get(i11).getDrawAttributes());
                } else {
                    i3 = i12;
                    draw(listDecodeData.get(i11).getInkPoints().get(i12), listDecodeData.get(i11).getInkPoints().get(i12 + 1), this.inkThrumbCanvas, this.paint, listDecodeData.get(i11).getDrawAttributes());
                }
                i12 = i3 + 1;
                i7 = 1;
            }
            i11++;
            i7 = 1;
        }
        this.inkThrumbBitmap = Bitmap.createBitmap(this.inkAllThrumb, Math.min(inkSize2[0], inkSize3[0]), Math.min(inkSize2[1], inkSize3[1]), iMax, iMax2);
        listDecodeContentsOfFileOffset.clear();
        listDecodeData.clear();
    }

    protected void clearCanvas() {
        int i;
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Log.d("johnson", "clearCanvas bitmapCanvas is " + this.bitmapCanvas);
        Canvas canvas = this.bitmapCanvas;
        if (canvas != null) {
            canvas.drawRect(0.0f, 0.0f, this.width, this.height, paint);
        } else {
            int i2 = this.defaultWidth;
            if (i2 <= 0 || (i = this.defaultHeight) <= 0) {
                return;
            }
            this.bitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(this.bitmap);
            this.bitmapCanvas = canvas2;
            canvas2.drawRect(0.0f, 0.0f, this.defaultWidth, this.defaultHeight, paint);
        }
        if (getInkView() != null) {
            getInkView().invalidate();
        }
    }

    protected void drawStrokes() {
        drawStrokes(this.strokeContainer.getStrokes());
    }

    protected void drawStrokes(List<InkStroke> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<InkStroke> it = list.iterator();
        while (it.hasNext()) {
            drawStroke(it.next());
        }
    }

    protected void drawStroke(InkStroke inkStroke) {
        if (inkStroke == null) {
            return;
        }
        this.paint.setColor(inkStroke.getDrawAttributes().getColor());
        this.paint.setStrokeWidth(inkStroke.getDrawAttributes().getStrokeWidth());
        int size = inkStroke.getInkPoints().size();
        for (int i = 0; i < size; i++) {
            if (size == 1 || i == size - 1) {
                draw(inkStroke.getInkPoints().get(i), this.bitmapCanvas, this.paint, inkStroke.getDrawAttributes());
            } else {
                draw(inkStroke.getInkPoints().get(i), inkStroke.getInkPoints().get(i + 1), this.bitmapCanvas, this.paint, inkStroke.getDrawAttributes());
            }
        }
    }

    private void draw(InkPoint inkPoint, Canvas canvas, Paint paint, InkDrawAttributes inkDrawAttributes) {
        if (canvas == null) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(inkDrawAttributes.getColor());
        paint.setStrokeWidth(inkDrawAttributes.getStrokeWidth());
        canvas.drawCircle(inkPoint.x, inkPoint.y, (inkDrawAttributes.getStrokeWidth() * inkPoint.pressure) / 2.0f, paint);
        if (getInkView() != null) {
            getInkView().invalidate();
        }
    }

    private void draw(InkPoint inkPoint, InkPoint inkPoint2, Canvas canvas, Paint paint, InkDrawAttributes inkDrawAttributes) {
        if (canvas == null) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(inkDrawAttributes.getColor());
        float strokeWidth = inkDrawAttributes.getStrokeWidth() * inkPoint.pressure;
        float strokeWidth2 = inkDrawAttributes.getStrokeWidth() * inkPoint2.pressure;
        float f = strokeWidth2 - strokeWidth;
        int iSqrt = (int) (Math.sqrt(Math.pow(inkPoint2.x - inkPoint.x, 2.0d) + Math.pow(inkPoint2.y - inkPoint.y, 2.0d)) / 5.0d);
        float f2 = 1.0f / (iSqrt + 1);
        float f3 = f2 * f2;
        float f4 = f3 * f2;
        float f5 = f2 * 3.0f;
        float f6 = f3 * 3.0f;
        float f7 = f3 * 6.0f;
        float f8 = 6.0f * f4;
        float f9 = (inkPoint.x - (inkPoint.c2x * 2.0f)) + inkPoint2.c1x;
        float f10 = (inkPoint.y - (inkPoint.c2y * 2.0f)) + inkPoint2.c1y;
        float f11 = (((inkPoint.c2x - inkPoint2.c1x) * 3.0f) - inkPoint.x) + inkPoint2.x;
        float f12 = (((inkPoint.c2y - inkPoint2.c1y) * 3.0f) - inkPoint.y) + inkPoint2.y;
        float f13 = ((inkPoint.c2x - inkPoint.x) * f5) + (f9 * f6) + (f11 * f4);
        float f14 = ((inkPoint.c2y - inkPoint.y) * f5) + (f6 * f10) + (f4 * f12);
        float f15 = f11 * f8;
        float f16 = (f9 * f7) + f15;
        float f17 = f12 * f8;
        float f18 = (f10 * f7) + f17;
        float f19 = inkPoint.x;
        int i = 0;
        float f20 = inkPoint.y;
        float f21 = f14;
        float f22 = f19;
        float f23 = f18;
        float f24 = f16;
        float f25 = f13;
        while (true) {
            int i2 = i + 1;
            if (i >= iSqrt) {
                break;
            }
            float f26 = f22 + f25;
            float f27 = f20 + f21;
            paint.setStrokeWidth(((i2 * f) / iSqrt) + strokeWidth);
            canvas.drawLine(f22, f20, f26, f27, paint);
            f25 += f24;
            f21 += f23;
            f24 += f15;
            f23 += f17;
            i = i2;
            f22 = f26;
            f20 = f27;
        }
        paint.setStrokeWidth(strokeWidth2);
        canvas.drawLine(f22, f20, inkPoint2.x, inkPoint2.y, paint);
        if (getInkView() != null) {
            getInkView().invalidate();
        }
    }

    protected void startPlayback() {
        if (this.inkPlayer == null) {
            InkPlayer inkPlayer = new InkPlayer();
            this.inkPlayer = inkPlayer;
            inkPlayer.setListener(this);
        }
        this.inkPlayer.setStrokes(this.strokeContainer.getStrokes());
        this.inkPlayer.start();
    }

    @Override // com.mohen.ink.InkPlayerListener
    public void onPlayStarted(InkPlayer inkPlayer) {
        clearCanvas();
    }

    @Override // com.mohen.ink.InkPlayerListener
    public void onPlayingPoint(InkPlayer inkPlayer, InkStroke inkStroke, InkPoint inkPoint, InkPoint inkPoint2) {
        if (inkStroke != null) {
            if (inkPoint == null && inkPoint2 == null) {
                return;
            }
            if (inkPoint2 == null) {
                draw(inkPoint, this.bitmapCanvas, this.paint, inkStroke.getDrawAttributes());
            } else {
                draw(inkPoint, inkPoint2, this.bitmapCanvas, this.paint, inkStroke.getDrawAttributes());
            }
        }
    }

    protected void addStroke(InkStroke inkStroke) {
        this.strokeContainer.addStroke(inkStroke);
        this.isModified = true;
        drawStroke(inkStroke);
        if (getInkView() != null) {
            getInkView().invalidate();
        }
    }

    protected void addStrokes(List<InkStroke> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<InkStroke> it = list.iterator();
        while (it.hasNext()) {
            addStroke(it.next());
        }
    }

    protected void addStrokeData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        addStrokes(InkDataCodec.decodeData(bArr));
    }

    protected byte[] getStrokeData() {
        List<InkStroke> strokes = this.strokeContainer.getStrokes();
        if (strokes == null) {
            return null;
        }
        return InkDataCodec.encodeData(strokes);
    }

    protected List<InkStroke> getStrokeList() {
        return this.strokeContainer.getStrokes();
    }

    protected void clear() {
        this.strokeContainer.clear();
        clearCanvas();
        this.isModified = false;
    }

    protected boolean isEmpty() {
        List<InkStroke> strokes = this.strokeContainer.getStrokes();
        return strokes == null || strokes.size() == 0;
    }

    protected void setUserId(String str) {
        this.userID = str;
    }

    protected boolean getIsModified() {
        return this.isModified;
    }

    protected void setStrokes(List<InkStroke> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        clear();
        addStrokes(list);
        this.isModified = false;
    }
}
