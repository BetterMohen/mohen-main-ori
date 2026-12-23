package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class ShortArrayValue extends AbstractValue {
    private short[] mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 11;
    }

    public ShortArrayValue() {
    }

    public ShortArrayValue(int i) {
        this.mValue = new short[i];
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public short[] getShortArrayValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setShortArrayValue(short[] sArr) {
        this.mValue = sArr;
    }
}
