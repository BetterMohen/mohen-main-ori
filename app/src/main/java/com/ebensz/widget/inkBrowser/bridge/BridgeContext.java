package com.ebensz.widget.inkBrowser.bridge;

import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class BridgeContext {
    public static final int DYNAMIC = 2;
    public static final int EDIT = 1;
    public static final int INTERACTIVE = 1;
    public static final int READONLY = 0;
    public static final int STATIC = 0;
    protected Document document;
    protected HashMap<Integer, Bridge> elementBridgeMap;
    protected HashMap<Element, GraphicsNode> elementNodeMap;
    protected GVTBuilder gvtBuilder;
    protected HashMap<Integer, Bridge> nodeBridgeMap;
    protected HashMap<GraphicsNode, Element> nodeElementMap;
    private int dynamicStatus = 0;
    private int mode = 0;
    private BridgeExtension mExtension = null;

    public Document getDocument() {
        return this.document;
    }

    protected void setDocument(Document document) {
        this.document = document;
        registerSVGBridges();
    }

    public GVTBuilder getGVTBuilder() {
        return this.gvtBuilder;
    }

    protected void setGVTBuilder(GVTBuilder gVTBuilder) {
        this.gvtBuilder = gVTBuilder;
    }

    public boolean isDynamic() {
        return this.dynamicStatus == 2;
    }

    public boolean isInteractive() {
        return this.dynamicStatus != 0;
    }

    public void setDynamicState(int i) {
        this.dynamicStatus = i;
    }

    public void setDynamic(boolean z) {
        if (z) {
            setDynamicState(2);
        } else {
            setDynamicState(0);
        }
    }

    public void setInteractive(boolean z) {
        if (z) {
            setDynamicState(1);
        } else {
            setDynamicState(0);
        }
    }

    public boolean isReadOnly() {
        return this.mode == 0;
    }

    public void setReadOnly(boolean z) {
        if (z) {
            this.mode = 0;
        } else {
            this.mode = 1;
        }
    }

    public void bind(Element element, GraphicsNode graphicsNode) {
        if (this.elementNodeMap == null) {
            this.elementNodeMap = new HashMap<>();
            this.nodeElementMap = new HashMap<>();
        }
        this.elementNodeMap.put(element, graphicsNode);
        this.nodeElementMap.put(graphicsNode, element);
    }

    public void unbind(Element element) {
        HashMap<Element, GraphicsNode> map = this.elementNodeMap;
        if (map == null) {
            return;
        }
        GraphicsNode graphicsNode = map.get(element);
        this.elementNodeMap.remove(element);
        if (graphicsNode != null) {
            this.nodeElementMap.remove(graphicsNode);
        }
    }

    public GraphicsNode getGraphicsNode(Element element) {
        HashMap<Element, GraphicsNode> map = this.elementNodeMap;
        if (map != null) {
            return map.get(element);
        }
        return null;
    }

    public Element getElement(GraphicsNode graphicsNode) {
        HashMap<GraphicsNode, Element> map = this.nodeElementMap;
        if (map != null) {
            return map.get(graphicsNode);
        }
        return null;
    }

    public boolean hasGraphicsNodeBridge(Element element) {
        if (this.elementBridgeMap == null || element == null) {
            return false;
        }
        return this.elementBridgeMap.get(Integer.valueOf(element.getLocalName())) instanceof GraphicsNodeBridge;
    }

    public boolean hasGraphicsNodeBridge(GraphicsNode graphicsNode) {
        HashMap<Integer, Bridge> map = this.nodeBridgeMap;
        if (map == null || graphicsNode == null) {
            return false;
        }
        return map.get(Integer.valueOf(graphicsNode.getNodeType())) instanceof GraphicsNodeBridge;
    }

    public Bridge getBridge(GraphicsNode graphicsNode) {
        HashMap<Integer, Bridge> map = this.nodeBridgeMap;
        if (map == null || graphicsNode == null) {
            return null;
        }
        return map.get(Integer.valueOf(graphicsNode.getNodeType()));
    }

    public Bridge getBridge(Element element) {
        if (element == null) {
            return null;
        }
        return getBridge(element.getLocalName());
    }

    public Bridge getBridge(int i) {
        if (this.elementBridgeMap == null) {
            registerSVGBridges();
        }
        Bridge bridge = this.elementBridgeMap.get(Integer.valueOf(i));
        if (!isDynamic()) {
            return bridge;
        }
        if (bridge == null) {
            return null;
        }
        return bridge.getInstance();
    }

    public void putBridge(int i, int i2, Bridge bridge) {
        if (this.elementBridgeMap == null) {
            this.elementBridgeMap = new HashMap<>();
        }
        this.elementBridgeMap.put(Integer.valueOf(i), bridge);
        if (this.nodeBridgeMap == null) {
            this.nodeBridgeMap = new HashMap<>();
        }
        this.nodeBridgeMap.put(Integer.valueOf(i2), bridge);
    }

    public void putBridge(Bridge bridge) {
        putBridge(bridge.getLocalName(), bridge.getNodeType(), bridge);
    }

    public void removeBridge(String str) {
        Bridge bridge;
        HashMap<Integer, Bridge> map = this.elementBridgeMap;
        if (map == null || (bridge = map.get(str)) == null) {
            return;
        }
        this.elementBridgeMap.remove(str);
        this.nodeBridgeMap.remove(Integer.valueOf(bridge.getNodeType()));
    }

    private void registerSVGBridges() {
        this.mExtension.registerTags(this);
    }

    public void setBridgeExtension(BridgeExtension bridgeExtension) {
        this.mExtension = bridgeExtension;
    }
}
