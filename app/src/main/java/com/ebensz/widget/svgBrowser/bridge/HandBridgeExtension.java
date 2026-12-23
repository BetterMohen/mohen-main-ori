package com.ebensz.widget.svgBrowser.bridge;

import com.ebensz.widget.inkBrowser.bridge.BridgeContext;
import com.ebensz.widget.inkBrowser.bridge.BridgeExtension;
import com.ebensz.widget.inkBrowser.bridge.SVGSVGElementBridge;
import com.ebensz.widget.inkBrowser.bridge.SVGShapeElementBridge;
import com.ebensz.widget.inkBrowser.bridge.StrokeElementBridge;

/* JADX INFO: loaded from: classes.dex */
public class HandBridgeExtension implements BridgeExtension {
    @Override // com.ebensz.widget.inkBrowser.bridge.BridgeExtension
    public void registerTags(BridgeContext bridgeContext) {
        bridgeContext.putBridge(new SVGSVGElementBridge());
        bridgeContext.putBridge(new SVGShapeElementBridge());
        bridgeContext.putBridge(new StrokeElementBridge());
        bridgeContext.putBridge(new ImageElementBridge());
        bridgeContext.putBridge(new TextElementBridge());
    }
}
