package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.mohen.edu.main.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TitleFlowIndicator extends TextView implements FlowIndicator {
    private static final float CLIP_PADDING = 0.0f;
    private static final int FOOTER_COLOR = -15291;
    private static final float FOOTER_LINE_HEIGHT = 4.0f;
    private static final float FOOTER_TRIANGLE_HEIGHT = 10.0f;
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final boolean SELECTED_BOLD = false;
    private static final int SELECTED_COLOR = -15291;
    private static final int SERIF = 2;
    private static final int TEXT_COLOR = -5592406;
    private static final int TEXT_SIZE = 15;
    private static final float TITLE_PADDING = 10.0f;
    private float clipPadding;
    private int currentPosition;
    private int currentScroll;
    private float footerLineHeight;
    private float footerTriangleHeight;
    private Paint paintFooterLine;
    private Paint paintFooterTriangle;
    private Paint paintSelected;
    private Paint paintText;
    private Path path;
    private float titlePadding;
    private TitleInterface titleProvider;
    private Typeface typeface;
    private MyViewFlow viewFlow;

    public TitleFlowIndicator(Context context) {
        super(context);
        this.currentScroll = 0;
        this.titleProvider = null;
        this.currentPosition = 0;
        initDraw(TEXT_COLOR, 15.0f, -15291, false, 15.0f, FOOTER_LINE_HEIGHT, -15291);
    }

    public TitleFlowIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentScroll = 0;
        this.titleProvider = null;
        this.currentPosition = 0;
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "typeface", 0);
        int attributeIntValue2 = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "textStyle", 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TitleFlowIndicator);
        String string = typedArrayObtainStyledAttributes.getString(1);
        int color = typedArrayObtainStyledAttributes.getColor(2, -15291);
        this.footerLineHeight = typedArrayObtainStyledAttributes.getDimension(3, FOOTER_LINE_HEIGHT);
        this.footerTriangleHeight = typedArrayObtainStyledAttributes.getDimension(4, 10.0f);
        int color2 = typedArrayObtainStyledAttributes.getColor(6, -15291);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(5, false);
        int color3 = typedArrayObtainStyledAttributes.getColor(8, TEXT_COLOR);
        float dimension = typedArrayObtainStyledAttributes.getDimension(9, 15.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(7, dimension);
        this.titlePadding = typedArrayObtainStyledAttributes.getDimension(10, 10.0f);
        this.clipPadding = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        initDraw(color3, dimension, color2, z, dimension2, this.footerLineHeight, color);
        if (string != null) {
            this.typeface = Typeface.createFromAsset(context.getAssets(), string);
        } else {
            this.typeface = getTypefaceByIndex(attributeIntValue);
        }
        this.typeface = Typeface.create(this.typeface, attributeIntValue2);
    }

    private void initDraw(int i, float f, int i2, boolean z, float f2, float f3, int i3) {
        Paint paint = new Paint();
        this.paintText = paint;
        paint.setColor(i);
        this.paintText.setTextSize(f);
        this.paintText.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.paintSelected = paint2;
        paint2.setColor(i2);
        this.paintSelected.setTextSize(f2);
        this.paintSelected.setFakeBoldText(z);
        this.paintSelected.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.paintFooterLine = paint3;
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paintFooterLine.setStrokeWidth(f3);
        this.paintFooterLine.setColor(i3);
        Paint paint4 = new Paint();
        this.paintFooterTriangle = paint4;
        paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paintFooterTriangle.setColor(i3);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<Rect> arrayListCalculateAllBounds = calculateAllBounds(this.paintText);
        MyViewFlow myViewFlow = this.viewFlow;
        int count = (myViewFlow == null || myViewFlow.getAdapter() == null) ? 1 : this.viewFlow.getAdapter().getCount();
        Rect rect = arrayListCalculateAllBounds.get(this.currentPosition);
        int i = rect.right - rect.left;
        if (rect.left < 0) {
            clipViewOnTheLeft(rect, i);
        }
        if (rect.right > getLeft() + getWidth()) {
            clipViewOnTheRight(rect, i);
        }
        int i2 = this.currentPosition;
        if (i2 > 0) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                Rect rect2 = arrayListCalculateAllBounds.get(i3);
                int i4 = rect2.right - rect2.left;
                if (rect2.left < 0) {
                    clipViewOnTheLeft(rect2, i4);
                    if (i3 < count - 1 && this.currentPosition != i3) {
                        Rect rect3 = arrayListCalculateAllBounds.get(i3 + 1);
                        if (rect2.right + 10.0f > rect3.left) {
                            rect2.left = rect3.left - (i4 + ((int) this.titlePadding));
                        }
                    }
                }
            }
        }
        int i5 = this.currentPosition;
        if (i5 < count - 1) {
            for (int i6 = i5 + 1; i6 < count; i6++) {
                Rect rect4 = arrayListCalculateAllBounds.get(i6);
                int i7 = rect4.right - rect4.left;
                if (rect4.right > getLeft() + getWidth()) {
                    clipViewOnTheRight(rect4, i7);
                    if (i6 > 0 && this.currentPosition != i6) {
                        Rect rect5 = arrayListCalculateAllBounds.get(i6 - 1);
                        if (rect4.left - 10.0f < rect5.right) {
                            rect4.left = rect5.right + ((int) this.titlePadding);
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < count; i8++) {
            String title = getTitle(i8);
            Rect rect6 = arrayListCalculateAllBounds.get(i8);
            if ((rect6.left > getLeft() && rect6.left < getLeft() + getWidth()) || (rect6.right > getLeft() && rect6.right < getLeft() + getWidth())) {
                Paint paint = this.paintText;
                if (Math.abs(((rect6.left + rect6.right) / 2) - (getWidth() / 2)) < 20) {
                    paint = this.paintSelected;
                }
                paint.setTypeface(this.typeface);
                canvas.drawText(title, rect6.left, rect6.bottom, paint);
            }
        }
        this.path = new Path();
        float height = getHeight() - 1;
        float f = this.footerLineHeight;
        float f2 = f % 2.0f;
        float f3 = f / 2.0f;
        if (f2 != 1.0f) {
            f3 -= 1.0f;
        }
        float f4 = (int) (height - f3);
        this.path.moveTo(0.0f, f4);
        this.path.lineTo(getWidth(), f4);
        this.path.close();
        canvas.drawPath(this.path, this.paintFooterLine);
        Path path = new Path();
        this.path = path;
        path.moveTo(getWidth() / 2, (getHeight() - this.footerLineHeight) - this.footerTriangleHeight);
        this.path.lineTo((getWidth() / 2) + this.footerTriangleHeight, getHeight() - this.footerLineHeight);
        this.path.lineTo((getWidth() / 2) - this.footerTriangleHeight, getHeight() - this.footerLineHeight);
        this.path.close();
        canvas.drawPath(this.path, this.paintFooterTriangle);
    }

    private void clipViewOnTheRight(Rect rect, int i) {
        rect.right = (getLeft() + getWidth()) - ((int) this.clipPadding);
        rect.left = rect.right - i;
    }

    private void clipViewOnTheLeft(Rect rect, int i) {
        rect.left = ((int) this.clipPadding) + 0;
        rect.right = i;
    }

    private ArrayList<Rect> calculateAllBounds(Paint paint) {
        ArrayList<Rect> arrayList = new ArrayList<>();
        MyViewFlow myViewFlow = this.viewFlow;
        int count = (myViewFlow == null || myViewFlow.getAdapter() == null) ? 1 : this.viewFlow.getAdapter().getCount();
        for (int i = 0; i < count; i++) {
            Rect rectCalcBounds = calcBounds(i, paint);
            int i2 = rectCalcBounds.right - rectCalcBounds.left;
            int i3 = rectCalcBounds.bottom - rectCalcBounds.top;
            rectCalcBounds.left = (((getWidth() / 2) - (i2 / 2)) - this.currentScroll) + (getWidth() * i);
            rectCalcBounds.right = rectCalcBounds.left + i2;
            rectCalcBounds.top = 0;
            rectCalcBounds.bottom = i3;
            arrayList.add(rectCalcBounds);
        }
        return arrayList;
    }

    private Rect calcBounds(int i, Paint paint) {
        String title = getTitle(i);
        Rect rect = new Rect();
        rect.right = (int) paint.measureText(title);
        rect.bottom = (int) (paint.descent() - paint.ascent());
        return rect;
    }

    private String getTitle(int i) {
        String str = "title " + i;
        TitleInterface titleInterface = this.titleProvider;
        return titleInterface != null ? titleInterface.getTitleString(i) : str;
    }

    @Override // com.mohen.edu.main.view.FlowIndicator
    public void onScrolled(int i, int i2, int i3, int i4) {
        this.currentScroll = i;
        invalidate();
    }

    @Override // com.mohen.edu.main.view.MyViewFlow.ViewSwitchListener
    public void onSwitched(View view, int i) {
        this.currentPosition = i;
        invalidate();
    }

    @Override // com.mohen.edu.main.view.FlowIndicator
    public void setViewFlow(MyViewFlow myViewFlow) {
        this.viewFlow = myViewFlow;
        this.currentPosition = myViewFlow.getSelectedItemPosition();
        invalidate();
    }

    public void setTitleProvider(TitleInterface titleInterface) {
        this.titleProvider = titleInterface;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalStateException("ViewFlow can only be used in EXACTLY mode.");
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        Rect rect = new Rect();
        rect.bottom = (int) (this.paintText.descent() - this.paintText.ascent());
        return (rect.bottom - rect.top) + ((int) this.footerTriangleHeight) + ((int) this.footerLineHeight) + 10;
    }

    private Typeface getTypefaceByIndex(int i) {
        if (i == 1) {
            return Typeface.SANS_SERIF;
        }
        if (i == 2) {
            return Typeface.SERIF;
        }
        if (i == 3) {
            return Typeface.MONOSPACE;
        }
        return Typeface.DEFAULT;
    }
}
