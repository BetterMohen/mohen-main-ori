package com.ebensz.widget.svgBrowser;

import android.util.Log;
import com.ebensz.util.Base64;
import com.ebensz.widget.inkBrowser.InkBrowser;
import com.ebensz.widget.inkBrowser.hand.HandDocumentBuilder;
import com.ebensz.widget.svgBrowser.bridge.HandBridgeExtension;
import java.util.Scanner;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class SVGBrowserCommon extends InkBrowser {
    @Override // com.ebensz.widget.inkBrowser.InkBrowser
    public void init() {
        this.mBridgeContext.setReadOnly(false);
        this.mBridgeContext.setBridgeExtension(new HandBridgeExtension());
    }

    public void newSvgDocument(float f, float f2) {
        newDocument(f, f2);
    }

    public void parse(byte[] bArr, byte[] bArr2, String str) {
        HandDocumentBuilder handDocumentBuilder = (HandDocumentBuilder) getDocumentBuilder();
        if (bArr2 != null && bArr2.length > 0) {
            handDocumentBuilder.setImageBuffer(bArr2);
        }
        if (str != null && str.length() > 0) {
            handDocumentBuilder.setTextBuffer(str);
        }
        parse(bArr);
    }

    public byte[] getImageBuffer() {
        return ((HandDocumentBuilder) getDocumentBuilder()).getImageBuffer();
    }

    public String getTextBuffer() {
        return ((HandDocumentBuilder) getDocumentBuilder()).getTextBuffer();
    }

    public void setXMLString(String str) {
        Scanner scanner = new Scanner(str);
        int iNextInt = scanner.nextInt();
        int iNextInt2 = scanner.nextInt();
        int iNextInt3 = scanner.nextInt();
        int iNextInt4 = scanner.nextInt();
        HandDocumentBuilder handDocumentBuilder = (HandDocumentBuilder) getDocumentBuilder();
        if (iNextInt2 != 0) {
            int i = iNextInt4 + iNextInt;
            handDocumentBuilder.setImageBuffer(Base64.decode(str.substring(i, i + iNextInt2), 0));
        }
        if (iNextInt3 != 0) {
            handDocumentBuilder.setTextBuffer(str.substring(iNextInt4 + iNextInt + iNextInt2));
        }
        parse(Base64.decode(str.substring(iNextInt4, iNextInt + iNextInt4), 0));
    }

    public String getXMLString() {
        int length;
        byte[] bArrSerialize = serialize();
        String strEncodeToString = null;
        if (bArrSerialize == null) {
            return null;
        }
        String strEncodeToString2 = Base64.encodeToString(bArrSerialize, 0);
        StringBuilder sb = new StringBuilder(strEncodeToString2.length() + 128);
        sb.append(strEncodeToString2.length());
        sb.append(TokenParser.f809SP);
        HandDocumentBuilder handDocumentBuilder = (HandDocumentBuilder) getDocumentBuilder();
        byte[] imageBuffer = handDocumentBuilder.getImageBuffer();
        if (imageBuffer != null) {
            strEncodeToString = Base64.encodeToString(imageBuffer, 0);
            length = strEncodeToString.length();
        } else {
            length = 0;
        }
        sb.append(length);
        sb.append(TokenParser.f809SP);
        String textBuffer = handDocumentBuilder.getTextBuffer();
        sb.append(textBuffer != null ? textBuffer.length() : 0);
        sb.append(TokenParser.f809SP);
        int length2 = sb.length();
        int length3 = length2 + Integer.toString(length2 + 3).length() + 1;
        sb.append(length3);
        sb.append(TokenParser.f809SP);
        if (length3 != sb.length()) {
            Log.w("setXMLString", "len=" + length3 + " string.len=" + sb.length());
            sb.setLength(length3);
        }
        sb.append(strEncodeToString2);
        if (imageBuffer != null) {
            sb.append(strEncodeToString);
        }
        if (textBuffer != null) {
            sb.append(textBuffer);
        }
        return sb.toString();
    }
}
