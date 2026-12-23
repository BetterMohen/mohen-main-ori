package com.ebensz.widget.inkBrowser.bridge;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;
import com.ebensz.widget.inkBrowser.gvt.ShapeNode;
import com.ebensz.widget.inkBrowser.gvt.StrokeNode;

/* JADX INFO: loaded from: classes.dex */
public class StrokeElementBridge extends SVGShapeElementBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 33;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 0;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new StrokeNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge
    protected void buildShape(BridgeContext bridgeContext, Element element, ShapeNode shapeNode) {
        super.buildShape(bridgeContext, element, shapeNode);
        StrokeNode strokeNode = (StrokeNode) shapeNode;
        Value attribute = element.getAttribute(8);
        if (attribute != null) {
            strokeNode.setStrokeData(SVGUtilities.convertInt(attribute, 0), false);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        super.buildElement(bridgeContext, graphicsNode, element);
        int strokeData = ((StrokeNode) graphicsNode).getStrokeData();
        if (strokeData != 0) {
            element.setAttribute(8, SVGUtilities.convertInt(strokeData));
        }
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (super.onMutation(mutationEvent) || mutationEvent.getEventType() != 2) {
            return false;
        }
        int attrName = mutationEvent.getAttrName();
        StrokeNode strokeNode = (StrokeNode) mutationEvent.getTargetNode();
        if (attrName != 8) {
            return false;
        }
        this.mBridgeContext.getElement(strokeNode).setAttribute(attrName, SVGUtilities.convertInt(strokeNode.getStrokeData()));
        return true;
    }
}
