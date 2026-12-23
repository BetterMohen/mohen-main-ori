package com.ebensz.widget.inkBrowser.bridge;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.gvt.CompositeGraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;

/* JADX INFO: loaded from: classes.dex */
public class SVGGElementBridge extends AbstractGraphicsNodeBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 31;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 0;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public boolean isComposite() {
        return true;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public Bridge getInstance() {
        return new SVGGElementBridge();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new CompositeGraphicsNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (super.onMutation(mutationEvent)) {
            return false;
        }
        int eventType = mutationEvent.getEventType();
        if (eventType != 0 && eventType != 1) {
            return false;
        }
        Element element = this.mBridgeContext.getElement(mutationEvent.getTargetNode());
        GraphicsNode relatedNode = mutationEvent.getRelatedNode();
        if (eventType == 0) {
            this.mBridgeContext.getGVTBuilder().buildElement(this.mBridgeContext, relatedNode, element);
        } else {
            element.removeChild(this.mBridgeContext.getElement(relatedNode));
        }
        return true;
    }
}
