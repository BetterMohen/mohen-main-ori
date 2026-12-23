package com.ebensz.widget.inkEditor.selection;

import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class SelectionInfoManager {
    public static final int NONE_MODE = 0;
    public static final int REGULAR_MODE = 1;
    private AbstractShape drawingShape;
    private InkContext mInkContext;
    private int selectionMode = 1;

    public SelectionInfoManager(InkContext inkContext) {
        this.mInkContext = inkContext;
    }

    public void setSelectionMode(int i, AbstractShape abstractShape) {
        this.selectionMode = i;
        this.drawingShape = abstractShape;
        for (InkCanvas inkCanvas : this.mInkContext.getCanvasManager().getCanvases()) {
            inkCanvas.getSelection().selectionModeChanged();
            inkCanvas.getSelection().setSelectionSubMode(0);
        }
    }

    public void setDrawingShape(AbstractShape abstractShape) {
        this.drawingShape = abstractShape;
    }

    public AbstractShape getDrawingShape() {
        return this.drawingShape;
    }

    public int getSelectionMode() {
        return this.selectionMode;
    }

    public void setToNoneMode() {
        this.selectionMode = 0;
        this.drawingShape = null;
        Iterator<InkCanvas> it = this.mInkContext.getCanvasManager().getCanvases().iterator();
        while (it.hasNext()) {
            it.next().getSelection().setSelectionSubMode(0);
        }
    }

    public void setToRegularMode() {
        this.selectionMode = 1;
        this.drawingShape = null;
        Iterator<InkCanvas> it = this.mInkContext.getCanvasManager().getCanvases().iterator();
        while (it.hasNext()) {
            it.next().getSelection().setSelectionSubMode(0);
        }
    }
}
