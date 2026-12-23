package com.itextpdf.text.pdf;

import com.itextpdf.text.BaseColor;

/* JADX INFO: loaded from: classes.dex */
public class LabColor extends ExtendedColor {

    /* JADX INFO: renamed from: a */
    private float f271a;

    /* JADX INFO: renamed from: b */
    private float f272b;

    /* JADX INFO: renamed from: l */
    private float f273l;
    PdfLabColor labColorSpace;

    public LabColor(PdfLabColor pdfLabColor, float f, float f2, float f3) {
        super(7);
        this.labColorSpace = pdfLabColor;
        this.f273l = f;
        this.f271a = f2;
        this.f272b = f3;
        BaseColor baseColorLab2Rgb = pdfLabColor.lab2Rgb(f, f2, f3);
        setValue(baseColorLab2Rgb.getRed(), baseColorLab2Rgb.getGreen(), baseColorLab2Rgb.getBlue(), 255);
    }

    public PdfLabColor getLabColorSpace() {
        return this.labColorSpace;
    }

    public float getL() {
        return this.f273l;
    }

    public float getA() {
        return this.f271a;
    }

    public float getB() {
        return this.f272b;
    }

    public BaseColor toRgb() {
        return this.labColorSpace.lab2Rgb(this.f273l, this.f271a, this.f272b);
    }

    CMYKColor toCmyk() {
        return this.labColorSpace.lab2Cmyk(this.f273l, this.f271a, this.f272b);
    }
}
