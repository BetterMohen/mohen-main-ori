package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MaskImageView extends AppCompatImageView {
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final int COLORDRAWABLE_DIMENSION = 1;
    private int borderColor;
    private int borderWidth;
    private int height;
    private int pressAlpha;
    private int pressColor;
    private Paint pressPaint;
    private int radius;
    private int shapeType;
    private int width;

    public MaskImageView(Context context) {
        super(context);
        init(context, null);
    }

    public MaskImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public MaskImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.borderWidth = 6;
        this.borderColor = -570425345;
        this.pressAlpha = 66;
        this.pressColor = 1107296256;
        this.radius = 16;
        this.shapeType = 2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MaskImageView);
            this.borderColor = typedArrayObtainStyledAttributes.getColor(0, this.borderColor);
            this.borderWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, this.borderWidth);
            this.pressAlpha = typedArrayObtainStyledAttributes.getInteger(2, this.pressAlpha);
            this.pressColor = typedArrayObtainStyledAttributes.getColor(3, this.pressColor);
            this.radius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, this.radius);
            this.shapeType = typedArrayObtainStyledAttributes.getInteger(5, this.shapeType);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.borderColor = Color.parseColor("#0099cc");
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.borderColor = Color.parseColor("#959595");
        }
        Paint paint = new Paint();
        this.pressPaint = paint;
        paint.setAntiAlias(true);
        this.pressPaint.setStyle(Paint.Style.FILL);
        this.pressPaint.setColor(this.pressColor);
        this.pressPaint.setAlpha(0);
        this.pressPaint.setFlags(1);
        setClickable(true);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.shapeType == 0) {
            super.onDraw(canvas);
            return;
        }
        Drawable drawable = getDrawable();
        if (drawable == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        drawDrawable(canvas, getBitmapFromDrawable(drawable));
        drawPress(canvas);
        drawBorder(canvas);
    }

    private void drawDrawable(Canvas canvas, Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        canvas.saveLayer(0.0f, 0.0f, this.width, this.height, null, 31);
        int i = this.shapeType;
        if (i == 1) {
            int i2 = this.width;
            canvas.drawCircle(i2 / 2, this.height / 2, (i2 / 2) - 1, paint);
        } else if (i == 2) {
            RectF rectF = new RectF(1.0f, 1.0f, getWidth() - 1, getHeight() - 1);
            int i3 = this.radius;
            canvas.drawRoundRect(rectF, i3 + 1, i3 + 1, paint);
        }
        paint.setXfermode(porterDuffXfermode);
        float width = getWidth() / bitmap.getWidth();
        float height = getHeight() / bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(width, height);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            bitmap = BitmapUtil.convert2Gray(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true));
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    private void drawPress(Canvas canvas) {
        int i = this.shapeType;
        if (i == 1) {
            int i2 = this.width;
            canvas.drawCircle(i2 / 2, this.height / 2, (i2 / 2) - 1, this.pressPaint);
        } else if (i == 2) {
            RectF rectF = new RectF(1.0f, 1.0f, this.width - 1, this.height - 1);
            int i3 = this.radius;
            canvas.drawRoundRect(rectF, i3 + 1, i3 + 1, this.pressPaint);
        }
    }

    private void drawBorder(Canvas canvas) {
        if (this.borderWidth > 0) {
            Paint paint = new Paint();
            paint.setStrokeWidth(this.borderWidth);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.borderColor);
            paint.setAntiAlias(true);
            int i = this.shapeType;
            if (i == 1) {
                int i2 = this.width;
                canvas.drawCircle(i2 / 2, this.height / 2, (i2 - this.borderWidth) / 2, paint);
            } else if (i == 2) {
                int i3 = this.borderWidth;
                RectF rectF = new RectF(i3 / 2, i3 / 2, getWidth() - (this.borderWidth / 2), getHeight() - (this.borderWidth / 2));
                int i4 = this.radius;
                canvas.drawRoundRect(rectF, i4, i4, paint);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.width = i;
        this.height = i2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.pressPaint.setAlpha(this.pressAlpha);
            invalidate();
        } else if (action == 1 || action != 2) {
            this.pressPaint.setAlpha(0);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }

    private Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            if (drawable instanceof ColorDrawable) {
                bitmapCreateBitmap = Bitmap.createBitmap(1, 1, BITMAP_CONFIG);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), BITMAP_CONFIG);
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return null;
        }
    }

    public void setBorderColor(int i) {
        this.borderColor = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.borderWidth = i;
    }

    public void setPressAlpha(int i) {
        this.pressAlpha = i;
    }

    public void setPressColor(int i) {
        this.pressColor = i;
    }

    public void setRadius(int i) {
        this.radius = i;
        invalidate();
    }

    public void setShapeType(int i) {
        this.shapeType = i;
        invalidate();
    }
}
