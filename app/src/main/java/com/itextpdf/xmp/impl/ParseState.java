package com.itextpdf.xmp.impl;

import com.itextpdf.xmp.XMPException;

/* JADX INFO: compiled from: ISO8601Converter.java */
/* JADX INFO: loaded from: classes.dex */
class ParseState {
    private int pos = 0;
    private String str;

    public ParseState(String str) {
        this.str = str;
    }

    public int length() {
        return this.str.length();
    }

    public boolean hasNext() {
        return this.pos < this.str.length();
    }

    /* JADX INFO: renamed from: ch */
    public char m65ch(int i) {
        if (i < this.str.length()) {
            return this.str.charAt(i);
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: ch */
    public char m64ch() {
        if (this.pos < this.str.length()) {
            return this.str.charAt(this.pos);
        }
        return (char) 0;
    }

    public void skip() {
        this.pos++;
    }

    public int pos() {
        return this.pos;
    }

    public int gatherInt(String str, int i) throws XMPException {
        char cM65ch = m65ch(this.pos);
        int i2 = 0;
        boolean z = false;
        while ('0' <= cM65ch && cM65ch <= '9') {
            i2 = (i2 * 10) + (cM65ch - '0');
            int i3 = this.pos + 1;
            this.pos = i3;
            cM65ch = m65ch(i3);
            z = true;
        }
        if (!z) {
            throw new XMPException(str, 5);
        }
        if (i2 > i) {
            return i;
        }
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }
}
