package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.html.HtmlTags;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class RadioCheckField extends BaseField {
    public static final int TYPE_CHECK = 1;
    public static final int TYPE_CIRCLE = 2;
    public static final int TYPE_CROSS = 3;
    public static final int TYPE_DIAMOND = 4;
    public static final int TYPE_SQUARE = 5;
    public static final int TYPE_STAR = 6;
    protected static String[] typeChars = {LatexConstant.Num_4, "l", LatexConstant.Num_8, HtmlTags.f234U, "n", "H"};
    protected int checkType;
    private boolean checked;
    private String onValue;

    public RadioCheckField(PdfWriter pdfWriter, Rectangle rectangle, String str, String str2) {
        super(pdfWriter, rectangle, str);
        setOnValue(str2);
        setCheckType(2);
    }

    public int getCheckType() {
        return this.checkType;
    }

    public void setCheckType(int i) {
        if (i < 1 || i > 6) {
            i = 2;
        }
        this.checkType = i;
        setText(typeChars[i - 1]);
        try {
            setFont(BaseFont.createFont("ZapfDingbats", "Cp1252", false));
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public String getOnValue() {
        return this.onValue;
    }

    public void setOnValue(String str) {
        this.onValue = str;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    public PdfAppearance getAppearance(boolean z, boolean z2) throws DocumentException, IOException {
        if (z && this.checkType == 2) {
            return getAppearanceRadioCircle(z2);
        }
        PdfAppearance borderAppearance = getBorderAppearance();
        if (!z2) {
            return borderAppearance;
        }
        BaseFont realFont = getRealFont();
        boolean z3 = this.borderStyle == 2 || this.borderStyle == 3;
        float height = this.box.getHeight() - (this.borderWidth * 2.0f);
        float f = this.borderWidth;
        if (z3) {
            height -= this.borderWidth * 2.0f;
            f *= 2.0f;
        }
        float fMin = Math.min(f, Math.max(z3 ? this.borderWidth * 2.0f : this.borderWidth, 1.0f));
        float f2 = fMin * 2.0f;
        float width = this.box.getWidth() - f2;
        float height2 = this.box.getHeight() - f2;
        float fMin2 = this.fontSize;
        if (fMin2 == 0.0f) {
            float widthPoint = realFont.getWidthPoint(this.text, 1.0f);
            fMin2 = Math.min(widthPoint == 0.0f ? 12.0f : width / widthPoint, height / realFont.getFontDescriptor(1, 1.0f));
        }
        borderAppearance.saveState();
        borderAppearance.rectangle(fMin, fMin, width, height2);
        borderAppearance.clip();
        borderAppearance.newPath();
        if (this.textColor == null) {
            borderAppearance.resetGrayFill();
        } else {
            borderAppearance.setColorFill(this.textColor);
        }
        borderAppearance.beginText();
        borderAppearance.setFontAndSize(realFont, fMin2);
        borderAppearance.setTextMatrix((this.box.getWidth() - realFont.getWidthPoint(this.text, fMin2)) / 2.0f, (this.box.getHeight() - realFont.getAscentPoint(this.text, fMin2)) / 2.0f);
        borderAppearance.showText(this.text);
        borderAppearance.endText();
        borderAppearance.restoreState();
        return borderAppearance;
    }

    public PdfAppearance getAppearanceRadioCircle(boolean z) {
        PdfAppearance pdfAppearanceCreateAppearance = PdfAppearance.createAppearance(this.writer, this.box.getWidth(), this.box.getHeight());
        int i = this.rotation;
        if (i == 90) {
            pdfAppearanceCreateAppearance.setMatrix(0.0f, 1.0f, -1.0f, 0.0f, this.box.getHeight(), 0.0f);
        } else if (i == 180) {
            pdfAppearanceCreateAppearance.setMatrix(-1.0f, 0.0f, 0.0f, -1.0f, this.box.getWidth(), this.box.getHeight());
        } else if (i == 270) {
            pdfAppearanceCreateAppearance.setMatrix(0.0f, -1.0f, 1.0f, 0.0f, 0.0f, this.box.getWidth());
        }
        Rectangle rectangle = new Rectangle(pdfAppearanceCreateAppearance.getBoundingBox());
        float width = rectangle.getWidth() / 2.0f;
        float height = rectangle.getHeight() / 2.0f;
        float fMin = (Math.min(rectangle.getWidth(), rectangle.getHeight()) - this.borderWidth) / 2.0f;
        if (fMin <= 0.0f) {
            return pdfAppearanceCreateAppearance;
        }
        if (this.backgroundColor != null) {
            pdfAppearanceCreateAppearance.setColorFill(this.backgroundColor);
            pdfAppearanceCreateAppearance.circle(width, height, (this.borderWidth / 2.0f) + fMin);
            pdfAppearanceCreateAppearance.fill();
        }
        if (this.borderWidth > 0.0f && this.borderColor != null) {
            pdfAppearanceCreateAppearance.setLineWidth(this.borderWidth);
            pdfAppearanceCreateAppearance.setColorStroke(this.borderColor);
            pdfAppearanceCreateAppearance.circle(width, height, fMin);
            pdfAppearanceCreateAppearance.stroke();
        }
        if (z) {
            if (this.textColor == null) {
                pdfAppearanceCreateAppearance.resetGrayFill();
            } else {
                pdfAppearanceCreateAppearance.setColorFill(this.textColor);
            }
            pdfAppearanceCreateAppearance.circle(width, height, fMin / 2.0f);
            pdfAppearanceCreateAppearance.fill();
        }
        return pdfAppearanceCreateAppearance;
    }

    public PdfFormField getRadioGroup(boolean z, boolean z2) {
        PdfFormField pdfFormFieldCreateRadioButton = PdfFormField.createRadioButton(this.writer, z);
        if (z2) {
            pdfFormFieldCreateRadioButton.setFieldFlags(33554432);
        }
        pdfFormFieldCreateRadioButton.setFieldName(this.fieldName);
        if ((this.options & 1) != 0) {
            pdfFormFieldCreateRadioButton.setFieldFlags(1);
        }
        if ((this.options & 2) != 0) {
            pdfFormFieldCreateRadioButton.setFieldFlags(2);
        }
        pdfFormFieldCreateRadioButton.setValueAsName(this.checked ? this.onValue : "Off");
        return pdfFormFieldCreateRadioButton;
    }

    public PdfFormField getRadioField() throws DocumentException, IOException {
        return getField(true);
    }

    public PdfFormField getCheckField() throws DocumentException, IOException {
        return getField(false);
    }

    protected PdfFormField getField(boolean z) throws DocumentException, IOException {
        PdfFormField pdfFormFieldCreateCheckBox;
        if (z) {
            pdfFormFieldCreateCheckBox = PdfFormField.createEmpty(this.writer);
        } else {
            pdfFormFieldCreateCheckBox = PdfFormField.createCheckBox(this.writer);
        }
        pdfFormFieldCreateCheckBox.setWidget(this.box, PdfAnnotation.HIGHLIGHT_INVERT);
        if (!z) {
            if (!"Yes".equals(this.onValue)) {
                throw new DocumentException(MessageLocalization.getComposedMessage("1.is.not.a.valid.name.for.checkbox.appearance", this.onValue));
            }
            pdfFormFieldCreateCheckBox.setFieldName(this.fieldName);
            if ((this.options & 1) != 0) {
                pdfFormFieldCreateCheckBox.setFieldFlags(1);
            }
            if ((this.options & 2) != 0) {
                pdfFormFieldCreateCheckBox.setFieldFlags(2);
            }
            pdfFormFieldCreateCheckBox.setValueAsName(this.checked ? this.onValue : "Off");
            setCheckType(this.checkType);
        }
        if (this.text != null) {
            pdfFormFieldCreateCheckBox.setMKNormalCaption(this.text);
        }
        if (this.rotation != 0) {
            pdfFormFieldCreateCheckBox.setMKRotation(this.rotation);
        }
        pdfFormFieldCreateCheckBox.setBorderStyle(new PdfBorderDictionary(this.borderWidth, this.borderStyle, new PdfDashPattern(3.0f)));
        PdfAppearance appearance = getAppearance(z, true);
        PdfAppearance appearance2 = getAppearance(z, false);
        pdfFormFieldCreateCheckBox.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, this.onValue, appearance);
        pdfFormFieldCreateCheckBox.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, "Off", appearance2);
        pdfFormFieldCreateCheckBox.setAppearanceState(this.checked ? this.onValue : "Off");
        PdfAppearance pdfAppearance = (PdfAppearance) appearance.getDuplicate();
        if (getRealFont() != null) {
            pdfAppearance.setFontAndSize(getRealFont(), this.fontSize);
        }
        if (this.textColor == null) {
            pdfAppearance.setGrayFill(0.0f);
        } else {
            pdfAppearance.setColorFill(this.textColor);
        }
        pdfFormFieldCreateCheckBox.setDefaultAppearanceString(pdfAppearance);
        if (this.borderColor != null) {
            pdfFormFieldCreateCheckBox.setMKBorderColor(this.borderColor);
        }
        if (this.backgroundColor != null) {
            pdfFormFieldCreateCheckBox.setMKBackgroundColor(this.backgroundColor);
        }
        int i = this.visibility;
        if (i == 1) {
            pdfFormFieldCreateCheckBox.setFlags(6);
        } else if (i != 2) {
            if (i == 3) {
                pdfFormFieldCreateCheckBox.setFlags(36);
            } else {
                pdfFormFieldCreateCheckBox.setFlags(4);
            }
        }
        return pdfFormFieldCreateCheckBox;
    }
}
