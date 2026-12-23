package com.ebensz.widget.inkEditor.shapes;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.FloatMath;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ShapeToolkit {
    static final PointF TMP_POINTF = new PointF();
    static final float[] TMP_POINT = new float[2];

    public static AbstractShape getShapeModule(InkContext inkContext, GraphicsNode graphicsNode) {
        if (graphicsNode == null) {
            return null;
        }
        for (AbstractShape abstractShape : inkContext.getShapeModules()) {
            if (abstractShape.isElementTypeSupported(graphicsNode)) {
                return abstractShape;
            }
        }
        return null;
    }

    public static PointF getAngleSincos(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        float f4 = pointF2.y;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = pointF3.x - f;
        float f8 = pointF3.y - f2;
        float fSqrt = FloatMath.sqrt(((f5 * f5) + (f6 * f6)) * ((f7 * f7) + (f8 * f8)));
        float f9 = (f5 * f7) + (f6 * f8);
        float f10 = (f5 * f8) - (f6 * f7);
        PointF pointF4 = TMP_POINTF;
        pointF4.x = f10 / fSqrt;
        pointF4.y = f9 / fSqrt;
        return pointF4;
    }

    public static UndoRedoAction getUndoRedoAction(String str, Runnable runnable, Runnable runnable2, HashSet<GraphicsNode> hashSet) {
        return new UndoRedoAction(str, runnable, runnable2, runnable, hashSet);
    }

    public static void mapPoint(float f, float f2, Matrix matrix, PointF pointF) {
        float[] fArr = TMP_POINT;
        fArr[0] = f;
        fArr[1] = f2;
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
    }

    public static RectF getNodeBounds(InkCanvas inkCanvas, GraphicsNode graphicsNode) {
        RectF rectF = new RectF(getNodeBounds(graphicsNode));
        inkCanvas.mViewMatrix.mapRect(rectF);
        return rectF;
    }

    public static RectF getNodeBounds(GraphicsNode graphicsNode) {
        return graphicsNode.getGlobalBounds();
    }

    public static RectF getNodeGeometryBounds(InkCanvas inkCanvas, GraphicsNode graphicsNode) {
        if (getNodeGeometryBounds(graphicsNode) == null) {
            return null;
        }
        RectF rectF = new RectF(getNodeGeometryBounds(graphicsNode));
        inkCanvas.mViewMatrix.mapRect(rectF);
        return rectF;
    }

    public static RectF getNodeGeometryBounds(GraphicsNode graphicsNode) {
        if (graphicsNode != null) {
            return graphicsNode.getGlobalGeometryBounds();
        }
        return null;
    }

    public static Path getNodeOutline(GraphicsNode graphicsNode) {
        if (graphicsNode != null) {
            return graphicsNode.getGlobalOutline();
        }
        return null;
    }
}
