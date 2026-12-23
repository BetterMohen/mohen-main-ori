package com.itextpdf.text.pdf.hyphenation;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Hyphen implements Serializable {
    private static final long serialVersionUID = -7666138517324763063L;
    public String noBreak;
    public String postBreak;
    public String preBreak;

    Hyphen(String str, String str2, String str3) {
        this.preBreak = str;
        this.noBreak = str2;
        this.postBreak = str3;
    }

    Hyphen(String str) {
        this.preBreak = str;
        this.noBreak = null;
        this.postBreak = null;
    }

    public String toString() {
        String str;
        if (this.noBreak == null && this.postBreak == null && (str = this.preBreak) != null && str.equals(LatexConstant.MINUS)) {
            return LatexConstant.MINUS;
        }
        StringBuffer stringBuffer = new StringBuffer(LatexConstant.Brace_Left);
        stringBuffer.append(this.preBreak);
        stringBuffer.append("}{");
        stringBuffer.append(this.postBreak);
        stringBuffer.append("}{");
        stringBuffer.append(this.noBreak);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
