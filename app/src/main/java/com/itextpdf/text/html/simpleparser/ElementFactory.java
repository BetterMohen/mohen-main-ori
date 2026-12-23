package com.itextpdf.text.html.simpleparser;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocListener;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.FontProvider;
import com.itextpdf.text.Image;
import com.itextpdf.text.List;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.html.HtmlUtilities;
import com.itextpdf.text.pdf.HyphenationAuto;
import com.itextpdf.text.pdf.HyphenationEvent;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ElementFactory {
    private FontProvider provider = FontFactory.getFontImp();

    public void setFontProvider(FontProvider fontProvider) {
        this.provider = fontProvider;
    }

    public FontProvider getFontProvider() {
        return this.provider;
    }

    public Font getFont(ChainedProperties chainedProperties) {
        String property = chainedProperties.getProperty(HtmlTags.FACE);
        if (property == null || property.trim().length() == 0) {
            property = chainedProperties.getProperty(HtmlTags.FONTFAMILY);
        }
        int i = 0;
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, LatexConstant.COMMA);
            while (stringTokenizer.hasMoreTokens()) {
                property = stringTokenizer.nextToken().trim();
                if (property.startsWith("\"")) {
                    property = property.substring(1);
                }
                if (property.endsWith("\"")) {
                    property = property.substring(0, property.length() - 1);
                }
                if (this.provider.isRegistered(property)) {
                    break;
                }
            }
        }
        String str = property;
        String property2 = chainedProperties.getProperty(HtmlTags.ENCODING);
        if (property2 == null) {
            property2 = "Cp1252";
        }
        String str2 = property2;
        String property3 = chainedProperties.getProperty("size");
        float f = property3 != null ? Float.parseFloat(property3) : 12.0f;
        String property4 = chainedProperties.getProperty(HtmlTags.TEXTDECORATION);
        if (property4 != null && property4.trim().length() != 0) {
            if ("underline".equals(property4)) {
                i = 4;
            } else if (HtmlTags.LINETHROUGH.equals(property4)) {
                i = 8;
            }
        }
        if (chainedProperties.hasProperty(HtmlTags.f226I)) {
            i |= 2;
        }
        if (chainedProperties.hasProperty(HtmlTags.f216B)) {
            i |= 1;
        }
        if (chainedProperties.hasProperty(HtmlTags.f234U)) {
            i |= 4;
        }
        return this.provider.getFont(str, str2, true, f, chainedProperties.hasProperty(HtmlTags.f230S) ? i | 8 : i, HtmlUtilities.decodeColor(chainedProperties.getProperty("color")));
    }

    public Chunk createChunk(String str, ChainedProperties chainedProperties) {
        Font font = getFont(chainedProperties);
        Chunk chunk = new Chunk(str, font);
        if (chainedProperties.hasProperty("sub")) {
            chunk.setTextRise((-font.getSize()) / 2.0f);
        } else if (chainedProperties.hasProperty(HtmlTags.SUP)) {
            chunk.setTextRise(font.getSize() / 2.0f);
        }
        chunk.setHyphenation(getHyphenation(chainedProperties));
        return chunk;
    }

    public Paragraph createParagraph(ChainedProperties chainedProperties) {
        Paragraph paragraph = new Paragraph();
        updateElement(paragraph, chainedProperties);
        return paragraph;
    }

    public ListItem createListItem(ChainedProperties chainedProperties) {
        ListItem listItem = new ListItem();
        updateElement(listItem, chainedProperties);
        return listItem;
    }

    protected void updateElement(Paragraph paragraph, ChainedProperties chainedProperties) {
        paragraph.setAlignment(HtmlUtilities.alignmentValue(chainedProperties.getProperty(HtmlTags.ALIGN)));
        paragraph.setHyphenation(getHyphenation(chainedProperties));
        setParagraphLeading(paragraph, chainedProperties.getProperty(HtmlTags.LEADING));
        String property = chainedProperties.getProperty(HtmlTags.AFTER);
        if (property != null) {
            try {
                paragraph.setSpacingBefore(Float.parseFloat(property));
            } catch (Exception unused) {
            }
        }
        String property2 = chainedProperties.getProperty(HtmlTags.AFTER);
        if (property2 != null) {
            try {
                paragraph.setSpacingAfter(Float.parseFloat(property2));
            } catch (Exception unused2) {
            }
        }
        String property3 = chainedProperties.getProperty(HtmlTags.EXTRAPARASPACE);
        if (property3 != null) {
            try {
                paragraph.setExtraParagraphSpace(Float.parseFloat(property3));
            } catch (Exception unused3) {
            }
        }
        String property4 = chainedProperties.getProperty(HtmlTags.INDENT);
        if (property4 != null) {
            try {
                paragraph.setIndentationLeft(Float.parseFloat(property4));
            } catch (Exception unused4) {
            }
        }
    }

    protected static void setParagraphLeading(Paragraph paragraph, String str) {
        if (str == null) {
            paragraph.setLeading(0.0f, 1.5f);
            return;
        }
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(str, " ,");
            float f = Float.parseFloat(stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                paragraph.setLeading(f, 0.0f);
            } else {
                paragraph.setLeading(f, Float.parseFloat(stringTokenizer.nextToken()));
            }
        } catch (Exception unused) {
            paragraph.setLeading(0.0f, 1.5f);
        }
    }

    public HyphenationEvent getHyphenation(ChainedProperties chainedProperties) {
        int i;
        String property = chainedProperties.getProperty(HtmlTags.HYPHENATION);
        if (property == null || property.length() == 0) {
            return null;
        }
        int iIndexOf = property.indexOf(95);
        int i2 = 2;
        if (iIndexOf == -1) {
            return new HyphenationAuto(property, null, 2, 2);
        }
        String strSubstring = property.substring(0, iIndexOf);
        String strSubstring2 = property.substring(iIndexOf + 1);
        int iIndexOf2 = strSubstring2.indexOf(44);
        if (iIndexOf2 == -1) {
            return new HyphenationAuto(strSubstring, strSubstring2, 2, 2);
        }
        String strSubstring3 = strSubstring2.substring(iIndexOf2 + 1);
        String strSubstring4 = strSubstring2.substring(0, iIndexOf2);
        int iIndexOf3 = strSubstring3.indexOf(44);
        if (iIndexOf3 == -1) {
            i = Integer.parseInt(strSubstring3);
        } else {
            i = Integer.parseInt(strSubstring3.substring(0, iIndexOf3));
            i2 = Integer.parseInt(strSubstring3.substring(iIndexOf3 + 1));
        }
        return new HyphenationAuto(strSubstring, strSubstring4, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public LineSeparator createLineSeparator(Map<String, String> map, float f) {
        float length;
        float f2;
        String str = map.get("size");
        if (str != null) {
            length = HtmlUtilities.parseLength(str, 12.0f);
            if (length <= 0.0f) {
                length = 1.0f;
            }
        } else {
            length = 1.0f;
        }
        float f3 = length;
        String str2 = map.get(HtmlTags.WIDTH);
        if (str2 != null) {
            float length2 = HtmlUtilities.parseLength(str2, 12.0f);
            if (length2 <= 0.0f) {
                length2 = 100.0f;
            }
            if (str2.endsWith("%")) {
                f2 = length2;
            } else {
                f2 = 100.0f;
            }
        } else {
            f2 = 100.0f;
        }
        return new LineSeparator(f3, f2, null, HtmlUtilities.alignmentValue(map.get(HtmlTags.ALIGN)), f);
    }

    public Image createImage(String str, Map<String, String> map, ChainedProperties chainedProperties, DocListener docListener, ImageProvider imageProvider, HashMap<String, Image> map2, String str2) throws DocumentException, IOException {
        Image image;
        Image image2 = imageProvider != null ? imageProvider.getImage(str, map, chainedProperties, docListener) : null;
        if (image2 == null && map2 != null && (image = map2.get(str)) != null) {
            image2 = Image.getInstance(image);
        }
        if (image2 != null) {
            return image2;
        }
        if (!str.startsWith(HttpHost.DEFAULT_SCHEME_NAME) && str2 != null) {
            str = str2 + str;
        } else if (image2 == null && !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            String property = chainedProperties.getProperty(HtmlTags.IMAGEPATH);
            if (property == null) {
                property = "";
            }
            str = new File(property, str).getPath();
        }
        Image image3 = Image.getInstance(str);
        if (image3 == null) {
            return null;
        }
        float length = HtmlUtilities.parseLength(chainedProperties.getProperty("size"), 12.0f);
        float f = length > 0.0f ? length : 12.0f;
        float length2 = HtmlUtilities.parseLength(map.get(HtmlTags.WIDTH), f);
        float length3 = HtmlUtilities.parseLength(map.get(HtmlTags.HEIGHT), f);
        if (length2 > 0.0f && length3 > 0.0f) {
            image3.scaleAbsolute(length2, length3);
        } else if (length2 > 0.0f) {
            image3.scaleAbsolute(length2, (image3.getHeight() * length2) / image3.getWidth());
        } else if (length3 > 0.0f) {
            image3.scaleAbsolute((image3.getWidth() * length3) / image3.getHeight(), length3);
        }
        String property2 = chainedProperties.getProperty(HtmlTags.BEFORE);
        if (property2 != null) {
            image3.setSpacingBefore(Float.parseFloat(property2));
        }
        String property3 = chainedProperties.getProperty(HtmlTags.AFTER);
        if (property3 != null) {
            image3.setSpacingAfter(Float.parseFloat(property3));
        }
        image3.setWidthPercentage(0.0f);
        return image3;
    }

    public List createList(String str, ChainedProperties chainedProperties) {
        List list;
        if (HtmlTags.f235UL.equalsIgnoreCase(str)) {
            list = new List(false);
            list.setListSymbol("• ");
        } else {
            list = new List(true);
        }
        try {
            list.setIndentationLeft(new Float(chainedProperties.getProperty(HtmlTags.INDENT)).floatValue());
        } catch (Exception unused) {
            list.setAutoindent(true);
        }
        return list;
    }
}
