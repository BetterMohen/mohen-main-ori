package com.mohen.edu.main.svg;

import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class SelectableSingleShape extends AbstractShape {
    public SelectableSingleShape(InkContext inkContext) {
        super(inkContext);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        return DynamicSVGSelectionItem.getSelectionItems(inkCanvas, hashSet, ShapeToolkit.getNodeGeometryBounds(inkCanvas, hashSet.iterator().next()));
    }
}
