package com.ebensz.widget.inkEditor.canvas;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class CanvasView extends View {
    private InkCanvas mSvgCanvas;

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return true;
    }

    public CanvasView(Context context) {
        super(context);
    }

    public void setCanvas(InkCanvas inkCanvas) {
        this.mSvgCanvas = inkCanvas;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mSvgCanvas.setCanvasSize(i, i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.mSvgCanvas.paintComponent(canvas);
    }
}
