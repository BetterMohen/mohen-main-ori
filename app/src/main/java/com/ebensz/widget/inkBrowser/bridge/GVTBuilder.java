package com.ebensz.widget.inkBrowser.bridge;

import com.ebensz.util.HaltingThread;
import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Node;
import com.ebensz.widget.inkBrowser.gvt.CanvasGraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.CompositeGraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.RootGraphicsNode;

/* JADX INFO: loaded from: classes.dex */
public class GVTBuilder {
    public RootGraphicsNode buildBlank(BridgeContext bridgeContext, Document document, float f, float f2) {
        GraphicsNodeBridge graphicsNodeBridge;
        Element elementCreateElement;
        bridgeContext.setDocument(document);
        bridgeContext.setGVTBuilder(this);
        RootGraphicsNode rootGraphicsNode = new RootGraphicsNode();
        CanvasGraphicsNode canvasGraphicsNode = new CanvasGraphicsNode(f, f2);
        rootGraphicsNode.add(canvasGraphicsNode);
        Bridge bridge = bridgeContext.getBridge(canvasGraphicsNode);
        if (bridge == null || !(bridge instanceof GraphicsNodeBridge) || (elementCreateElement = (graphicsNodeBridge = (GraphicsNodeBridge) bridge).createElement(bridgeContext, canvasGraphicsNode)) == null) {
            return null;
        }
        document.appendChild(elementCreateElement);
        graphicsNodeBridge.buildElement(bridgeContext, canvasGraphicsNode, elementCreateElement);
        return rootGraphicsNode;
    }

    public RootGraphicsNode build(BridgeContext bridgeContext, Document document) {
        GraphicsNodeBridge graphicsNodeBridge;
        GraphicsNode graphicsNodeCreateGraphicsNode;
        bridgeContext.setDocument(document);
        bridgeContext.setGVTBuilder(this);
        RootGraphicsNode rootGraphicsNode = new RootGraphicsNode();
        Element documentElement = document.getDocumentElement();
        Bridge bridge = bridgeContext.getBridge(documentElement);
        if (bridge == null || !(bridge instanceof GraphicsNodeBridge) || (graphicsNodeCreateGraphicsNode = (graphicsNodeBridge = (GraphicsNodeBridge) bridge).createGraphicsNode(bridgeContext, documentElement)) == null) {
            return null;
        }
        rootGraphicsNode.add(graphicsNodeCreateGraphicsNode);
        buildComposite(bridgeContext, documentElement, (CompositeGraphicsNode) graphicsNodeCreateGraphicsNode);
        graphicsNodeBridge.buildGraphicsNode(bridgeContext, documentElement, graphicsNodeCreateGraphicsNode);
        return rootGraphicsNode;
    }

    public GraphicsNode build(BridgeContext bridgeContext, Element element) {
        Bridge bridge = bridgeContext.getBridge(element);
        GraphicsNode graphicsNodeCreateGraphicsNode = null;
        if (bridge != null && (bridge instanceof GraphicsNodeBridge)) {
            GraphicsNodeBridge graphicsNodeBridge = (GraphicsNodeBridge) bridge;
            if (!graphicsNodeBridge.getDisplay(element)) {
                return null;
            }
            graphicsNodeCreateGraphicsNode = graphicsNodeBridge.createGraphicsNode(bridgeContext, element);
            if (graphicsNodeCreateGraphicsNode != null) {
                if (graphicsNodeBridge.isComposite()) {
                    buildComposite(bridgeContext, element, (CompositeGraphicsNode) graphicsNodeCreateGraphicsNode);
                }
                graphicsNodeBridge.buildGraphicsNode(bridgeContext, element, graphicsNodeCreateGraphicsNode);
            }
        }
        return graphicsNodeCreateGraphicsNode;
    }

    public void buildSingleElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        Bridge bridge = bridgeContext.getBridge(graphicsNode);
        if (bridge == null || !(bridge instanceof GraphicsNodeBridge)) {
            return;
        }
        GraphicsNodeBridge graphicsNodeBridge = (GraphicsNodeBridge) bridge;
        try {
            graphicsNodeBridge.isComposite();
            graphicsNodeBridge.buildElement(bridgeContext, graphicsNode, element);
        } catch (BridgeException e) {
            e.getElement();
            throw e;
        }
    }

    protected void buildComposite(BridgeContext bridgeContext, Element element, CompositeGraphicsNode compositeGraphicsNode) {
        for (Node firstChild = element.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 1) {
                buildGraphicsNode(bridgeContext, (Element) firstChild, compositeGraphicsNode);
            }
        }
    }

    protected void buildGraphicsNode(BridgeContext bridgeContext, Element element, CompositeGraphicsNode compositeGraphicsNode) {
        if (HaltingThread.hasBeenHalted()) {
            throw new InterruptedBridgeException();
        }
        Bridge bridge = bridgeContext.getBridge(element);
        if (bridge == null || !(bridge instanceof GraphicsNodeBridge)) {
            return;
        }
        GraphicsNodeBridge graphicsNodeBridge = (GraphicsNodeBridge) bridge;
        try {
            GraphicsNode graphicsNodeCreateGraphicsNode = graphicsNodeBridge.createGraphicsNode(bridgeContext, element);
            if (graphicsNodeCreateGraphicsNode != null) {
                compositeGraphicsNode.getChildren().add(graphicsNodeCreateGraphicsNode);
                if (graphicsNodeBridge.isComposite()) {
                    buildComposite(bridgeContext, element, (CompositeGraphicsNode) graphicsNodeCreateGraphicsNode);
                }
                graphicsNodeBridge.buildGraphicsNode(bridgeContext, element, graphicsNodeCreateGraphicsNode);
            }
        } catch (BridgeException e) {
            GraphicsNode graphicsNode = e.getGraphicsNode();
            if (graphicsNode != null) {
                compositeGraphicsNode.getChildren().add(graphicsNode);
                graphicsNodeBridge.buildGraphicsNode(bridgeContext, element, graphicsNode);
                e.setGraphicsNode(null);
            }
            throw e;
        }
    }

    protected void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        if (HaltingThread.hasBeenHalted()) {
            throw new InterruptedBridgeException();
        }
        Bridge bridge = bridgeContext.getBridge(graphicsNode);
        if (bridge == null || !(bridge instanceof GraphicsNodeBridge)) {
            return;
        }
        GraphicsNodeBridge graphicsNodeBridge = (GraphicsNodeBridge) bridge;
        try {
            Element elementCreateElement = graphicsNodeBridge.createElement(bridgeContext, graphicsNode);
            if (elementCreateElement != null) {
                element.appendChild(elementCreateElement);
                graphicsNodeBridge.isComposite();
                graphicsNodeBridge.buildElement(bridgeContext, graphicsNode, elementCreateElement);
            }
        } catch (BridgeException e) {
            e.getElement();
            throw e;
        }
    }
}
