package com.ebensz.widget.inkEditor.selection;

import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public interface SelectionChangedListener {
    void selectionChanged(HashSet<GraphicsNode> hashSet);
}
