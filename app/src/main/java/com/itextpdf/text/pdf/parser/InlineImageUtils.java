package com.itextpdf.text.pdf.parser;

import com.itextpdf.text.exceptions.UnsupportedPdfException;
import com.itextpdf.text.log.Logger;
import com.itextpdf.text.log.LoggerFactory;
import com.itextpdf.text.pdf.FilterHandlers;
import com.itextpdf.text.pdf.PRTokeniser;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfContentParser;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class InlineImageUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(InlineImageUtils.class.getName());
    private static final Map<PdfName, PdfName> inlineImageColorSpaceAbbreviationMap;
    private static final Map<PdfName, PdfName> inlineImageEntryAbbreviationMap;
    private static final Map<PdfName, PdfName> inlineImageFilterAbbreviationMap;

    static {
        HashMap map = new HashMap();
        inlineImageEntryAbbreviationMap = map;
        map.put(PdfName.BITSPERCOMPONENT, PdfName.BITSPERCOMPONENT);
        map.put(PdfName.COLORSPACE, PdfName.COLORSPACE);
        map.put(PdfName.DECODE, PdfName.DECODE);
        map.put(PdfName.DECODEPARMS, PdfName.DECODEPARMS);
        map.put(PdfName.FILTER, PdfName.FILTER);
        map.put(PdfName.HEIGHT, PdfName.HEIGHT);
        map.put(PdfName.IMAGEMASK, PdfName.IMAGEMASK);
        map.put(PdfName.INTENT, PdfName.INTENT);
        map.put(PdfName.INTERPOLATE, PdfName.INTERPOLATE);
        map.put(PdfName.WIDTH, PdfName.WIDTH);
        map.put(new PdfName("BPC"), PdfName.BITSPERCOMPONENT);
        map.put(new PdfName("CS"), PdfName.COLORSPACE);
        map.put(new PdfName("D"), PdfName.DECODE);
        map.put(new PdfName("DP"), PdfName.DECODEPARMS);
        map.put(new PdfName("F"), PdfName.FILTER);
        map.put(new PdfName("H"), PdfName.HEIGHT);
        map.put(new PdfName("IM"), PdfName.IMAGEMASK);
        map.put(new PdfName("I"), PdfName.INTERPOLATE);
        map.put(new PdfName("W"), PdfName.WIDTH);
        HashMap map2 = new HashMap();
        inlineImageColorSpaceAbbreviationMap = map2;
        map2.put(new PdfName("G"), PdfName.DEVICEGRAY);
        map2.put(new PdfName("RGB"), PdfName.DEVICERGB);
        map2.put(new PdfName("CMYK"), PdfName.DEVICECMYK);
        map2.put(new PdfName("I"), PdfName.INDEXED);
        HashMap map3 = new HashMap();
        inlineImageFilterAbbreviationMap = map3;
        map3.put(new PdfName("AHx"), PdfName.ASCIIHEXDECODE);
        map3.put(new PdfName("A85"), PdfName.ASCII85DECODE);
        map3.put(new PdfName("LZW"), PdfName.LZWDECODE);
        map3.put(new PdfName("Fl"), PdfName.FLATEDECODE);
        map3.put(new PdfName("RL"), PdfName.RUNLENGTHDECODE);
        map3.put(new PdfName("CCF"), PdfName.CCITTFAXDECODE);
        map3.put(new PdfName("DCT"), PdfName.DCTDECODE);
    }

    private InlineImageUtils() {
    }

    public static class InlineImageParseException extends IOException {
        private static final long serialVersionUID = 233760879000268548L;

        public InlineImageParseException(String str) {
            super(str);
        }
    }

    public static InlineImageInfo parseInlineImage(PdfContentParser pdfContentParser, PdfDictionary pdfDictionary) throws IOException {
        PdfDictionary inlineImageDictionary = parseInlineImageDictionary(pdfContentParser);
        return new InlineImageInfo(parseInlineImageSamples(inlineImageDictionary, pdfDictionary, pdfContentParser), inlineImageDictionary);
    }

    private static PdfDictionary parseInlineImageDictionary(PdfContentParser pdfContentParser) throws IOException {
        PdfDictionary pdfDictionary = new PdfDictionary();
        while (true) {
            PdfObject pRObject = pdfContentParser.readPRObject();
            if (pRObject == null || "ID".equals(pRObject.toString())) {
                break;
            }
            PdfObject pRObject2 = pdfContentParser.readPRObject();
            PdfName pdfName = inlineImageEntryAbbreviationMap.get(pRObject);
            if (pdfName == null) {
                pdfName = (PdfName) pRObject;
            }
            pdfDictionary.put(pdfName, getAlternateValue(pdfName, pRObject2));
        }
        int i = pdfContentParser.getTokeniser().read();
        if (PRTokeniser.isWhitespace(i)) {
            return pdfDictionary;
        }
        throw new IOException("Unexpected character " + i + " found after ID in inline image");
    }

    private static PdfObject getAlternateValue(PdfName pdfName, PdfObject pdfObject) {
        PdfName pdfName2;
        if (pdfName == PdfName.FILTER) {
            if (pdfObject instanceof PdfName) {
                PdfName pdfName3 = inlineImageFilterAbbreviationMap.get(pdfObject);
                if (pdfName3 != null) {
                    return pdfName3;
                }
            } else if (pdfObject instanceof PdfArray) {
                PdfArray pdfArray = (PdfArray) pdfObject;
                PdfArray pdfArray2 = new PdfArray();
                int size = pdfArray.size();
                for (int i = 0; i < size; i++) {
                    pdfArray2.add(getAlternateValue(pdfName, pdfArray.getPdfObject(i)));
                }
                return pdfArray2;
            }
        } else if (pdfName == PdfName.COLORSPACE && (pdfName2 = inlineImageColorSpaceAbbreviationMap.get(pdfObject)) != null) {
            return pdfName2;
        }
        return pdfObject;
    }

    private static int getComponentsPerPixel(PdfName pdfName, PdfDictionary pdfDictionary) {
        if (pdfName == null || pdfName.equals(PdfName.DEVICEGRAY)) {
            return 1;
        }
        if (pdfName.equals(PdfName.DEVICERGB)) {
            return 3;
        }
        if (pdfName.equals(PdfName.DEVICECMYK)) {
            return 4;
        }
        if (pdfDictionary != null) {
            PdfArray asArray = pdfDictionary.getAsArray(pdfName);
            if (asArray != null) {
                if (PdfName.INDEXED.equals(asArray.getAsName(0))) {
                    return 1;
                }
            } else {
                PdfName asName = pdfDictionary.getAsName(pdfName);
                if (asName != null) {
                    return getComponentsPerPixel(asName, pdfDictionary);
                }
            }
        }
        throw new IllegalArgumentException("Unexpected color space " + pdfName);
    }

    private static int computeBytesPerRow(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2) {
        PdfNumber asNumber = pdfDictionary.getAsNumber(PdfName.WIDTH);
        PdfNumber asNumber2 = pdfDictionary.getAsNumber(PdfName.BITSPERCOMPONENT);
        return (((asNumber.intValue() * (asNumber2 != null ? asNumber2.intValue() : 1)) * getComponentsPerPixel(pdfDictionary.getAsName(PdfName.COLORSPACE), pdfDictionary2)) + 7) / 8;
    }

    private static byte[] parseUnfilteredSamples(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2, PdfContentParser pdfContentParser) throws IOException {
        if (pdfDictionary.contains(PdfName.FILTER)) {
            throw new IllegalArgumentException("Dictionary contains filters");
        }
        int iComputeBytesPerRow = computeBytesPerRow(pdfDictionary, pdfDictionary2) * pdfDictionary.getAsNumber(PdfName.HEIGHT).intValue();
        byte[] bArr = new byte[iComputeBytesPerRow];
        PRTokeniser tokeniser = pdfContentParser.getTokeniser();
        int i = tokeniser.read();
        int i2 = 0;
        if (!PRTokeniser.isWhitespace(i) || i == 0) {
            bArr[0] = (byte) i;
            i2 = 1;
        }
        while (i2 < iComputeBytesPerRow) {
            int i3 = tokeniser.read();
            if (i3 == -1) {
                throw new InlineImageParseException("End of content stream reached before end of image data");
            }
            bArr[i2] = (byte) i3;
            i2++;
        }
        if (pdfContentParser.readPRObject().toString().equals("EI") || pdfContentParser.readPRObject().toString().equals("EI")) {
            return bArr;
        }
        throw new InlineImageParseException("EI not found after end of image data");
    }

    private static byte[] parseInlineImageSamples(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2, PdfContentParser pdfContentParser) throws IOException {
        int i;
        if (!pdfDictionary.contains(PdfName.FILTER)) {
            return parseUnfilteredSamples(pdfDictionary, pdfDictionary2, pdfContentParser);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        PRTokeniser tokeniser = pdfContentParser.getTokeniser();
        while (true) {
            int i2 = 0;
            while (true) {
                i = tokeniser.read();
                if (i != -1) {
                    if (i2 == 0 && PRTokeniser.isWhitespace(i)) {
                        i2++;
                        byteArrayOutputStream2.write(i);
                    } else if (i2 == 1 && i == 69) {
                        i2++;
                        byteArrayOutputStream2.write(i);
                    } else if (i2 == 1 && PRTokeniser.isWhitespace(i)) {
                        byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                        byteArrayOutputStream2.reset();
                        byteArrayOutputStream2.write(i);
                    } else {
                        if (i2 != 2 || i != 73) {
                            break;
                        }
                        i2++;
                        byteArrayOutputStream2.write(i);
                    }
                } else {
                    throw new InlineImageParseException("Could not find image data or EI");
                }
            }
            if (i2 == 3 && PRTokeniser.isWhitespace(i)) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (inlineImageStreamBytesAreComplete(byteArray, pdfDictionary)) {
                    return byteArray;
                }
                byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                byteArrayOutputStream2.reset();
                byteArrayOutputStream.write(i);
            } else {
                byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                byteArrayOutputStream2.reset();
                byteArrayOutputStream.write(i);
            }
        }
    }

    private static boolean inlineImageStreamBytesAreComplete(byte[] bArr, PdfDictionary pdfDictionary) {
        try {
            PdfReader.decodeBytes(bArr, pdfDictionary, FilterHandlers.getDefaultFilterHandlers());
            return true;
        } catch (UnsupportedPdfException e) {
            LOGGER.warn(e.getMessage());
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
