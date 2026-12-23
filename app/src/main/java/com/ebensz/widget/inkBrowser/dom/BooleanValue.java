package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class BooleanValue extends AbstractValue {
    private boolean mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 0;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public boolean getBooleanValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setBooleanValue(boolean z) {
        this.mValue = z;
    }
}
