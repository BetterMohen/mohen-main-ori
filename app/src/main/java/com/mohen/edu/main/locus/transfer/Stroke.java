package com.mohen.edu.main.locus.transfer;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Stroke {
    private List<StylusPoint> StylusPoints;
    public DrawingAttributes drawingAttributes;

    public Stroke(List<StylusPoint> list, DrawingAttributes drawingAttributes) {
        this.StylusPoints = list;
        this.drawingAttributes = drawingAttributes;
    }

    public List<StylusPoint> getStylusPoints() {
        return this.StylusPoints;
    }

    public void setStylusPoints(List<StylusPoint> list) {
        this.StylusPoints = list;
    }

    public DrawingAttributes getDrawingAttributes() {
        return this.drawingAttributes;
    }

    public void setDrawingAttributes(DrawingAttributes drawingAttributes) {
        this.drawingAttributes = drawingAttributes;
    }
}
