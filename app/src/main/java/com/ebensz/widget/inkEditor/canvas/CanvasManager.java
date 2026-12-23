package com.ebensz.widget.inkEditor.canvas;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class CanvasManager {
    private InkCanvas mCurrentCanvas;
    private List<InkCanvas> mCanvases = new CopyOnWriteArrayList();
    private Set<CanvasesListener> handlesListeners = new CopyOnWriteArraySet();

    public void addCanvasesListener(CanvasesListener canvasesListener) {
        this.handlesListeners.add(canvasesListener);
    }

    public void removeCanvasesListener(CanvasesListener canvasesListener) {
        this.handlesListeners.remove(canvasesListener);
    }

    public List<InkCanvas> getCanvases() {
        return this.mCanvases;
    }

    public void addSVGCanvas(InkCanvas inkCanvas) {
        this.mCanvases.add(inkCanvas);
    }

    public void removeSVGCanvas(InkCanvas inkCanvas) {
        if (this.mCurrentCanvas == inkCanvas) {
            setCurrentCanvas(null);
        }
        this.mCanvases.remove(inkCanvas);
    }

    public void setCurrentCanvas(InkCanvas inkCanvas) {
        if (this.mCurrentCanvas != inkCanvas) {
            this.mCurrentCanvas = inkCanvas;
            canvasChanged();
        }
    }

    public InkCanvas getCurrentCanvas() {
        return this.mCurrentCanvas;
    }

    public void canvasChanged() {
        for (CanvasesListener canvasesListener : this.handlesListeners) {
            if (canvasesListener != null) {
                canvasesListener.canvasChanged(this.mCurrentCanvas, this.mCanvases);
            }
        }
    }

    public void canvasContentChanged() {
        for (CanvasesListener canvasesListener : this.handlesListeners) {
            if (canvasesListener != null) {
                canvasesListener.canvasContentChanged(this.mCurrentCanvas);
                canvasesListener.canvasSizeChanged(this.mCurrentCanvas);
            }
        }
    }

    public void canvasSizeChanged() {
        for (CanvasesListener canvasesListener : this.handlesListeners) {
            if (canvasesListener != null) {
                canvasesListener.canvasSizeChanged(this.mCurrentCanvas);
            }
        }
    }
}
