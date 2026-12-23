package com.ebensz.widget.inkBrowser.bridge;

import android.graphics.Paint;
import android.graphics.Path;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;
import com.ebensz.widget.inkBrowser.gvt.ShapeNode;

/* JADX INFO: loaded from: classes.dex */
public class SVGShapeElementBridge extends AbstractGraphicsNodeBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 32;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 1;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new ShapeNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public GraphicsNode createGraphicsNode(BridgeContext bridgeContext, Element element) {
        ShapeNode shapeNode = (ShapeNode) super.createGraphicsNode(bridgeContext, element);
        if (shapeNode != null) {
            buildShape(bridgeContext, element, shapeNode);
        }
        return shapeNode;
    }

    protected void buildShape(BridgeContext bridgeContext, Element element, ShapeNode shapeNode) {
        Value attribute = element.getAttribute(4);
        if (attribute != null) {
            shapeNode.setStrokeWidth(SVGUtilities.convertFloat(attribute, 1.0f));
        }
        Value attribute2 = element.getAttribute(5);
        if (attribute2 != null) {
            shapeNode.setStrokeColor(SVGUtilities.convertInt(attribute2, -16777216));
        }
        Value attribute3 = element.getAttribute(6);
        if (attribute3 != null) {
            shapeNode.setStyle(SVGUtilities.convertPaintStyle(attribute3, ShapeNode.DEFAULT_PAINT_STYLE));
        }
        Value attribute4 = element.getAttribute(7);
        if (attribute4 != null) {
            shapeNode.setPathData(SVGUtilities.convertInt(attribute4, 0));
        }
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public Bridge getInstance() {
        return new SVGShapeElementBridge();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (super.onMutation(mutationEvent) || mutationEvent.getEventType() != 2) {
            return false;
        }
        ShapeNode shapeNode = (ShapeNode) mutationEvent.getTargetNode();
        Element element = this.mBridgeContext.getElement(shapeNode);
        int attrName = mutationEvent.getAttrName();
        if (attrName == 4) {
            element.setAttribute(4, SVGUtilities.convertFloat(shapeNode.getStrokeWidth()));
            return true;
        }
        if (attrName == 5) {
            element.setAttribute(5, SVGUtilities.convertInt(shapeNode.getStrokeColor()));
            return true;
        }
        if (attrName == 6) {
            element.setAttribute(6, SVGUtilities.convertInt(shapeNode.getStyle().ordinal()));
            return true;
        }
        if (attrName != 7) {
            return false;
        }
        element.setAttribute(7, SVGUtilities.convertInt(shapeNode.getPathData()));
        return true;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        super.buildElement(bridgeContext, graphicsNode, element);
        ShapeNode shapeNode = (ShapeNode) graphicsNode;
        float strokeWidth = shapeNode.getStrokeWidth();
        if (strokeWidth != 1.0f) {
            element.setAttribute(4, SVGUtilities.convertFloat(strokeWidth));
        }
        int strokeColor = shapeNode.getStrokeColor();
        if (strokeColor != -16777216) {
            element.setAttribute(5, SVGUtilities.convertInt(strokeColor));
        }
        Paint.Style style = shapeNode.getStyle();
        int iOrdinal = style.ordinal();
        if (style != ShapeNode.DEFAULT_PAINT_STYLE) {
            element.setAttribute(6, SVGUtilities.convertInt(iOrdinal));
        }
        Path shape = shapeNode.getShape();
        if (shape == null || shape.isEmpty()) {
            return;
        }
        element.setAttribute(7, SVGUtilities.convertInt(shapeNode.getPathData()));
    }
}
