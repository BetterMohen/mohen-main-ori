package com.itextpdf.awt;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.pdf.BaseFont;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.awt.Font;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DefaultFontMapper implements FontMapper {
    private HashMap<String, String> aliases = new HashMap<>();
    private HashMap<String, BaseFontParameters> mapper = new HashMap<>();

    public static class BaseFontParameters {
        public String fontName;
        public byte[] pfb;
        public byte[] ttfAfm;
        public String encoding = "Cp1252";
        public boolean embedded = true;
        public boolean cached = true;

        public BaseFontParameters(String str) {
            this.fontName = str;
        }
    }

    @Override // com.itextpdf.awt.FontMapper
    public BaseFont awtToPdf(Font font) {
        try {
            BaseFontParameters baseFontParameters = getBaseFontParameters(font.getFontName());
            if (baseFontParameters != null) {
                return BaseFont.createFont(baseFontParameters.fontName, baseFontParameters.encoding, baseFontParameters.embedded, baseFontParameters.cached, baseFontParameters.ttfAfm, baseFontParameters.pfb);
            }
            String name = font.getName();
            String str = "Courier";
            if (name.equalsIgnoreCase("DialogInput") || name.equalsIgnoreCase("Monospaced") || name.equalsIgnoreCase("Courier")) {
                if (font.isItalic()) {
                    str = font.isBold() ? "Courier-BoldOblique" : "Courier-Oblique";
                } else if (font.isBold()) {
                    str = "Courier-Bold";
                }
            } else if (name.equalsIgnoreCase("Serif") || name.equalsIgnoreCase("TimesRoman")) {
                if (font.isItalic()) {
                    str = font.isBold() ? "Times-BoldItalic" : "Times-Italic";
                } else {
                    str = font.isBold() ? "Times-Bold" : "Times-Roman";
                }
            } else if (font.isItalic()) {
                str = font.isBold() ? "Helvetica-BoldOblique" : "Helvetica-Oblique";
            } else {
                str = font.isBold() ? "Helvetica-Bold" : "Helvetica";
            }
            return BaseFont.createFont(str, "Cp1252", false);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    @Override // com.itextpdf.awt.FontMapper
    public Font pdfToAwt(BaseFont baseFont, int i) {
        String[][] fullFontName = baseFont.getFullFontName();
        if (fullFontName.length == 1) {
            return new Font(fullFontName[0][3], 0, i);
        }
        String str = null;
        String str2 = null;
        for (String[] strArr : fullFontName) {
            if (strArr[0].equals("1") && strArr[1].equals(LatexConstant.Num_0)) {
                str2 = strArr[3];
            } else if (strArr[2].equals("1033")) {
                str = strArr[3];
                break;
            }
        }
        if (str != null) {
            str2 = str;
        }
        if (str2 == null) {
            str2 = fullFontName[0][3];
        }
        return new Font(str2, 0, i);
    }

    public void putName(String str, BaseFontParameters baseFontParameters) {
        this.mapper.put(str, baseFontParameters);
    }

    public void putAlias(String str, String str2) {
        this.aliases.put(str, str2);
    }

    public BaseFontParameters getBaseFontParameters(String str) {
        String str2 = this.aliases.get(str);
        if (str2 == null) {
            return this.mapper.get(str);
        }
        BaseFontParameters baseFontParameters = this.mapper.get(str2);
        return baseFontParameters == null ? this.mapper.get(str) : baseFontParameters;
    }

    public void insertNames(Object[] objArr, String str) {
        String str2;
        String[][] strArr = (String[][]) objArr[2];
        int i = 0;
        while (true) {
            if (i >= strArr.length) {
                str2 = null;
                break;
            }
            String[] strArr2 = strArr[i];
            if (strArr2[2].equals("1033")) {
                str2 = strArr2[3];
                break;
            }
            i++;
        }
        if (str2 == null) {
            str2 = strArr[0][3];
        }
        this.mapper.put(str2, new BaseFontParameters(str));
        for (String[] strArr3 : strArr) {
            this.aliases.put(strArr3[3], str2);
        }
        this.aliases.put((String) objArr[0], str2);
    }

    public int insertFile(File file) {
        String lowerCase = file.getPath().toLowerCase();
        try {
            if (!lowerCase.endsWith(".ttf") && !lowerCase.endsWith(".otf") && !lowerCase.endsWith(".afm")) {
                if (lowerCase.endsWith(".ttc")) {
                    String[] strArrEnumerateTTCNames = BaseFont.enumerateTTCNames(file.getPath());
                    for (int i = 0; i < strArrEnumerateTTCNames.length; i++) {
                        String str = file.getPath() + LatexConstant.COMMA + i;
                        insertNames(BaseFont.getAllFontNames(str, "Cp1252", null), str);
                    }
                    return 1;
                }
                return 0;
            }
            insertNames(BaseFont.getAllFontNames(file.getPath(), "Cp1252", null), file.getPath());
            return 1;
        } catch (Exception unused) {
        }
    }

    public int insertDirectory(String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return 0;
        }
        int iInsertFile = 0;
        for (File file2 : fileArrListFiles) {
            iInsertFile += insertFile(file2);
        }
        return iInsertFile;
    }

    public HashMap<String, BaseFontParameters> getMapper() {
        return this.mapper;
    }

    public HashMap<String, String> getAliases() {
        return this.aliases;
    }
}
