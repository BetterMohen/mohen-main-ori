package com.google.zxing.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.google.zxing.ResultPoint;
import com.google.zxing.camera.CameraManager;
import com.mohen.practice.R;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ViewfinderView extends View {
    private static final long ANIMATION_DELAY = 10;
    private static final int CORNER_RECT_HEIGHT = 50;
    private static final int CORNER_RECT_WIDTH = 10;
    private static final int OPAQUE = 255;
    private static final int SCANNER_LINE_HEIGHT = 10;
    private static final int SCANNER_LINE_MOVE_DISTANCE = 5;
    private final int cornerColor;
    private final int frameColor;
    private boolean isScan;
    private final String labelText;
    private final int labelTextColor;
    private final float labelTextMarginTop;
    private final float labelTextSize;
    private final int laserColor;
    private Collection<ResultPoint> lastPossibleResultPoints;
    private final int maskColor;
    private Paint paint;
    private Collection<ResultPoint> possibleResultPoints;
    private Bitmap resultBitmap;
    private final int resultColor;
    private final int resultPointColor;
    private int scannerAlpha;
    private final int statusColor;
    private static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    public static int scannerStart = 0;
    public static int scannerEnd = 0;

    private void drawHintText(Canvas canvas) {
    }

    public ViewfinderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isScan = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.ViewfinderView);
        this.laserColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_laser_color, MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.cornerColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_corner_color, MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.frameColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_frame_color, ViewCompat.MEASURED_SIZE_MASK);
        this.resultPointColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_result_point_color, -1056964864);
        this.maskColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_mask_color, 1610612736);
        this.resultColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_result_color, -1342177280);
        this.labelTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ViewfinderView_label_text_color, -1862270977);
        this.labelText = typedArrayObtainStyledAttributes.getString(R.styleable.ViewfinderView_label_text);
        this.labelTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.ViewfinderView_label_text_size, 36.0f);
        this.labelTextMarginTop = typedArrayObtainStyledAttributes.getDimension(R.styleable.ViewfinderView_label_text_margin_top, 0.0f);
        this.statusColor = getResources().getColor(R.color.status_text);
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.scannerAlpha = 0;
        this.possibleResultPoints = new HashSet(5);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect framingRect = CameraManager.get().getFramingRect();
        if (framingRect == null) {
            return;
        }
        if (scannerStart == 0 || scannerEnd == 0) {
            scannerStart = framingRect.top;
            scannerEnd = framingRect.bottom;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (this.isScan) {
            drawExterior(canvas, framingRect, width, height);
            if (this.resultBitmap != null) {
                this.paint.setAlpha(255);
                canvas.drawBitmap(this.resultBitmap, framingRect.left, framingRect.top, this.paint);
                return;
            }
            drawCorner(canvas, framingRect);
            drawScanTextInfo(canvas, framingRect);
            drawLaserScanner(canvas, framingRect);
            Collection<ResultPoint> collection = this.possibleResultPoints;
            Collection<ResultPoint> collection2 = this.lastPossibleResultPoints;
            if (collection.isEmpty()) {
                this.lastPossibleResultPoints = null;
            } else {
                this.possibleResultPoints = new HashSet(5);
                this.lastPossibleResultPoints = collection;
                this.paint.setAlpha(255);
                this.paint.setColor(this.resultPointColor);
                for (ResultPoint resultPoint : collection) {
                    canvas.drawCircle(framingRect.left + resultPoint.getX(), framingRect.top + resultPoint.getY(), 6.0f, this.paint);
                }
            }
            if (collection2 != null) {
                this.paint.setAlpha(127);
                this.paint.setColor(this.resultPointColor);
                for (ResultPoint resultPoint2 : collection2) {
                    canvas.drawCircle(framingRect.left + resultPoint2.getX(), framingRect.top + resultPoint2.getY(), 3.0f, this.paint);
                }
            }
            postInvalidateDelayed(ANIMATION_DELAY, framingRect.left, framingRect.top, framingRect.right, framingRect.bottom);
        }
    }

    private void drawScanTextInfo(Canvas canvas, Rect frame) {
        String string = getResources().getString(R.string.viewfinderview_status_text1);
        this.paint.setColor(this.statusColor);
        this.paint.setTextSize(45);
        canvas.drawText(string, (canvas.getWidth() - ((int) this.paint.measureText(string))) / 2, frame.bottom + 80, this.paint);
    }

    private void drawCapturePhotoText(Canvas canvas) {
        String string = getResources().getString(R.string.viewfinderview_status_text4);
        String string2 = getResources().getString(R.string.viewfinderview_status_text5);
        this.paint.setColor(this.statusColor);
        this.paint.setTextSize(45);
        canvas.drawText(string, (canvas.getWidth() - ((int) this.paint.measureText(string))) / 2, 50.0f, this.paint);
        canvas.drawText(string2, (canvas.getWidth() - ((int) this.paint.measureText(string2))) / 2, 100.0f, this.paint);
    }

    private void drawCorner(Canvas canvas, Rect frame) {
        this.paint.setColor(this.cornerColor);
        canvas.drawRect(frame.left, frame.top, frame.left + 10, frame.top + 50, this.paint);
        canvas.drawRect(frame.left, frame.top, frame.left + 50, frame.top + 10, this.paint);
        canvas.drawRect(frame.right - 10, frame.top, frame.right, frame.top + 50, this.paint);
        canvas.drawRect(frame.right - 50, frame.top, frame.right, frame.top + 10, this.paint);
        canvas.drawRect(frame.left, frame.bottom - 10, frame.left + 50, frame.bottom, this.paint);
        canvas.drawRect(frame.left, frame.bottom - 50, frame.left + 10, frame.bottom, this.paint);
        canvas.drawRect(frame.right - 10, frame.bottom - 50, frame.right, frame.bottom, this.paint);
        canvas.drawRect(frame.right - 50, frame.bottom - 10, frame.right, frame.bottom, this.paint);
    }

    private void drawLaserScanner(Canvas canvas, Rect frame) {
        this.paint.setColor(this.laserColor);
        LinearGradient linearGradient = new LinearGradient(frame.left, scannerStart, frame.left, scannerStart + 10, shadeColor(this.laserColor), this.laserColor, Shader.TileMode.MIRROR);
        float fWidth = frame.left + (frame.width() / 2);
        float f = scannerStart + 5;
        int i = this.laserColor;
        RadialGradient radialGradient = new RadialGradient(fWidth, f, 360.0f, i, shadeColor(i), Shader.TileMode.MIRROR);
        new SweepGradient(frame.left + (frame.width() / 2), scannerStart + 10, shadeColor(this.laserColor), this.laserColor);
        new ComposeShader(radialGradient, linearGradient, PorterDuff.Mode.ADD);
        this.paint.setShader(radialGradient);
        if (scannerStart <= scannerEnd) {
            canvas.drawOval(new RectF(frame.left + 20, scannerStart, frame.right - 20, scannerStart + 10), this.paint);
            scannerStart += 5;
        } else {
            scannerStart = frame.top;
        }
        this.paint.setShader(null);
    }

    public int shadeColor(int color) {
        return Integer.valueOf("20" + Integer.toHexString(color).substring(2), 16).intValue();
    }

    private void drawFrame(Canvas canvas, Rect frame) {
        this.paint.setColor(this.frameColor);
        canvas.drawRect(frame.left, frame.top, frame.right + 1, frame.top + 2, this.paint);
        canvas.drawRect(frame.left, frame.top + 2, frame.left + 2, frame.bottom - 1, this.paint);
        canvas.drawRect(frame.right - 1, frame.top, frame.right + 1, frame.bottom - 1, this.paint);
        canvas.drawRect(frame.left, frame.bottom - 1, frame.right + 1, frame.bottom + 1, this.paint);
    }

    private void drawExterior(Canvas canvas, Rect frame, int width, int height) {
        this.paint.setColor(this.resultBitmap != null ? this.resultColor : this.maskColor);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, frame.top, this.paint);
        canvas.drawRect(0.0f, frame.top, frame.left, frame.bottom + 1, this.paint);
        canvas.drawRect(frame.right + 1, frame.top, f, frame.bottom + 1, this.paint);
        canvas.drawRect(0.0f, frame.bottom + 1, f, height, this.paint);
    }

    public void drawViewfinder() {
        this.resultBitmap = null;
        invalidate();
    }

    public void drawResultBitmap(Bitmap barcode) {
        this.resultBitmap = barcode;
        invalidate();
    }

    public void addPossibleResultPoint(ResultPoint point) {
        this.possibleResultPoints.add(point);
    }

    public void scanSuccess() {
        this.isScan = false;
    }

    public void setScan(boolean scan) {
        this.isScan = scan;
    }
}
