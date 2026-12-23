package com.tianshaokai.jlatexmath.core;

import android.graphics.Typeface;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultTeXFont implements TeXFont {
    protected static final int BOT = 3;
    protected static final int CAPITALS = 1;
    protected static final int DEPTH = 2;
    protected static final int HEIGHT = 1;

    /* JADX INFO: renamed from: IT */
    protected static final int f683IT = 3;
    protected static final int MID = 1;
    protected static final int NONE = -1;
    protected static final int NUMBERS = 0;
    private static final int NUMBER_OF_FONT_IDS = 256;
    protected static final int REP = 2;
    protected static final int SMALL = 2;
    protected static final int TOP = 0;
    protected static final int UNICODE = 3;
    protected static final int WIDTH = 0;
    private static String[] defaultTextStyleMappings = null;
    private static FontInfo[] fontInfo = null;
    private static Map<String, Number> generalSettings = null;
    private static boolean magnificationEnable = true;
    private static Map<String, Float> parameters;
    private static Map<String, CharFont> symbolMappings;
    private static Map<String, CharFont[]> textStyleMappings;
    protected float factor;
    public boolean isBold;
    public boolean isIt;
    public boolean isRoman;
    public boolean isSs;
    public boolean isTt;
    private final float size;
    public static List<Character.UnicodeBlock> loadedAlphabets = new ArrayList();
    public static Map<Character.UnicodeBlock, AlphabetRegistration> registeredAlphabets = new HashMap();

    static {
        DefaultTeXFontParser defaultTeXFontParser;
        fontInfo = new FontInfo[0];
        try {
            defaultTeXFontParser = new DefaultTeXFontParser();
        } catch (ResourceParseException e) {
            e.printStackTrace();
            defaultTeXFontParser = null;
        } catch (IOException e2) {
            e2.printStackTrace();
            defaultTeXFontParser = null;
        }
        loadedAlphabets.add(Character.UnicodeBlock.of('a'));
        try {
            fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        } catch (ResourceParseException e3) {
            e3.printStackTrace();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        parameters = defaultTeXFontParser.parseParameters();
        textStyleMappings = defaultTeXFontParser.parseTextStyleMappings();
        defaultTextStyleMappings = defaultTeXFontParser.parseDefaultTextStyleMappings();
        symbolMappings = defaultTeXFontParser.parseSymbolMappings();
        Map<String, Number> generalSettings2 = defaultTeXFontParser.parseGeneralSettings();
        generalSettings = generalSettings2;
        generalSettings2.put("textfactor", 1);
        int iIntValue = generalSettings.get(DefaultTeXFontParser.MUFONTID_ATTR).intValue();
        if (iIntValue >= 0) {
            FontInfo[] fontInfoArr = fontInfo;
            if (iIntValue < fontInfoArr.length && fontInfoArr[iIntValue] != null) {
                return;
            }
        }
        throw new XMLResourceParseException(DefaultTeXFontParser.RESOURCE_NAME, DefaultTeXFontParser.GEN_SET_EL, DefaultTeXFontParser.MUFONTID_ATTR, "contains an unknown font id!");
    }

    public DefaultTeXFont(float pointSize) {
        this.factor = 1.0f;
        this.isBold = false;
        this.isRoman = false;
        this.isSs = false;
        this.isTt = false;
        this.isIt = false;
        this.size = pointSize;
    }

    public DefaultTeXFont(float pointSize, boolean b, boolean rm, boolean ss, boolean tt, boolean it) {
        this(pointSize, 1.0f, b, rm, ss, tt, it);
    }

    public DefaultTeXFont(float pointSize, float f, boolean b, boolean rm, boolean ss, boolean tt, boolean it) {
        this.size = pointSize;
        this.factor = f;
        this.isBold = b;
        this.isRoman = rm;
        this.isSs = ss;
        this.isTt = tt;
        this.isIt = it;
    }

    public static void addTeXFontDescription(String file) throws IOException, ResourceParseException {
        try {
            addTeXFontDescription(new FileInputStream(file), file);
        } catch (FileNotFoundException e) {
            throw new ResourceParseException(file, e);
        }
    }

    private static void addTeXFontDescription(InputStream in, String name) throws IOException, ResourceParseException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(in, name);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
        in.close();
    }

    private static void addTeXFontDescription(Object base, InputStream in, String name) throws IOException, ResourceParseException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(base, in, name);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        defaultTeXFontParser.parseExtraPath();
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
        in.close();
    }

    public static void addAlphabet(Character.UnicodeBlock alphabet, InputStream inlanguage, String language, InputStream insymbols, String symbols, InputStream inmappings, String mappings) throws IOException, ResourceParseException {
        if (loadedAlphabets.contains(alphabet)) {
            return;
        }
        addTeXFontDescription(inlanguage, language);
        SymbolAtom.addSymbolAtom(insymbols, symbols);
        TeXFormula.addSymbolMappings(inmappings, mappings);
        loadedAlphabets.add(alphabet);
    }

    private static void addAlphabet(Object base, Character.UnicodeBlock[] alphabet, String language) throws IOException, ResourceParseException {
        boolean z = false;
        for (int i = 0; !z && i < alphabet.length; i++) {
            z = loadedAlphabets.contains(alphabet[i]) || z;
        }
        if (z) {
            return;
        }
        TeXParser.isLoading = true;
        addTeXFontDescription(base, AjLatexMath.getAssetManager().open(language), language);
        for (Character.UnicodeBlock unicodeBlock : alphabet) {
            loadedAlphabets.add(unicodeBlock);
        }
        TeXParser.isLoading = false;
    }

    public static void addAlphabet(Character.UnicodeBlock alphabet, String name) throws IOException, ResourceParseException {
        String str = "fonts/" + name + "/language_" + name + ".xml";
        String str2 = "fonts/" + name + "/symbols_" + name + ".xml";
        String str3 = "fonts/" + name + "/mappings_" + name + ".xml";
        try {
            addAlphabet(alphabet, AjLatexMath.getAssetManager().open(str), str, TeXFormula.class.getResourceAsStream(str2), str2, TeXFormula.class.getResourceAsStream(str3), str3);
        } catch (FontAlreadyLoadedException unused) {
        }
    }

    public static void addAlphabet(AlphabetRegistration reg) throws IOException, ResourceParseException {
        if (reg != null) {
            try {
                addAlphabet(reg.getPackage(), reg.getUnicodeBlock(), reg.getTeXFontFileName());
            } catch (AlphabetRegistrationException e) {
                System.err.println(e.toString());
            } catch (FontAlreadyLoadedException unused) {
            }
        }
    }

    public static void registerAlphabet(AlphabetRegistration reg) {
        for (Character.UnicodeBlock unicodeBlock : reg.getUnicodeBlock()) {
            registeredAlphabets.put(unicodeBlock, reg);
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public TeXFont copy() {
        return new DefaultTeXFont(this.size, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public TeXFont deriveFont(float size) {
        return new DefaultTeXFont(size, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public TeXFont scaleFont(float factor) {
        return new DefaultTeXFont(this.size, factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getScaleFactor() {
        return this.factor;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getAxisHeight(int style) {
        return getParameter("axisheight") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getBigOpSpacing1(int style) {
        return getParameter("bigopspacing1") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getBigOpSpacing2(int style) {
        return getParameter("bigopspacing2") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getBigOpSpacing3(int style) {
        return getParameter("bigopspacing3") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getBigOpSpacing4(int style) {
        return getParameter("bigopspacing4") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getBigOpSpacing5(int style) {
        return getParameter("bigopspacing5") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    private Char getChar(char c, CharFont[] cf, int style) {
        char c2;
        int i;
        if (c >= '0' && c <= '9') {
            c2 = 0;
            i = c - '0';
        } else if (c >= 'a' && c <= 'z') {
            c2 = 2;
            i = c - 'a';
        } else if (c < 'A' || c > 'Z') {
            c2 = 3;
            i = c;
        } else {
            c2 = 1;
            i = c - 'A';
        }
        if (cf[c2] == null) {
            return getDefaultChar(c, style);
        }
        return getChar(new CharFont((char) (cf[c2].f682c + i), cf[c2].fontId), style);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Char getChar(char c, String textStyle, int style) throws TextStyleMappingNotFoundException {
        CharFont[] charFontArr = textStyleMappings.get(textStyle);
        if (charFontArr == null) {
            throw new TextStyleMappingNotFoundException(textStyle);
        }
        return getChar(c, charFontArr, style);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Char getChar(CharFont cf, int style) {
        float sizeFactor = getSizeFactor(style);
        int itId = this.isBold ? cf.boldFontId : cf.fontId;
        FontInfo fontInfo2 = fontInfo[itId];
        if (this.isBold && cf.fontId == cf.boldFontId) {
            itId = fontInfo2.getBoldId();
            fontInfo2 = fontInfo[itId];
            cf = new CharFont(cf.f682c, itId, style);
        }
        if (this.isRoman) {
            itId = fontInfo2.getRomanId();
            fontInfo2 = fontInfo[itId];
            cf = new CharFont(cf.f682c, itId, style);
        }
        if (this.isSs) {
            itId = fontInfo2.getSsId();
            fontInfo2 = fontInfo[itId];
            cf = new CharFont(cf.f682c, itId, style);
        }
        if (this.isTt) {
            itId = fontInfo2.getTtId();
            fontInfo2 = fontInfo[itId];
            cf = new CharFont(cf.f682c, itId, style);
        }
        if (this.isIt) {
            itId = fontInfo2.getItId();
            fontInfo2 = fontInfo[itId];
            cf = new CharFont(cf.f682c, itId, style);
        }
        return new Char(cf.f682c, fontInfo2.getFont(), itId, getMetrics(cf, this.factor * sizeFactor));
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Char getChar(String symbolName, int style) throws SymbolMappingNotFoundException {
        CharFont charFont = symbolMappings.get(symbolName);
        if (charFont == null) {
            throw new SymbolMappingNotFoundException(symbolName);
        }
        return getChar(charFont, style);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Char getDefaultChar(char c, int style) {
        if (c >= '0' && c <= '9') {
            return getChar(c, defaultTextStyleMappings[0], style);
        }
        if (c >= 'a' && c <= 'z') {
            return getChar(c, defaultTextStyleMappings[2], style);
        }
        return getChar(c, defaultTextStyleMappings[1], style);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getDefaultRuleThickness(int style) {
        return getParameter("defaultrulethickness") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getDenom1(int style) {
        return getParameter("denom1") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getDenom2(int style) {
        return getParameter("denom2") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Extension getExtension(Char c, int style) {
        Typeface font = c.getFont();
        int fontCode = c.getFontCode();
        float sizeFactor = getSizeFactor(style);
        int[] extension = fontInfo[fontCode].getExtension(c.getChar());
        Char[] charArr = new Char[extension.length];
        for (int i = 0; i < extension.length; i++) {
            if (extension[i] == -1) {
                charArr[i] = null;
            } else {
                charArr[i] = new Char((char) extension[i], font, fontCode, getMetrics(new CharFont((char) extension[i], fontCode), sizeFactor));
            }
        }
        return new Extension(charArr[0], charArr[1], charArr[2], charArr[3]);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getKern(CharFont left, CharFont right, int style) {
        if (left.fontId == right.fontId) {
            return fontInfo[left.fontId].getKern(left.f682c, right.f682c, getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT);
        }
        return 0.0f;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public CharFont getLigature(CharFont left, CharFont right) {
        if (left.fontId == right.fontId) {
            return fontInfo[left.fontId].getLigature(left.f682c, right.f682c);
        }
        return null;
    }

    private Metrics getMetrics(CharFont cf, float size) {
        float[] metrics = fontInfo[cf.fontId].getMetrics(cf.f682c);
        return new Metrics(metrics[0], metrics[1], metrics[2], metrics[3], size * TeXFormula.PIXELS_PER_POINT, size);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public int getMuFontId() {
        return generalSettings.get(DefaultTeXFontParser.MUFONTID_ATTR).intValue();
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public Char getNextLarger(Char c, int style) {
        CharFont nextLarger = fontInfo[c.getFontCode()].getNextLarger(c.getChar());
        return new Char(nextLarger.f682c, fontInfo[nextLarger.fontId].getFont(), nextLarger.fontId, getMetrics(nextLarger, getSizeFactor(style)));
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getNum1(int style) {
        return getParameter("num1") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getNum2(int style) {
        return getParameter("num2") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getNum3(int style) {
        return getParameter("num3") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getQuad(int style, int fontCode) {
        return fontInfo[fontCode].getQuad(getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSize() {
        return this.size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSkew(CharFont cf, int style) {
        char skewChar = fontInfo[cf.fontId].getSkewChar();
        if (skewChar == -1) {
            return 0.0f;
        }
        return getKern(cf, new CharFont(skewChar, cf.fontId), style);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSpace(int style) {
        return fontInfo[generalSettings.get(DefaultTeXFontParser.SPACEFONTID_ATTR).intValue()].getSpace(getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSub1(int style) {
        return getParameter("sub1") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSub2(int style) {
        return getParameter("sub2") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSubDrop(int style) {
        return getParameter("subdrop") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSup1(int style) {
        return getParameter("sup1") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSup2(int style) {
        return getParameter("sup2") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSup3(int style) {
        return getParameter("sup3") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getSupDrop(int style) {
        return getParameter("supdrop") * getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getXHeight(int style, int fontCode) {
        return fontInfo[fontCode].getXHeight(getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public float getEM(int style) {
        return getSizeFactor(style) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean hasNextLarger(Char c) {
        return fontInfo[c.getFontCode()].getNextLarger(c.getChar()) != null;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public void setBold(boolean bold) {
        this.isBold = bold;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean getBold() {
        return this.isBold;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public void setRoman(boolean rm) {
        this.isRoman = rm;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean getRoman() {
        return this.isRoman;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public void setTt(boolean tt) {
        this.isTt = tt;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean getTt() {
        return this.isTt;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public void setIt(boolean it) {
        this.isIt = it;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean getIt() {
        return this.isIt;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public void setSs(boolean ss) {
        this.isSs = ss;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean getSs() {
        return this.isSs;
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean hasSpace(int font) {
        return fontInfo[font].hasSpace();
    }

    @Override // com.tianshaokai.jlatexmath.core.TeXFont
    public boolean isExtensionChar(Char c) {
        return fontInfo[c.getFontCode()].getExtension(c.getChar()) != null;
    }

    public static void setMathSizes(float ds, float ts, float ss, float sss) {
        if (magnificationEnable) {
            generalSettings.put("scriptfactor", Float.valueOf(Math.abs(ss / ds)));
            generalSettings.put("scriptscriptfactor", Float.valueOf(Math.abs(sss / ds)));
            generalSettings.put("textfactor", Float.valueOf(Math.abs(ts / ds)));
            TeXIcon.defaultSize = Math.abs(ds);
        }
    }

    public static void setMagnification(float mag) {
        if (magnificationEnable) {
            TeXIcon.magFactor = mag / 1000.0f;
        }
    }

    public static void enableMagnification(boolean b) {
        magnificationEnable = b;
    }

    private static float getParameter(String parameterName) {
        Float f = parameters.get(parameterName);
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static float getSizeFactor(int style) {
        if (style < 2) {
            return 1.0f;
        }
        if (style < 4) {
            return generalSettings.get("textfactor").floatValue();
        }
        if (style < 6) {
            return generalSettings.get("scriptfactor").floatValue();
        }
        return generalSettings.get("scriptscriptfactor").floatValue();
    }
}
