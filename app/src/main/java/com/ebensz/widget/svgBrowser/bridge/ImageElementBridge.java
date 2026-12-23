package com.ebensz.widget.svgBrowser.bridge;

import android.graphics.Bitmap;
import com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge;
import com.ebensz.widget.inkBrowser.bridge.BridgeContext;
import com.ebensz.widget.inkBrowser.bridge.SVGUtilities;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.svgBrowser.gvt.ImageNode;

/* JADX INFO: loaded from: classes.dex */
public class ImageElementBridge extends AbstractGraphicsNodeBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 34;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 3;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new ImageNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public GraphicsNode createGraphicsNode(BridgeContext bridgeContext, Element element) {
        ImageNode imageNode = (ImageNode) super.createGraphicsNode(bridgeContext, element);
        if (imageNode != null) {
            Element element2 = (Element) element.getFirstChild();
            Value attribute = element2 != null ? element2.getAttribute(10) : null;
            if (attribute != null) {
                imageNode.setBitmap(SVGUtilities.convertBitmap(attribute));
                if (imageNode.getBitmap() == null) {
                    try {
                        throw new Exception("convert  byte[] to Bitmap error:ImageNode.getBitmap()=null");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return imageNode;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        super.buildElement(bridgeContext, graphicsNode, element);
        Bitmap bitmap = ((ImageNode) graphicsNode).getBitmap();
        if (bitmap != null) {
            Element elementCreateElement = this.mBridgeContext.getDocument().createElement(36);
            elementCreateElement.setAttribute(10, SVGUtilities.convertBitmap(bitmap));
            element.appendChild(elementCreateElement);
        }
    }
}
