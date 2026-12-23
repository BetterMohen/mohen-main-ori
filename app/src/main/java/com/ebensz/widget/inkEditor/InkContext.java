package com.ebensz.widget.inkEditor;

import android.util.Log;
import com.ebensz.widget.inkEditor.canvas.CanvasManager;
import com.ebensz.widget.inkEditor.selection.OnBeforeWriteListener;
import com.ebensz.widget.inkEditor.selection.SelectionInfoManager;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import com.ebensz.widget.inkEditor.shapes.StrokeShape;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class InkContext {
    private static InkContext editor;
    private ColorManager colorManager;
    public AbstractShape mDefaultShapeModule;
    private OptionsManager optionsManager;
    private SelectionInfoManager selectionManager;
    private CanvasManager svgCanvasManager;
    private EditorToolkit toolkit;

    /* JADX INFO: renamed from: sw */
    public boolean f63sw = false;

    /* JADX INFO: renamed from: hw */
    public boolean f62hw = false;
    public OnBeforeWriteListener listener = null;
    protected HashSet<AbstractShape> shapeModules = new HashSet<>();

    public boolean isHw() {
        return this.f62hw;
    }

    public void setHw(boolean z) {
        this.f62hw = z;
    }

    public boolean isSw() {
        return this.f63sw;
    }

    public void setSw(boolean z) {
        Log.d("JASON", String.valueOf(z));
        this.f63sw = z;
    }

    public void setOnBeforWriteListener(OnBeforeWriteListener onBeforeWriteListener) {
        this.listener = onBeforeWriteListener;
    }

    protected InkContext() {
        init();
    }

    private void init() {
        this.toolkit = new EditorToolkit();
        this.svgCanvasManager = new CanvasManager();
        this.selectionManager = new SelectionInfoManager(this);
        this.optionsManager = new OptionsManager(this);
        this.colorManager = new ColorManager(this);
        StrokeShape strokeShape = new StrokeShape(this);
        this.mDefaultShapeModule = strokeShape;
        this.shapeModules.add(strokeShape);
    }

    public CanvasManager getCanvasManager() {
        return this.svgCanvasManager;
    }

    public EditorToolkit getSVGToolkit() {
        return this.toolkit;
    }

    public SelectionInfoManager getSelectionManager() {
        return this.selectionManager;
    }

    public HashSet<AbstractShape> getShapeModules() {
        return this.shapeModules;
    }

    public OptionsManager getOptionsManager() {
        return this.optionsManager;
    }

    public ColorManager getColorManager() {
        return this.colorManager;
    }

    public static InkContext getInstance() {
        if (editor == null) {
            editor = new InkContext();
        }
        return editor;
    }
}
