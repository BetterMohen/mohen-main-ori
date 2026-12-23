package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class ByteArrayValue extends AbstractValue {
    private byte[] mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 9;
    }

    public ByteArrayValue() {
    }

    public ByteArrayValue(int i) {
        this.mValue = new byte[i];
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public byte[] getByteArrayValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setByteArrayValue(byte[] bArr) {
        this.mValue = bArr;
    }
}
