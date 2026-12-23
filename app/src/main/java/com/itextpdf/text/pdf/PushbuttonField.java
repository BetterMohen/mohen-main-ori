package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Image;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PushbuttonField extends BaseField {
    public static final int LAYOUT_ICON_LEFT_LABEL_RIGHT = 5;
    public static final int LAYOUT_ICON_ONLY = 2;
    public static final int LAYOUT_ICON_TOP_LABEL_BOTTOM = 3;
    public static final int LAYOUT_LABEL_LEFT_ICON_RIGHT = 6;
    public static final int LAYOUT_LABEL_ONLY = 1;
    public static final int LAYOUT_LABEL_OVER_ICON = 7;
    public static final int LAYOUT_LABEL_TOP_ICON_BOTTOM = 4;
    public static final int SCALE_ICON_ALWAYS = 1;
    public static final int SCALE_ICON_IS_TOO_BIG = 3;
    public static final int SCALE_ICON_IS_TOO_SMALL = 4;
    public static final int SCALE_ICON_NEVER = 2;
    private boolean iconFitToBounds;
    private float iconHorizontalAdjustment;
    private PRIndirectReference iconReference;
    private float iconVerticalAdjustment;
    private Image image;
    private int layout;
    private boolean proportionalIcon;
    private int scaleIcon;
    private PdfTemplate template;

    /* JADX INFO: renamed from: tp */
    private PdfTemplate f430tp;

    public PushbuttonField(PdfWriter pdfWriter, Rectangle rectangle, String str) {
        super(pdfWriter, rectangle, str);
        this.layout = 1;
        this.scaleIcon = 1;
        this.proportionalIcon = true;
        this.iconVerticalAdjustment = 0.5f;
        this.iconHorizontalAdjustment = 0.5f;
    }

    public int getLayout() {
        return this.layout;
    }

    public void setLayout(int i) {
        if (i < 1 || i > 7) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("layout.out.of.bounds", new Object[0]));
        }
        this.layout = i;
    }

    public Image getImage() {
        return this.image;
    }

    public void setImage(Image image) {
        this.image = image;
        this.template = null;
    }

    public PdfTemplate getTemplate() {
        return this.template;
    }

    public void setTemplate(PdfTemplate pdfTemplate) {
        this.template = pdfTemplate;
        this.image = null;
    }

    public int getScaleIcon() {
        return this.scaleIcon;
    }

    public void setScaleIcon(int i) {
        if (i < 1 || i > 4) {
            i = 1;
        }
        this.scaleIcon = i;
    }

    public boolean isProportionalIcon() {
        return this.proportionalIcon;
    }

    public void setProportionalIcon(boolean z) {
        this.proportionalIcon = z;
    }

    public float getIconVerticalAdjustment() {
        return this.iconVerticalAdjustment;
    }

    public void setIconVerticalAdjustment(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.iconVerticalAdjustment = f;
    }

    public float getIconHorizontalAdjustment() {
        return this.iconHorizontalAdjustment;
    }

    public void setIconHorizontalAdjustment(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.iconHorizontalAdjustment = f;
    }

    private float calculateFontSize(float f, float f2) throws DocumentException, IOException {
        BaseFont realFont = getRealFont();
        float f3 = this.fontSize;
        if (f3 != 0.0f) {
            return f3;
        }
        float widthPoint = realFont.getWidthPoint(this.text, 1.0f);
        float fMin = Math.min(widthPoint == 0.0f ? 12.0f : f / widthPoint, f2 / (1.0f - realFont.getFontDescriptor(3, 1.0f)));
        if (fMin < 4.0f) {
            return 4.0f;
        }
        return fMin;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0268  */
    /* JADX WARN: Code duplicated, block: B:157:0x037e  */
    public PdfAppearance getAppearance() throws DocumentException, IOException {
        float width;
        float height;
        Rectangle rectangle;
        float width2;
        float f;
        float width3;
        float height2;
        PdfArray pdfArray;
        boolean z;
        float f2;
        float fFloatValue;
        float fMin;
        PdfDictionary pdfDictionary;
        PdfAppearance borderAppearance = getBorderAppearance();
        Rectangle rectangle2 = new Rectangle(borderAppearance.getBoundingBox());
        if (((this.text == null || this.text.length() == 0) && (this.layout == 1 || (this.image == null && this.template == null && this.iconReference == null))) || (this.layout == 2 && this.image == null && this.template == null && this.iconReference == null)) {
            return borderAppearance;
        }
        BaseFont realFont = getRealFont();
        boolean z2 = this.borderStyle == 2 || this.borderStyle == 3;
        rectangle2.getHeight();
        float f3 = this.borderWidth;
        float f4 = this.borderWidth;
        if (z2) {
            float f5 = this.borderWidth;
            f4 *= 2.0f;
        }
        float fMin2 = Math.min(f4, Math.max(z2 ? this.borderWidth * 2.0f : this.borderWidth, 1.0f));
        this.f430tp = null;
        float fCalculateFontSize = this.fontSize;
        float f6 = fMin2 * 2.0f;
        float width4 = (rectangle2.getWidth() - f6) - 2.0f;
        float height3 = rectangle2.getHeight() - f6;
        float f7 = 0.0f;
        float f8 = this.iconFitToBounds ? 0.0f : fMin2 + 1.0f;
        int i = this.layout;
        if (this.image == null && this.template == null) {
            if (this.iconReference == null) {
                i = 1;
            } else {
                i = 1;
            }
        }
        while (true) {
            switch (i) {
                case 1:
                case 7:
                    if (this.text == null || this.text.length() <= 0 || width4 <= 0.0f || height3 <= 0.0f) {
                        height = 0.0f;
                        width2 = Float.NaN;
                    } else {
                        fCalculateFontSize = calculateFontSize(width4, height3);
                        width2 = (rectangle2.getWidth() - realFont.getWidthPoint(this.text, fCalculateFontSize)) / 2.0f;
                        height = (rectangle2.getHeight() - realFont.getFontDescriptor(1, fCalculateFontSize)) / 2.0f;
                    }
                    if (i == 7 && i != 2) {
                        f = width2;
                        rectangle = null;
                    } else {
                        rectangle = new Rectangle(rectangle2.getLeft() + f8, rectangle2.getBottom() + f8, rectangle2.getRight() - f8, rectangle2.getTop() - f8);
                        f = width2;
                    }
                    break;
                case 2:
                    height = 0.0f;
                    width2 = Float.NaN;
                    if (i == 7) {
                        rectangle = new Rectangle(rectangle2.getLeft() + f8, rectangle2.getBottom() + f8, rectangle2.getRight() - f8, rectangle2.getTop() - f8);
                        f = width2;
                    } else {
                        rectangle = new Rectangle(rectangle2.getLeft() + f8, rectangle2.getBottom() + f8, rectangle2.getRight() - f8, rectangle2.getTop() - f8);
                        f = width2;
                    }
                    break;
                case 3:
                    if (this.text != null && this.text.length() != 0 && width4 > 0.0f && height3 > 0.0f) {
                        float height4 = (rectangle2.getHeight() * 0.35f) - fMin2;
                        fCalculateFontSize = height4 > 0.0f ? calculateFontSize(width4, height4) : 4.0f;
                        width = (rectangle2.getWidth() - realFont.getWidthPoint(this.text, fCalculateFontSize)) / 2.0f;
                        height = fMin2 - realFont.getFontDescriptor(3, fCalculateFontSize);
                        rectangle = new Rectangle(rectangle2.getLeft() + f8, height + fCalculateFontSize, rectangle2.getRight() - f8, rectangle2.getTop() - f8);
                        f = width;
                    }
                    i = 2;
                    break;
                case 4:
                    if (this.text != null && this.text.length() != 0 && width4 > 0.0f && height3 > 0.0f) {
                        float height5 = (rectangle2.getHeight() * 0.35f) - fMin2;
                        fCalculateFontSize = height5 > 0.0f ? calculateFontSize(width4, height5) : 4.0f;
                        width = (rectangle2.getWidth() - realFont.getWidthPoint(this.text, fCalculateFontSize)) / 2.0f;
                        height = (rectangle2.getHeight() - fMin2) - fCalculateFontSize;
                        if (height < fMin2) {
                            height = fMin2;
                        }
                        rectangle = new Rectangle(rectangle2.getLeft() + f8, rectangle2.getBottom() + f8, rectangle2.getRight() - f8, height + realFont.getFontDescriptor(3, fCalculateFontSize));
                        f = width;
                    }
                    i = 2;
                    break;
                case 5:
                    if (this.text != null && this.text.length() != 0 && width4 > 0.0f && height3 > 0.0f) {
                        float width5 = (rectangle2.getWidth() * 0.35f) - fMin2;
                        fCalculateFontSize = width5 > 0.0f ? calculateFontSize(width4, width5) : 4.0f;
                        if (realFont.getWidthPoint(this.text, fCalculateFontSize) >= width4) {
                            fCalculateFontSize = this.fontSize;
                            i = 1;
                        } else {
                            width = ((rectangle2.getWidth() - realFont.getWidthPoint(this.text, fCalculateFontSize)) - fMin2) - 1.0f;
                            height = (rectangle2.getHeight() - realFont.getFontDescriptor(1, fCalculateFontSize)) / 2.0f;
                            rectangle = new Rectangle(rectangle2.getLeft() + f8, rectangle2.getBottom() + f8, width - 1.0f, rectangle2.getTop() - f8);
                            f = width;
                        }
                    } else {
                        i = 2;
                    }
                    break;
                case 6:
                    if (this.text != null && this.text.length() != 0 && width4 > 0.0f && height3 > 0.0f) {
                        float width6 = (rectangle2.getWidth() * 0.35f) - fMin2;
                        fCalculateFontSize = width6 > 0.0f ? calculateFontSize(width4, width6) : 4.0f;
                        if (realFont.getWidthPoint(this.text, fCalculateFontSize) >= width4) {
                            fCalculateFontSize = this.fontSize;
                            i = 1;
                        } else {
                            width = fMin2 + 1.0f;
                            height = (rectangle2.getHeight() - realFont.getFontDescriptor(1, fCalculateFontSize)) / 2.0f;
                            rectangle = new Rectangle(realFont.getWidthPoint(this.text, fCalculateFontSize) + width, rectangle2.getBottom() + f8, rectangle2.getRight() - f8, rectangle2.getTop() - f8);
                            f = width;
                        }
                    } else {
                        i = 2;
                    }
                    break;
                default:
                    height = 0.0f;
                    rectangle = null;
                    f = Float.NaN;
                    break;
            }
            if (height < rectangle2.getBottom() + fMin2) {
                height = rectangle2.getBottom() + fMin2;
            }
            float f9 = height;
            if (rectangle != null && (rectangle.getWidth() <= 0.0f || rectangle.getHeight() <= 0.0f)) {
                rectangle = null;
            }
            if (rectangle == null) {
                width3 = 0.0f;
                height2 = 0.0f;
                pdfArray = null;
                z = false;
            } else {
                if (this.image != null) {
                    PdfTemplate pdfTemplate = new PdfTemplate(this.writer);
                    this.f430tp = pdfTemplate;
                    pdfTemplate.setBoundingBox(new Rectangle(this.image));
                    this.writer.addDirectTemplateSimple(this.f430tp, PdfName.FRM);
                    PdfTemplate pdfTemplate2 = this.f430tp;
                    Image image = this.image;
                    pdfTemplate2.addImage(image, image.getWidth(), 0.0f, 0.0f, this.image.getHeight(), 0.0f, 0.0f);
                    width3 = this.f430tp.getBoundingBox().getWidth();
                    height2 = this.f430tp.getBoundingBox().getHeight();
                } else if (this.template != null) {
                    PdfTemplate pdfTemplate3 = new PdfTemplate(this.writer);
                    this.f430tp = pdfTemplate3;
                    pdfTemplate3.setBoundingBox(new Rectangle(this.template.getWidth(), this.template.getHeight()));
                    this.writer.addDirectTemplateSimple(this.f430tp, PdfName.FRM);
                    PdfTemplate pdfTemplate4 = this.f430tp;
                    PdfTemplate pdfTemplate5 = this.template;
                    pdfTemplate4.addTemplate(pdfTemplate5, pdfTemplate5.getBoundingBox().getLeft(), this.template.getBoundingBox().getBottom());
                    width3 = this.f430tp.getBoundingBox().getWidth();
                    height2 = this.f430tp.getBoundingBox().getHeight();
                } else {
                    PRIndirectReference pRIndirectReference = this.iconReference;
                    if (pRIndirectReference == null || (pdfDictionary = (PdfDictionary) PdfReader.getPdfObject(pRIndirectReference)) == null) {
                        width3 = 0.0f;
                        height2 = 0.0f;
                        pdfArray = null;
                        z = false;
                    } else {
                        Rectangle normalizedRectangle = PdfReader.getNormalizedRectangle(pdfDictionary.getAsArray(PdfName.BBOX));
                        PdfArray asArray = pdfDictionary.getAsArray(PdfName.MATRIX);
                        float width7 = normalizedRectangle.getWidth();
                        height2 = normalizedRectangle.getHeight();
                        z = true;
                        pdfArray = asArray;
                        width3 = width7;
                    }
                }
                z = true;
                pdfArray = null;
            }
            if (z) {
                float width8 = rectangle.getWidth() / width3;
                float height6 = rectangle.getHeight() / height2;
                if (this.proportionalIcon) {
                    int i2 = this.scaleIcon;
                    if (i2 == 2) {
                        fMin = 1.0f;
                    } else if (i2 == 3) {
                        fMin = Math.min(Math.min(width8, height6), 1.0f);
                    } else if (i2 == 4) {
                        fMin = Math.max(Math.min(width8, height6), 1.0f);
                    } else {
                        fMin = Math.min(width8, height6);
                    }
                    width8 = fMin;
                    f2 = width8;
                } else {
                    int i3 = this.scaleIcon;
                    if (i3 != 2) {
                        if (i3 == 3) {
                            width8 = Math.min(width8, 1.0f);
                            height6 = Math.min(height6, 1.0f);
                        } else if (i3 == 4) {
                            width8 = Math.max(width8, 1.0f);
                            height6 = Math.max(height6, 1.0f);
                        }
                        f2 = height6;
                    } else {
                        f2 = 1.0f;
                        width8 = 1.0f;
                    }
                }
                float width9 = ((rectangle.getWidth() - (width3 * width8)) * this.iconHorizontalAdjustment) + rectangle.getLeft();
                float bottom = rectangle.getBottom() + ((rectangle.getHeight() - (height2 * f2)) * this.iconVerticalAdjustment);
                borderAppearance.saveState();
                borderAppearance.rectangle(rectangle.getLeft(), rectangle.getBottom(), rectangle.getWidth(), rectangle.getHeight());
                borderAppearance.clip();
                borderAppearance.newPath();
                PdfTemplate pdfTemplate6 = this.f430tp;
                if (pdfTemplate6 != null) {
                    borderAppearance.addTemplate(pdfTemplate6, width8, 0.0f, 0.0f, f2, width9, bottom);
                } else {
                    if (pdfArray == null || pdfArray.size() != 6) {
                        fFloatValue = 0.0f;
                    } else {
                        PdfNumber asNumber = pdfArray.getAsNumber(4);
                        float fFloatValue2 = asNumber != null ? asNumber.floatValue() : 0.0f;
                        PdfNumber asNumber2 = pdfArray.getAsNumber(5);
                        f7 = fFloatValue2;
                        fFloatValue = asNumber2 != null ? asNumber2.floatValue() : 0.0f;
                    }
                    borderAppearance.addTemplateReference((PdfIndirectReference) this.iconReference, PdfName.FRM, width8, 0.0f, 0.0f, f2, width9 - (f7 * width8), bottom - (fFloatValue * f2));
                }
                borderAppearance.restoreState();
            } else {
                fCalculateFontSize = fCalculateFontSize;
            }
            if (!Float.isNaN(f)) {
                borderAppearance.saveState();
                borderAppearance.rectangle(fMin2, fMin2, rectangle2.getWidth() - f6, rectangle2.getHeight() - f6);
                borderAppearance.clip();
                borderAppearance.newPath();
                if (this.textColor == null) {
                    borderAppearance.resetGrayFill();
                } else {
                    borderAppearance.setColorFill(this.textColor);
                }
                borderAppearance.beginText();
                borderAppearance.setFontAndSize(realFont, fCalculateFontSize);
                borderAppearance.setTextMatrix(f, f9);
                borderAppearance.showText(this.text);
                borderAppearance.endText();
                borderAppearance.restoreState();
            }
            return borderAppearance;
        }
    }

    public PdfFormField getField() throws DocumentException, IOException {
        PdfFormField pdfFormFieldCreatePushButton = PdfFormField.createPushButton(this.writer);
        pdfFormFieldCreatePushButton.setWidget(this.box, PdfAnnotation.HIGHLIGHT_INVERT);
        if (this.fieldName != null) {
            pdfFormFieldCreatePushButton.setFieldName(this.fieldName);
            if ((this.options & 1) != 0) {
                pdfFormFieldCreatePushButton.setFieldFlags(1);
            }
            if ((this.options & 2) != 0) {
                pdfFormFieldCreatePushButton.setFieldFlags(2);
            }
        }
        if (this.text != null) {
            pdfFormFieldCreatePushButton.setMKNormalCaption(this.text);
        }
        if (this.rotation != 0) {
            pdfFormFieldCreatePushButton.setMKRotation(this.rotation);
        }
        pdfFormFieldCreatePushButton.setBorderStyle(new PdfBorderDictionary(this.borderWidth, this.borderStyle, new PdfDashPattern(3.0f)));
        PdfAppearance appearance = getAppearance();
        pdfFormFieldCreatePushButton.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, appearance);
        PdfAppearance pdfAppearance = (PdfAppearance) appearance.getDuplicate();
        pdfAppearance.setFontAndSize(getRealFont(), this.fontSize);
        if (this.textColor == null) {
            pdfAppearance.setGrayFill(0.0f);
        } else {
            pdfAppearance.setColorFill(this.textColor);
        }
        pdfFormFieldCreatePushButton.setDefaultAppearanceString(pdfAppearance);
        if (this.borderColor != null) {
            pdfFormFieldCreatePushButton.setMKBorderColor(this.borderColor);
        }
        if (this.backgroundColor != null) {
            pdfFormFieldCreatePushButton.setMKBackgroundColor(this.backgroundColor);
        }
        int i = this.visibility;
        if (i == 1) {
            pdfFormFieldCreatePushButton.setFlags(6);
        } else if (i != 2) {
            if (i == 3) {
                pdfFormFieldCreatePushButton.setFlags(36);
            } else {
                pdfFormFieldCreatePushButton.setFlags(4);
            }
        }
        PdfTemplate pdfTemplate = this.f430tp;
        if (pdfTemplate != null) {
            pdfFormFieldCreatePushButton.setMKNormalIcon(pdfTemplate);
        }
        pdfFormFieldCreatePushButton.setMKTextPosition(this.layout - 1);
        PdfName pdfName = PdfName.f285A;
        int i2 = this.scaleIcon;
        if (i2 == 3) {
            pdfName = PdfName.f291B;
        } else if (i2 == 4) {
            pdfName = PdfName.f382S;
        } else if (i2 == 2) {
            pdfName = PdfName.f350N;
        }
        pdfFormFieldCreatePushButton.setMKIconFit(pdfName, this.proportionalIcon ? PdfName.f363P : PdfName.f285A, this.iconHorizontalAdjustment, this.iconVerticalAdjustment, this.iconFitToBounds);
        return pdfFormFieldCreatePushButton;
    }

    public boolean isIconFitToBounds() {
        return this.iconFitToBounds;
    }

    public void setIconFitToBounds(boolean z) {
        this.iconFitToBounds = z;
    }

    public PRIndirectReference getIconReference() {
        return this.iconReference;
    }

    public void setIconReference(PRIndirectReference pRIndirectReference) {
        this.iconReference = pRIndirectReference;
    }
}
