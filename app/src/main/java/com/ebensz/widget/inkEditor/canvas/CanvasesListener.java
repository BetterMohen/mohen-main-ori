package com.ebensz.widget.inkEditor.canvas;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class CanvasesListener {
    public abstract void canvasChanged(InkCanvas inkCanvas, List<InkCanvas> list);

    public void canvasContentChanged(InkCanvas inkCanvas) {
    }

    public void canvasSizeChanged(InkCanvas inkCanvas) {
    }
}
