package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class IntArrayValue extends AbstractValue {
    private int[] mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 12;
    }

    public IntArrayValue() {
    }

    public IntArrayValue(int i) {
        this.mValue = new int[i];
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public int[] getIntArrayValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setIntArrayValue(int[] iArr) {
        this.mValue = iArr;
    }
}
