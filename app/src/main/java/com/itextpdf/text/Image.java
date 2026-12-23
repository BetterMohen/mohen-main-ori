package com.itextpdf.text;

import androidx.core.view.ViewCompat;
import com.itextpdf.awt.PdfGraphics2D;
import com.itextpdf.text.api.Indentable;
import com.itextpdf.text.api.Spaceable;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.p006io.RandomAccessSourceFactory;
import com.itextpdf.text.pdf.ICC_Profile;
import com.itextpdf.text.pdf.PRIndirectReference;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfIndirectReference;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfOCG;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfString;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.RandomAccessFileOrArray;
import com.itextpdf.text.pdf.codec.BmpImage;
import com.itextpdf.text.pdf.codec.CCITTG4Encoder;
import com.itextpdf.text.pdf.codec.GifImage;
import com.itextpdf.text.pdf.codec.JBIG2Image;
import com.itextpdf.text.pdf.codec.PngImage;
import com.itextpdf.text.pdf.codec.TiffImage;
import com.itextpdf.text.pdf.interfaces.IAccessibleElement;
import com.itextpdf.text.pdf.interfaces.IAlternateDescription;
import com.mohen.edu.main.board.AdaptiveScaleView;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.image.PixelGrabber;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Image extends Rectangle implements Indentable, Spaceable, IAccessibleElement, IAlternateDescription {

    /* JADX INFO: renamed from: AX */
    public static final int f182AX = 0;

    /* JADX INFO: renamed from: AY */
    public static final int f183AY = 1;

    /* JADX INFO: renamed from: BX */
    public static final int f184BX = 2;

    /* JADX INFO: renamed from: BY */
    public static final int f185BY = 3;

    /* JADX INFO: renamed from: CX */
    public static final int f186CX = 4;

    /* JADX INFO: renamed from: CY */
    public static final int f187CY = 5;
    public static final int DEFAULT = 0;

    /* JADX INFO: renamed from: DX */
    public static final int f188DX = 6;

    /* JADX INFO: renamed from: DY */
    public static final int f189DY = 7;
    public static final int LEFT = 0;
    public static final int MIDDLE = 1;
    public static final int ORIGINAL_BMP = 4;
    public static final int ORIGINAL_GIF = 3;
    public static final int ORIGINAL_JBIG2 = 9;
    public static final int ORIGINAL_JPEG = 1;
    public static final int ORIGINAL_JPEG2000 = 8;
    public static final int ORIGINAL_NONE = 0;
    public static final int ORIGINAL_PNG = 2;
    public static final int ORIGINAL_PS = 7;
    public static final int ORIGINAL_TIFF = 5;
    public static final int ORIGINAL_WMF = 6;
    public static final int RIGHT = 2;
    public static final int TEXTWRAP = 4;
    public static final int UNDERLYING = 8;
    static long serialId;
    private float XYRatio;
    protected float absoluteX;
    protected float absoluteY;
    protected HashMap<PdfName, PdfObject> accessibleAttributes;
    private PdfDictionary additional;
    protected int alignment;
    protected String alt;
    protected Annotation annotation;
    protected int bpc;
    protected int colorspace;
    protected int colortransform;
    protected int compressionLevel;
    protected boolean deflated;
    private PdfIndirectReference directReference;
    protected int dpiX;
    protected int dpiY;

    /* JADX INFO: renamed from: id */
    private AccessibleElementId f190id;
    protected Image imageMask;
    protected float indentationLeft;
    protected float indentationRight;
    private float initialRotation;
    protected boolean interpolation;
    protected boolean invert;
    protected PdfOCG layer;
    protected boolean mask;
    protected Long mySerialId;
    protected byte[] originalData;
    protected int originalType;
    protected float paddingTop;
    protected float plainHeight;
    protected float plainWidth;
    protected ICC_Profile profile;
    protected byte[] rawData;
    protected PdfName role;
    protected float rotationRadians;
    protected boolean scaleToFitHeight;
    protected boolean scaleToFitLineWhenOverflow;
    protected float scaledHeight;
    protected float scaledWidth;
    private boolean smask;
    protected float spacingAfter;
    protected float spacingBefore;
    protected PdfTemplate[] template;
    protected int[] transparency;
    protected int type;
    protected URL url;
    private float widthPercentage;

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public boolean isInline() {
        return true;
    }

    @Override // com.itextpdf.text.Rectangle, com.itextpdf.text.Element
    public boolean isNestable() {
        return true;
    }

    public Image(URL url) {
        super(0.0f, 0.0f);
        this.bpc = 1;
        this.template = new PdfTemplate[1];
        this.absoluteX = Float.NaN;
        this.absoluteY = Float.NaN;
        this.compressionLevel = -1;
        this.mySerialId = getSerialId();
        this.role = PdfName.FIGURE;
        this.accessibleAttributes = null;
        this.f190id = null;
        this.indentationLeft = 0.0f;
        this.indentationRight = 0.0f;
        this.widthPercentage = 100.0f;
        this.scaleToFitHeight = true;
        this.annotation = null;
        this.originalType = 0;
        this.deflated = false;
        this.dpiX = 0;
        this.dpiY = 0;
        this.XYRatio = 0.0f;
        this.colorspace = -1;
        this.colortransform = 1;
        this.invert = false;
        this.profile = null;
        this.additional = null;
        this.mask = false;
        this.url = url;
        this.alignment = 0;
        this.rotationRadians = 0.0f;
    }

    public static Image getInstance(URL url) throws BadElementException, IOException {
        return getInstance(url, false);
    }

    public static Image getInstance(URL url, boolean z) throws Throwable {
        InputStream inputStream;
        RandomAccessFileOrArray randomAccessFileOrArray;
        RandomAccessFileOrArray randomAccessFileOrArray2;
        RandomAccessSourceFactory randomAccessSourceFactory = new RandomAccessSourceFactory();
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                int i = inputStreamOpenStream.read();
                int i2 = inputStreamOpenStream.read();
                int i3 = inputStreamOpenStream.read();
                int i4 = inputStreamOpenStream.read();
                int i5 = inputStreamOpenStream.read();
                int i6 = inputStreamOpenStream.read();
                int i7 = inputStreamOpenStream.read();
                int i8 = inputStreamOpenStream.read();
                inputStreamOpenStream.close();
                if (i == 71 && i2 == 73 && i3 == 70) {
                    return new GifImage(url).getImage(1);
                }
                if (i == 255 && i2 == 216) {
                    return new Jpeg(url);
                }
                if (i == 0 && i2 == 0 && i3 == 0 && i4 == 12) {
                    return new Jpeg2000(url);
                }
                if (i == 255 && i2 == 79 && i3 == 255 && i4 == 81) {
                    return new Jpeg2000(url);
                }
                if (i == PngImage.PNGID[0] && i2 == PngImage.PNGID[1] && i3 == PngImage.PNGID[2] && i4 == PngImage.PNGID[3]) {
                    return PngImage.getImage(url);
                }
                if (i == 215 && i2 == 205) {
                    return new ImgWMF(url);
                }
                if (i == 66 && i2 == 77) {
                    return BmpImage.getImage(url);
                }
                if ((i == 77 && i2 == 77 && i3 == 0 && i4 == 42) || (i == 73 && i2 == 73 && i3 == 42 && i4 == 0)) {
                    try {
                        if (url.getProtocol().equals("file")) {
                            randomAccessFileOrArray2 = new RandomAccessFileOrArray(randomAccessSourceFactory.createBestSource(Utilities.unEscapeURL(url.getFile())));
                        } else {
                            randomAccessFileOrArray2 = new RandomAccessFileOrArray(randomAccessSourceFactory.createSource(url));
                        }
                        try {
                            try {
                                Image tiffImage = TiffImage.getTiffImage(randomAccessFileOrArray2, 1);
                                tiffImage.url = url;
                                randomAccessFileOrArray2.close();
                                return tiffImage;
                            } catch (Throwable th) {
                                th = th;
                                if (randomAccessFileOrArray2 != null) {
                                    randomAccessFileOrArray2.close();
                                }
                                throw th;
                            }
                        } catch (RuntimeException e) {
                            e = e;
                            if (z) {
                                Image tiffImage2 = TiffImage.getTiffImage(randomAccessFileOrArray2, z, 1);
                                tiffImage2.url = url;
                                if (randomAccessFileOrArray2 != null) {
                                    randomAccessFileOrArray2.close();
                                }
                                return tiffImage2;
                            }
                            throw e;
                        }
                    } catch (RuntimeException e2) {
                        e = e2;
                        randomAccessFileOrArray2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFileOrArray2 = null;
                    }
                } else if (i == 151 && i2 == 74 && i3 == 66 && i4 == 50 && i5 == 13 && i6 == 10 && i7 == 26 && i8 == 10) {
                    try {
                        if (url.getProtocol().equals("file")) {
                            randomAccessFileOrArray = new RandomAccessFileOrArray(randomAccessSourceFactory.createBestSource(Utilities.unEscapeURL(url.getFile())));
                        } else {
                            randomAccessFileOrArray = new RandomAccessFileOrArray(randomAccessSourceFactory.createSource(url));
                        }
                        try {
                            Image jbig2Image = JBIG2Image.getJbig2Image(randomAccessFileOrArray, 1);
                            jbig2Image.url = url;
                            randomAccessFileOrArray.close();
                            return jbig2Image;
                        } catch (Throwable th3) {
                            th = th3;
                            if (randomAccessFileOrArray != null) {
                                randomAccessFileOrArray.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        randomAccessFileOrArray = null;
                    }
                } else {
                    throw new IOException(MessageLocalization.getComposedMessage("unknown.image.format", url.toString()));
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = inputStreamOpenStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
        }
    }

    public static Image getInstance(String str) throws BadElementException, IOException {
        return getInstance(Utilities.toURL(str));
    }

    public static Image getInstance(String str, boolean z) throws BadElementException, IOException {
        return getInstance(Utilities.toURL(str), z);
    }

    public static Image getInstance(byte[] bArr) throws BadElementException, IOException {
        return getInstance(bArr, false);
    }

    public static Image getInstance(byte[] bArr, boolean z) throws Throwable {
        RandomAccessFileOrArray randomAccessFileOrArray;
        RandomAccessSourceFactory randomAccessSourceFactory = new RandomAccessSourceFactory();
        ByteArrayInputStream byteArrayInputStream = null;
        RandomAccessFileOrArray randomAccessFileOrArray2 = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                int i = byteArrayInputStream2.read();
                int i2 = byteArrayInputStream2.read();
                int i3 = byteArrayInputStream2.read();
                int i4 = byteArrayInputStream2.read();
                byteArrayInputStream2.close();
                if (i == 71 && i2 == 73 && i3 == 70) {
                    return new GifImage(bArr).getImage(1);
                }
                if (i == 255 && i2 == 216) {
                    return new Jpeg(bArr);
                }
                if (i == 0 && i2 == 0 && i3 == 0 && i4 == 12) {
                    return new Jpeg2000(bArr);
                }
                if (i == 255 && i2 == 79 && i3 == 255 && i4 == 81) {
                    return new Jpeg2000(bArr);
                }
                if (i == PngImage.PNGID[0] && i2 == PngImage.PNGID[1] && i3 == PngImage.PNGID[2] && i4 == PngImage.PNGID[3]) {
                    return PngImage.getImage(bArr);
                }
                if (i == 215 && i2 == 205) {
                    return new ImgWMF(bArr);
                }
                if (i == 66 && i2 == 77) {
                    return BmpImage.getImage(bArr);
                }
                if ((i == 77 && i2 == 77 && i3 == 0 && i4 == 42) || (i == 73 && i2 == 73 && i3 == 42 && i4 == 0)) {
                    try {
                        randomAccessFileOrArray = new RandomAccessFileOrArray(randomAccessSourceFactory.createSource(bArr));
                        try {
                            try {
                                Image tiffImage = TiffImage.getTiffImage(randomAccessFileOrArray, 1);
                                if (tiffImage.getOriginalData() == null) {
                                    tiffImage.setOriginalData(bArr);
                                }
                                randomAccessFileOrArray.close();
                                return tiffImage;
                            } catch (RuntimeException e) {
                                e = e;
                                if (z) {
                                    Image tiffImage2 = TiffImage.getTiffImage(randomAccessFileOrArray, z, 1);
                                    if (tiffImage2.getOriginalData() == null) {
                                        tiffImage2.setOriginalData(bArr);
                                    }
                                    if (randomAccessFileOrArray != null) {
                                        randomAccessFileOrArray.close();
                                    }
                                    return tiffImage2;
                                }
                                throw e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (randomAccessFileOrArray != null) {
                                randomAccessFileOrArray.close();
                            }
                            throw th;
                        }
                    } catch (RuntimeException e2) {
                        e = e2;
                        randomAccessFileOrArray = null;
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFileOrArray = null;
                    }
                } else {
                    if (i == 151 && i2 == 74 && i3 == 66 && i4 == 50) {
                        ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr);
                        try {
                            byteArrayInputStream3.skip(4L);
                            int i5 = byteArrayInputStream3.read();
                            int i6 = byteArrayInputStream3.read();
                            int i7 = byteArrayInputStream3.read();
                            int i8 = byteArrayInputStream3.read();
                            byteArrayInputStream3.close();
                            if (i5 == 13 && i6 == 10 && i7 == 26 && i8 == 10) {
                                try {
                                    RandomAccessFileOrArray randomAccessFileOrArray3 = new RandomAccessFileOrArray(randomAccessSourceFactory.createSource(bArr));
                                    try {
                                        Image jbig2Image = JBIG2Image.getJbig2Image(randomAccessFileOrArray3, 1);
                                        if (jbig2Image.getOriginalData() == null) {
                                            jbig2Image.setOriginalData(bArr);
                                        }
                                        randomAccessFileOrArray3.close();
                                        byteArrayInputStream3.close();
                                        return jbig2Image;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        randomAccessFileOrArray2 = randomAccessFileOrArray3;
                                        if (randomAccessFileOrArray2 != null) {
                                            randomAccessFileOrArray2.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            byteArrayInputStream = byteArrayInputStream3;
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            throw th;
                        }
                    }
                    throw new IOException(MessageLocalization.getComposedMessage("the.byte.array.is.not.a.recognized.imageformat", new Object[0]));
                }
            } catch (Throwable th6) {
                th = th6;
                byteArrayInputStream = byteArrayInputStream2;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static Image getInstance(int i, int i2, int i3, int i4, byte[] bArr) throws BadElementException {
        return getInstance(i, i2, i3, i4, bArr, (int[]) null);
    }

    public static Image getInstance(int i, int i2, byte[] bArr, byte[] bArr2) {
        return new ImgJBIG2(i, i2, bArr, bArr2);
    }

    public static Image getInstance(int i, int i2, boolean z, int i3, int i4, byte[] bArr) throws BadElementException {
        return getInstance(i, i2, z, i3, i4, bArr, null);
    }

    public static Image getInstance(int i, int i2, boolean z, int i3, int i4, byte[] bArr, int[] iArr) throws BadElementException {
        if (iArr != null && iArr.length != 2) {
            throw new BadElementException(MessageLocalization.getComposedMessage("transparency.length.must.be.equal.to.2.with.ccitt.images", new Object[0]));
        }
        ImgCCITT imgCCITT = new ImgCCITT(i, i2, z, i3, i4, bArr);
        imgCCITT.transparency = iArr;
        return imgCCITT;
    }

    public static Image getInstance(int i, int i2, int i3, int i4, byte[] bArr, int[] iArr) throws BadElementException {
        if (iArr != null && iArr.length != i3 * 2) {
            throw new BadElementException(MessageLocalization.getComposedMessage("transparency.length.must.be.equal.to.componentes.2", new Object[0]));
        }
        if (i3 == 1 && i4 == 1) {
            return getInstance(i, i2, false, 256, 1, CCITTG4Encoder.compress(bArr, i, i2), iArr);
        }
        ImgRaw imgRaw = new ImgRaw(i, i2, i3, i4, bArr);
        imgRaw.transparency = iArr;
        return imgRaw;
    }

    public static Image getInstance(PdfTemplate pdfTemplate) throws BadElementException {
        return new ImgTemplate(pdfTemplate);
    }

    public PdfIndirectReference getDirectReference() {
        return this.directReference;
    }

    public void setDirectReference(PdfIndirectReference pdfIndirectReference) {
        this.directReference = pdfIndirectReference;
    }

    public static Image getInstance(PRIndirectReference pRIndirectReference) throws BadElementException {
        Image image;
        PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObjectRelease(pRIndirectReference);
        int iIntValue = ((PdfNumber) PdfReader.getPdfObjectRelease(pdfDictionary.get(PdfName.WIDTH))).intValue();
        int iIntValue2 = ((PdfNumber) PdfReader.getPdfObjectRelease(pdfDictionary.get(PdfName.HEIGHT))).intValue();
        PdfObject pdfObject = pdfDictionary.get(PdfName.SMASK);
        if (pdfObject != null && pdfObject.isIndirect()) {
            image = getInstance((PRIndirectReference) pdfObject);
        } else {
            PdfObject pdfObject2 = pdfDictionary.get(PdfName.MASK);
            image = (pdfObject2 != null && pdfObject2.isIndirect() && (PdfReader.getPdfObjectRelease(pdfObject2) instanceof PdfDictionary)) ? getInstance((PRIndirectReference) pdfObject2) : null;
        }
        ImgRaw imgRaw = new ImgRaw(iIntValue, iIntValue2, 1, 1, null);
        imgRaw.imageMask = image;
        ((Image) imgRaw).directReference = pRIndirectReference;
        return imgRaw;
    }

    protected Image(Image image) {
        super(image);
        this.bpc = 1;
        this.template = new PdfTemplate[1];
        this.absoluteX = Float.NaN;
        this.absoluteY = Float.NaN;
        this.compressionLevel = -1;
        this.mySerialId = getSerialId();
        this.role = PdfName.FIGURE;
        this.accessibleAttributes = null;
        this.f190id = null;
        this.indentationLeft = 0.0f;
        this.indentationRight = 0.0f;
        this.widthPercentage = 100.0f;
        this.scaleToFitHeight = true;
        this.annotation = null;
        this.originalType = 0;
        this.deflated = false;
        this.dpiX = 0;
        this.dpiY = 0;
        this.XYRatio = 0.0f;
        this.colorspace = -1;
        this.colortransform = 1;
        this.invert = false;
        this.profile = null;
        this.additional = null;
        this.mask = false;
        this.type = image.type;
        this.url = image.url;
        this.rawData = image.rawData;
        this.bpc = image.bpc;
        this.template = image.template;
        this.alignment = image.alignment;
        this.alt = image.alt;
        this.absoluteX = image.absoluteX;
        this.absoluteY = image.absoluteY;
        this.plainWidth = image.plainWidth;
        this.plainHeight = image.plainHeight;
        this.scaledWidth = image.scaledWidth;
        this.scaledHeight = image.scaledHeight;
        this.mySerialId = image.mySerialId;
        this.directReference = image.directReference;
        this.rotationRadians = image.rotationRadians;
        this.initialRotation = image.initialRotation;
        this.indentationLeft = image.indentationLeft;
        this.indentationRight = image.indentationRight;
        this.spacingBefore = image.spacingBefore;
        this.spacingAfter = image.spacingAfter;
        this.widthPercentage = image.widthPercentage;
        this.scaleToFitLineWhenOverflow = image.scaleToFitLineWhenOverflow;
        this.scaleToFitHeight = image.scaleToFitHeight;
        this.annotation = image.annotation;
        this.layer = image.layer;
        this.interpolation = image.interpolation;
        this.originalType = image.originalType;
        this.originalData = image.originalData;
        this.deflated = image.deflated;
        this.dpiX = image.dpiX;
        this.dpiY = image.dpiY;
        this.XYRatio = image.XYRatio;
        this.colorspace = image.colorspace;
        this.invert = image.invert;
        this.profile = image.profile;
        this.additional = image.additional;
        this.mask = image.mask;
        this.imageMask = image.imageMask;
        this.smask = image.smask;
        this.transparency = image.transparency;
        this.role = image.role;
        if (image.accessibleAttributes != null) {
            this.accessibleAttributes = new HashMap<>(image.accessibleAttributes);
        }
        setId(image.getId());
    }

    public static Image getInstance(Image image) {
        if (image == null) {
            return null;
        }
        try {
            return (Image) image.getClass().getDeclaredConstructor(Image.class).newInstance(image);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    @Override // com.itextpdf.text.Rectangle, com.itextpdf.text.Element
    public int type() {
        return this.type;
    }

    public boolean isJpeg() {
        return this.type == 32;
    }

    public boolean isImgRaw() {
        return this.type == 34;
    }

    public boolean isImgTemplate() {
        return this.type == 35;
    }

    public URL getUrl() {
        return this.url;
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public byte[] getRawData() {
        return this.rawData;
    }

    public int getBpc() {
        return this.bpc;
    }

    public PdfTemplate getTemplateData() {
        return this.template[0];
    }

    public void setTemplateData(PdfTemplate pdfTemplate) {
        this.template[0] = pdfTemplate;
    }

    public int getAlignment() {
        return this.alignment;
    }

    public void setAlignment(int i) {
        this.alignment = i;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAlternateDescription
    public String getAlt() {
        return this.alt;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAlternateDescription
    public void setAlt(String str) {
        this.alt = str;
        setAccessibleAttribute(PdfName.ALT, new PdfString(str));
    }

    public void setAbsolutePosition(float f, float f2) {
        this.absoluteX = f;
        this.absoluteY = f2;
    }

    public boolean hasAbsoluteX() {
        return !Float.isNaN(this.absoluteX);
    }

    public float getAbsoluteX() {
        return this.absoluteX;
    }

    public boolean hasAbsoluteY() {
        return !Float.isNaN(this.absoluteY);
    }

    public float getAbsoluteY() {
        return this.absoluteY;
    }

    public float getScaledWidth() {
        return this.scaledWidth;
    }

    public float getScaledHeight() {
        return this.scaledHeight;
    }

    public float getPlainWidth() {
        return this.plainWidth;
    }

    public float getPlainHeight() {
        return this.plainHeight;
    }

    public void scaleAbsolute(Rectangle rectangle) {
        scaleAbsolute(rectangle.getWidth(), rectangle.getHeight());
    }

    public void scaleAbsolute(float f, float f2) {
        this.plainWidth = f;
        this.plainHeight = f2;
        float[] fArrMatrix = matrix();
        this.scaledWidth = fArrMatrix[6] - fArrMatrix[4];
        this.scaledHeight = fArrMatrix[7] - fArrMatrix[5];
        setWidthPercentage(0.0f);
    }

    public void scaleAbsoluteWidth(float f) {
        this.plainWidth = f;
        float[] fArrMatrix = matrix();
        this.scaledWidth = fArrMatrix[6] - fArrMatrix[4];
        this.scaledHeight = fArrMatrix[7] - fArrMatrix[5];
        setWidthPercentage(0.0f);
    }

    public void scaleAbsoluteHeight(float f) {
        this.plainHeight = f;
        float[] fArrMatrix = matrix();
        this.scaledWidth = fArrMatrix[6] - fArrMatrix[4];
        this.scaledHeight = fArrMatrix[7] - fArrMatrix[5];
        setWidthPercentage(0.0f);
    }

    public void scalePercent(float f) {
        scalePercent(f, f);
    }

    public void scalePercent(float f, float f2) {
        this.plainWidth = (getWidth() * f) / 100.0f;
        this.plainHeight = (getHeight() * f2) / 100.0f;
        float[] fArrMatrix = matrix();
        this.scaledWidth = fArrMatrix[6] - fArrMatrix[4];
        this.scaledHeight = fArrMatrix[7] - fArrMatrix[5];
        setWidthPercentage(0.0f);
    }

    public void scaleToFit(Rectangle rectangle) {
        scaleToFit(rectangle.getWidth(), rectangle.getHeight());
    }

    public void scaleToFit(float f, float f2) {
        scalePercent(100.0f);
        float scaledWidth = (f * 100.0f) / getScaledWidth();
        float scaledHeight = (f2 * 100.0f) / getScaledHeight();
        if (scaledWidth >= scaledHeight) {
            scaledWidth = scaledHeight;
        }
        scalePercent(scaledWidth);
        setWidthPercentage(0.0f);
    }

    public float[] matrix() {
        return matrix(1.0f);
    }

    public float[] matrix(float f) {
        float[] fArr = new float[8];
        float fCos = (float) Math.cos(this.rotationRadians);
        float fSin = (float) Math.sin(this.rotationRadians);
        float f2 = this.plainWidth;
        fArr[0] = f2 * fCos * f;
        fArr[1] = f2 * fSin * f;
        float f3 = this.plainHeight;
        fArr[2] = (-f3) * fSin * f;
        fArr[3] = f3 * fCos * f;
        float f4 = this.rotationRadians;
        if (f4 < 1.5707963267948966d) {
            fArr[4] = fArr[2];
            fArr[5] = 0.0f;
            fArr[6] = fArr[0];
            fArr[7] = fArr[1] + fArr[3];
        } else if (f4 < 3.141592653589793d) {
            fArr[4] = fArr[0] + fArr[2];
            fArr[5] = fArr[3];
            fArr[6] = 0.0f;
            fArr[7] = fArr[1];
        } else if (f4 < 4.71238898038469d) {
            fArr[4] = fArr[0];
            fArr[5] = fArr[1] + fArr[3];
            fArr[6] = fArr[2];
            fArr[7] = 0.0f;
        } else {
            fArr[4] = 0.0f;
            fArr[5] = fArr[1];
            fArr[6] = fArr[0] + fArr[2];
            fArr[7] = fArr[3];
        }
        return fArr;
    }

    protected static synchronized Long getSerialId() {
        long j;
        j = serialId + 1;
        serialId = j;
        return Long.valueOf(j);
    }

    public Long getMySerialId() {
        return this.mySerialId;
    }

    public float getImageRotation() {
        float f = (float) (((double) (this.rotationRadians - this.initialRotation)) % 6.283185307179586d);
        return f < 0.0f ? (float) (((double) f) + 6.283185307179586d) : f;
    }

    public void setRotation(float f) {
        float f2 = (float) (((double) (f + this.initialRotation)) % 6.283185307179586d);
        this.rotationRadians = f2;
        if (f2 < 0.0f) {
            this.rotationRadians = (float) (((double) f2) + 6.283185307179586d);
        }
        float[] fArrMatrix = matrix();
        this.scaledWidth = fArrMatrix[6] - fArrMatrix[4];
        this.scaledHeight = fArrMatrix[7] - fArrMatrix[5];
    }

    public void setRotationDegrees(float f) {
        setRotation((f / 180.0f) * ((float) 3.141592653589793d));
    }

    public float getInitialRotation() {
        return this.initialRotation;
    }

    public void setInitialRotation(float f) {
        float f2 = this.rotationRadians - this.initialRotation;
        this.initialRotation = f;
        setRotation(f2);
    }

    @Override // com.itextpdf.text.api.Indentable
    public float getIndentationLeft() {
        return this.indentationLeft;
    }

    @Override // com.itextpdf.text.api.Indentable
    public void setIndentationLeft(float f) {
        this.indentationLeft = f;
    }

    @Override // com.itextpdf.text.api.Indentable
    public float getIndentationRight() {
        return this.indentationRight;
    }

    @Override // com.itextpdf.text.api.Indentable
    public void setIndentationRight(float f) {
        this.indentationRight = f;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public float getSpacingBefore() {
        return this.spacingBefore;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public void setSpacingBefore(float f) {
        this.spacingBefore = f;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public float getSpacingAfter() {
        return this.spacingAfter;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public void setSpacingAfter(float f) {
        this.spacingAfter = f;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public float getPaddingTop() {
        return this.paddingTop;
    }

    @Override // com.itextpdf.text.api.Spaceable
    public void setPaddingTop(float f) {
        this.paddingTop = f;
    }

    public float getWidthPercentage() {
        return this.widthPercentage;
    }

    public void setWidthPercentage(float f) {
        this.widthPercentage = f;
    }

    public boolean isScaleToFitLineWhenOverflow() {
        return this.scaleToFitLineWhenOverflow;
    }

    public void setScaleToFitLineWhenOverflow(boolean z) {
        this.scaleToFitLineWhenOverflow = z;
    }

    public boolean isScaleToFitHeight() {
        return this.scaleToFitHeight;
    }

    public void setScaleToFitHeight(boolean z) {
        this.scaleToFitHeight = z;
    }

    public void setAnnotation(Annotation annotation) {
        this.annotation = annotation;
    }

    public Annotation getAnnotation() {
        return this.annotation;
    }

    public PdfOCG getLayer() {
        return this.layer;
    }

    public void setLayer(PdfOCG pdfOCG) {
        this.layer = pdfOCG;
    }

    public boolean isInterpolation() {
        return this.interpolation;
    }

    public void setInterpolation(boolean z) {
        this.interpolation = z;
    }

    public int getOriginalType() {
        return this.originalType;
    }

    public void setOriginalType(int i) {
        this.originalType = i;
    }

    public byte[] getOriginalData() {
        return this.originalData;
    }

    public void setOriginalData(byte[] bArr) {
        this.originalData = bArr;
    }

    public boolean isDeflated() {
        return this.deflated;
    }

    public void setDeflated(boolean z) {
        this.deflated = z;
    }

    public int getDpiX() {
        return this.dpiX;
    }

    public int getDpiY() {
        return this.dpiY;
    }

    public void setDpi(int i, int i2) {
        this.dpiX = i;
        this.dpiY = i2;
    }

    public float getXYRatio() {
        return this.XYRatio;
    }

    public void setXYRatio(float f) {
        this.XYRatio = f;
    }

    public int getColorspace() {
        return this.colorspace;
    }

    public void setColorTransform(int i) {
        this.colortransform = i;
    }

    public int getColorTransform() {
        return this.colortransform;
    }

    public boolean isInverted() {
        return this.invert;
    }

    public void setInverted(boolean z) {
        this.invert = z;
    }

    public void tagICC(ICC_Profile iCC_Profile) {
        this.profile = iCC_Profile;
    }

    public boolean hasICCProfile() {
        return this.profile != null;
    }

    public ICC_Profile getICCProfile() {
        return this.profile;
    }

    public PdfDictionary getAdditional() {
        return this.additional;
    }

    public void setAdditional(PdfDictionary pdfDictionary) {
        this.additional = pdfDictionary;
    }

    public void simplifyColorspace() {
        PdfArray asArray;
        PdfArray asArray2;
        PdfDictionary pdfDictionary = this.additional;
        if (pdfDictionary == null || (asArray = pdfDictionary.getAsArray(PdfName.COLORSPACE)) == null) {
            return;
        }
        PdfObject pdfObjectSimplifyColorspace = simplifyColorspace(asArray);
        if (pdfObjectSimplifyColorspace.isName()) {
            asArray = pdfObjectSimplifyColorspace;
        } else if (PdfName.INDEXED.equals(asArray.getAsName(0)) && asArray.size() >= 2 && (asArray2 = asArray.getAsArray(1)) != null) {
            asArray.set(1, simplifyColorspace(asArray2));
        }
        this.additional.put(PdfName.COLORSPACE, asArray);
    }

    private PdfObject simplifyColorspace(PdfArray pdfArray) {
        if (pdfArray == null) {
            return pdfArray;
        }
        PdfName asName = pdfArray.getAsName(0);
        if (PdfName.CALGRAY.equals(asName)) {
            return PdfName.DEVICEGRAY;
        }
        return PdfName.CALRGB.equals(asName) ? PdfName.DEVICERGB : pdfArray;
    }

    public boolean isMask() {
        return this.mask;
    }

    public void makeMask() throws DocumentException {
        if (!isMaskCandidate()) {
            throw new DocumentException(MessageLocalization.getComposedMessage("this.image.can.not.be.an.image.mask", new Object[0]));
        }
        this.mask = true;
    }

    public boolean isMaskCandidate() {
        return (this.type == 34 && this.bpc > 255) || this.colorspace == 1;
    }

    public Image getImageMask() {
        return this.imageMask;
    }

    public void setImageMask(Image image) throws DocumentException {
        boolean z = false;
        if (this.mask) {
            throw new DocumentException(MessageLocalization.getComposedMessage("an.image.mask.cannot.contain.another.image.mask", new Object[0]));
        }
        if (!image.mask) {
            throw new DocumentException(MessageLocalization.getComposedMessage("the.image.mask.is.not.a.mask.did.you.do.makemask", new Object[0]));
        }
        this.imageMask = image;
        int i = image.bpc;
        if (i > 1 && i <= 8) {
            z = true;
        }
        this.smask = z;
    }

    public boolean isSmask() {
        return this.smask;
    }

    public void setSmask(boolean z) {
        this.smask = z;
    }

    public int[] getTransparency() {
        return this.transparency;
    }

    public void setTransparency(int[] iArr) {
        this.transparency = iArr;
    }

    public int getCompressionLevel() {
        return this.compressionLevel;
    }

    public void setCompressionLevel(int i) {
        if (i < 0 || i > 9) {
            this.compressionLevel = -1;
        } else {
            this.compressionLevel = i;
        }
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap<PdfName, PdfObject> map = this.accessibleAttributes;
        if (map != null) {
            return map.get(pdfName);
        }
        return null;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.accessibleAttributes == null) {
            this.accessibleAttributes = new HashMap<>();
        }
        this.accessibleAttributes.put(pdfName, pdfObject);
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public HashMap<PdfName, PdfObject> getAccessibleAttributes() {
        return this.accessibleAttributes;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public PdfName getRole() {
        return this.role;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setRole(PdfName pdfName) {
        this.role = pdfName;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public AccessibleElementId getId() {
        if (this.f190id == null) {
            this.f190id = new AccessibleElementId();
        }
        return this.f190id;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setId(AccessibleElementId accessibleElementId) {
        this.f190id = accessibleElementId;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public static Image getInstance(java.awt.Image image, Color color, boolean z) throws BadElementException, IOException {
        boolean z2;
        int red;
        int green;
        int blue;
        int i;
        int[] iArr;
        byte[] bArr;
        int i2;
        Image image2;
        int i3;
        int[] iArr2;
        if (image instanceof BufferedImage) {
            BufferedImage bufferedImage = (BufferedImage) image;
            if (bufferedImage.getType() == 12 && bufferedImage.getColorModel().getPixelSize() == 1) {
                z2 = true;
            } else {
                z2 = z;
            }
        } else {
            z2 = z;
        }
        PixelGrabber pixelGrabber = new PixelGrabber(image, 0, 0, -1, -1, true);
        int i4 = 0;
        try {
            pixelGrabber.grabPixels();
            if ((pixelGrabber.getStatus() & 128) != 0) {
                throw new IOException(MessageLocalization.getComposedMessage("java.awt.image.fetch.aborted.or.errored", new Object[0]));
            }
            int width = pixelGrabber.getWidth();
            int height = pixelGrabber.getHeight();
            int[] iArr3 = (int[]) pixelGrabber.getPixels();
            char c = 2;
            int i5 = AdaptiveScaleView._MIN_WIDTH;
            if (z2) {
                byte[] bArr2 = new byte[((width / 8) + ((width & 7) != 0 ? 1 : 0)) * height];
                int i6 = height * width;
                boolean z3 = color == null || (color.getRed() + color.getGreen()) + color.getBlue() >= 384;
                if (color != null) {
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = 0;
                    int i10 = 128;
                    for (int i11 = 0; i11 < i6; i11++) {
                        if (((iArr3[i11] >> 24) & 255) >= 250 ? (iArr3[i11] & 2184) != 0 : z3) {
                            i7 |= i10;
                        }
                        int i12 = i10 >> 1;
                        if (i12 == 0 || i8 + 1 >= width) {
                            bArr2[i9] = (byte) i7;
                            i7 = 0;
                            i9++;
                            i10 = 128;
                        } else {
                            i10 = i12;
                        }
                        i8++;
                        if (i8 >= width) {
                            i8 = 0;
                        }
                    }
                    iArr2 = null;
                } else {
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    int[] iArr4 = null;
                    int i16 = 128;
                    for (int i17 = 0; i17 < i6; i17++) {
                        if (iArr4 == null && ((iArr3[i17] >> 24) & 255) == 0) {
                            iArr4 = new int[2];
                            int i18 = (iArr3[i17] & 2184) != 0 ? 255 : 0;
                            iArr4[1] = i18;
                            iArr4[0] = i18;
                        }
                        if ((iArr3[i17] & 2184) != 0) {
                            i15 |= i16;
                        }
                        i16 >>= 1;
                        if (i16 == 0 || i14 + 1 >= width) {
                            bArr2[i13] = (byte) i15;
                            i15 = 0;
                            i13++;
                            i16 = 128;
                        }
                        i14++;
                        if (i14 >= width) {
                            i14 = 0;
                        }
                    }
                    iArr2 = iArr4;
                }
                return getInstance(width, height, 1, 1, bArr2, iArr2);
            }
            int i19 = width * height;
            byte[] bArr3 = new byte[i19 * 3];
            if (color != null) {
                red = color.getRed();
                green = color.getGreen();
                blue = color.getBlue();
            } else {
                red = 255;
                green = 255;
                blue = 255;
            }
            int i20 = 8;
            if (color == null) {
                byte[] bArr4 = new byte[i19];
                int i21 = 0;
                boolean z4 = false;
                int i22 = 0;
                int i23 = 0;
                int[] iArr5 = null;
                while (i21 < i19) {
                    byte b = (byte) ((iArr3[i21] >> 24) & 255);
                    bArr4[i21] = b;
                    if (!z4) {
                        if (b != 0 && b != -1) {
                            z4 = true;
                        } else if (iArr5 == null) {
                            if (b == 0) {
                                i22 = iArr3[i21] & ViewCompat.MEASURED_SIZE_MASK;
                                iArr5 = new int[6];
                                int i24 = (i22 >> 16) & 255;
                                iArr5[1] = i24;
                                iArr5[0] = i24;
                                int i25 = (i22 >> 8) & 255;
                                iArr5[3] = i25;
                                iArr5[c] = i25;
                                int i26 = i22 & 255;
                                iArr5[5] = i26;
                                iArr5[4] = i26;
                            }
                        } else if ((iArr3[i21] & ViewCompat.MEASURED_SIZE_MASK) != i22) {
                            z4 = true;
                        }
                    }
                    int i27 = i23 + 1;
                    bArr3[i23] = (byte) ((iArr3[i21] >> 16) & 255);
                    int i28 = i27 + 1;
                    bArr3[i27] = (byte) ((iArr3[i21] >> 8) & 255);
                    bArr3[i28] = (byte) (iArr3[i21] & 255);
                    i21++;
                    i20 = 8;
                    i23 = i28 + 1;
                    c = 2;
                }
                i = i20;
                if (z4) {
                    bArr = bArr4;
                    iArr = null;
                } else {
                    iArr = iArr5;
                }
                i2 = i;
                image2 = getInstance(width, height, 3, 8, bArr3, iArr);
                if (bArr != null) {
                    Image image3 = getInstance(width, height, 1, i2, bArr);
                    try {
                        image3.makeMask();
                        image2.setImageMask(image3);
                    } catch (DocumentException e) {
                        throw new ExceptionConverter(e);
                    }
                }
                return image2;
            }
            int i29 = 0;
            while (i4 < i19) {
                if (((iArr3[i4] >> 24) & 255) < i5) {
                    int i30 = i29 + 1;
                    bArr3[i29] = (byte) red;
                    int i31 = i30 + 1;
                    bArr3[i30] = (byte) green;
                    i3 = i31 + 1;
                    bArr3[i31] = (byte) blue;
                } else {
                    int i32 = i29 + 1;
                    bArr3[i29] = (byte) ((iArr3[i4] >> 16) & 255);
                    int i33 = i32 + 1;
                    bArr3[i32] = (byte) ((iArr3[i4] >> 8) & 255);
                    i3 = i33 + 1;
                    bArr3[i33] = (byte) (iArr3[i4] & 255);
                }
                i29 = i3;
                i4++;
                i5 = AdaptiveScaleView._MIN_WIDTH;
            }
            i = 8;
            iArr = null;
            bArr = null;
            i2 = i;
            image2 = getInstance(width, height, 3, 8, bArr3, iArr);
            if (bArr != null) {
                Image image4 = getInstance(width, height, 1, i2, bArr);
                image4.makeMask();
                image2.setImageMask(image4);
            }
            return image2;
        } catch (InterruptedException unused) {
            throw new IOException(MessageLocalization.getComposedMessage("java.awt.image.interrupted.waiting.for.pixels", new Object[0]));
        }
    }

    public static Image getInstance(java.awt.Image image, Color color) throws BadElementException, IOException {
        return getInstance(image, color, false);
    }

    public static Image getInstance(PdfWriter pdfWriter, java.awt.Image image, float f) throws BadElementException, IOException {
        return getInstance(new PdfContentByte(pdfWriter), image, f);
    }

    public static Image getInstance(PdfContentByte pdfContentByte, java.awt.Image image, float f) throws BadElementException, IOException {
        PixelGrabber pixelGrabber = new PixelGrabber(image, 0, 0, -1, -1, true);
        try {
            pixelGrabber.grabPixels();
            if ((pixelGrabber.getStatus() & 128) != 0) {
                throw new IOException(MessageLocalization.getComposedMessage("java.awt.image.fetch.aborted.or.errored", new Object[0]));
            }
            float width = pixelGrabber.getWidth();
            float height = pixelGrabber.getHeight();
            PdfTemplate pdfTemplateCreateTemplate = pdfContentByte.createTemplate(width, height);
            PdfGraphics2D pdfGraphics2D = new PdfGraphics2D(pdfTemplateCreateTemplate, width, height, null, false, true, f);
            pdfGraphics2D.drawImage(image, 0, 0, (ImageObserver) null);
            pdfGraphics2D.dispose();
            return getInstance(pdfTemplateCreateTemplate);
        } catch (InterruptedException unused) {
            throw new IOException(MessageLocalization.getComposedMessage("java.awt.image.interrupted.waiting.for.pixels", new Object[0]));
        }
    }
}
