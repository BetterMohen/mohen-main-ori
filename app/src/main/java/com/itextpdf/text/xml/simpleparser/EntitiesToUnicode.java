package com.itextpdf.text.xml.simpleparser;

import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.xml.xmp.PdfProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public class EntitiesToUnicode {
    private static final Map<String, Character> MAP;

    static {
        HashMap map = new HashMap();
        MAP = map;
        map.put("nbsp", Character.valueOf(Typography.nbsp));
        map.put("iexcl", (char) 161);
        map.put("cent", Character.valueOf(Typography.cent));
        map.put("pound", Character.valueOf(Typography.pound));
        map.put("curren", (char) 164);
        map.put("yen", (char) 165);
        map.put("brvbar", (char) 166);
        map.put("sect", Character.valueOf(Typography.section));
        map.put("uml", (char) 168);
        map.put("copy", Character.valueOf(Typography.copyright));
        map.put("ordf", (char) 170);
        map.put("laquo", (char) 171);
        map.put("not", (char) 172);
        map.put("shy", (char) 173);
        map.put("reg", Character.valueOf(Typography.registered));
        map.put("macr", (char) 175);
        map.put("deg", Character.valueOf(Typography.degree));
        map.put("plusmn", Character.valueOf(Typography.plusMinus));
        map.put("sup2", (char) 178);
        map.put("sup3", (char) 179);
        map.put("acute", (char) 180);
        map.put("micro", (char) 181);
        map.put("para", Character.valueOf(Typography.paragraph));
        map.put("middot", Character.valueOf(Typography.middleDot));
        map.put("cedil", (char) 184);
        map.put("sup1", (char) 185);
        map.put("ordm", (char) 186);
        map.put("raquo", (char) 187);
        map.put("frac14", (char) 188);
        map.put("frac12", Character.valueOf(Typography.half));
        map.put("frac34", (char) 190);
        map.put("iquest", (char) 191);
        map.put("Agrave", (char) 192);
        map.put("Aacute", (char) 193);
        map.put("Acirc", (char) 194);
        map.put("Atilde", Character.valueOf(Barcode128.DEL));
        map.put("Auml", Character.valueOf(Barcode128.FNC3));
        map.put("Aring", Character.valueOf(Barcode128.FNC2));
        map.put("AElig", Character.valueOf(Barcode128.SHIFT));
        map.put("Ccedil", Character.valueOf(Barcode128.CODE_C));
        map.put("Egrave", (char) 200);
        map.put("Eacute", (char) 201);
        map.put("Ecirc", Character.valueOf(Barcode128.FNC1));
        map.put("Euml", Character.valueOf(Barcode128.STARTA));
        map.put("Igrave", Character.valueOf(Barcode128.STARTB));
        map.put("Iacute", Character.valueOf(Barcode128.STARTC));
        map.put("Icirc", (char) 206);
        map.put("Iuml", (char) 207);
        map.put("ETH", (char) 208);
        map.put("Ntilde", (char) 209);
        map.put("Ograve", (char) 210);
        map.put("Oacute", (char) 211);
        map.put("Ocirc", (char) 212);
        map.put("Otilde", (char) 213);
        map.put("Ouml", (char) 214);
        map.put(LatexConstant._Multiplication, Character.valueOf(Typography.times));
        map.put("Oslash", (char) 216);
        map.put("Ugrave", (char) 217);
        map.put("Uacute", (char) 218);
        map.put("Ucirc", (char) 219);
        map.put("Uuml", (char) 220);
        map.put("Yacute", (char) 221);
        map.put("THORN", (char) 222);
        map.put("szlig", (char) 223);
        map.put("agrave", (char) 224);
        map.put("aacute", (char) 225);
        map.put("acirc", (char) 226);
        map.put("atilde", (char) 227);
        map.put("auml", (char) 228);
        map.put("aring", (char) 229);
        map.put("aelig", (char) 230);
        map.put("ccedil", (char) 231);
        map.put("egrave", (char) 232);
        map.put("eacute", (char) 233);
        map.put("ecirc", (char) 234);
        map.put("euml", (char) 235);
        map.put("igrave", (char) 236);
        map.put("iacute", (char) 237);
        map.put("icirc", (char) 238);
        map.put("iuml", (char) 239);
        map.put("eth", (char) 240);
        map.put("ntilde", (char) 241);
        map.put("ograve", (char) 242);
        map.put("oacute", (char) 243);
        map.put("ocirc", (char) 244);
        map.put("otilde", (char) 245);
        map.put("ouml", (char) 246);
        map.put("divide", (char) 247);
        map.put("oslash", (char) 248);
        map.put("ugrave", (char) 249);
        map.put("uacute", (char) 250);
        map.put("ucirc", (char) 251);
        map.put("uuml", (char) 252);
        map.put("yacute", (char) 253);
        map.put("thorn", (char) 254);
        map.put("yuml", (char) 255);
        map.put("fnof", (char) 402);
        map.put("Alpha", (char) 913);
        map.put("Beta", (char) 914);
        map.put("Gamma", (char) 915);
        map.put(LatexConstant._Delta, (char) 916);
        map.put("Epsilon", (char) 917);
        map.put("Zeta", (char) 918);
        map.put("Eta", (char) 919);
        map.put("Theta", (char) 920);
        map.put("Iota", (char) 921);
        map.put("Kappa", (char) 922);
        map.put("Lambda", (char) 923);
        map.put("Mu", (char) 924);
        map.put("Nu", (char) 925);
        map.put("Xi", (char) 926);
        map.put("Omicron", (char) 927);
        map.put("Pi", (char) 928);
        map.put("Rho", (char) 929);
        map.put("Sigma", (char) 931);
        map.put("Tau", (char) 932);
        map.put("Upsilon", (char) 933);
        map.put("Phi", (char) 934);
        map.put("Chi", (char) 935);
        map.put("Psi", (char) 936);
        map.put("Omega", (char) 937);
        map.put(LatexConstant._Alpha, (char) 945);
        map.put(LatexConstant._Beta, (char) 946);
        map.put("gamma", (char) 947);
        map.put("delta", (char) 948);
        map.put("epsilon", (char) 949);
        map.put("zeta", (char) 950);
        map.put("eta", (char) 951);
        map.put(LatexConstant._Theta, (char) 952);
        map.put("iota", (char) 953);
        map.put("kappa", (char) 954);
        map.put("lambda", (char) 955);
        map.put("mu", (char) 956);
        map.put("nu", (char) 957);
        map.put("xi", (char) 958);
        map.put("omicron", (char) 959);
        map.put(LatexConstant._Pi, (char) 960);
        map.put("rho", (char) 961);
        map.put("sigmaf", (char) 962);
        map.put("sigma", (char) 963);
        map.put("tau", (char) 964);
        map.put("upsilon", (char) 965);
        map.put("phi", (char) 966);
        map.put("chi", (char) 967);
        map.put("psi", (char) 968);
        map.put("omega", (char) 969);
        map.put("thetasym", (char) 977);
        map.put("upsih", (char) 978);
        map.put("piv", (char) 982);
        map.put("bull", Character.valueOf(Typography.bullet));
        map.put("hellip", Character.valueOf(Typography.ellipsis));
        map.put("prime", Character.valueOf(Typography.prime));
        map.put("Prime", Character.valueOf(Typography.doublePrime));
        map.put("oline", (char) 8254);
        map.put("frasl", (char) 8260);
        map.put("weierp", (char) 8472);
        map.put(TtmlNode.TAG_IMAGE, (char) 8465);
        map.put("real", (char) 8476);
        map.put("trade", Character.valueOf(Typography.f750tm));
        map.put("alefsym", (char) 8501);
        map.put("larr", (char) 8592);
        map.put("uarr", (char) 8593);
        map.put("rarr", (char) 8594);
        map.put("darr", (char) 8595);
        map.put("harr", (char) 8596);
        map.put("crarr", (char) 8629);
        map.put("lArr", (char) 8656);
        map.put("uArr", (char) 8657);
        map.put("rArr", (char) 8658);
        map.put("dArr", (char) 8659);
        map.put("hArr", (char) 8660);
        map.put("forall", (char) 8704);
        map.put(PdfProperties.PART, (char) 8706);
        map.put("exist", (char) 8707);
        map.put("empty", (char) 8709);
        map.put("nabla", (char) 8711);
        map.put("isin", (char) 8712);
        map.put("notin", (char) 8713);
        map.put("ni", (char) 8715);
        map.put("prod", (char) 8719);
        map.put("sum", (char) 8721);
        map.put("minus", (char) 8722);
        map.put("lowast", (char) 8727);
        map.put("radic", (char) 8730);
        map.put("prop", (char) 8733);
        map.put("infin", (char) 8734);
        map.put("ang", (char) 8736);
        map.put("and", (char) 8743);
        map.put("or", (char) 8744);
        map.put("cap", (char) 8745);
        map.put("cup", (char) 8746);
        map.put("int", (char) 8747);
        map.put("there4", (char) 8756);
        map.put(LatexConstant._Sim, (char) 8764);
        map.put(LatexConstant._Cong, (char) 8773);
        map.put("asymp", Character.valueOf(Typography.almostEqual));
        map.put(LatexConstant._NotEqual, Character.valueOf(Typography.notEqual));
        map.put("equiv", (char) 8801);
        map.put(LatexConstant._LessThanAndEqual, Character.valueOf(Typography.lessOrEqual));
        map.put(LatexConstant._GreaterAndEqual, Character.valueOf(Typography.greaterOrEqual));
        map.put("sub", (char) 8834);
        map.put(HtmlTags.SUP, (char) 8835);
        map.put("nsub", (char) 8836);
        map.put("sube", (char) 8838);
        map.put("supe", (char) 8839);
        map.put("oplus", (char) 8853);
        map.put("otimes", (char) 8855);
        map.put(LatexConstant._Perp, (char) 8869);
        map.put("sdot", (char) 8901);
        map.put("lceil", (char) 8968);
        map.put("rceil", (char) 8969);
        map.put("lfloor", (char) 8970);
        map.put("rfloor", (char) 8971);
        map.put("lang", (char) 9001);
        map.put("rang", (char) 9002);
        map.put("loz", (char) 9674);
        map.put("spades", (char) 9824);
        map.put("clubs", (char) 9827);
        map.put("hearts", (char) 9829);
        map.put("diams", (char) 9830);
        map.put("quot", '\"');
        map.put("amp", Character.valueOf(Typography.amp));
        map.put("apos", '\'');
        map.put("lt", Character.valueOf(Typography.less));
        map.put("gt", Character.valueOf(Typography.greater));
        map.put("OElig", (char) 338);
        map.put("oelig", (char) 339);
        map.put("Scaron", (char) 352);
        map.put("scaron", (char) 353);
        map.put("Yuml", (char) 376);
        map.put(LatexConstant._Circ, (char) 710);
        map.put("tilde", (char) 732);
        map.put("ensp", (char) 8194);
        map.put("emsp", (char) 8195);
        map.put("thinsp", (char) 8201);
        map.put("zwnj", (char) 8204);
        map.put("zwj", (char) 8205);
        map.put("lrm", (char) 8206);
        map.put("rlm", (char) 8207);
        map.put("ndash", Character.valueOf(Typography.ndash));
        map.put("mdash", Character.valueOf(Typography.mdash));
        map.put("lsquo", Character.valueOf(Typography.leftSingleQuote));
        map.put("rsquo", Character.valueOf(Typography.rightSingleQuote));
        map.put("sbquo", Character.valueOf(Typography.lowSingleQuote));
        map.put("ldquo", Character.valueOf(Typography.leftDoubleQuote));
        map.put("rdquo", Character.valueOf(Typography.rightDoubleQuote));
        map.put("bdquo", Character.valueOf(Typography.lowDoubleQuote));
        map.put("dagger", Character.valueOf(Typography.dagger));
        map.put("Dagger", Character.valueOf(Typography.doubleDagger));
        map.put("permil", (char) 8240);
        map.put("lsaquo", (char) 8249);
        map.put("rsaquo", (char) 8250);
        map.put("euro", Character.valueOf(Typography.euro));
    }

    public static char decodeEntity(String str) {
        if (str.startsWith("#x")) {
            try {
                return (char) Integer.parseInt(str.substring(2), 16);
            } catch (NumberFormatException unused) {
                return (char) 0;
            }
        }
        if (str.startsWith("#")) {
            try {
                return (char) Integer.parseInt(str.substring(1));
            } catch (NumberFormatException unused2) {
                return (char) 0;
            }
        }
        Character ch = MAP.get(str);
        if (ch == null) {
            return (char) 0;
        }
        return ch.charValue();
    }

    public static String decodeString(String str) {
        int i;
        int iIndexOf = str.indexOf(38);
        if (iIndexOf == -1) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.substring(0, iIndexOf));
        while (true) {
            int iIndexOf2 = str.indexOf(59, iIndexOf);
            if (iIndexOf2 == -1) {
                stringBuffer.append(str.substring(iIndexOf));
                return stringBuffer.toString();
            }
            int iIndexOf3 = str.indexOf(38, iIndexOf + 1);
            while (true) {
                int i2 = iIndexOf3;
                i = iIndexOf;
                iIndexOf = i2;
                if (iIndexOf == -1 || iIndexOf >= iIndexOf2) {
                    break;
                }
                stringBuffer.append(str.substring(i, iIndexOf));
                iIndexOf3 = str.indexOf(38, iIndexOf + 1);
            }
            char cDecodeEntity = decodeEntity(str.substring(i + 1, iIndexOf2));
            int i3 = iIndexOf2 + 1;
            if (str.length() < i3) {
                return stringBuffer.toString();
            }
            if (cDecodeEntity == 0) {
                stringBuffer.append(str.substring(i, i3));
            } else {
                stringBuffer.append(cDecodeEntity);
            }
            iIndexOf = str.indexOf(38, iIndexOf2);
            if (iIndexOf == -1) {
                stringBuffer.append(str.substring(i3));
                return stringBuffer.toString();
            }
            stringBuffer.append(str.substring(i3, iIndexOf));
        }
    }
}
