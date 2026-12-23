package com.mohen.edu.main.svg;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.EditText;
import com.ebensz.util.Log;
import com.ebensz.widget.svgBrowser.gvt.TextNode;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class SvgTextEditor extends EditText {
    private static final float MAX_FONT_SIZE = 20.0f;
    private static final float MIN_FONT_SIZE = 5.0f;
    public static final String TAG = "SvgTextEditor";
    private static final BoringLayout.Metrics UNKNOWN_BORING = new BoringLayout.Metrics();
    private String mFontName;
    private boolean mModified;
    private Rect mTempRect;
    private RectF mTempRectF;
    private TextNode mTextNode;

    private void createLayout() {
        getRight();
        getLeft();
        getCompoundPaddingLeft();
        getCompoundPaddingRight();
    }

    public SvgTextEditor(Context context) {
        super(context, null);
        this.mTempRectF = new RectF();
        this.mTempRect = new Rect();
    }

    public SvgTextEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTempRectF = new RectF();
        this.mTempRect = new Rect();
    }

    public SvgTextEditor(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTempRectF = new RectF();
        this.mTempRect = new Rect();
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setModified(true);
    }

    public void tryChangeTextContentSize(float f, float f2) {
        Layout layout = getLayout();
        if (layout != null) {
            int height = layout.getHeight();
            float textSize = getTextSize();
            float fSqrt = (int) Math.sqrt((f * f2) / ((layout.getWidth() * height) / (textSize * textSize)));
            if (fSqrt > MAX_FONT_SIZE) {
                fSqrt = 20.0f;
            }
            float f3 = height;
            if (fSqrt > f3) {
                fSqrt = f3;
            }
            if (fSqrt > layout.getWidth()) {
                fSqrt = layout.getWidth();
            }
            if (fSqrt < MIN_FONT_SIZE) {
                fSqrt = 5.0f;
            }
            if (Math.abs(getTextSize() - fSqrt) > 0.5f) {
                Log.d(TAG, "new fontSize:" + fSqrt);
                setTextSize(fSqrt);
            }
        }
    }

    public void tryChangeTextContentSize() {
        ScaleLayout.LayoutParams layoutParams = (ScaleLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            tryChangeTextContentSize(layoutParams.width, layoutParams.height);
        }
    }

    public void setModified(boolean z) {
        this.mModified = z;
    }

    public boolean isModified() {
        return this.mModified || this.mTextNode.mStatus == 1;
    }

    public void setShapeNode(TextNode textNode) {
        if (textNode != null && textNode != this.mTextNode) {
            setTextColor(textNode.getTextColor());
            setTextContent(textNode.getTextContent());
            this.mTextNode = textNode;
            return;
        }
        this.mTextNode = textNode;
    }

    public TextNode getShapeNode() {
        return this.mTextNode;
    }

    public void reposition(RectF rectF) {
        reposition(rectF, true);
    }

    public void reposition(RectF rectF, boolean z) {
        Rect rect = this.mTempRect;
        rectF.round(rect);
        ScaleLayout.LayoutParams layoutParams = (ScaleLayout.LayoutParams) getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.x == rect.left && layoutParams.y == rect.top && layoutParams.width == rect.width() && layoutParams.height == rect.height()) {
                return;
            }
            layoutParams.x = rect.left;
            layoutParams.y = rect.top;
            layoutParams.width = rect.width();
            layoutParams.height = rect.height();
            setLayoutParams(layoutParams);
            if (z) {
                tryChangeTextContentSize(layoutParams.width, layoutParams.height);
            }
            setModified(true);
        }
    }

    public void transform(Matrix matrix) {
        TextNode textNode;
        if (matrix == null || (textNode = this.mTextNode) == null) {
            return;
        }
        matrix.mapRect(this.mTempRectF, textNode.getTextContent().mArea);
        reposition(this.mTempRectF);
    }

    public void getTextContent(TextNode.TextContent textContent) {
        ScaleLayout.LayoutParams layoutParams = (ScaleLayout.LayoutParams) getLayoutParams();
        textContent.setEditArea(new RectF(layoutParams.x, layoutParams.y, layoutParams.x + layoutParams.width, layoutParams.y + layoutParams.height));
        Layout layout = getLayout();
        if (layout == null) {
            Log.w(TAG, "getTextContent(): getLayout() return null,");
            createLayout();
            layout = getLayout();
            if (layout == null) {
                return;
            }
        }
        textContent.mContent = layout.getText().toString();
        textContent.mSpacingMult = layout.getSpacingMultiplier();
        textContent.mSpacingAdd = layout.getSpacingAdd();
        int lineCount = layout.getLineCount();
        int[] iArr = new int[lineCount];
        textContent.mLinesStart = iArr;
        float[] fArr = new float[lineCount * 2];
        textContent.mLinesLeftBottom = fArr;
        if (textContent.mContent.length() == 0) {
            return;
        }
        float f = layoutParams.x;
        float f2 = layoutParams.y;
        for (int i = 0; i < lineCount; i++) {
            iArr[i] = layout.getLineStart(i);
            int i2 = i * 2;
            fArr[i2] = layout.getLineLeft(i) + f;
            fArr[i2 + 1] = layout.getLineBaseline(i) + f2;
        }
        textContent.mFontFamily = this.mFontName;
        textContent.mFontSize = (int) getTextSize();
        int style = getTypeface() != null ? getTypeface().getStyle() : 0;
        TextPaint paint = getPaint();
        if (paint.isFakeBoldText()) {
            style |= 1;
        }
        if (paint.getTextSkewX() != 0.0f) {
            style |= 2;
        }
        textContent.mFontStyle = style;
    }

    public Path getTextOutline() {
        Layout layout = getLayout();
        String strReplaceAll = layout.getText().toString().replaceAll(StringUtils.LF, StringUtils.CR);
        int lineCount = layout.getLineCount();
        ScaleLayout.LayoutParams layoutParams = (ScaleLayout.LayoutParams) getLayoutParams();
        float f = layoutParams.x;
        float f2 = layoutParams.y;
        float f3 = layoutParams.y + layoutParams.height;
        TextPaint paint = getPaint();
        Path path = new Path();
        Path path2 = new Path();
        for (int i = 0; i < lineCount && (i == 0 || layout.getLineBaseline(i) + f2 <= f3); i++) {
            paint.getTextPath(strReplaceAll, layout.getLineStart(i), layout.getLineEnd(i), f + layout.getLineLeft(i), f2 + layout.getLineBaseline(i), path2);
            path.addPath(path2);
        }
        return path;
    }

    public void setTextContent(TextNode.TextContent textContent) {
        reposition(textContent.mArea, false);
        setText(textContent.mContent);
        setTextSize(textContent.mFontSize);
        setLineSpacing(textContent.mSpacingAdd, textContent.mSpacingMult);
        this.mFontName = textContent.mFontFamily;
        setTypeface(Typeface.create(textContent.mFontFamily, textContent.mFontStyle), textContent.mFontStyle);
        setTextColor(Color.rgb(48, 48, 48));
        setModified(false);
    }
}
