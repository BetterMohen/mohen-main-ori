package com.tianshaokai.jlatexmath.core;

import android.graphics.Typeface;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.util.CFG;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultTeXFontParser {
    public static final String GEN_SET_EL = "GeneralSettings";
    public static final String MUFONTID_ATTR = "mufontid";
    public static final String RESOURCE_NAME = "DefaultTeXFont.xml";
    public static final String SPACEFONTID_ATTR = "spacefontid";
    public static final String STYLE_MAPPING_EL = "TextStyleMapping";
    public static final String SYMBOL_MAPPING_EL = "SymbolMapping";
    private static boolean registerFontExceptionDisplayed = false;
    private static boolean shouldRegisterFonts = true;
    private Object base;
    private Map<String, CharFont[]> parsedTextStyles;
    private Element root;
    private static DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    protected static ArrayList<String> Font_ID = new ArrayList<>();
    private static Map<String, Integer> rangeTypeMappings = new HashMap();
    private static Map<String, CharChildParser> charChildParsers = new HashMap();

    private interface CharChildParser {
        void parse(Element el, char ch, FontInfo info) throws XMLResourceParseException;
    }

    static {
        setRangeTypeMappings();
        setCharChildParsers();
    }

    private static class ExtensionParser implements CharChildParser {
        ExtensionParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.DefaultTeXFontParser.CharChildParser
        public void parse(Element el, char ch, FontInfo info) throws ResourceParseException {
            info.setExtension(ch, new int[]{DefaultTeXFontParser.getOptionalInt("top", el, -1), DefaultTeXFontParser.getOptionalInt("mid", el, -1), DefaultTeXFontParser.getIntAndCheck("rep", el), DefaultTeXFontParser.getOptionalInt("bot", el, -1)});
        }
    }

    private static class KernParser implements CharChildParser {
        KernParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.DefaultTeXFontParser.CharChildParser
        public void parse(Element el, char ch, FontInfo info) throws ResourceParseException {
            info.addKern(ch, (char) DefaultTeXFontParser.getIntAndCheck(CFG.OTHER.DownLoadByToken.PARAM1, el), DefaultTeXFontParser.getFloatAndCheck("val", el));
        }
    }

    private static class LigParser implements CharChildParser {
        LigParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.DefaultTeXFontParser.CharChildParser
        public void parse(Element el, char ch, FontInfo info) throws ResourceParseException {
            info.addLigature(ch, (char) DefaultTeXFontParser.getIntAndCheck(CFG.OTHER.DownLoadByToken.PARAM1, el), (char) DefaultTeXFontParser.getIntAndCheck("ligCode", el));
        }
    }

    private static class NextLargerParser implements CharChildParser {
        NextLargerParser() {
        }

        @Override // com.tianshaokai.jlatexmath.core.DefaultTeXFontParser.CharChildParser
        public void parse(Element el, char ch, FontInfo info) throws ResourceParseException {
            info.setNextLarger(ch, (char) DefaultTeXFontParser.getIntAndCheck(CFG.OTHER.DownLoadByToken.PARAM1, el), DefaultTeXFontParser.Font_ID.indexOf(DefaultTeXFontParser.getAttrValueAndCheckIfNotNull("fontId", el)));
        }
    }

    public DefaultTeXFontParser() throws IOException, ResourceParseException {
        this(AjLatexMath.getAssetManager().open(RESOURCE_NAME), RESOURCE_NAME);
    }

    public DefaultTeXFontParser(InputStream file, String name) throws IOException, ResourceParseException {
        this.base = null;
        factory.setIgnoringElementContentWhitespace(true);
        factory.setIgnoringComments(true);
        try {
            this.root = factory.newDocumentBuilder().parse(file).getDocumentElement();
            file.close();
        } catch (Exception e) {
            throw new XMLResourceParseException(name, e);
        }
    }

    public DefaultTeXFontParser(Object base, InputStream file, String name) throws IOException, ResourceParseException {
        this.base = base;
        factory.setIgnoringElementContentWhitespace(true);
        factory.setIgnoringComments(true);
        try {
            this.root = factory.newDocumentBuilder().parse(file).getDocumentElement();
            file.close();
        } catch (Exception e) {
            throw new XMLResourceParseException(name, e);
        }
    }

    private static void setCharChildParsers() {
        charChildParsers.put("Kern", new KernParser());
        charChildParsers.put("Lig", new LigParser());
        charChildParsers.put("NextLarger", new NextLargerParser());
        charChildParsers.put("Extension", new ExtensionParser());
    }

    public FontInfo[] parseFontDescriptions(FontInfo[] fi, InputStream file, String name) throws ResourceParseException {
        String attrValueAndCheckIfNotNull;
        String attrValueAndCheckIfNotNull2;
        String attrValueAndCheckIfNotNull3;
        String attrValueAndCheckIfNotNull4;
        if (file == null) {
            return fi;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(fi));
        try {
            Element documentElement = factory.newDocumentBuilder().parse(file).getDocumentElement();
            String attrValueAndCheckIfNotNull5 = getAttrValueAndCheckIfNotNull("name", documentElement);
            String attrValueAndCheckIfNotNull6 = getAttrValueAndCheckIfNotNull("id", documentElement);
            if (Font_ID.indexOf(attrValueAndCheckIfNotNull6) < 0) {
                Font_ID.add(attrValueAndCheckIfNotNull6);
                float floatAndCheck = getFloatAndCheck("space", documentElement);
                float floatAndCheck2 = getFloatAndCheck("xHeight", documentElement);
                float floatAndCheck3 = getFloatAndCheck("quad", documentElement);
                int optionalInt = getOptionalInt("skewChar", documentElement, -1);
                int optionalInt2 = getOptionalInt("unicode", documentElement, 0);
                String attrValueAndCheckIfNotNull7 = null;
                try {
                    attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("boldVersion", documentElement);
                } catch (ResourceParseException unused) {
                    attrValueAndCheckIfNotNull = null;
                }
                try {
                    attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("romanVersion", documentElement);
                } catch (ResourceParseException unused2) {
                    attrValueAndCheckIfNotNull2 = null;
                }
                try {
                    attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("ssVersion", documentElement);
                } catch (ResourceParseException unused3) {
                    attrValueAndCheckIfNotNull3 = null;
                }
                try {
                    attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("ttVersion", documentElement);
                } catch (ResourceParseException unused4) {
                    attrValueAndCheckIfNotNull4 = null;
                }
                try {
                    attrValueAndCheckIfNotNull7 = getAttrValueAndCheckIfNotNull("itVersion", documentElement);
                } catch (ResourceParseException unused5) {
                }
                FontInfo fontInfo = new FontInfo(Font_ID.indexOf(attrValueAndCheckIfNotNull6), this.base, attrValueAndCheckIfNotNull5, optionalInt2, floatAndCheck2, floatAndCheck, floatAndCheck3, attrValueAndCheckIfNotNull, attrValueAndCheckIfNotNull2, attrValueAndCheckIfNotNull3, attrValueAndCheckIfNotNull4, attrValueAndCheckIfNotNull7);
                if (optionalInt != -1) {
                    fontInfo.setSkewChar((char) optionalInt);
                }
                NodeList elementsByTagName = documentElement.getElementsByTagName("Char");
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    processCharElement((Element) elementsByTagName.item(i), fontInfo);
                }
                arrayList.add(fontInfo);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    FontInfo fontInfo2 = (FontInfo) arrayList.get(i2);
                    fontInfo2.setBoldId(Font_ID.indexOf(fontInfo2.boldVersion));
                    fontInfo2.setRomanId(Font_ID.indexOf(fontInfo2.romanVersion));
                    fontInfo2.setSsId(Font_ID.indexOf(fontInfo2.ssVersion));
                    fontInfo2.setTtId(Font_ID.indexOf(fontInfo2.ttVersion));
                    fontInfo2.setItId(Font_ID.indexOf(fontInfo2.itVersion));
                }
                this.parsedTextStyles = parseStyleMappings();
                return (FontInfo[]) arrayList.toArray(fi);
            }
            throw new FontAlreadyLoadedException("Font " + attrValueAndCheckIfNotNull6 + " is already loaded !");
        } catch (Exception e) {
            throw new XMLResourceParseException("Cannot find the file " + name + "!" + e.toString());
        }
    }

    public FontInfo[] parseFontDescriptions(FontInfo[] fi) throws IOException, ResourceParseException {
        InputStream inputStreamOpen;
        Element element = (Element) this.root.getElementsByTagName("FontDescriptions").item(0);
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("Metrics");
            for (int i = 0; i < elementsByTagName.getLength(); i++) {
                String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", (Element) elementsByTagName.item(i));
                if (this.base == null) {
                    inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                    fi = parseFontDescriptions(fi, inputStreamOpen, attrValueAndCheckIfNotNull);
                } else {
                    inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                    fi = parseFontDescriptions(fi, inputStreamOpen, attrValueAndCheckIfNotNull);
                }
                inputStreamOpen.close();
            }
        }
        return fi;
    }

    protected void parseExtraPath() throws IOException, ResourceParseException {
        Element element = (Element) this.root.getElementsByTagName("TeXSymbols").item(0);
        if (element != null) {
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", element);
            SymbolAtom.addSymbolAtom(AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull), attrValueAndCheckIfNotNull);
        }
        Element element2 = (Element) this.root.getElementsByTagName("FormulaSettings").item(0);
        if (element2 != null) {
            String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("include", element2);
            TeXFormula.addSymbolMappings(AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull2), attrValueAndCheckIfNotNull2);
        }
    }

    private static void processCharElement(Element charElement, FontInfo info) throws ResourceParseException {
        char intAndCheck = (char) getIntAndCheck(CFG.OTHER.DownLoadByToken.PARAM1, charElement);
        info.setMetrics(intAndCheck, new float[]{getOptionalFloat(HtmlTags.WIDTH, charElement, 0.0f), getOptionalFloat(HtmlTags.HEIGHT, charElement, 0.0f), getOptionalFloat("depth", charElement, 0.0f), getOptionalFloat("italic", charElement, 0.0f)});
        NodeList childNodes = charElement.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() != 3) {
                Element element = (Element) nodeItem;
                CharChildParser charChildParser = charChildParsers.get(element.getTagName());
                if (charChildParser == null) {
                    throw new XMLResourceParseException("DefaultTeXFont.xml: a <Char>-element has an unknown child element '" + element.getTagName() + "'!");
                }
                charChildParser.parse(element, intAndCheck, info);
            }
        }
    }

    public static void registerFonts(boolean b) {
        shouldRegisterFonts = b;
    }

    public static Typeface createFont(String name) throws ResourceParseException {
        return Typeface.createFromAsset(AjLatexMath.getAssetManager(), "fonts/" + name);
    }

    public Map<String, CharFont> parseSymbolMappings() throws ResourceParseException {
        InputStream inputStreamOpen;
        Element documentElement;
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("SymbolMappings").item(0);
        if (element == null) {
            throw new XMLResourceParseException(RESOURCE_NAME, "SymbolMappings");
        }
        NodeList elementsByTagName = element.getElementsByTagName("Mapping");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("include", (Element) elementsByTagName.item(i));
            try {
                if (this.base == null) {
                    DocumentBuilder documentBuilderNewDocumentBuilder = factory.newDocumentBuilder();
                    inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                    documentElement = documentBuilderNewDocumentBuilder.parse(inputStreamOpen).getDocumentElement();
                } else {
                    DocumentBuilder documentBuilderNewDocumentBuilder2 = factory.newDocumentBuilder();
                    inputStreamOpen = AjLatexMath.getAssetManager().open(attrValueAndCheckIfNotNull);
                    documentElement = documentBuilderNewDocumentBuilder2.parse(inputStreamOpen).getDocumentElement();
                }
                inputStreamOpen.close();
                NodeList elementsByTagName2 = documentElement.getElementsByTagName(SYMBOL_MAPPING_EL);
                for (int i2 = 0; i2 < elementsByTagName2.getLength(); i2++) {
                    Element element2 = (Element) elementsByTagName2.item(i2);
                    String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("name", element2);
                    int intAndCheck = getIntAndCheck("ch", element2);
                    String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("fontId", element2);
                    String attrValueAndCheckIfNotNull4 = null;
                    try {
                        attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull("boldId", element2);
                    } catch (ResourceParseException unused) {
                    }
                    if (attrValueAndCheckIfNotNull4 == null) {
                        map.put(attrValueAndCheckIfNotNull2, new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3)));
                    } else {
                        map.put(attrValueAndCheckIfNotNull2, new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3), Font_ID.indexOf(attrValueAndCheckIfNotNull4)));
                    }
                }
            } catch (Exception unused2) {
                throw new XMLResourceParseException("Cannot find the file " + attrValueAndCheckIfNotNull + "!");
            }
        }
        return map;
    }

    public String[] parseDefaultTextStyleMappings() throws ResourceParseException {
        String[] strArr = new String[4];
        Element element = (Element) this.root.getElementsByTagName("DefaultTextStyleMapping").item(0);
        if (element == null) {
            return strArr;
        }
        NodeList elementsByTagName = element.getElementsByTagName("MapStyle");
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            Element element2 = (Element) elementsByTagName.item(i);
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull(CFG.OTHER.DownLoadByToken.PARAM1, element2);
            Integer num = rangeTypeMappings.get(attrValueAndCheckIfNotNull);
            if (num == null) {
                throw new XMLResourceParseException(RESOURCE_NAME, "MapStyle", CFG.OTHER.DownLoadByToken.PARAM1, "contains an unknown \"range name\" '" + attrValueAndCheckIfNotNull + "'!");
            }
            String attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("textStyle", element2);
            if (this.parsedTextStyles.get(attrValueAndCheckIfNotNull2) == null) {
                throw new XMLResourceParseException(RESOURCE_NAME, "MapStyle", "textStyle", "contains an unknown text style '" + attrValueAndCheckIfNotNull2 + "'!");
            }
            CharFont[] charFontArr = this.parsedTextStyles.get(attrValueAndCheckIfNotNull2);
            int iIntValue = num.intValue();
            if (charFontArr[iIntValue] == null) {
                throw new XMLResourceParseException("DefaultTeXFont.xml: the default text style mapping '" + attrValueAndCheckIfNotNull2 + "' for the range '" + attrValueAndCheckIfNotNull + "' contains no mapping for that range!");
            }
            strArr[iIntValue] = attrValueAndCheckIfNotNull2;
        }
        return strArr;
    }

    public Map<String, Float> parseParameters() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("Parameters").item(0);
        if (element == null) {
            throw new XMLResourceParseException(RESOURCE_NAME, "Parameters");
        }
        NamedNodeMap attributes = element.getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            String name = ((Attr) attributes.item(i)).getName();
            map.put(name, new Float(getFloatAndCheck(name, element)));
        }
        return map;
    }

    public Map<String, Number> parseGeneralSettings() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName(GEN_SET_EL).item(0);
        if (element == null) {
            throw new XMLResourceParseException(RESOURCE_NAME, GEN_SET_EL);
        }
        map.put(MUFONTID_ATTR, Integer.valueOf(Font_ID.indexOf(getAttrValueAndCheckIfNotNull(MUFONTID_ATTR, element))));
        map.put(SPACEFONTID_ATTR, Integer.valueOf(Font_ID.indexOf(getAttrValueAndCheckIfNotNull(SPACEFONTID_ATTR, element))));
        map.put("scriptfactor", Float.valueOf(getFloatAndCheck("scriptfactor", element)));
        map.put("scriptscriptfactor", Float.valueOf(getFloatAndCheck("scriptscriptfactor", element)));
        return map;
    }

    Map<String, CharFont[]> parseTextStyleMappings() {
        return this.parsedTextStyles;
    }

    private Map<String, CharFont[]> parseStyleMappings() throws ResourceParseException {
        HashMap map = new HashMap();
        Element element = (Element) this.root.getElementsByTagName("TextStyleMappings").item(0);
        if (element == null) {
            return map;
        }
        NodeList elementsByTagName = element.getElementsByTagName(STYLE_MAPPING_EL);
        for (int i = 0; i < elementsByTagName.getLength(); i++) {
            Element element2 = (Element) elementsByTagName.item(i);
            String attrValueAndCheckIfNotNull = getAttrValueAndCheckIfNotNull("name", element2);
            String attrValueAndCheckIfNotNull2 = null;
            try {
                attrValueAndCheckIfNotNull2 = getAttrValueAndCheckIfNotNull("bold", element2);
            } catch (ResourceParseException unused) {
            }
            NodeList elementsByTagName2 = element2.getElementsByTagName("MapRange");
            CharFont[] charFontArr = new CharFont[4];
            for (int i2 = 0; i2 < elementsByTagName2.getLength(); i2++) {
                Element element3 = (Element) elementsByTagName2.item(i2);
                String attrValueAndCheckIfNotNull3 = getAttrValueAndCheckIfNotNull("fontId", element3);
                int intAndCheck = getIntAndCheck("start", element3);
                String attrValueAndCheckIfNotNull4 = getAttrValueAndCheckIfNotNull(CFG.OTHER.DownLoadByToken.PARAM1, element3);
                Integer num = rangeTypeMappings.get(attrValueAndCheckIfNotNull4);
                if (num == null) {
                    throw new XMLResourceParseException(RESOURCE_NAME, "MapRange", CFG.OTHER.DownLoadByToken.PARAM1, "contains an unknown \"range name\" '" + attrValueAndCheckIfNotNull4 + "'!");
                }
                if (attrValueAndCheckIfNotNull2 == null) {
                    charFontArr[num.intValue()] = new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3));
                } else {
                    charFontArr[num.intValue()] = new CharFont((char) intAndCheck, Font_ID.indexOf(attrValueAndCheckIfNotNull3), Font_ID.indexOf(attrValueAndCheckIfNotNull2));
                }
            }
            map.put(attrValueAndCheckIfNotNull, charFontArr);
        }
        return map;
    }

    private static void setRangeTypeMappings() {
        rangeTypeMappings.put("numbers", 0);
        rangeTypeMappings.put("capitals", 1);
        rangeTypeMappings.put("small", 2);
        rangeTypeMappings.put("unicode", 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getAttrValueAndCheckIfNotNull(String attrName, Element element) throws ResourceParseException {
        String attribute = element.getAttribute(attrName);
        if (attribute.equals("")) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, null);
        }
        return attribute;
    }

    public static float getFloatAndCheck(String attrName, Element element) throws ResourceParseException {
        try {
            return (float) Double.parseDouble(getAttrValueAndCheckIfNotNull(attrName, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, "has an invalid real value!");
        }
    }

    public static int getIntAndCheck(String attrName, Element element) throws ResourceParseException {
        try {
            return Integer.parseInt(getAttrValueAndCheckIfNotNull(attrName, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, "has an invalid integer value!");
        }
    }

    public static int getOptionalInt(String attrName, Element element, int defaultValue) throws ResourceParseException {
        String attribute = element.getAttribute(attrName);
        if (attribute.equals("")) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, "has an invalid integer value!");
        }
    }

    public static float getOptionalFloat(String attrName, Element element, float defaultValue) throws ResourceParseException {
        String attribute = element.getAttribute(attrName);
        if (attribute.equals("")) {
            return defaultValue;
        }
        try {
            return (float) Double.parseDouble(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException(RESOURCE_NAME, element.getTagName(), attrName, "has an invalid float value!");
        }
    }
}
