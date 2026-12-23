package com.ebensz.widget.inkBrowser.bridge;

import android.graphics.RectF;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.gvt.CanvasGraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;

/* JADX INFO: loaded from: classes.dex */
public class SVGSVGElementBridge extends SVGGElementBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.SVGGElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 30;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGGElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 4;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGGElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public Bridge getInstance() {
        return new SVGSVGElementBridge();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGGElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new CanvasGraphicsNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public GraphicsNode createGraphicsNode(BridgeContext bridgeContext, Element element) {
        CanvasGraphicsNode canvasGraphicsNode = (CanvasGraphicsNode) super.createGraphicsNode(bridgeContext, element);
        canvasGraphicsNode.setDocumentRect(SVGUtilities.convertRectF(element.getAttribute(3)));
        return canvasGraphicsNode;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGGElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (super.onMutation(mutationEvent) || mutationEvent.getEventType() != 2 || mutationEvent.getAttrName() != 3) {
            return false;
        }
        CanvasGraphicsNode canvasGraphicsNode = (CanvasGraphicsNode) mutationEvent.getTargetNode();
        this.mBridgeContext.getElement(canvasGraphicsNode).setAttribute(3, SVGUtilities.convertRectF(canvasGraphicsNode.getDocumentRect()));
        return true;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        super.buildElement(bridgeContext, graphicsNode, element);
        RectF documentRect = ((CanvasGraphicsNode) graphicsNode).getDocumentRect();
        if (documentRect != null) {
            element.setAttribute(3, SVGUtilities.convertRectF(documentRect));
        }
    }
}
