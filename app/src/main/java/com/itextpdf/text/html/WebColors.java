package com.itextpdf.text.html;

import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Jpeg;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.mohen.edu.main.board.AdaptiveScaleView;
import com.mohen.practice.view.MyCorrectView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.StringTokenizer;
import org.apache.http.HttpStatus;
import org.bouncycastle.math.Primes;
import org.mozilla.geckoview.WebRequestError;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WebColors extends HashMap<String, int[]> {
    public static final WebColors NAMES;
    private static final long serialVersionUID = 3542523100813372896L;

    static {
        WebColors webColors = new WebColors();
        NAMES = webColors;
        webColors.put("aliceblue", new int[]{PsExtractor.VIDEO_STREAM_MASK, 248, 255, 255});
        webColors.put("antiquewhite", new int[]{AdaptiveScaleView._MIN_WIDTH, 235, 215, 255});
        webColors.put("aqua", new int[]{0, 255, 255, 255});
        webColors.put("aquamarine", new int[]{127, 255, 212, 255});
        webColors.put("azure", new int[]{PsExtractor.VIDEO_STREAM_MASK, 255, 255, 255});
        webColors.put("beige", new int[]{245, 245, 220, 255});
        webColors.put("bisque", new int[]{255, 228, 196, 255});
        webColors.put("black", new int[]{0, 0, 0, 255});
        webColors.put("blanchedalmond", new int[]{255, 235, HttpStatus.SC_RESET_CONTENT, 255});
        webColors.put("blue", new int[]{0, 0, 255, 255});
        webColors.put("blueviolet", new int[]{138, 43, Jpeg.M_APP2, 255});
        webColors.put("brown", new int[]{Opcodes.IF_ACMPEQ, 42, 42, 255});
        webColors.put("burlywood", new int[]{222, Opcodes.INVOKESTATIC, 135, 255});
        webColors.put("cadetblue", new int[]{95, Opcodes.IFLE, Opcodes.IF_ICMPNE, 255});
        webColors.put("chartreuse", new int[]{127, 255, 0, 255});
        webColors.put("chocolate", new int[]{MyCorrectView.PAPER_WIDTH, 105, 30, 255});
        webColors.put("coral", new int[]{255, 127, 80, 255});
        webColors.put("cornflowerblue", new int[]{100, Opcodes.FCMPL, Jpeg.M_APPD, 255});
        webColors.put("cornsilk", new int[]{255, 248, 220, 255});
        webColors.put("crimson", new int[]{220, 20, 60, 255});
        webColors.put("cyan", new int[]{0, 255, 255, 255});
        webColors.put("darkblue", new int[]{0, 0, Imgproc.COLOR_COLORCVT_MAX, 255});
        webColors.put("darkcyan", new int[]{0, Imgproc.COLOR_COLORCVT_MAX, Imgproc.COLOR_COLORCVT_MAX, 255});
        webColors.put("darkgoldenrod", new int[]{Opcodes.INVOKESTATIC, 134, 11, 255});
        webColors.put("darkgray", new int[]{Opcodes.RET, Opcodes.RET, Opcodes.RET, 255});
        webColors.put("darkgreen", new int[]{0, 100, 0, 255});
        webColors.put("darkkhaki", new int[]{189, Opcodes.INVOKESPECIAL, 107, 255});
        webColors.put("darkmagenta", new int[]{Imgproc.COLOR_COLORCVT_MAX, 0, Imgproc.COLOR_COLORCVT_MAX, 255});
        webColors.put("darkolivegreen", new int[]{85, 107, 47, 255});
        webColors.put("darkorange", new int[]{255, 140, 0, 255});
        webColors.put("darkorchid", new int[]{Opcodes.IFEQ, 50, 204, 255});
        webColors.put("darkred", new int[]{Imgproc.COLOR_COLORCVT_MAX, 0, 0, 255});
        webColors.put("darksalmon", new int[]{233, 150, Imgproc.COLOR_YUV2BGRA_YVYU, 255});
        webColors.put("darkseagreen", new int[]{143, 188, 143, 255});
        webColors.put("darkslateblue", new int[]{72, 61, Imgproc.COLOR_COLORCVT_MAX, 255});
        webColors.put("darkslategray", new int[]{47, 79, 79, 255});
        webColors.put("darkturquoise", new int[]{0, HttpStatus.SC_PARTIAL_CONTENT, 209, 255});
        webColors.put("darkviolet", new int[]{Opcodes.LCMP, 0, Primes.SMALL_FACTOR_LIMIT, 255});
        webColors.put("deeppink", new int[]{255, 20, WebRequestError.ERROR_NET_RESET, 255});
        webColors.put("deepskyblue", new int[]{0, 191, 255, 255});
        webColors.put("dimgray", new int[]{105, 105, 105, 255});
        webColors.put("dodgerblue", new int[]{30, 144, 255, 255});
        webColors.put("firebrick", new int[]{Opcodes.GETSTATIC, 34, 34, 255});
        webColors.put("floralwhite", new int[]{255, AdaptiveScaleView._MIN_WIDTH, PsExtractor.VIDEO_STREAM_MASK, 255});
        webColors.put("forestgreen", new int[]{34, Imgproc.COLOR_COLORCVT_MAX, 34, 255});
        webColors.put("fuchsia", new int[]{255, 0, 255, 255});
        webColors.put("gainsboro", new int[]{220, 220, 220, 255});
        webColors.put("ghostwhite", new int[]{248, 248, 255, 255});
        webColors.put("gold", new int[]{255, 215, 0, 255});
        webColors.put("goldenrod", new int[]{218, Opcodes.IF_ACMPEQ, 32, 255});
        webColors.put("gray", new int[]{128, 128, 128, 255});
        webColors.put("green", new int[]{0, 128, 0, 255});
        webColors.put("greenyellow", new int[]{173, 255, 47, 255});
        webColors.put("honeydew", new int[]{PsExtractor.VIDEO_STREAM_MASK, 255, PsExtractor.VIDEO_STREAM_MASK, 255});
        webColors.put("hotpink", new int[]{255, 105, 180, 255});
        webColors.put("indianred", new int[]{HttpStatus.SC_RESET_CONTENT, 92, 92, 255});
        webColors.put("indigo", new int[]{75, 0, 130, 255});
        webColors.put("ivory", new int[]{255, 255, PsExtractor.VIDEO_STREAM_MASK, 255});
        webColors.put("khaki", new int[]{PsExtractor.VIDEO_STREAM_MASK, 230, 140, 255});
        webColors.put("lavender", new int[]{230, 230, AdaptiveScaleView._MIN_WIDTH, 255});
        webColors.put("lavenderblush", new int[]{255, PsExtractor.VIDEO_STREAM_MASK, 245, 255});
        webColors.put("lawngreen", new int[]{124, 252, 0, 255});
        webColors.put("lemonchiffon", new int[]{255, AdaptiveScaleView._MIN_WIDTH, HttpStatus.SC_RESET_CONTENT, 255});
        webColors.put("lightblue", new int[]{173, 216, 230, 255});
        webColors.put("lightcoral", new int[]{PsExtractor.VIDEO_STREAM_MASK, 128, 128, 255});
        webColors.put("lightcyan", new int[]{224, 255, 255, 255});
        webColors.put("lightgoldenrodyellow", new int[]{AdaptiveScaleView._MIN_WIDTH, AdaptiveScaleView._MIN_WIDTH, MyCorrectView.PAPER_WIDTH, 255});
        webColors.put("lightgreen", new int[]{144, Jpeg.M_APPE, 144, 255});
        webColors.put("lightgrey", new int[]{Primes.SMALL_FACTOR_LIMIT, Primes.SMALL_FACTOR_LIMIT, Primes.SMALL_FACTOR_LIMIT, 255});
        webColors.put("lightpink", new int[]{255, Opcodes.INVOKEVIRTUAL, Opcodes.INSTANCEOF, 255});
        webColors.put("lightsalmon", new int[]{255, Opcodes.IF_ICMPNE, Imgproc.COLOR_YUV2BGRA_YVYU, 255});
        webColors.put("lightseagreen", new int[]{32, Opcodes.GETSTATIC, 170, 255});
        webColors.put("lightskyblue", new int[]{135, HttpStatus.SC_PARTIAL_CONTENT, AdaptiveScaleView._MIN_WIDTH, 255});
        webColors.put("lightslategray", new int[]{119, 136, Opcodes.IFEQ, 255});
        webColors.put("lightsteelblue", new int[]{Opcodes.ARETURN, 196, 222, 255});
        webColors.put("lightyellow", new int[]{255, 255, 224, 255});
        webColors.put("lime", new int[]{0, 255, 0, 255});
        webColors.put("limegreen", new int[]{50, HttpStatus.SC_RESET_CONTENT, 50, 255});
        webColors.put("linen", new int[]{AdaptiveScaleView._MIN_WIDTH, PsExtractor.VIDEO_STREAM_MASK, 230, 255});
        webColors.put("magenta", new int[]{255, 0, 255, 255});
        webColors.put("maroon", new int[]{128, 0, 0, 255});
        webColors.put("mediumaquamarine", new int[]{102, HttpStatus.SC_RESET_CONTENT, 170, 255});
        webColors.put("mediumblue", new int[]{0, 0, HttpStatus.SC_RESET_CONTENT, 255});
        webColors.put("mediumorchid", new int[]{186, 85, Primes.SMALL_FACTOR_LIMIT, 255});
        webColors.put("mediumpurple", new int[]{WebRequestError.ERROR_NET_RESET, 112, 219, 255});
        webColors.put("mediumseagreen", new int[]{60, 179, 113, 255});
        webColors.put("mediumslateblue", new int[]{123, 104, Jpeg.M_APPE, 255});
        webColors.put("mediumspringgreen", new int[]{0, AdaptiveScaleView._MIN_WIDTH, Opcodes.IFNE, 255});
        webColors.put("mediumturquoise", new int[]{72, 209, 204, 255});
        webColors.put("mediumvioletred", new int[]{Opcodes.IFNONNULL, 21, Imgproc.COLOR_RGBA2YUV_YV12, 255});
        webColors.put("midnightblue", new int[]{25, 25, 112, 255});
        webColors.put("mintcream", new int[]{245, 255, AdaptiveScaleView._MIN_WIDTH, 255});
        webColors.put("mistyrose", new int[]{255, 228, 225, 255});
        webColors.put("moccasin", new int[]{255, 228, Opcodes.PUTFIELD, 255});
        webColors.put("navajowhite", new int[]{255, 222, 173, 255});
        webColors.put("navy", new int[]{0, 0, 128, 255});
        webColors.put("oldlace", new int[]{253, 245, 230, 255});
        webColors.put("olive", new int[]{128, 128, 0, 255});
        webColors.put("olivedrab", new int[]{107, 142, 35, 255});
        webColors.put("orange", new int[]{255, Opcodes.IF_ACMPEQ, 0, 255});
        webColors.put("orangered", new int[]{255, 69, 0, 255});
        webColors.put("orchid", new int[]{218, 112, 214, 255});
        webColors.put("palegoldenrod", new int[]{Jpeg.M_APPE, 232, 170, 255});
        webColors.put("palegreen", new int[]{152, 251, 152, 255});
        webColors.put("paleturquoise", new int[]{175, Jpeg.M_APPE, Jpeg.M_APPE, 255});
        webColors.put("palevioletred", new int[]{219, 112, WebRequestError.ERROR_NET_RESET, 255});
        webColors.put("papayawhip", new int[]{255, 239, 213, 255});
        webColors.put("peachpuff", new int[]{255, 218, Opcodes.INVOKEINTERFACE, 255});
        webColors.put("peru", new int[]{HttpStatus.SC_RESET_CONTENT, Imgproc.COLOR_RGBA2YUV_YV12, 63, 255});
        webColors.put("pink", new int[]{255, 192, 203, 255});
        webColors.put("plum", new int[]{221, Opcodes.IF_ICMPNE, 221, 255});
        webColors.put("powderblue", new int[]{Opcodes.ARETURN, 224, 230, 255});
        webColors.put("purple", new int[]{128, 0, 128, 255});
        webColors.put("red", new int[]{255, 0, 0, 255});
        webColors.put("rosybrown", new int[]{188, 143, 143, 255});
        webColors.put("royalblue", new int[]{65, 105, 225, 255});
        webColors.put("saddlebrown", new int[]{Imgproc.COLOR_COLORCVT_MAX, 69, 19, 255});
        webColors.put("salmon", new int[]{AdaptiveScaleView._MIN_WIDTH, 128, 114, 255});
        webColors.put("sandybrown", new int[]{244, 164, 96, 255});
        webColors.put("seagreen", new int[]{46, Imgproc.COLOR_COLORCVT_MAX, 87, 255});
        webColors.put("seashell", new int[]{255, 245, Jpeg.M_APPE, 255});
        webColors.put("sienna", new int[]{Opcodes.IF_ICMPNE, 82, 45, 255});
        webColors.put("silver", new int[]{192, 192, 192, 255});
        webColors.put("skyblue", new int[]{135, HttpStatus.SC_PARTIAL_CONTENT, 235, 255});
        webColors.put("slateblue", new int[]{106, 90, HttpStatus.SC_RESET_CONTENT, 255});
        webColors.put("slategray", new int[]{112, 128, 144, 255});
        webColors.put("snow", new int[]{255, AdaptiveScaleView._MIN_WIDTH, AdaptiveScaleView._MIN_WIDTH, 255});
        webColors.put("springgreen", new int[]{0, 255, 127, 255});
        webColors.put("steelblue", new int[]{70, 130, 180, 255});
        webColors.put(LatexConstant._Tan, new int[]{MyCorrectView.PAPER_WIDTH, 180, 140, 255});
        webColors.put("teal", new int[]{0, 128, 128, 255});
        webColors.put("thistle", new int[]{216, 191, 216, 255});
        webColors.put("tomato", new int[]{255, 99, 71, 255});
        webColors.put("transparent", new int[]{255, 255, 255, 0});
        webColors.put("turquoise", new int[]{64, 224, 208, 255});
        webColors.put("violet", new int[]{Jpeg.M_APPE, 130, Jpeg.M_APPE, 255});
        webColors.put("wheat", new int[]{245, 222, 179, 255});
        webColors.put("white", new int[]{255, 255, 255, 255});
        webColors.put("whitesmoke", new int[]{245, 245, 245, 255});
        webColors.put("yellow", new int[]{255, 255, 0, 255});
        webColors.put("yellowgreen", new int[]{Opcodes.IFNE, HttpStatus.SC_RESET_CONTENT, 50, 255});
    }

    private static boolean missingHashColorFormat(String str) {
        int length = str.length();
        if (length == 3 || length == 6) {
            return str.matches("[0-9a-f]{" + length + "}");
        }
        return false;
    }

    public static BaseColor getRGBColor(String str) {
        int[] iArr = {0, 0, 0, 255};
        String lowerCase = str.toLowerCase();
        boolean zMissingHashColorFormat = missingHashColorFormat(lowerCase);
        if (lowerCase.startsWith("#") || zMissingHashColorFormat) {
            if (!zMissingHashColorFormat) {
                lowerCase = lowerCase.substring(1);
            }
            if (lowerCase.length() == 3) {
                String strSubstring = lowerCase.substring(0, 1);
                iArr[0] = Integer.parseInt(strSubstring + strSubstring, 16);
                String strSubstring2 = lowerCase.substring(1, 2);
                iArr[1] = Integer.parseInt(strSubstring2 + strSubstring2, 16);
                String strSubstring3 = lowerCase.substring(2);
                iArr[2] = Integer.parseInt(strSubstring3 + strSubstring3, 16);
                return new BaseColor(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            if (lowerCase.length() == 6) {
                iArr[0] = Integer.parseInt(lowerCase.substring(0, 2), 16);
                iArr[1] = Integer.parseInt(lowerCase.substring(2, 4), 16);
                iArr[2] = Integer.parseInt(lowerCase.substring(4), 16);
                return new BaseColor(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("unknown.color.format.must.be.rgb.or.rrggbb", new Object[0]));
        }
        if (lowerCase.startsWith("rgb(")) {
            StringTokenizer stringTokenizer = new StringTokenizer(lowerCase, "rgb(), \t\r\n\f");
            for (int i = 0; i < 3; i++) {
                if (stringTokenizer.hasMoreElements()) {
                    iArr[i] = getRGBChannelValue(stringTokenizer.nextToken());
                    iArr[i] = Math.max(0, iArr[i]);
                    iArr[i] = Math.min(255, iArr[i]);
                }
            }
            return new BaseColor(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        if (lowerCase.startsWith("rgba(")) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(lowerCase, "rgba(), \t\r\n\f");
            for (int i2 = 0; i2 < 3; i2++) {
                if (stringTokenizer2.hasMoreElements()) {
                    iArr[i2] = getRGBChannelValue(stringTokenizer2.nextToken());
                    iArr[i2] = Math.max(0, iArr[i2]);
                    iArr[i2] = Math.min(255, iArr[i2]);
                }
            }
            if (stringTokenizer2.hasMoreElements()) {
                iArr[3] = (int) (((double) (Float.parseFloat(stringTokenizer2.nextToken()) * 255.0f)) + 0.5d);
            }
            return new BaseColor(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        WebColors webColors = NAMES;
        if (!webColors.containsKey(lowerCase)) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("color.not.found", lowerCase));
        }
        int[] iArr2 = webColors.get(lowerCase);
        return new BaseColor(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
    }

    private static int getRGBChannelValue(String str) {
        if (str.endsWith("%")) {
            return (Integer.parseInt(str.substring(0, str.length() - 1)) * 255) / 100;
        }
        return Integer.parseInt(str);
    }
}
