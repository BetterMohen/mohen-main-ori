package com.mohen.edu.main.svg;

import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.InkContext;

/* JADX INFO: loaded from: classes.dex */
public class ManyShape extends MultiAbstractShape {
    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean isElementTypeSupported(GraphicsNode graphicsNode) {
        return false;
    }

    public ManyShape(InkContext inkContext) {
        super(inkContext);
        this.shapeModuleId = "ManyShape";
    }
}
