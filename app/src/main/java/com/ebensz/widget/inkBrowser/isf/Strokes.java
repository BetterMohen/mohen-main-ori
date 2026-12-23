package com.ebensz.widget.inkBrowser.isf;

import android.graphics.Matrix;
import android.graphics.Path;
import com.ebensz.widget.inkBrowser.InkBrowser;
import com.ebensz.widget.inkBrowser.gvt.StrokeNode;

/* JADX INFO: loaded from: classes.dex */
public class Strokes {
    private static InkBrowser gInkBrowser;
    protected int mColor;
    protected byte[] mISFData;
    protected Path mOutlinePath;

    public int getColor() {
        return this.mColor;
    }

    public Path getOutline() {
        return this.mOutlinePath;
    }

    public void setOutline(Path path) {
        this.mOutlinePath = path;
    }

    public byte[] getIsfData() {
        return this.mISFData;
    }

    public void setIsfData(byte[] bArr) {
        this.mISFData = bArr;
        StrokeNode stroke = gInkBrowser.parseStroke(this);
        this.mOutlinePath = stroke.getOutline();
        this.mColor = stroke.getStrokeColor();
    }

    public void move(float f, float f2) {
        StrokeNode stroke = gInkBrowser.parseStroke(this);
        stroke.move(f, f2);
        Strokes strokesSerializeStroke = gInkBrowser.serializeStroke(stroke);
        this.mISFData = strokesSerializeStroke.mISFData;
        this.mOutlinePath = strokesSerializeStroke.mOutlinePath;
    }

    public void transform(Matrix matrix) {
        StrokeNode stroke = gInkBrowser.parseStroke(this);
        stroke.setTransform(matrix);
        Strokes strokesSerializeStroke = gInkBrowser.serializeStroke(stroke);
        this.mISFData = strokesSerializeStroke.mISFData;
        this.mOutlinePath = strokesSerializeStroke.mOutlinePath;
    }

    static {
        InkBrowser inkBrowser = new InkBrowser();
        gInkBrowser = inkBrowser;
        inkBrowser.init();
    }
}
