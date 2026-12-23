package com.itextpdf.text.xml;

import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class XMLUtil {
    public static boolean isValidCharacterValue(int i) {
        return i == 9 || i == 10 || i == 13 || (i >= 32 && i <= 55295) || ((i >= 57344 && i <= 65533) || (i >= 65536 && i <= 1114111));
    }

    public static String escapeXML(String str, boolean z) {
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer();
        for (char c : charArray) {
            if (c == '\"') {
                stringBuffer.append("&quot;");
            } else if (c == '<') {
                stringBuffer.append("&lt;");
            } else if (c == '>') {
                stringBuffer.append("&gt;");
            } else if (c == '&') {
                stringBuffer.append("&amp;");
            } else if (c == '\'') {
                stringBuffer.append("&apos;");
            } else if (isValidCharacterValue(c)) {
                if (z && c > 127) {
                    stringBuffer.append("&#").append((int) c).append(';');
                } else {
                    stringBuffer.append(c);
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a A[PHI: r2 r3
      0x004a: PHI (r2v2 int) = (r2v1 int), (r2v1 int), (r2v1 int), (r2v4 int), (r2v7 int) binds: [B:5:0x0012, B:7:0x001d, B:14:0x0046, B:15:0x0048, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r3v1 int) = (r3v6 int), (r3v7 int), (r3v8 int), (r3v3 int), (r3v9 int) binds: [B:5:0x0012, B:7:0x001d, B:14:0x0046, B:15:0x0048, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public static String unescapeXML(String str) {
        int iFindInArray;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (i < length) {
            char c = charArray[i];
            int i2 = c;
            if (c == '&') {
                iFindInArray = findInArray(';', charArray, i + 3);
                i2 = c;
                if (iFindInArray > -1) {
                    String str2 = new String(charArray, i + 1, (iFindInArray - i) - 1);
                    if (str2.startsWith("#")) {
                        String strSubstring = str2.substring(1);
                        if (isValidCharacterValue(strSubstring)) {
                            char c2 = (char) Integer.parseInt(strSubstring);
                            i = iFindInArray;
                            i2 = c2;
                        }
                    } else {
                        int iUnescape = unescape(str2);
                        i2 = c;
                        if (iUnescape > 0) {
                            i = iFindInArray;
                            i2 = iUnescape;
                        }
                    }
                    stringBuffer.append((char) i2);
                    iFindInArray = i;
                } else {
                    stringBuffer.append((char) i2);
                    iFindInArray = i;
                }
            } else {
                stringBuffer.append((char) i2);
                iFindInArray = i;
            }
            i = iFindInArray + 1;
        }
        return stringBuffer.toString();
    }

    public static int unescape(String str) {
        if ("apos".equals(str)) {
            return 39;
        }
        if ("quot".equals(str)) {
            return 34;
        }
        if ("lt".equals(str)) {
            return 60;
        }
        if ("gt".equals(str)) {
            return 62;
        }
        return "amp".equals(str) ? 38 : -1;
    }

    public static boolean isValidCharacterValue(String str) {
        try {
            return isValidCharacterValue(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int findInArray(char c, char[] cArr, int i) {
        while (i < cArr.length) {
            if (cArr[i] == ';') {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String getEncodingName(byte[] bArr) {
        int i = bArr[0] & UByte.MAX_VALUE;
        int i2 = bArr[1] & UByte.MAX_VALUE;
        if (i == 254 && i2 == 255) {
            return "UTF-16BE";
        }
        if (i == 255 && i2 == 254) {
            return "UTF-16LE";
        }
        int i3 = bArr[2] & UByte.MAX_VALUE;
        if (i == 239 && i2 == 187 && i3 == 191) {
            return "UTF-8";
        }
        int i4 = bArr[3] & UByte.MAX_VALUE;
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 60) {
            return "ISO-10646-UCS-4";
        }
        if (i == 60 && i2 == 0 && i3 == 0 && i4 == 0) {
            return "ISO-10646-UCS-4";
        }
        if (i == 0 && i2 == 0 && i3 == 60 && i4 == 0) {
            return "ISO-10646-UCS-4";
        }
        if (i == 0 && i2 == 60 && i3 == 0 && i4 == 0) {
            return "ISO-10646-UCS-4";
        }
        if (i == 0 && i2 == 60 && i3 == 0 && i4 == 63) {
            return "UTF-16BE";
        }
        if (i == 60 && i2 == 0 && i3 == 63 && i4 == 0) {
            return "UTF-16LE";
        }
        return (i == 76 && i2 == 111 && i3 == 167 && i4 == 148) ? "CP037" : "UTF-8";
    }
}
