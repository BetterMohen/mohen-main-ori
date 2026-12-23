package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class FloatArrayValue extends AbstractValue {
    private float[] mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 14;
    }

    public FloatArrayValue() {
    }

    public FloatArrayValue(int i) {
        this.mValue = new float[i];
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public float[] getFloatArrayValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setFloatArrayValue(float[] fArr) {
        this.mValue = fArr;
    }
}
