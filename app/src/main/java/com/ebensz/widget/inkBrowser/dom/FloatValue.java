package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public final class FloatValue extends AbstractValue {
    private float mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 6;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public float getFloatValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setFloatValue(float f) {
        this.mValue = f;
    }
}
