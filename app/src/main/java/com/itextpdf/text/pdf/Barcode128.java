package com.itextpdf.text.pdf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.mohen.edu.main.board.AdaptiveScaleView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Image;
import java.awt.image.MemoryImageSource;
import org.apache.http.message.TokenParser;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;
import org.opencv.BuildConfig;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class Barcode128 extends Barcode {
    private static final byte[][] BARS = {new byte[]{2, 1, 2, 2, 2, 2}, new byte[]{2, 2, 2, 1, 2, 2}, new byte[]{2, 2, 2, 2, 2, 1}, new byte[]{1, 2, 1, 2, 2, 3}, new byte[]{1, 2, 1, 3, 2, 2}, new byte[]{1, 3, 1, 2, 2, 2}, new byte[]{1, 2, 2, 2, 1, 3}, new byte[]{1, 2, 2, 3, 1, 2}, new byte[]{1, 3, 2, 2, 1, 2}, new byte[]{2, 2, 1, 2, 1, 3}, new byte[]{2, 2, 1, 3, 1, 2}, new byte[]{2, 3, 1, 2, 1, 2}, new byte[]{1, 1, 2, 2, 3, 2}, new byte[]{1, 2, 2, 1, 3, 2}, new byte[]{1, 2, 2, 2, 3, 1}, new byte[]{1, 1, 3, 2, 2, 2}, new byte[]{1, 2, 3, 1, 2, 2}, new byte[]{1, 2, 3, 2, 2, 1}, new byte[]{2, 2, 3, 2, 1, 1}, new byte[]{2, 2, 1, 1, 3, 2}, new byte[]{2, 2, 1, 2, 3, 1}, new byte[]{2, 1, 3, 2, 1, 2}, new byte[]{2, 2, 3, 1, 1, 2}, new byte[]{3, 1, 2, 1, 3, 1}, new byte[]{3, 1, 1, 2, 2, 2}, new byte[]{3, 2, 1, 1, 2, 2}, new byte[]{3, 2, 1, 2, 2, 1}, new byte[]{3, 1, 2, 2, 1, 2}, new byte[]{3, 2, 2, 1, 1, 2}, new byte[]{3, 2, 2, 2, 1, 1}, new byte[]{2, 1, 2, 1, 2, 3}, new byte[]{2, 1, 2, 3, 2, 1}, new byte[]{2, 3, 2, 1, 2, 1}, new byte[]{1, 1, 1, 3, 2, 3}, new byte[]{1, 3, 1, 1, 2, 3}, new byte[]{1, 3, 1, 3, 2, 1}, new byte[]{1, 1, 2, 3, 1, 3}, new byte[]{1, 3, 2, 1, 1, 3}, new byte[]{1, 3, 2, 3, 1, 1}, new byte[]{2, 1, 1, 3, 1, 3}, new byte[]{2, 3, 1, 1, 1, 3}, new byte[]{2, 3, 1, 3, 1, 1}, new byte[]{1, 1, 2, 1, 3, 3}, new byte[]{1, 1, 2, 3, 3, 1}, new byte[]{1, 3, 2, 1, 3, 1}, new byte[]{1, 1, 3, 1, 2, 3}, new byte[]{1, 1, 3, 3, 2, 1}, new byte[]{1, 3, 3, 1, 2, 1}, new byte[]{3, 1, 3, 1, 2, 1}, new byte[]{2, 1, 1, 3, 3, 1}, new byte[]{2, 3, 1, 1, 3, 1}, new byte[]{2, 1, 3, 1, 1, 3}, new byte[]{2, 1, 3, 3, 1, 1}, new byte[]{2, 1, 3, 1, 3, 1}, new byte[]{3, 1, 1, 1, 2, 3}, new byte[]{3, 1, 1, 3, 2, 1}, new byte[]{3, 3, 1, 1, 2, 1}, new byte[]{3, 1, 2, 1, 1, 3}, new byte[]{3, 1, 2, 3, 1, 1}, new byte[]{3, 3, 2, 1, 1, 1}, new byte[]{3, 1, 4, 1, 1, 1}, new byte[]{2, 2, 1, 4, 1, 1}, new byte[]{4, 3, 1, 1, 1, 1}, new byte[]{1, 1, 1, 2, 2, 4}, new byte[]{1, 1, 1, 4, 2, 2}, new byte[]{1, 2, 1, 1, 2, 4}, new byte[]{1, 2, 1, 4, 2, 1}, new byte[]{1, 4, 1, 1, 2, 2}, new byte[]{1, 4, 1, 2, 2, 1}, new byte[]{1, 1, 2, 2, 1, 4}, new byte[]{1, 1, 2, 4, 1, 2}, new byte[]{1, 2, 2, 1, 1, 4}, new byte[]{1, 2, 2, 4, 1, 1}, new byte[]{1, 4, 2, 1, 1, 2}, new byte[]{1, 4, 2, 2, 1, 1}, new byte[]{2, 4, 1, 2, 1, 1}, new byte[]{2, 2, 1, 1, 1, 4}, new byte[]{4, 1, 3, 1, 1, 1}, new byte[]{2, 4, 1, 1, 1, 2}, new byte[]{1, 3, 4, 1, 1, 1}, new byte[]{1, 1, 1, 2, 4, 2}, new byte[]{1, 2, 1, 1, 4, 2}, new byte[]{1, 2, 1, 2, 4, 1}, new byte[]{1, 1, 4, 2, 1, 2}, new byte[]{1, 2, 4, 1, 1, 2}, new byte[]{1, 2, 4, 2, 1, 1}, new byte[]{4, 1, 1, 2, 1, 2}, new byte[]{4, 2, 1, 1, 1, 2}, new byte[]{4, 2, 1, 2, 1, 1}, new byte[]{2, 1, 2, 1, 4, 1}, new byte[]{2, 1, 4, 1, 2, 1}, new byte[]{4, 1, 2, 1, 2, 1}, new byte[]{1, 1, 1, 1, 4, 3}, new byte[]{1, 1, 1, 3, 4, 1}, new byte[]{1, 3, 1, 1, 4, 1}, new byte[]{1, 1, 4, 1, 1, 3}, new byte[]{1, 1, 4, 3, 1, 1}, new byte[]{4, 1, 1, 1, 1, 3}, new byte[]{4, 1, 1, 3, 1, 1}, new byte[]{1, 1, 3, 1, 4, 1}, new byte[]{1, 1, 4, 1, 3, 1}, new byte[]{3, 1, 1, 1, 4, 1}, new byte[]{4, 1, 1, 1, 3, 1}, new byte[]{2, 1, 1, 4, 1, 2}, new byte[]{2, 1, 1, 2, 1, 4}, new byte[]{2, 1, 1, 2, 3, 2}};
    private static final byte[] BARS_STOP = {2, 3, 3, 1, 1, 1, 2};
    public static final char CODE_A = 200;
    public static final char CODE_AB_TO_C = 'c';
    public static final char CODE_AC_TO_B = 'd';
    public static final char CODE_BC_TO_A = 'e';
    public static final char CODE_C = 199;
    public static final char DEL = 195;
    public static final char FNC1 = 202;
    public static final char FNC1_INDEX = 'f';
    public static final char FNC2 = 197;
    public static final char FNC3 = 196;
    public static final char FNC4 = 200;
    public static final char SHIFT = 198;
    public static final char STARTA = 203;
    public static final char STARTB = 204;
    public static final char STARTC = 205;
    public static final char START_A = 'g';
    public static final char START_B = 'h';
    public static final char START_C = 'i';
    private static final IntHashtable ais;
    private Barcode128CodeSet codeSet = Barcode128CodeSet.AUTO;

    static {
        IntHashtable intHashtable = new IntHashtable();
        ais = intHashtable;
        intHashtable.put(0, 20);
        intHashtable.put(1, 16);
        intHashtable.put(2, 16);
        intHashtable.put(10, -1);
        intHashtable.put(11, 9);
        intHashtable.put(12, 8);
        intHashtable.put(13, 8);
        intHashtable.put(15, 8);
        intHashtable.put(17, 8);
        intHashtable.put(20, 4);
        intHashtable.put(21, -1);
        intHashtable.put(22, -1);
        intHashtable.put(23, -1);
        intHashtable.put(PsExtractor.VIDEO_STREAM_MASK, -1);
        intHashtable.put(241, -1);
        intHashtable.put(AdaptiveScaleView._MIN_WIDTH, -1);
        intHashtable.put(251, -1);
        intHashtable.put(252, -1);
        intHashtable.put(30, -1);
        for (int i = BuildConfig.VERSION_CODE; i < 3700; i++) {
            ais.put(i, 10);
        }
        ais.put(37, -1);
        for (int i2 = 3900; i2 < 3940; i2++) {
            ais.put(i2, -1);
        }
        IntHashtable intHashtable2 = ais;
        intHashtable2.put(400, -1);
        intHashtable2.put(401, -1);
        intHashtable2.put(402, 20);
        intHashtable2.put(403, -1);
        for (int i3 = 410; i3 < 416; i3++) {
            ais.put(i3, 16);
        }
        IntHashtable intHashtable3 = ais;
        intHashtable3.put(420, -1);
        intHashtable3.put(421, -1);
        intHashtable3.put(422, 6);
        intHashtable3.put(423, -1);
        intHashtable3.put(424, 6);
        intHashtable3.put(425, 6);
        intHashtable3.put(Videoio.CV_CAP_PROP_XI_DOWNSAMPLING_TYPE, 6);
        intHashtable3.put(7001, 17);
        intHashtable3.put(7002, -1);
        for (int i4 = 7030; i4 < 7040; i4++) {
            ais.put(i4, -1);
        }
        IntHashtable intHashtable4 = ais;
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FLASH_MODE, 18);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FOCUS_MODE, -1);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_WHITE_BALANCE, -1);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_ANTIBANDING, -1);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FOCAL_LENGTH, 10);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FOCUS_DISTANCE_NEAR, 22);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FOCUS_DISTANCE_OPTIMAL, -1);
        intHashtable4.put(Videoio.CV_CAP_PROP_ANDROID_FOCUS_DISTANCE_FAR, -1);
        intHashtable4.put(8018, 22);
        intHashtable4.put(8020, -1);
        intHashtable4.put(8100, 10);
        intHashtable4.put(8101, 14);
        intHashtable4.put(8102, 6);
        for (int i5 = 90; i5 < 100; i5++) {
            ais.put(i5, -1);
        }
    }

    public Barcode128() {
        try {
            this.f244x = 0.8f;
            this.font = BaseFont.createFont("Helvetica", "winansi", false);
            this.size = 8.0f;
            this.baseline = this.size;
            this.barHeight = this.size * 3.0f;
            this.textAlignment = 1;
            this.codeType = 9;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    /* JADX INFO: renamed from: com.itextpdf.text.pdf.Barcode128$1 */
    static /* synthetic */ class C05451 {
        static final /* synthetic */ int[] $SwitchMap$com$itextpdf$text$pdf$Barcode128$Barcode128CodeSet;

        static {
            int[] iArr = new int[Barcode128CodeSet.values().length];
            $SwitchMap$com$itextpdf$text$pdf$Barcode128$Barcode128CodeSet = iArr;
            try {
                iArr[Barcode128CodeSet.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$Barcode128$Barcode128CodeSet[Barcode128CodeSet.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$Barcode128$Barcode128CodeSet[Barcode128CodeSet.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum Barcode128CodeSet {
        A,
        B,
        C,
        AUTO;

        public char getStartSymbol() {
            int i = C05451.$SwitchMap$com$itextpdf$text$pdf$Barcode128$Barcode128CodeSet[ordinal()];
            if (i != 1) {
                return i != 3 ? Barcode128.START_B : Barcode128.START_C;
            }
            return Barcode128.START_A;
        }
    }

    public void setCodeSet(Barcode128CodeSet barcode128CodeSet) {
        this.codeSet = barcode128CodeSet;
    }

    public Barcode128CodeSet getCodeSet() {
        return this.codeSet;
    }

    public static String removeFNC1(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= ' ' && cCharAt <= '~') {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static String getHumanReadableUCCEAN(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String strValueOf = String.valueOf(FNC1);
        while (true) {
            try {
                if (str.startsWith(strValueOf)) {
                    str = str.substring(1);
                } else {
                    int i = 2;
                    int i2 = 0;
                    while (true) {
                        if (i >= 5 || str.length() < i) {
                            i = 0;
                            break;
                        }
                        i2 = ais.get(Integer.parseInt(str.substring(0, i)));
                        if (i2 != 0) {
                            break;
                        }
                        i++;
                    }
                    if (i == 0) {
                        break;
                    }
                    stringBuffer.append('(').append(str.substring(0, i)).append(')');
                    str = str.substring(i);
                    if (i2 > 0) {
                        int i3 = i2 - i;
                        if (str.length() <= i3) {
                            break;
                        }
                        stringBuffer.append(removeFNC1(str.substring(0, i3)));
                        str = str.substring(i3);
                    } else {
                        int iIndexOf = str.indexOf(202);
                        if (iIndexOf < 0) {
                            break;
                        }
                        stringBuffer.append(str.substring(0, iIndexOf));
                        str = str.substring(iIndexOf + 1);
                    }
                }
            } catch (Exception unused) {
            }
        }
        stringBuffer.append(removeFNC1(str));
        return stringBuffer.toString();
    }

    static boolean isNextDigits(String str, int i, int i2) {
        int length = str.length();
        while (i < length && i2 > 0) {
            if (str.charAt(i) != 202) {
                int iMin = Math.min(2, i2);
                if (i + iMin <= length) {
                    while (true) {
                        int i3 = iMin - 1;
                        if (iMin <= 0) {
                            break;
                        }
                        int i4 = i + 1;
                        char cCharAt = str.charAt(i);
                        if (cCharAt < '0' || cCharAt > '9') {
                            return false;
                        }
                        i2--;
                        i = i4;
                        iMin = i3;
                    }
                } else {
                    return false;
                }
            } else {
                i++;
            }
        }
        return i2 == 0;
    }

    static String getPackedRawDigits(String str, int i, int i2) {
        StringBuilder sb = new StringBuilder("");
        int i3 = i;
        while (i2 > 0) {
            if (str.charAt(i3) == 202) {
                sb.append(FNC1_INDEX);
                i3++;
            } else {
                i2 -= 2;
                int i4 = i3 + 1;
                sb.append((char) (((str.charAt(i3) - '0') * 10) + (str.charAt(i4) - '0')));
                i3 = i4 + 1;
            }
        }
        return ((char) (i3 - i)) + sb.toString();
    }

    public static String getRawText(String str, boolean z, Barcode128CodeSet barcode128CodeSet) {
        int iCharAt;
        String str2;
        char c;
        int length = str.length();
        if (length == 0) {
            String str3 = "" + barcode128CodeSet.getStartSymbol();
            return z ? str3 + FNC1_INDEX : str3;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 127 && cCharAt != 202) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("there.are.illegal.characters.for.barcode.128.in.1", str));
            }
        }
        char cCharAt2 = str.charAt(0);
        if ((barcode128CodeSet == Barcode128CodeSet.AUTO || barcode128CodeSet == Barcode128CodeSet.C) && isNextDigits(str, 0, 2)) {
            String str4 = "" + START_C;
            if (z) {
                str4 = str4 + FNC1_INDEX;
            }
            String packedRawDigits = getPackedRawDigits(str, 0, 2);
            iCharAt = packedRawDigits.charAt(0) + 0;
            str2 = str4 + packedRawDigits.substring(1);
            c = START_C;
        } else if (cCharAt2 < ' ') {
            String str5 = "" + START_A;
            if (z) {
                str5 = str5 + FNC1_INDEX;
            }
            str2 = str5 + ((char) (cCharAt2 + '@'));
            iCharAt = 1;
            c = 'g';
        } else {
            String str6 = "" + START_B;
            if (z) {
                str6 = str6 + FNC1_INDEX;
            }
            if (cCharAt2 == 202) {
                str2 = str6 + FNC1_INDEX;
            } else {
                str2 = str6 + ((char) (cCharAt2 - TokenParser.f809SP));
            }
            iCharAt = 1;
            c = 'h';
        }
        if (barcode128CodeSet != Barcode128CodeSet.AUTO && c != barcode128CodeSet.getStartSymbol()) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("there.are.illegal.characters.for.barcode.128.in.1", str));
        }
        while (iCharAt < length) {
            switch (c) {
                case 'g':
                    if (barcode128CodeSet == Barcode128CodeSet.AUTO && isNextDigits(str, iCharAt, 4)) {
                        String str7 = str2 + CODE_AB_TO_C;
                        String packedRawDigits2 = getPackedRawDigits(str, iCharAt, 4);
                        iCharAt += packedRawDigits2.charAt(0);
                        str2 = str7 + packedRawDigits2.substring(1);
                        c = START_C;
                    } else {
                        int i2 = iCharAt + 1;
                        char cCharAt3 = str.charAt(iCharAt);
                        if (cCharAt3 == 202) {
                            str2 = str2 + FNC1_INDEX;
                        } else if (cCharAt3 > '_') {
                            str2 = (str2 + CODE_AC_TO_B) + ((char) (cCharAt3 - ' '));
                            iCharAt = i2;
                            c = START_B;
                            break;
                        } else if (cCharAt3 < ' ') {
                            str2 = str2 + ((char) (cCharAt3 + '@'));
                        } else {
                            str2 = str2 + ((char) (cCharAt3 - ' '));
                        }
                        iCharAt = i2;
                    }
                    break;
                case 'h':
                    if (barcode128CodeSet == Barcode128CodeSet.AUTO && isNextDigits(str, iCharAt, 4)) {
                        String str8 = str2 + CODE_AB_TO_C;
                        String packedRawDigits3 = getPackedRawDigits(str, iCharAt, 4);
                        iCharAt += packedRawDigits3.charAt(0);
                        str2 = str8 + packedRawDigits3.substring(1);
                        c = START_C;
                    } else {
                        int i3 = iCharAt + 1;
                        char cCharAt4 = str.charAt(iCharAt);
                        if (cCharAt4 == 202) {
                            str2 = str2 + FNC1_INDEX;
                        } else if (cCharAt4 < ' ') {
                            str2 = (str2 + CODE_BC_TO_A) + ((char) (cCharAt4 + '@'));
                            iCharAt = i3;
                            c = START_A;
                        } else {
                            str2 = str2 + ((char) (cCharAt4 - ' '));
                        }
                        iCharAt = i3;
                    }
                    break;
                case 'i':
                    if (isNextDigits(str, iCharAt, 2)) {
                        String packedRawDigits4 = getPackedRawDigits(str, iCharAt, 2);
                        iCharAt += packedRawDigits4.charAt(0);
                        str2 = str2 + packedRawDigits4.substring(1);
                    } else {
                        int i4 = iCharAt + 1;
                        char cCharAt5 = str.charAt(iCharAt);
                        if (cCharAt5 == 202) {
                            str2 = str2 + FNC1_INDEX;
                            iCharAt = i4;
                        } else if (cCharAt5 < ' ') {
                            str2 = (str2 + CODE_BC_TO_A) + ((char) (cCharAt5 + '@'));
                            iCharAt = i4;
                            c = START_A;
                        } else {
                            str2 = (str2 + CODE_AC_TO_B) + ((char) (cCharAt5 - ' '));
                            iCharAt = i4;
                            c = START_B;
                        }
                    }
                    break;
            }
            if (barcode128CodeSet != Barcode128CodeSet.AUTO && c != barcode128CodeSet.getStartSymbol()) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("there.are.illegal.characters.for.barcode.128.in.1", str));
            }
        }
        return str2;
    }

    public static String getRawText(String str, boolean z) {
        return getRawText(str, z, Barcode128CodeSet.AUTO);
    }

    public static byte[] getBarsCode128Raw(String str) {
        int iIndexOf = str.indexOf(65535);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iCharAt = str.charAt(0);
        for (int i = 1; i < str.length(); i++) {
            iCharAt += str.charAt(i) * i;
        }
        String str2 = str + ((char) (iCharAt % 103));
        byte[] bArr = new byte[((str2.length() + 1) * 6) + 7];
        int i2 = 0;
        while (i2 < str2.length()) {
            System.arraycopy(BARS[str2.charAt(i2)], 0, bArr, i2 * 6, 6);
            i2++;
        }
        System.arraycopy(BARS_STOP, 0, bArr, i2 * 6, 7);
        return bArr;
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle getBarcodeSize() {
        float f;
        String rawText;
        float fontDescriptor;
        String strRemoveFNC1;
        float widthPoint = 0.0f;
        if (this.font != null) {
            if (this.baseline > 0.0f) {
                fontDescriptor = this.baseline - this.font.getFontDescriptor(3, this.size);
            } else {
                fontDescriptor = (-this.baseline) + this.size;
            }
            float f2 = fontDescriptor;
            if (this.codeType == 11) {
                int iIndexOf = this.code.indexOf(65535);
                strRemoveFNC1 = iIndexOf < 0 ? "" : this.code.substring(iIndexOf + 1);
            } else if (this.codeType == 10) {
                strRemoveFNC1 = getHumanReadableUCCEAN(this.code);
            } else {
                strRemoveFNC1 = removeFNC1(this.code);
            }
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                strRemoveFNC1 = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(strRemoveFNC1, this.size);
            f = f2;
        } else {
            f = 0.0f;
        }
        if (this.codeType == 11) {
            int iIndexOf2 = this.code.indexOf(65535);
            if (iIndexOf2 >= 0) {
                rawText = this.code.substring(0, iIndexOf2);
            } else {
                rawText = this.code;
            }
        } else {
            rawText = getRawText(this.code, this.codeType == 10, this.codeSet);
        }
        return new Rectangle(Math.max(((rawText.length() + 2) * 11 * this.f244x) + (this.f244x * 2.0f), widthPoint), this.barHeight + f);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, BaseColor baseColor2) {
        String strRemoveFNC1;
        float widthPoint;
        String rawText;
        float f;
        float f2;
        float f3;
        boolean z = true;
        if (this.codeType == 11) {
            int iIndexOf = this.code.indexOf(65535);
            strRemoveFNC1 = iIndexOf < 0 ? "" : this.code.substring(iIndexOf + 1);
        } else if (this.codeType == 10) {
            strRemoveFNC1 = getHumanReadableUCCEAN(this.code);
        } else {
            strRemoveFNC1 = removeFNC1(this.code);
        }
        float f4 = 0.0f;
        if (this.font != null) {
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                strRemoveFNC1 = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(strRemoveFNC1, this.size);
        } else {
            widthPoint = 0.0f;
        }
        if (this.codeType == 11) {
            int iIndexOf2 = this.code.indexOf(65535);
            if (iIndexOf2 >= 0) {
                rawText = this.code.substring(0, iIndexOf2);
            } else {
                rawText = this.code;
            }
        } else {
            rawText = getRawText(this.code, this.codeType == 10, this.codeSet);
        }
        float length = ((rawText.length() + 2) * 11 * this.f244x) + (this.f244x * 2.0f);
        int i = this.textAlignment;
        if (i == 0) {
            f = 0.0f;
            f2 = 0.0f;
        } else if (i != 2) {
            if (widthPoint > length) {
                f2 = (widthPoint - length) / 2.0f;
                f = 0.0f;
            } else {
                f = (length - widthPoint) / 2.0f;
                f2 = 0.0f;
            }
        } else if (widthPoint > length) {
            f2 = widthPoint - length;
            f = 0.0f;
        } else {
            f = length - widthPoint;
            f2 = 0.0f;
        }
        if (this.font == null) {
            f3 = 0.0f;
        } else if (this.baseline <= 0.0f) {
            f3 = this.barHeight - this.baseline;
        } else {
            float f5 = -this.font.getFontDescriptor(3, this.size);
            f4 = this.baseline + f5;
            f3 = f5;
        }
        byte[] barsCode128Raw = getBarsCode128Raw(rawText);
        if (baseColor != null) {
            pdfContentByte.setColorFill(baseColor);
        }
        for (byte b : barsCode128Raw) {
            float f6 = b * this.f244x;
            if (z) {
                pdfContentByte.rectangle(f2, f4, f6 - this.inkSpreading, this.barHeight);
            }
            z = !z;
            f2 += f6;
        }
        pdfContentByte.fill();
        if (this.font != null) {
            if (baseColor2 != null) {
                pdfContentByte.setColorFill(baseColor2);
            }
            pdfContentByte.beginText();
            pdfContentByte.setFontAndSize(this.font, this.size);
            pdfContentByte.setTextMatrix(f, f3);
            pdfContentByte.showText(strRemoveFNC1);
            pdfContentByte.endText();
        }
        return getBarcodeSize();
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public void setCode(String str) {
        if (getCodeType() == 10 && str.startsWith(LatexConstant.Parenthesis_Left)) {
            StringBuilder sb = new StringBuilder("");
            int i = 0;
            while (i >= 0) {
                int iIndexOf = str.indexOf(41, i);
                if (iIndexOf < 0) {
                    throw new IllegalArgumentException(MessageLocalization.getComposedMessage("badly.formed.ucc.string.1", str));
                }
                String strSubstring = str.substring(i + 1, iIndexOf);
                if (strSubstring.length() < 2) {
                    throw new IllegalArgumentException(MessageLocalization.getComposedMessage("ai.too.short.1", strSubstring));
                }
                int i2 = Integer.parseInt(strSubstring);
                int i3 = ais.get(i2);
                if (i3 == 0) {
                    throw new IllegalArgumentException(MessageLocalization.getComposedMessage("ai.not.found.1", strSubstring));
                }
                String strValueOf = String.valueOf(i2);
                if (strValueOf.length() == 1) {
                    strValueOf = LatexConstant.Num_0 + strValueOf;
                }
                int iIndexOf2 = str.indexOf(40, iIndexOf);
                int length = iIndexOf2 < 0 ? str.length() : iIndexOf2;
                sb.append(strValueOf).append(str.substring(iIndexOf + 1, length));
                if (i3 < 0) {
                    if (iIndexOf2 >= 0) {
                        sb.append(FNC1);
                    }
                } else if (((length - iIndexOf) - 1) + strValueOf.length() != i3) {
                    throw new IllegalArgumentException(MessageLocalization.getComposedMessage("invalid.ai.length.1", strValueOf));
                }
                i = iIndexOf2;
            }
            super.setCode(sb.toString());
            return;
        }
        super.setCode(str);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Image createAwtImage(Color color, Color color2) {
        String rawText;
        int rgb = color.getRGB();
        int rgb2 = color2.getRGB();
        Canvas canvas = new Canvas();
        boolean z = true;
        if (this.codeType == 11) {
            int iIndexOf = this.code.indexOf(65535);
            if (iIndexOf >= 0) {
                rawText = this.code.substring(0, iIndexOf);
            } else {
                rawText = this.code;
            }
        } else {
            rawText = getRawText(this.code, this.codeType == 10);
        }
        int length = ((rawText.length() + 2) * 11) + 2;
        byte[] barsCode128Raw = getBarsCode128Raw(rawText);
        int i = (int) this.barHeight;
        int i2 = length * i;
        int[] iArr = new int[i2];
        int i3 = 0;
        for (byte b : barsCode128Raw) {
            int i4 = z ? rgb : rgb2;
            z = !z;
            int i5 = 0;
            while (i5 < b) {
                iArr[i3] = i4;
                i5++;
                i3++;
            }
        }
        for (int i6 = length; i6 < i2; i6 += length) {
            System.arraycopy(iArr, 0, iArr, i6, length);
        }
        return canvas.createImage(new MemoryImageSource(length, i, iArr, 0, length));
    }
}
