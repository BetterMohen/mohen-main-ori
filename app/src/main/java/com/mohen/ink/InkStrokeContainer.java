package com.mohen.ink;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkStrokeContainer {
    private String TAG = "InkStrokeContainer";
    private List<InkStroke> strokes = new ArrayList();

    protected InkStrokeContainer() {
    }

    public void addStroke(InkStroke inkStroke) {
        if (inkStroke == null) {
            return;
        }
        this.strokes.add(inkStroke);
    }

    public void addStrokes(List<InkStroke> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.strokes.addAll(list);
    }

    public void clear() {
        this.strokes.clear();
    }

    public void eraseStrokes(List<InkStroke> list) {
        if (list == null) {
            return;
        }
        Iterator<InkStroke> it = list.iterator();
        while (it.hasNext()) {
            this.strokes.remove(it.next());
        }
    }

    public List<InkStroke> closestStrokes(InkPoint inkPoint) {
        if (inkPoint == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (InkStroke inkStroke : getStrokes()) {
            if (inkStroke.isPointInStroke(inkPoint)) {
                arrayList.add(inkStroke);
                break;
            }
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    public List<InkStroke> getStrokes() {
        return new ArrayList(this.strokes);
    }
}
