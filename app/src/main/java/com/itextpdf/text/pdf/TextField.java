package com.itextpdf.text.pdf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class TextField extends BaseField {
    private String[] choiceExports;
    private ArrayList<Integer> choiceSelections;
    private String[] choices;
    private String defaultText;
    private BaseFont extensionFont;
    private float extraMarginLeft;
    private float extraMarginTop;
    private ArrayList<BaseFont> substitutionFonts;
    private int topFirst;
    private int visibleTopChoice;

    public TextField(PdfWriter pdfWriter, Rectangle rectangle, String str) {
        super(pdfWriter, rectangle, str);
        this.choiceSelections = new ArrayList<>();
        this.visibleTopChoice = -1;
    }

    private static boolean checkRTL(String str) {
        if (str != null && str.length() != 0) {
            for (char c : str.toCharArray()) {
                if (c >= 1424 && c < 1920) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void changeFontSize(Phrase phrase, float f) {
        for (int i = 0; i < phrase.size(); i++) {
            ((Chunk) phrase.get(i)).getFont().setSize(f);
        }
    }

    private Phrase composePhrase(String str, BaseFont baseFont, BaseColor baseColor, float f) {
        ArrayList<BaseFont> arrayList;
        if (this.extensionFont == null && ((arrayList = this.substitutionFonts) == null || arrayList.isEmpty())) {
            return new Phrase(new Chunk(str, new Font(baseFont, f, 0, baseColor)));
        }
        FontSelector fontSelector = new FontSelector();
        fontSelector.addFont(new Font(baseFont, f, 0, baseColor));
        if (this.extensionFont != null) {
            fontSelector.addFont(new Font(this.extensionFont, f, 0, baseColor));
        }
        if (this.substitutionFonts != null) {
            for (int i = 0; i < this.substitutionFonts.size(); i++) {
                fontSelector.addFont(new Font(this.substitutionFonts.get(i), f, 0, baseColor));
            }
        }
        return fontSelector.process(str);
    }

    public static String removeCRLF(String str) {
        if (str.indexOf(10) < 0 && str.indexOf(13) < 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer(charArray.length);
        int i = 0;
        while (i < charArray.length) {
            char c = charArray[i];
            if (c == '\n') {
                stringBuffer.append(TokenParser.f809SP);
            } else if (c == '\r') {
                stringBuffer.append(TokenParser.f809SP);
                if (i < charArray.length - 1) {
                    int i2 = i + 1;
                    if (charArray[i2] == '\n') {
                        i = i2;
                    }
                }
            } else {
                stringBuffer.append(c);
            }
            i++;
        }
        return stringBuffer.toString();
    }

    public static String obfuscatePassword(String str) {
        char[] cArr = new char[str.length()];
        for (int i = 0; i < str.length(); i++) {
            cArr[i] = '*';
        }
        return new String(cArr);
    }

    public PdfAppearance getAppearance() throws DocumentException, IOException {
        String strRemoveCRLF;
        int i;
        float width;
        int i2;
        PdfAppearance borderAppearance = getBorderAppearance();
        borderAppearance.beginVariableText();
        if (this.text == null || this.text.length() == 0) {
            borderAppearance.endVariableText();
            return borderAppearance;
        }
        boolean z = this.borderStyle == 2 || this.borderStyle == 3;
        float height = (this.box.getHeight() - (this.borderWidth * 2.0f)) - this.extraMarginTop;
        float f = this.borderWidth;
        if (z) {
            height -= this.borderWidth * 2.0f;
            f *= 2.0f;
        }
        float fMax = Math.max(f, 1.0f);
        float fMin = Math.min(f, fMax);
        borderAppearance.saveState();
        float f2 = fMin * 2.0f;
        borderAppearance.rectangle(fMin, fMin, this.box.getWidth() - f2, this.box.getHeight() - f2);
        borderAppearance.clip();
        borderAppearance.newPath();
        if ((this.options & 8192) != 0) {
            strRemoveCRLF = obfuscatePassword(this.text);
        } else if ((this.options & 4096) == 0) {
            strRemoveCRLF = removeCRLF(this.text);
        } else {
            strRemoveCRLF = this.text;
        }
        BaseFont realFont = getRealFont();
        BaseColor baseColor = this.textColor == null ? GrayColor.GRAYBLACK : this.textColor;
        int i3 = checkRTL(strRemoveCRLF) ? 2 : 1;
        float fMin2 = this.fontSize;
        Phrase phraseComposePhrase = composePhrase(strRemoveCRLF, realFont, baseColor, fMin2);
        if ((this.options & 4096) != 0) {
            float width2 = (this.box.getWidth() - (fMax * 4.0f)) - this.extraMarginLeft;
            float fontDescriptor = realFont.getFontDescriptor(8, 1.0f) - realFont.getFontDescriptor(6, 1.0f);
            ColumnText columnText = new ColumnText(null);
            if (fMin2 == 0.0f) {
                fMin2 = height / fontDescriptor;
                if (fMin2 > 4.0f) {
                    if (fMin2 > 12.0f) {
                        fMin2 = 12.0f;
                    }
                    float fMax2 = Math.max((fMin2 - 4.0f) / 10.0f, 0.2f);
                    columnText.setSimpleColumn(0.0f, -height, width2, 0.0f);
                    columnText.setAlignment(this.alignment);
                    columnText.setRunDirection(i3);
                    while (fMin2 > 4.0f) {
                        columnText.setYLine(0.0f);
                        changeFontSize(phraseComposePhrase, fMin2);
                        columnText.setText(phraseComposePhrase);
                        columnText.setLeading(fontDescriptor * fMin2);
                        if ((columnText.m54go(true) & 2) == 0) {
                            break;
                        }
                        fMin2 -= fMax2;
                    }
                }
                if (fMin2 < 4.0f) {
                    fMin2 = 4.0f;
                }
            }
            changeFontSize(phraseComposePhrase, fMin2);
            columnText.setCanvas(borderAppearance);
            float f3 = fontDescriptor * fMin2;
            float fontDescriptor2 = (height + fMax) - realFont.getFontDescriptor(8, fMin2);
            float f4 = fMax * 2.0f;
            columnText.setSimpleColumn(this.extraMarginLeft + f4, -20000.0f, this.box.getWidth() - f4, fontDescriptor2 + f3);
            columnText.setLeading(f3);
            columnText.setAlignment(this.alignment);
            columnText.setRunDirection(i3);
            columnText.setText(phraseComposePhrase);
            columnText.m53go();
        } else {
            if (fMin2 == 0.0f) {
                float fontDescriptor3 = height / (realFont.getFontDescriptor(7, 1.0f) - realFont.getFontDescriptor(6, 1.0f));
                changeFontSize(phraseComposePhrase, 1.0f);
                i = 0;
                float width3 = ColumnText.getWidth(phraseComposePhrase, i3, 0);
                fMin2 = width3 == 0.0f ? fontDescriptor3 : Math.min(fontDescriptor3, ((this.box.getWidth() - this.extraMarginLeft) - (fMax * 4.0f)) / width3);
                if (fMin2 < 4.0f) {
                    fMin2 = 4.0f;
                }
            } else {
                i = 0;
            }
            changeFontSize(phraseComposePhrase, fMin2);
            float height2 = (((this.box.getHeight() - f2) - realFont.getFontDescriptor(1, fMin2)) / 2.0f) + fMin;
            if (height2 < fMin) {
                height2 = fMin;
            }
            if (height2 - fMin < (-realFont.getFontDescriptor(3, fMin2))) {
                height2 = Math.min((-realFont.getFontDescriptor(3, fMin2)) + fMin, Math.max(height2, (this.box.getHeight() - fMin) - realFont.getFontDescriptor(1, fMin2)));
            }
            if ((this.options & 16777216) != 0 && this.maxCharacterLength > 0) {
                int iMin = Math.min(this.maxCharacterLength, strRemoveCRLF.length());
                if (this.alignment == 2) {
                    i2 = this.maxCharacterLength - iMin;
                } else {
                    i2 = this.alignment == 1 ? (this.maxCharacterLength - iMin) / 2 : i;
                }
                float width4 = (this.box.getWidth() - this.extraMarginLeft) / this.maxCharacterLength;
                float f5 = (width4 / 2.0f) + (i2 * width4);
                if (this.textColor == null) {
                    borderAppearance.setGrayFill(0.0f);
                } else {
                    borderAppearance.setColorFill(this.textColor);
                }
                borderAppearance.beginText();
                for (int i4 = i; i4 < phraseComposePhrase.size(); i4++) {
                    Chunk chunk = (Chunk) phraseComposePhrase.get(i4);
                    BaseFont baseFont = chunk.getFont().getBaseFont();
                    borderAppearance.setFontAndSize(baseFont, fMin2);
                    StringBuffer stringBufferAppend = chunk.append("");
                    int i5 = i;
                    while (i5 < stringBufferAppend.length()) {
                        int i6 = i5 + 1;
                        String strSubstring = stringBufferAppend.substring(i5, i6);
                        borderAppearance.setTextMatrix((this.extraMarginLeft + f5) - (baseFont.getWidthPoint(strSubstring, fMin2) / 2.0f), height2 - this.extraMarginTop);
                        borderAppearance.showText(strSubstring);
                        f5 += width4;
                        i5 = i6;
                    }
                }
                borderAppearance.endText();
            } else {
                int i7 = this.alignment;
                if (i7 == 1) {
                    width = this.extraMarginLeft + (this.box.getWidth() / 2.0f);
                } else if (i7 == 2) {
                    width = (this.extraMarginLeft + this.box.getWidth()) - (fMax * 2.0f);
                } else {
                    width = this.extraMarginLeft + (fMax * 2.0f);
                }
                ColumnText.showTextAligned(borderAppearance, this.alignment, phraseComposePhrase, width, height2 - this.extraMarginTop, 0.0f, i3, 0);
            }
        }
        borderAppearance.restoreState();
        borderAppearance.endVariableText();
        return borderAppearance;
    }

    PdfAppearance getListAppearance() throws DocumentException, IOException {
        PdfAppearance borderAppearance = getBorderAppearance();
        String[] strArr = this.choices;
        if (strArr != null && strArr.length != 0) {
            borderAppearance.beginVariableText();
            int topChoice = getTopChoice();
            BaseFont realFont = getRealFont();
            float f = this.fontSize;
            if (f == 0.0f) {
                f = 12.0f;
            }
            float f2 = f;
            boolean z = this.borderStyle == 2 || this.borderStyle == 3;
            float height = this.box.getHeight() - (this.borderWidth * 2.0f);
            float f3 = this.borderWidth;
            if (z) {
                height -= this.borderWidth * 2.0f;
                f3 *= 2.0f;
            }
            float fontDescriptor = realFont.getFontDescriptor(8, f2) - realFont.getFontDescriptor(6, f2);
            int length = ((int) (height / fontDescriptor)) + 1 + topChoice;
            String[] strArr2 = this.choices;
            if (length > strArr2.length) {
                length = strArr2.length;
            }
            int i = length;
            this.topFirst = topChoice;
            borderAppearance.saveState();
            float f4 = f3 * 2.0f;
            borderAppearance.rectangle(f3, f3, this.box.getWidth() - f4, this.box.getHeight() - f4);
            borderAppearance.clip();
            borderAppearance.newPath();
            BaseColor baseColor = this.textColor == null ? GrayColor.GRAYBLACK : this.textColor;
            borderAppearance.setColorFill(new BaseColor(10, 36, 106));
            for (int i2 = 0; i2 < this.choiceSelections.size(); i2++) {
                int iIntValue = this.choiceSelections.get(i2).intValue();
                if (iIntValue >= topChoice && iIntValue <= i) {
                    borderAppearance.rectangle(f3, (f3 + height) - (((iIntValue - topChoice) + 1) * fontDescriptor), this.box.getWidth() - f4, fontDescriptor);
                    borderAppearance.fill();
                }
            }
            int i3 = topChoice;
            float fontDescriptor2 = (f3 + height) - realFont.getFontDescriptor(8, f2);
            while (i3 < i) {
                String str = this.choices[i3];
                ColumnText.showTextAligned(borderAppearance, 0, composePhrase(removeCRLF(str), realFont, this.choiceSelections.contains(Integer.valueOf(i3)) ? GrayColor.GRAYWHITE : baseColor, f2), f4, fontDescriptor2, 0.0f, checkRTL(str) ? 2 : 1, 0);
                i3++;
                fontDescriptor2 -= fontDescriptor;
            }
            borderAppearance.restoreState();
            borderAppearance.endVariableText();
        }
        return borderAppearance;
    }

    public PdfFormField getTextField() throws DocumentException, IOException {
        if (this.maxCharacterLength <= 0) {
            this.options &= -16777217;
        }
        if ((this.options & 16777216) != 0) {
            this.options &= -4097;
        }
        PdfFormField pdfFormFieldCreateTextField = PdfFormField.createTextField(this.writer, false, false, this.maxCharacterLength);
        pdfFormFieldCreateTextField.setWidget(this.box, PdfAnnotation.HIGHLIGHT_INVERT);
        int i = this.alignment;
        if (i == 1) {
            pdfFormFieldCreateTextField.setQuadding(1);
        } else if (i == 2) {
            pdfFormFieldCreateTextField.setQuadding(2);
        }
        if (this.rotation != 0) {
            pdfFormFieldCreateTextField.setMKRotation(this.rotation);
        }
        if (this.fieldName != null) {
            pdfFormFieldCreateTextField.setFieldName(this.fieldName);
            if (!"".equals(this.text)) {
                pdfFormFieldCreateTextField.setValueAsString(this.text);
            }
            String str = this.defaultText;
            if (str != null) {
                pdfFormFieldCreateTextField.setDefaultValueAsString(str);
            }
            if ((this.options & 1) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(1);
            }
            if ((this.options & 2) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(2);
            }
            if ((this.options & 4096) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(4096);
            }
            if ((this.options & 8388608) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(8388608);
            }
            if ((this.options & 8192) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(8192);
            }
            if ((this.options & 1048576) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(1048576);
            }
            if ((this.options & 4194304) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(4194304);
            }
            if ((this.options & 16777216) != 0) {
                pdfFormFieldCreateTextField.setFieldFlags(16777216);
            }
        }
        pdfFormFieldCreateTextField.setBorderStyle(new PdfBorderDictionary(this.borderWidth, this.borderStyle, new PdfDashPattern(3.0f)));
        PdfAppearance appearance = getAppearance();
        pdfFormFieldCreateTextField.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, appearance);
        PdfAppearance pdfAppearance = (PdfAppearance) appearance.getDuplicate();
        pdfAppearance.setFontAndSize(getRealFont(), this.fontSize);
        if (this.textColor == null) {
            pdfAppearance.setGrayFill(0.0f);
        } else {
            pdfAppearance.setColorFill(this.textColor);
        }
        pdfFormFieldCreateTextField.setDefaultAppearanceString(pdfAppearance);
        if (this.borderColor != null) {
            pdfFormFieldCreateTextField.setMKBorderColor(this.borderColor);
        }
        if (this.backgroundColor != null) {
            pdfFormFieldCreateTextField.setMKBackgroundColor(this.backgroundColor);
        }
        int i2 = this.visibility;
        if (i2 == 1) {
            pdfFormFieldCreateTextField.setFlags(6);
        } else if (i2 != 2) {
            if (i2 == 3) {
                pdfFormFieldCreateTextField.setFlags(36);
            } else {
                pdfFormFieldCreateTextField.setFlags(4);
            }
        }
        return pdfFormFieldCreateTextField;
    }

    public PdfFormField getComboField() throws DocumentException, IOException {
        return getChoiceField(false);
    }

    public PdfFormField getListField() throws DocumentException, IOException {
        return getChoiceField(true);
    }

    private int getTopChoice() {
        Integer num;
        ArrayList<Integer> arrayList = this.choiceSelections;
        if (arrayList == null || arrayList.size() == 0 || (num = this.choiceSelections.get(0)) == null || this.choices == null) {
            return 0;
        }
        int i = this.visibleTopChoice;
        return i != -1 ? i : Math.max(0, Math.min(num.intValue(), this.choices.length));
    }

    protected PdfFormField getChoiceField(boolean z) throws DocumentException, IOException {
        PdfFormField pdfFormFieldCreateCombo;
        String[][] strArr;
        PdfFormField pdfFormFieldCreateCombo2;
        PdfAppearance appearance;
        this.options &= -16781313;
        String[] strArr2 = this.choices;
        if (strArr2 == null) {
            strArr2 = new String[0];
        }
        int topChoice = getTopChoice();
        if (strArr2.length > 0 && topChoice >= 0) {
            this.text = strArr2[topChoice];
        }
        if (this.text == null) {
            this.text = "";
        }
        if (this.choiceExports == null) {
            if (z) {
                pdfFormFieldCreateCombo2 = PdfFormField.createList(this.writer, strArr2, topChoice);
            } else {
                pdfFormFieldCreateCombo2 = PdfFormField.createCombo(this.writer, (262144 & this.options) != 0, strArr2, topChoice);
            }
            strArr = null;
        } else {
            String[][] strArr3 = (String[][]) Array.newInstance((Class<?>) String.class, strArr2.length, 2);
            for (int i = 0; i < strArr3.length; i++) {
                String[] strArr4 = strArr3[i];
                String[] strArr5 = strArr3[i];
                String str = strArr2[i];
                strArr5[1] = str;
                strArr4[0] = str;
            }
            int iMin = Math.min(strArr2.length, this.choiceExports.length);
            for (int i2 = 0; i2 < iMin; i2++) {
                String[] strArr6 = this.choiceExports;
                if (strArr6[i2] != null) {
                    strArr3[i2][0] = strArr6[i2];
                }
            }
            if (z) {
                pdfFormFieldCreateCombo = PdfFormField.createList(this.writer, strArr3, topChoice);
            } else {
                pdfFormFieldCreateCombo = PdfFormField.createCombo(this.writer, (262144 & this.options) != 0, strArr3, topChoice);
            }
            PdfFormField pdfFormField = pdfFormFieldCreateCombo;
            strArr = strArr3;
            pdfFormFieldCreateCombo2 = pdfFormField;
        }
        pdfFormFieldCreateCombo2.setWidget(this.box, PdfAnnotation.HIGHLIGHT_INVERT);
        if (this.rotation != 0) {
            pdfFormFieldCreateCombo2.setMKRotation(this.rotation);
        }
        if (this.fieldName != null) {
            pdfFormFieldCreateCombo2.setFieldName(this.fieldName);
            if (strArr2.length > 0) {
                if (strArr != null) {
                    if (this.choiceSelections.size() < 2) {
                        pdfFormFieldCreateCombo2.setValueAsString(strArr[topChoice][0]);
                        pdfFormFieldCreateCombo2.setDefaultValueAsString(strArr[topChoice][0]);
                    } else {
                        writeMultipleValues(pdfFormFieldCreateCombo2, strArr);
                    }
                } else if (this.choiceSelections.size() < 2) {
                    pdfFormFieldCreateCombo2.setValueAsString(this.text);
                    pdfFormFieldCreateCombo2.setDefaultValueAsString(this.text);
                } else {
                    writeMultipleValues(pdfFormFieldCreateCombo2, null);
                }
            }
            if ((this.options & 1) != 0) {
                pdfFormFieldCreateCombo2.setFieldFlags(1);
            }
            if ((this.options & 2) != 0) {
                pdfFormFieldCreateCombo2.setFieldFlags(2);
            }
            if ((this.options & 4194304) != 0) {
                pdfFormFieldCreateCombo2.setFieldFlags(4194304);
            }
            if ((this.options & 2097152) != 0) {
                pdfFormFieldCreateCombo2.setFieldFlags(2097152);
            }
        }
        pdfFormFieldCreateCombo2.setBorderStyle(new PdfBorderDictionary(this.borderWidth, this.borderStyle, new PdfDashPattern(3.0f)));
        if (z) {
            appearance = getListAppearance();
            if (this.topFirst > 0) {
                pdfFormFieldCreateCombo2.put(PdfName.f391TI, new PdfNumber(this.topFirst));
            }
        } else {
            appearance = getAppearance();
        }
        pdfFormFieldCreateCombo2.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, appearance);
        PdfAppearance pdfAppearance = (PdfAppearance) appearance.getDuplicate();
        pdfAppearance.setFontAndSize(getRealFont(), this.fontSize);
        if (this.textColor == null) {
            pdfAppearance.setGrayFill(0.0f);
        } else {
            pdfAppearance.setColorFill(this.textColor);
        }
        pdfFormFieldCreateCombo2.setDefaultAppearanceString(pdfAppearance);
        if (this.borderColor != null) {
            pdfFormFieldCreateCombo2.setMKBorderColor(this.borderColor);
        }
        if (this.backgroundColor != null) {
            pdfFormFieldCreateCombo2.setMKBackgroundColor(this.backgroundColor);
        }
        int i3 = this.visibility;
        if (i3 == 1) {
            pdfFormFieldCreateCombo2.setFlags(6);
        } else if (i3 != 2) {
            if (i3 == 3) {
                pdfFormFieldCreateCombo2.setFlags(36);
            } else {
                pdfFormFieldCreateCombo2.setFlags(4);
            }
        }
        return pdfFormFieldCreateCombo2;
    }

    private void writeMultipleValues(PdfFormField pdfFormField, String[][] strArr) {
        PdfArray pdfArray = new PdfArray();
        PdfArray pdfArray2 = new PdfArray();
        for (int i = 0; i < this.choiceSelections.size(); i++) {
            int iIntValue = this.choiceSelections.get(i).intValue();
            pdfArray.add(new PdfNumber(iIntValue));
            if (strArr != null) {
                pdfArray2.add(new PdfString(strArr[iIntValue][0]));
            } else if (this.choices != null) {
                pdfArray2.add(new PdfString(this.choices[iIntValue]));
            }
        }
        pdfFormField.put(PdfName.f404V, pdfArray2);
        pdfFormField.put(PdfName.f338I, pdfArray);
    }

    public String getDefaultText() {
        return this.defaultText;
    }

    public void setDefaultText(String str) {
        this.defaultText = str;
    }

    public String[] getChoices() {
        return this.choices;
    }

    public void setChoices(String[] strArr) {
        this.choices = strArr;
    }

    public String[] getChoiceExports() {
        return this.choiceExports;
    }

    public void setChoiceExports(String[] strArr) {
        this.choiceExports = strArr;
    }

    public int getChoiceSelection() {
        return getTopChoice();
    }

    public ArrayList<Integer> getChoiceSelections() {
        return this.choiceSelections;
    }

    public void setVisibleTopChoice(int i) {
        String[] strArr;
        if (i >= 0 && (strArr = this.choices) != null && i < strArr.length) {
            this.visibleTopChoice = i;
        }
    }

    public int getVisibleTopChoice() {
        return this.visibleTopChoice;
    }

    public void setChoiceSelection(int i) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.choiceSelections = arrayList;
        arrayList.add(Integer.valueOf(i));
    }

    public void addChoiceSelection(int i) {
        if ((this.options & 2097152) != 0) {
            this.choiceSelections.add(Integer.valueOf(i));
        }
    }

    public void setChoiceSelections(ArrayList<Integer> arrayList) {
        if (arrayList != null) {
            ArrayList<Integer> arrayList2 = new ArrayList<>(arrayList);
            this.choiceSelections = arrayList2;
            if (arrayList2.size() <= 1 || (this.options & 2097152) != 0) {
                return;
            }
            while (this.choiceSelections.size() > 1) {
                this.choiceSelections.remove(1);
            }
            return;
        }
        this.choiceSelections.clear();
    }

    int getTopFirst() {
        return this.topFirst;
    }

    public void setExtraMargin(float f, float f2) {
        this.extraMarginLeft = f;
        this.extraMarginTop = f2;
    }

    public ArrayList<BaseFont> getSubstitutionFonts() {
        return this.substitutionFonts;
    }

    public void setSubstitutionFonts(ArrayList<BaseFont> arrayList) {
        this.substitutionFonts = arrayList;
    }

    public BaseFont getExtensionFont() {
        return this.extensionFont;
    }

    public void setExtensionFont(BaseFont baseFont) {
        this.extensionFont = baseFont;
    }
}
