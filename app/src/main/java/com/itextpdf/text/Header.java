package com.itextpdf.text;

/* JADX INFO: loaded from: classes.dex */
public class Header extends Meta {
    private StringBuffer name;

    public Header(String str, String str2) {
        super(0, str2);
        this.name = new StringBuffer(str);
    }

    @Override // com.itextpdf.text.Meta
    public String getName() {
        return this.name.toString();
    }
}
