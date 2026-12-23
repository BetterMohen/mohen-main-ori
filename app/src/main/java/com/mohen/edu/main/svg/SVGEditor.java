package com.mohen.edu.main.svg;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.ebensz.widget.InkEditor;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.CanvasView;

/* JADX INFO: loaded from: classes.dex */
public class SVGEditor extends InkEditor {
    private SVGCanvas mSvgCanvas;

    public void setThemeImage(String str) {
    }

    public void svgRestart() {
    }

    public void svgStop() {
    }

    public SVGEditor(Context context) {
        super(context);
    }

    public SVGEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ebensz.widget.InkEditor
    public InkContext getInkContext() {
        if (gContext == null) {
            gContext = SVGContext.getInstance();
        }
        return gContext;
    }

    public void parse(byte[] bArr, byte[] bArr2, String str) {
        this.mSvgCanvas.parse(bArr, bArr2, str);
        invalidate();
    }

    public byte[] getImageBuffer() {
        return this.mSvgCanvas.getSvgBrowser().getImageBuffer();
    }

    public String getTextBuffer() {
        return this.mSvgCanvas.getSvgBrowser().getTextBuffer();
    }

    public String getSvgString() {
        return this.mSvgCanvas.getSvgBrowser().getXMLString();
    }

    public void setSvgString(String str) {
        this.mSvgCanvas.setSVGString(str);
        invalidate();
    }

    public void newSvgDocument(float f, float f2) {
        this.mSvgCanvas.getSvgBrowser().newSvgDocument(f, f2);
    }

    public byte[] getSvgThumb(int i, int i2) {
        return this.mSvgCanvas.getSvgBrowser().getThumbnail(i, i2);
    }

    public byte[] getSvgRegion(Rect rect) {
        return this.mSvgCanvas.getSvgBrowser().getPartPicture(rect);
    }

    public int getSvgRecognize(RectF rectF, int[] iArr) {
        return this.mSvgCanvas.getSvgBrowser().getHandwriting(rectF, iArr);
    }

    public void addImage(Bitmap bitmap, RectF rectF) {
        ((ImageShape) getAllShapes()[InkEditor.SupportedShape.Image.ordinal()]).addImage(this.mSvgCanvas, bitmap, rectF);
    }

    public void insertText() {
        ((TextShape) getAllShapes()[InkEditor.SupportedShape.Text.ordinal()]).insertText();
    }

    @Override // com.ebensz.widget.InkEditor
    protected void init() {
        if (this.mInkCanvas == null) {
            getAllShapes()[DEFAULT_SHAPE.ordinal()].notifyDrawingMode();
            this.mCanvasView = new CanvasView(this.mActivity);
            SVGCanvas sVGCanvas = new SVGCanvas(this);
            this.mSvgCanvas = sVGCanvas;
            sVGCanvas.init();
            this.mInkCanvas = this.mSvgCanvas;
            this.mCanvasView.setCanvas(this.mInkCanvas);
        }
    }

    public void SVGCanvas() {
        SVGCanvas sVGCanvas = new SVGCanvas(this);
        this.mSvgCanvas = sVGCanvas;
        sVGCanvas.init();
        this.mInkCanvas = this.mSvgCanvas;
    }
}
