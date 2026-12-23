package com.mohen.edu.main.svg;

import com.ebensz.widget.InkEditor;
import com.ebensz.widget.inkBrowser.InkBrowser;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.svgBrowser.SVGBrowserCommon;

/* JADX INFO: loaded from: classes.dex */
public class SVGCanvas extends InkCanvas {
    private SVGBrowserCommon mSvgBrowser;

    public SVGCanvas(InkEditor inkEditor) {
        super(inkEditor);
    }

    @Override // com.ebensz.widget.inkEditor.canvas.InkCanvas
    public void init() {
        super.init();
        this.selection.setMultiSelectionManager(new MultiSelectionManager(this.selection));
    }

    public void setSVGString(String str) {
        getSvgBrowser().setXMLString(str);
        reset();
    }

    public void parse(byte[] bArr, byte[] bArr2, String str) {
        getSvgBrowser().parse(bArr, bArr2, str);
        reset();
    }

    @Override // com.ebensz.widget.inkEditor.canvas.InkCanvas
    public void setSvgBrowser(InkBrowser inkBrowser) {
        super.setSvgBrowser(inkBrowser);
        this.mSvgBrowser = (SVGBrowserCommon) inkBrowser;
    }

    @Override // com.ebensz.widget.inkEditor.canvas.InkCanvas
    public SVGBrowserCommon getSvgBrowser() {
        if (this.mSvgBrowser == null && !this.mCache) {
            SVGBrowserCommon sVGBrowserCommon = new SVGBrowserCommon();
            this.mSvgBrowser = sVGBrowserCommon;
            sVGBrowserCommon.init();
            this.mInkBrowser = this.mSvgBrowser;
        }
        return this.mSvgBrowser;
    }
}
