package com.ebensz.widget.inkBrowser.bridge;

import android.graphics.Matrix;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;
import com.ebensz.widget.inkBrowser.gvt.MutationEventListener;
import com.ebensz.widget.inkBrowser.hand.HandElementImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractGraphicsNodeBridge implements GraphicsNodeBridge, MutationEventListener {
    protected BridgeContext mBridgeContext;

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public boolean getDisplay(Element element) {
        return true;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public Bridge getInstance() {
        return this;
    }

    protected abstract GraphicsNode instantiateGraphicsNode();

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public boolean isComposite() {
        return false;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public GraphicsNode createGraphicsNode(BridgeContext bridgeContext, Element element) {
        GraphicsNode graphicsNodeInstantiateGraphicsNode = instantiateGraphicsNode();
        Value attribute = element.getAttribute(1);
        if (attribute != null) {
            graphicsNodeInstantiateGraphicsNode.setTransform(SVGUtilities.convertTransform(attribute));
        }
        Value attribute2 = element.getAttribute(2);
        if (attribute2 != null) {
            graphicsNodeInstantiateGraphicsNode.setVisible(SVGUtilities.convertBoolean(attribute2, true));
        }
        return graphicsNodeInstantiateGraphicsNode;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildGraphicsNode(BridgeContext bridgeContext, Element element, GraphicsNode graphicsNode) {
        initializeDynamicSupport(bridgeContext, element, graphicsNode);
    }

    protected void initializeDynamicSupport(BridgeContext bridgeContext, Element element, GraphicsNode graphicsNode) {
        if (bridgeContext.isInteractive() || !bridgeContext.isReadOnly()) {
            bridgeContext.bind(element, graphicsNode);
            this.mBridgeContext = bridgeContext;
            if (bridgeContext.isReadOnly()) {
                return;
            }
            graphicsNode.setMutationEventListener(this);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (mutationEvent.getEventType() == 2) {
            Element element = this.mBridgeContext.getElement(mutationEvent.getTargetNode());
            Element element2 = this.mBridgeContext.getElement(mutationEvent.getRelatedNode());
            if (element != null && element2 != null && (element instanceof HandElementImpl)) {
                ((HandElementImpl) element).setLastChild(element2);
            }
        }
        if (mutationEvent.getEventType() != 2) {
            return false;
        }
        int attrName = mutationEvent.getAttrName();
        if (attrName != 1 && attrName != 2) {
            return false;
        }
        GraphicsNode targetNode = mutationEvent.getTargetNode();
        Element element3 = this.mBridgeContext.getElement(targetNode);
        if (attrName == 1) {
            element3.setAttribute(attrName, SVGUtilities.convertTransform(targetNode.getTransform()));
        } else {
            element3.setAttribute(attrName, SVGUtilities.convertBoolean(Boolean.valueOf(targetNode.isVisible())));
        }
        return true;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public Element createElement(BridgeContext bridgeContext, GraphicsNode graphicsNode) {
        return bridgeContext.getDocument().createElement(getLocalName());
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        Matrix transform = graphicsNode.getTransform();
        if (transform != null && !transform.isIdentity()) {
            element.setAttribute(1, SVGUtilities.convertTransform(transform));
        }
        if (!graphicsNode.isVisible()) {
            element.setAttribute(2, SVGUtilities.convertBoolean(false));
        }
        initializeDynamicSupport(bridgeContext, element, graphicsNode);
    }
}
