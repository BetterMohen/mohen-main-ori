package com.mohen.edu.main.svg;

import com.ebensz.widget.inkEditor.InkContext;

/* JADX INFO: loaded from: classes.dex */
public class SVGContext extends InkContext {
    private static SVGContext editor;

    private SVGContext() {
        this.shapeModules.add(new ImageShape(this));
        this.shapeModules.add(new FigureShape(this));
        this.shapeModules.add(new TextShape(this));
    }

    public static SVGContext getInstance() {
        if (editor == null) {
            editor = new SVGContext();
        }
        return editor;
    }
}
