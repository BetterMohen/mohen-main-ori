package com.ebensz.widget.inkBrowser.bridge;

/* JADX INFO: loaded from: classes.dex */
public class InkBridgeExtension implements BridgeExtension {
    @Override // com.ebensz.widget.inkBrowser.bridge.BridgeExtension
    public void registerTags(BridgeContext bridgeContext) {
        bridgeContext.putBridge(new SVGSVGElementBridge());
        bridgeContext.putBridge(new SVGShapeElementBridge());
        bridgeContext.putBridge(new StrokeElementBridge());
    }
}
