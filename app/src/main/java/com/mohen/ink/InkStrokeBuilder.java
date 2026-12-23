package com.mohen.ink;

import android.util.Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkStrokeBuilder {
    private static String TAG = "InkStrokeBuilder";
    private InkStroke stroke;

    public InkStroke getStroke() {
        return this.stroke;
    }

    public InkStroke createStoke(List<InkPoint> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        InkStroke inkStroke = new InkStroke();
        Iterator<InkPoint> it = list.iterator();
        while (it.hasNext()) {
            inkStroke.addPoint(it.next());
        }
        return inkStroke;
    }

    public void beginStroke(InkPoint inkPoint) {
        if (this.stroke != null) {
            Log.w(TAG, "Stroke builder is building a stroke, it hasn't finished yet. Calling beginStroke will cause builder drop the unfinished stroke.");
        }
        InkStroke inkStroke = new InkStroke();
        this.stroke = inkStroke;
        inkStroke.addPoint(inkPoint);
    }

    public void appendToStroke(InkPoint inkPoint) {
        this.stroke.addPoint(inkPoint);
    }

    public InkStroke endStroke(InkPoint inkPoint) {
        this.stroke.addPoint(inkPoint);
        InkStroke inkStroke = this.stroke;
        this.stroke = null;
        return inkStroke;
    }
}
