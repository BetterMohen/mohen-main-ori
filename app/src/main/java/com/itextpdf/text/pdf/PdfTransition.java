package com.itextpdf.text.pdf;

import com.itextpdf.text.pdf.codec.TIFFConstants;

/* JADX INFO: loaded from: classes.dex */
public class PdfTransition {
    public static final int BLINDH = 6;
    public static final int BLINDV = 5;
    public static final int BTWIPE = 11;
    public static final int DGLITTER = 16;
    public static final int DISSOLVE = 13;
    public static final int INBOX = 7;
    public static final int LRGLITTER = 14;
    public static final int LRWIPE = 9;
    public static final int OUTBOX = 8;
    public static final int RLWIPE = 10;
    public static final int SPLITHIN = 4;
    public static final int SPLITHOUT = 2;
    public static final int SPLITVIN = 3;
    public static final int SPLITVOUT = 1;
    public static final int TBGLITTER = 15;
    public static final int TBWIPE = 12;
    protected int duration;
    protected int type;

    public PdfTransition() {
        this(6);
    }

    public PdfTransition(int i) {
        this(i, 1);
    }

    public PdfTransition(int i, int i2) {
        this.duration = i2;
        this.type = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getType() {
        return this.type;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public PdfDictionary getTransitionDictionary() {
        PdfDictionary pdfDictionary = new PdfDictionary(PdfName.TRANS);
        switch (this.type) {
            case 1:
                pdfDictionary.put(PdfName.f382S, PdfName.SPLIT);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f404V);
                pdfDictionary.put(PdfName.f348M, PdfName.f357O);
                return pdfDictionary;
            case 2:
                pdfDictionary.put(PdfName.f382S, PdfName.SPLIT);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f329H);
                pdfDictionary.put(PdfName.f348M, PdfName.f357O);
                return pdfDictionary;
            case 3:
                pdfDictionary.put(PdfName.f382S, PdfName.SPLIT);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f404V);
                pdfDictionary.put(PdfName.f348M, PdfName.f338I);
                return pdfDictionary;
            case 4:
                pdfDictionary.put(PdfName.f382S, PdfName.SPLIT);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f329H);
                pdfDictionary.put(PdfName.f348M, PdfName.f338I);
                return pdfDictionary;
            case 5:
                pdfDictionary.put(PdfName.f382S, PdfName.BLINDS);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f404V);
                return pdfDictionary;
            case 6:
                pdfDictionary.put(PdfName.f382S, PdfName.BLINDS);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f312DM, PdfName.f329H);
                return pdfDictionary;
            case 7:
                pdfDictionary.put(PdfName.f382S, PdfName.BOX);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f348M, PdfName.f338I);
                return pdfDictionary;
            case 8:
                pdfDictionary.put(PdfName.f382S, PdfName.BOX);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f348M, PdfName.f357O);
                return pdfDictionary;
            case 9:
                pdfDictionary.put(PdfName.f382S, PdfName.WIPE);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(0));
                return pdfDictionary;
            case 10:
                pdfDictionary.put(PdfName.f382S, PdfName.WIPE);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(180));
                return pdfDictionary;
            case 11:
                pdfDictionary.put(PdfName.f382S, PdfName.WIPE);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(90));
                return pdfDictionary;
            case 12:
                pdfDictionary.put(PdfName.f382S, PdfName.WIPE);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(270));
                return pdfDictionary;
            case 13:
                pdfDictionary.put(PdfName.f382S, PdfName.DISSOLVE);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                return pdfDictionary;
            case 14:
                pdfDictionary.put(PdfName.f382S, PdfName.GLITTER);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(0));
                return pdfDictionary;
            case 15:
                pdfDictionary.put(PdfName.f382S, PdfName.GLITTER);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(270));
                return pdfDictionary;
            case 16:
                pdfDictionary.put(PdfName.f382S, PdfName.GLITTER);
                pdfDictionary.put(PdfName.f307D, new PdfNumber(this.duration));
                pdfDictionary.put(PdfName.f310DI, new PdfNumber(TIFFConstants.TIFFTAG_ARTIST));
                return pdfDictionary;
            default:
                return pdfDictionary;
        }
    }
}
