package com.ebensz.widget.inkBrowser.dom;

/* JADX INFO: loaded from: classes.dex */
public class CharArrayValue extends AbstractValue {
    private char[] mValue;

    @Override // com.ebensz.widget.inkBrowser.dom.Value
    public int getValueType() {
        return 10;
    }

    public CharArrayValue() {
    }

    public CharArrayValue(int i) {
        this.mValue = new char[i];
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public char[] getCharArrayValue() {
        return this.mValue;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.AbstractValue, com.ebensz.widget.inkBrowser.dom.Value
    public void setCharArrayValue(char[] cArr) {
        this.mValue = cArr;
    }
}
