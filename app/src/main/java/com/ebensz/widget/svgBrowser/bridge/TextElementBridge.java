package com.ebensz.widget.svgBrowser.bridge;

import com.ebensz.widget.inkBrowser.bridge.BridgeContext;
import com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge;
import com.ebensz.widget.inkBrowser.bridge.SVGUtilities;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.MutationEvent;
import com.ebensz.widget.inkBrowser.gvt.ShapeNode;
import com.ebensz.widget.svgBrowser.gvt.TextNode;

/* JADX INFO: loaded from: classes.dex */
public class TextElementBridge extends SVGShapeElementBridge {
    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getLocalName() {
        return 35;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.Bridge
    public int getNodeType() {
        return 2;
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge
    protected GraphicsNode instantiateGraphicsNode() {
        return new TextNode();
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge
    protected void buildShape(BridgeContext bridgeContext, Element element, ShapeNode shapeNode) {
        Value attribute;
        super.buildShape(bridgeContext, element, shapeNode);
        TextNode textNode = (TextNode) shapeNode;
        TextNode.TextContent textContent = new TextNode.TextContent();
        Value attribute2 = element.getAttribute(11);
        if (attribute2 != null) {
            textContent.setEditArea(SVGUtilities.convertRectF(attribute2));
        }
        Value attribute3 = element.getAttribute(12);
        if (attribute3 != null) {
            textContent.mFontFamily = SVGUtilities.convertString(attribute3);
        }
        textContent.mFontSize = SVGUtilities.convertFloat(element.getAttribute(13), 16.0f);
        textContent.mFontStyle = SVGUtilities.convertInt(element.getAttribute(14), 0);
        textContent.mSpacingMult = SVGUtilities.convertFloat(element.getAttribute(15), 1.0f);
        textContent.mSpacingAdd = SVGUtilities.convertFloat(element.getAttribute(16), 0.0f);
        Value attribute4 = element.getAttribute(17);
        if (attribute4 != null) {
            textContent.mLinesStart = attribute4.getIntArrayValue();
        }
        Value attribute5 = element.getAttribute(18);
        if (attribute5 != null) {
            textContent.mLinesLeftBottom = attribute5.getFloatArrayValue();
        }
        Element element2 = (Element) element.getFirstChild();
        if (element2 != null && (attribute = element2.getAttribute(19)) != null) {
            textContent.mContent = SVGUtilities.convertString(attribute);
        }
        textNode.setTextContent(textContent);
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.bridge.GraphicsNodeBridge
    public void buildElement(BridgeContext bridgeContext, GraphicsNode graphicsNode, Element element) {
        super.buildElement(bridgeContext, graphicsNode, element);
        TextNode.TextContent textContent = ((TextNode) graphicsNode).getTextContent();
        if (textContent.mArea != null) {
            element.setAttribute(11, SVGUtilities.convertRectF(textContent.mArea));
        }
        if (textContent.mFontFamily != null) {
            element.setAttribute(12, SVGUtilities.convertString(textContent.mFontFamily));
        }
        if (textContent.mFontSize != 16.0f) {
            element.setAttribute(13, SVGUtilities.convertFloat(textContent.mFontSize));
        }
        if (textContent.mFontStyle != 0) {
            element.setAttribute(14, SVGUtilities.convertInt(textContent.mFontStyle));
        }
        if (textContent.mSpacingMult != 1.0f) {
            element.setAttribute(15, SVGUtilities.convertFloat(textContent.mSpacingMult));
        }
        if (textContent.mSpacingAdd != 0.0f) {
            element.setAttribute(16, SVGUtilities.convertFloat(textContent.mSpacingAdd));
        }
        if (textContent.mLinesStart != null) {
            element.setAttribute(17, SVGUtilities.convertIntArray(textContent.mLinesStart));
        }
        if (textContent.mLinesLeftBottom != null) {
            element.setAttribute(18, SVGUtilities.convertFloatArray(textContent.mLinesLeftBottom));
        }
        if (textContent.mContent != null) {
            Element elementCreateElement = this.mBridgeContext.getDocument().createElement(37);
            elementCreateElement.setAttribute(19, SVGUtilities.convertString(textContent.mContent));
            element.appendChild(elementCreateElement);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge, com.ebensz.widget.inkBrowser.bridge.AbstractGraphicsNodeBridge, com.ebensz.widget.inkBrowser.gvt.MutationEventListener
    public boolean onMutation(MutationEvent mutationEvent) {
        if (super.onMutation(mutationEvent) || mutationEvent.getEventType() != 2) {
            return false;
        }
        int attrName = mutationEvent.getAttrName();
        TextNode textNode = (TextNode) mutationEvent.getTargetNode();
        Element element = this.mBridgeContext.getElement(textNode);
        TextNode.TextContent textContent = textNode.getTextContent();
        switch (attrName) {
            case 11:
                element.setAttribute(attrName, SVGUtilities.convertRectF(textContent.mArea));
                break;
            case 12:
                element.setAttribute(attrName, SVGUtilities.convertString(textContent.mFontFamily));
                break;
            case 13:
                element.setAttribute(attrName, SVGUtilities.convertFloat(textContent.mFontSize));
                break;
            case 14:
                element.setAttribute(attrName, SVGUtilities.convertInt(textContent.mFontStyle));
                break;
            case 15:
                element.setAttribute(attrName, SVGUtilities.convertFloat(textContent.mSpacingMult));
                break;
            case 16:
                element.setAttribute(attrName, SVGUtilities.convertFloat(textContent.mSpacingAdd));
                break;
            case 17:
                element.setAttribute(attrName, SVGUtilities.convertIntArray(textContent.mLinesStart));
                break;
            case 18:
                element.setAttribute(attrName, SVGUtilities.convertFloatArray(textContent.mLinesLeftBottom));
                break;
            case 19:
                ((Element) element.getFirstChild()).setAttribute(attrName, SVGUtilities.convertString(textContent.mContent));
                break;
        }
        return false;
    }
}
