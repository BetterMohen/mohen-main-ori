package com.itextpdf.text.pdf;

import com.itextpdf.text.DocWriter;
import com.itextpdf.text.Document;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.exceptions.BadPasswordException;
import com.itextpdf.text.exceptions.InvalidPdfException;
import com.itextpdf.text.exceptions.UnsupportedPdfException;
import com.itextpdf.text.log.Counter;
import com.itextpdf.text.log.CounterFactory;
import com.itextpdf.text.log.Level;
import com.itextpdf.text.log.Logger;
import com.itextpdf.text.log.LoggerFactory;
import com.itextpdf.text.p006io.RandomAccessSource;
import com.itextpdf.text.p006io.RandomAccessSourceFactory;
import com.itextpdf.text.p006io.WindowRandomAccessSource;
import com.itextpdf.text.pdf.interfaces.PdfViewerPreferences;
import com.itextpdf.text.pdf.internal.PdfViewerPreferencesImp;
import com.itextpdf.text.pdf.security.ExternalDecryptionProcess;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.Key;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.zip.InflaterInputStream;
import kotlin.UByte;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.CMSEnvelopedData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.RecipientInformation;

/* JADX INFO: loaded from: classes.dex */
public class PdfReader implements PdfViewerPreferences {
    public static boolean debugmode = false;
    public static boolean unethicalreading = false;
    protected PRAcroForm acroForm;
    protected boolean acroFormParsed;
    private boolean appendable;
    protected PdfDictionary catalog;
    protected Certificate certificate;
    protected Key certificateKey;
    protected String certificateKeyProvider;
    protected boolean consolidateNamedDestinations;
    private PRIndirectReference cryptoRef;
    protected PdfEncryption decrypt;
    protected boolean encrypted;
    private boolean encryptionError;
    protected long eofPos;
    protected ExternalDecryptionProcess externalDecryptionProcess;
    private long fileLength;
    protected int freeXref;
    private boolean hybridXref;
    protected long lastXref;
    private int lastXrefPartial;
    protected boolean newXrefType;
    private int objGen;
    private int objNum;
    protected HashMap<Integer, IntHashtable> objStmMark;
    protected LongHashtable objStmToOffset;
    private boolean ownerPasswordUsed;
    protected long pValue;
    protected PageRefs pageRefs;
    private boolean partial;
    protected byte[] password;
    protected char pdfVersion;
    protected int rValue;
    private int readDepth;
    protected boolean rebuilt;
    protected boolean remoteToLocalNamedDestinations;
    PdfDictionary rootPages;
    protected boolean sharedStreams;
    protected ArrayList<PdfString> strings;
    protected boolean tampered;
    protected PRTokeniser tokens;
    protected PdfDictionary trailer;
    private final PdfViewerPreferencesImp viewerPreferences;
    protected long[] xref;
    protected ArrayList<PdfObject> xrefObj;
    private static final Logger LOGGER = LoggerFactory.getLogger((Class<?>) PdfReader.class);
    static final PdfName[] pageInhCandidates = {PdfName.MEDIABOX, PdfName.ROTATE, PdfName.RESOURCES, PdfName.CROPBOX};
    static final byte[] endstream = PdfEncodings.convertToBytes("endstream", (String) null);
    static final byte[] endobj = PdfEncodings.convertToBytes("endobj", (String) null);
    protected static Counter COUNTER = CounterFactory.getCounter(PdfReader.class);

    protected Counter getCounter() {
        return COUNTER;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    private PdfReader(RandomAccessSource randomAccessSource, boolean z, byte[] bArr, Certificate certificate, Key key, String str, ExternalDecryptionProcess externalDecryptionProcess, boolean z2) throws CMSException, IOException {
        this.acroForm = null;
        this.acroFormParsed = false;
        this.encrypted = false;
        this.rebuilt = false;
        this.tampered = false;
        this.password = null;
        this.certificateKey = null;
        this.certificate = null;
        this.certificateKeyProvider = null;
        this.externalDecryptionProcess = null;
        this.strings = new ArrayList<>();
        this.sharedStreams = true;
        this.consolidateNamedDestinations = false;
        this.remoteToLocalNamedDestinations = false;
        this.lastXrefPartial = -1;
        this.viewerPreferences = new PdfViewerPreferencesImp();
        this.readDepth = 0;
        this.certificate = certificate;
        this.certificateKey = key;
        this.certificateKeyProvider = str;
        this.externalDecryptionProcess = externalDecryptionProcess;
        this.password = bArr;
        this.partial = z;
        try {
            this.tokens = getOffsetTokeniser(randomAccessSource);
            if (z) {
                readPdfPartial();
            } else {
                readPdf();
            }
            getCounter().read(this.fileLength);
        } catch (IOException e) {
            if (z2) {
                randomAccessSource.close();
            }
            throw e;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PdfReader(String str) throws IOException {
        this(str, (byte[]) null);
    }

    public PdfReader(String str, byte[] bArr) throws IOException {
        this(str, bArr, false);
    }

    public PdfReader(String str, byte[] bArr, boolean z) throws IOException {
        this(new RandomAccessSourceFactory().setForceRead(false).setUsePlainRandomAccess(Document.plainRandomAccess).createBestSource(str), z, bArr, null, null, null, null, true);
    }

    public PdfReader(byte[] bArr) throws IOException {
        this(bArr, (byte[]) null);
    }

    public PdfReader(byte[] bArr, byte[] bArr2) throws IOException {
        this(new RandomAccessSourceFactory().createSource(bArr), false, bArr2, null, null, null, null, true);
    }

    public PdfReader(String str, Certificate certificate, Key key, String str2) throws IOException {
        this(new RandomAccessSourceFactory().setForceRead(false).setUsePlainRandomAccess(Document.plainRandomAccess).createBestSource(str), false, null, certificate, key, str2, null, true);
    }

    public PdfReader(String str, Certificate certificate, ExternalDecryptionProcess externalDecryptionProcess) throws IOException {
        this(new RandomAccessSourceFactory().setForceRead(false).setUsePlainRandomAccess(Document.plainRandomAccess).createBestSource(str), false, null, certificate, null, null, externalDecryptionProcess, true);
    }

    public PdfReader(byte[] bArr, Certificate certificate, ExternalDecryptionProcess externalDecryptionProcess) throws IOException {
        this(new RandomAccessSourceFactory().setForceRead(false).setUsePlainRandomAccess(Document.plainRandomAccess).createSource(bArr), false, null, certificate, null, null, externalDecryptionProcess, true);
    }

    public PdfReader(InputStream inputStream, Certificate certificate, ExternalDecryptionProcess externalDecryptionProcess) throws IOException {
        this(new RandomAccessSourceFactory().setForceRead(false).setUsePlainRandomAccess(Document.plainRandomAccess).createSource(inputStream), false, null, certificate, null, null, externalDecryptionProcess, true);
    }

    public PdfReader(URL url) throws IOException {
        this(url, (byte[]) null);
    }

    public PdfReader(URL url, byte[] bArr) throws IOException {
        this(new RandomAccessSourceFactory().createSource(url), false, bArr, null, null, null, null, true);
    }

    public PdfReader(InputStream inputStream, byte[] bArr) throws IOException {
        this(new RandomAccessSourceFactory().createSource(inputStream), false, bArr, null, null, null, null, false);
    }

    public PdfReader(InputStream inputStream) throws IOException {
        this(inputStream, (byte[]) null);
    }

    public PdfReader(RandomAccessFileOrArray randomAccessFileOrArray, byte[] bArr) throws IOException {
        this(randomAccessFileOrArray, bArr, true);
    }

    public PdfReader(RandomAccessFileOrArray randomAccessFileOrArray, byte[] bArr, boolean z) throws IOException {
        this(randomAccessFileOrArray.getByteSource(), z, bArr, null, null, null, null, false);
    }

    public PdfReader(PdfReader pdfReader) {
        this.acroForm = null;
        this.acroFormParsed = false;
        this.encrypted = false;
        this.rebuilt = false;
        this.tampered = false;
        this.password = null;
        this.certificateKey = null;
        this.certificate = null;
        this.certificateKeyProvider = null;
        this.externalDecryptionProcess = null;
        this.strings = new ArrayList<>();
        this.sharedStreams = true;
        this.consolidateNamedDestinations = false;
        this.remoteToLocalNamedDestinations = false;
        this.lastXrefPartial = -1;
        this.viewerPreferences = new PdfViewerPreferencesImp();
        this.readDepth = 0;
        this.appendable = pdfReader.appendable;
        this.consolidateNamedDestinations = pdfReader.consolidateNamedDestinations;
        this.encrypted = pdfReader.encrypted;
        this.rebuilt = pdfReader.rebuilt;
        this.sharedStreams = pdfReader.sharedStreams;
        this.tampered = pdfReader.tampered;
        this.password = pdfReader.password;
        this.pdfVersion = pdfReader.pdfVersion;
        this.eofPos = pdfReader.eofPos;
        this.freeXref = pdfReader.freeXref;
        this.lastXref = pdfReader.lastXref;
        this.newXrefType = pdfReader.newXrefType;
        this.tokens = new PRTokeniser(pdfReader.tokens.getSafeFile());
        if (pdfReader.decrypt != null) {
            this.decrypt = new PdfEncryption(pdfReader.decrypt);
        }
        this.pValue = pdfReader.pValue;
        this.rValue = pdfReader.rValue;
        this.xrefObj = new ArrayList<>(pdfReader.xrefObj);
        for (int i = 0; i < pdfReader.xrefObj.size(); i++) {
            this.xrefObj.set(i, duplicatePdfObject(pdfReader.xrefObj.get(i), this));
        }
        this.pageRefs = new PageRefs(pdfReader.pageRefs, this);
        PdfDictionary pdfDictionary = (PdfDictionary) duplicatePdfObject(pdfReader.trailer, this);
        this.trailer = pdfDictionary;
        PdfDictionary asDict = pdfDictionary.getAsDict(PdfName.ROOT);
        this.catalog = asDict;
        this.rootPages = asDict.getAsDict(PdfName.PAGES);
        this.fileLength = pdfReader.fileLength;
        this.partial = pdfReader.partial;
        this.hybridXref = pdfReader.hybridXref;
        this.objStmToOffset = pdfReader.objStmToOffset;
        this.xref = pdfReader.xref;
        this.cryptoRef = (PRIndirectReference) duplicatePdfObject(pdfReader.cryptoRef, this);
        this.ownerPasswordUsed = pdfReader.ownerPasswordUsed;
    }

    private static PRTokeniser getOffsetTokeniser(RandomAccessSource randomAccessSource) throws IOException {
        PRTokeniser pRTokeniser = new PRTokeniser(new RandomAccessFileOrArray(randomAccessSource));
        int headerOffset = pRTokeniser.getHeaderOffset();
        return headerOffset != 0 ? new PRTokeniser(new RandomAccessFileOrArray(new WindowRandomAccessSource(randomAccessSource, headerOffset))) : pRTokeniser;
    }

    public RandomAccessFileOrArray getSafeFile() {
        return this.tokens.getSafeFile();
    }

    protected PdfReaderInstance getPdfReaderInstance(PdfWriter pdfWriter) {
        return new PdfReaderInstance(this, pdfWriter);
    }

    public int getNumberOfPages() {
        return this.pageRefs.size();
    }

    public PdfDictionary getCatalog() {
        return this.catalog;
    }

    public PRAcroForm getAcroForm() {
        if (!this.acroFormParsed) {
            this.acroFormParsed = true;
            PdfObject pdfObject = this.catalog.get(PdfName.ACROFORM);
            if (pdfObject != null) {
                try {
                    PRAcroForm pRAcroForm = new PRAcroForm(this);
                    this.acroForm = pRAcroForm;
                    pRAcroForm.readAcroForm((PdfDictionary) getPdfObject(pdfObject));
                } catch (Exception unused) {
                    this.acroForm = null;
                }
            }
        }
        return this.acroForm;
    }

    public int getPageRotation(int i) {
        return getPageRotation(this.pageRefs.getPageNRelease(i));
    }

    int getPageRotation(PdfDictionary pdfDictionary) {
        PdfNumber asNumber = pdfDictionary.getAsNumber(PdfName.ROTATE);
        if (asNumber == null) {
            return 0;
        }
        int iIntValue = asNumber.intValue() % 360;
        return iIntValue < 0 ? iIntValue + 360 : iIntValue;
    }

    public Rectangle getPageSizeWithRotation(int i) {
        return getPageSizeWithRotation(this.pageRefs.getPageNRelease(i));
    }

    public Rectangle getPageSizeWithRotation(PdfDictionary pdfDictionary) {
        Rectangle pageSize = getPageSize(pdfDictionary);
        for (int pageRotation = getPageRotation(pdfDictionary); pageRotation > 0; pageRotation -= 90) {
            pageSize = pageSize.rotate();
        }
        return pageSize;
    }

    public Rectangle getPageSize(int i) {
        return getPageSize(this.pageRefs.getPageNRelease(i));
    }

    public Rectangle getPageSize(PdfDictionary pdfDictionary) {
        return getNormalizedRectangle(pdfDictionary.getAsArray(PdfName.MEDIABOX));
    }

    public Rectangle getCropBox(int i) {
        PdfDictionary pageNRelease = this.pageRefs.getPageNRelease(i);
        PdfArray pdfArray = (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.CROPBOX));
        if (pdfArray == null) {
            return getPageSize(pageNRelease);
        }
        return getNormalizedRectangle(pdfArray);
    }

    public Rectangle getBoxSize(int i, String str) {
        PdfArray pdfArray;
        PdfDictionary pageNRelease = this.pageRefs.getPageNRelease(i);
        if (str.equals("trim")) {
            pdfArray = (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.TRIMBOX));
        } else if (str.equals("art")) {
            pdfArray = (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.ARTBOX));
        } else if (str.equals("bleed")) {
            pdfArray = (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.BLEEDBOX));
        } else if (str.equals("crop")) {
            pdfArray = (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.CROPBOX));
        } else {
            pdfArray = str.equals("media") ? (PdfArray) getPdfObjectRelease(pageNRelease.get(PdfName.MEDIABOX)) : null;
        }
        if (pdfArray == null) {
            return null;
        }
        return getNormalizedRectangle(pdfArray);
    }

    public HashMap<String, String> getInfo() {
        HashMap<String, String> map = new HashMap<>();
        PdfDictionary asDict = this.trailer.getAsDict(PdfName.INFO);
        if (asDict == null) {
            return map;
        }
        for (PdfName pdfName : asDict.getKeys()) {
            PdfObject pdfObject = getPdfObject(asDict.get(pdfName));
            if (pdfObject != null) {
                String string = pdfObject.toString();
                int iType = pdfObject.type();
                if (iType == 3) {
                    string = ((PdfString) pdfObject).toUnicodeString();
                } else if (iType == 4) {
                    string = PdfName.decodeName(string);
                }
                map.put(PdfName.decodeName(pdfName.toString()), string);
            }
        }
        return map;
    }

    public static Rectangle getNormalizedRectangle(PdfArray pdfArray) {
        float fFloatValue = ((PdfNumber) getPdfObjectRelease(pdfArray.getPdfObject(0))).floatValue();
        float fFloatValue2 = ((PdfNumber) getPdfObjectRelease(pdfArray.getPdfObject(1))).floatValue();
        float fFloatValue3 = ((PdfNumber) getPdfObjectRelease(pdfArray.getPdfObject(2))).floatValue();
        float fFloatValue4 = ((PdfNumber) getPdfObjectRelease(pdfArray.getPdfObject(3))).floatValue();
        return new Rectangle(Math.min(fFloatValue, fFloatValue3), Math.min(fFloatValue2, fFloatValue4), Math.max(fFloatValue, fFloatValue3), Math.max(fFloatValue2, fFloatValue4));
    }

    public boolean isTagged() {
        PdfDictionary asDict = this.catalog.getAsDict(PdfName.MARKINFO);
        return (asDict == null || !PdfBoolean.PDFTRUE.equals(asDict.getAsBoolean(PdfName.MARKED)) || this.catalog.getAsDict(PdfName.STRUCTTREEROOT) == null) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    protected void readPdf() throws CMSException, IOException {
        this.fileLength = this.tokens.getFile().length();
        this.pdfVersion = this.tokens.checkPdfHeader();
        try {
            readXref();
        } catch (Exception e) {
            try {
                this.rebuilt = true;
                rebuildXref();
                this.lastXref = -1L;
            } catch (Exception e2) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("rebuild.failed.1.original.message.2", e2.getMessage(), e.getMessage()));
            }
        }
        try {
            readDocObj();
        } catch (Exception e3) {
            if (e3 instanceof BadPasswordException) {
                throw new BadPasswordException(e3.getMessage());
            }
            if (this.rebuilt || this.encryptionError) {
                throw new InvalidPdfException(e3.getMessage());
            }
            this.rebuilt = true;
            this.encrypted = false;
            try {
                rebuildXref();
                this.lastXref = -1L;
                readDocObj();
            } catch (Exception e4) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("rebuild.failed.1.original.message.2", e4.getMessage(), e3.getMessage()));
            }
        }
        this.strings.clear();
        readPages();
        removeUnusedObjects();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    protected void readPdfPartial() throws CMSException, IOException {
        this.fileLength = this.tokens.getFile().length();
        this.pdfVersion = this.tokens.checkPdfHeader();
        try {
            readXref();
        } catch (Exception e) {
            try {
                this.rebuilt = true;
                rebuildXref();
                this.lastXref = -1L;
            } catch (Exception e2) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("rebuild.failed.1.original.message.2", e2.getMessage(), e.getMessage()), e2);
            }
        }
        readDocObjPartial();
        readPages();
    }

    private boolean equalsArray(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    private void readDecryptedDocObj() throws CMSException, IOException {
        PdfObject pdfObject;
        byte[] iSOBytes;
        int i;
        int i2;
        byte[] bArrDigest;
        byte[] bArr;
        byte[] bArr2;
        PdfArray pdfArray;
        int i3;
        int i4;
        byte[] content;
        boolean z;
        MessageDigest messageDigest;
        PdfObject pdfObject2;
        int i5;
        int i6;
        if (this.encrypted || (pdfObject = this.trailer.get(PdfName.ENCRYPT)) == null || pdfObject.toString().equals("null")) {
            return;
        }
        this.encryptionError = true;
        this.encrypted = true;
        PdfDictionary pdfDictionary = (PdfDictionary) getPdfObject(pdfObject);
        PdfArray asArray = this.trailer.getAsArray(PdfName.f340ID);
        if (asArray != null) {
            PdfObject pdfObject3 = asArray.getPdfObject(0);
            this.strings.remove(pdfObject3);
            iSOBytes = DocWriter.getISOBytes(pdfObject3.toString());
            if (asArray.size() > 1) {
                this.strings.remove(asArray.getPdfObject(1));
            }
        } else {
            iSOBytes = null;
        }
        if (iSOBytes == null) {
            iSOBytes = new byte[0];
        }
        PdfObject pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.FILTER));
        int i7 = 2;
        if (pdfObjectRelease.equals(PdfName.STANDARD)) {
            String string = pdfDictionary.get(PdfName.f400U).toString();
            this.strings.remove(pdfDictionary.get(PdfName.f400U));
            byte[] iSOBytes2 = DocWriter.getISOBytes(string);
            String string2 = pdfDictionary.get(PdfName.f357O).toString();
            this.strings.remove(pdfDictionary.get(PdfName.f357O));
            byte[] iSOBytes3 = DocWriter.getISOBytes(string2);
            if (pdfDictionary.contains(PdfName.f359OE)) {
                this.strings.remove(pdfDictionary.get(PdfName.f359OE));
            }
            if (pdfDictionary.contains(PdfName.f401UE)) {
                this.strings.remove(pdfDictionary.get(PdfName.f401UE));
            }
            if (pdfDictionary.contains(PdfName.PERMS)) {
                this.strings.remove(pdfDictionary.get(PdfName.PERMS));
            }
            PdfObject pdfObject4 = pdfDictionary.get(PdfName.f363P);
            if (!pdfObject4.isNumber()) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.p.value", new Object[0]));
            }
            this.pValue = ((PdfNumber) pdfObject4).longValue();
            PdfObject pdfObject5 = pdfDictionary.get(PdfName.f372R);
            if (!pdfObject5.isNumber()) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.r.value", new Object[0]));
            }
            int iIntValue = ((PdfNumber) pdfObject5).intValue();
            this.rValue = iIntValue;
            if (iIntValue == 2) {
                i5 = 0;
                i6 = 0;
            } else if (iIntValue != 3) {
                if (iIntValue == 4) {
                    PdfDictionary pdfDictionary2 = (PdfDictionary) pdfDictionary.get(PdfName.f302CF);
                    if (pdfDictionary2 == null) {
                        throw new InvalidPdfException(MessageLocalization.getComposedMessage("cf.not.found.encryption", new Object[0]));
                    }
                    PdfDictionary pdfDictionary3 = (PdfDictionary) pdfDictionary2.get(PdfName.STDCF);
                    if (pdfDictionary3 == null) {
                        throw new InvalidPdfException(MessageLocalization.getComposedMessage("stdcf.not.found.encryption", new Object[0]));
                    }
                    if (PdfName.f405V2.equals(pdfDictionary3.get(PdfName.CFM))) {
                        i7 = 1;
                    } else if (!PdfName.AESV2.equals(pdfDictionary3.get(PdfName.CFM))) {
                        throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("no.compatible.encryption.found", new Object[0]));
                    }
                    PdfObject pdfObject6 = pdfDictionary.get(PdfName.ENCRYPTMETADATA);
                    if (pdfObject6 != null && pdfObject6.toString().equals(PdfBoolean.FALSE)) {
                        i7 |= 8;
                    }
                } else if (iIntValue == 5) {
                    PdfObject pdfObject7 = pdfDictionary.get(PdfName.ENCRYPTMETADATA);
                    if (pdfObject7 == null || !pdfObject7.toString().equals(PdfBoolean.FALSE)) {
                        i5 = 3;
                    } else {
                        i7 = 11;
                    }
                    i6 = 0;
                } else {
                    throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("unknown.encryption.type.r.eq.1", this.rValue));
                }
                i5 = i7;
                i6 = 0;
            } else {
                PdfObject pdfObject8 = pdfDictionary.get(PdfName.LENGTH);
                if (!pdfObject8.isNumber()) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.length.value", new Object[0]));
                }
                int iIntValue2 = ((PdfNumber) pdfObject8).intValue();
                if (iIntValue2 > 128 || iIntValue2 < 40 || iIntValue2 % 8 != 0) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.length.value", new Object[0]));
                }
                i6 = iIntValue2;
                i5 = 1;
            }
            i = i5;
            bArr2 = iSOBytes3;
            i2 = i6;
            bArr = iSOBytes2;
            bArrDigest = null;
        } else if (pdfObjectRelease.equals(PdfName.PUBSEC)) {
            PdfObject pdfObject9 = pdfDictionary.get(PdfName.f404V);
            if (!pdfObject9.isNumber()) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.v.value", new Object[0]));
            }
            int iIntValue3 = ((PdfNumber) pdfObject9).intValue();
            if (iIntValue3 == 1) {
                pdfArray = (PdfArray) pdfDictionary.get(PdfName.RECIPIENTS);
                i3 = 40;
                i4 = 0;
            } else if (iIntValue3 == 2) {
                PdfObject pdfObject10 = pdfDictionary.get(PdfName.LENGTH);
                if (!pdfObject10.isNumber()) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.length.value", new Object[0]));
                }
                int iIntValue4 = ((PdfNumber) pdfObject10).intValue();
                if (iIntValue4 > 128 || iIntValue4 < 40 || iIntValue4 % 8 != 0) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.length.value", new Object[0]));
                }
                i3 = iIntValue4;
                pdfArray = (PdfArray) pdfDictionary.get(PdfName.RECIPIENTS);
                i4 = 1;
            } else if (iIntValue3 == 4 || iIntValue3 == 5) {
                PdfDictionary pdfDictionary4 = (PdfDictionary) pdfDictionary.get(PdfName.f302CF);
                if (pdfDictionary4 == null) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("cf.not.found.encryption", new Object[0]));
                }
                PdfDictionary pdfDictionary5 = (PdfDictionary) pdfDictionary4.get(PdfName.DEFAULTCRYPTFILTER);
                if (pdfDictionary5 == null) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("defaultcryptfilter.not.found.encryption", new Object[0]));
                }
                if (PdfName.f405V2.equals(pdfDictionary5.get(PdfName.CFM))) {
                    i4 = 1;
                } else {
                    if (PdfName.AESV2.equals(pdfDictionary5.get(PdfName.CFM))) {
                        i4 = 2;
                    } else {
                        if (!PdfName.AESV3.equals(pdfDictionary5.get(PdfName.CFM))) {
                            throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("no.compatible.encryption.found", new Object[0]));
                        }
                        i3 = 256;
                        i4 = 3;
                    }
                    pdfObject2 = pdfDictionary5.get(PdfName.ENCRYPTMETADATA);
                    if (pdfObject2 != null && pdfObject2.toString().equals(PdfBoolean.FALSE)) {
                        i4 |= 8;
                    }
                    pdfArray = (PdfArray) pdfDictionary5.get(PdfName.RECIPIENTS);
                }
                i3 = 128;
                pdfObject2 = pdfDictionary5.get(PdfName.ENCRYPTMETADATA);
                if (pdfObject2 != null) {
                    i4 |= 8;
                }
                pdfArray = (PdfArray) pdfDictionary5.get(PdfName.RECIPIENTS);
            } else {
                throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("unknown.encryption.type.v.eq.1", iIntValue3));
            }
            try {
                X509CertificateHolder x509CertificateHolder = new X509CertificateHolder(this.certificate.getEncoded());
                if (this.externalDecryptionProcess == null) {
                    z = false;
                    content = null;
                    for (int i8 = 0; i8 < pdfArray.size(); i8++) {
                        PdfObject pdfObject11 = pdfArray.getPdfObject(i8);
                        this.strings.remove(pdfObject11);
                        try {
                            for (RecipientInformation recipientInformation : new CMSEnvelopedData(pdfObject11.getBytes()).getRecipientInfos().getRecipients()) {
                                if (recipientInformation.getRID().match(x509CertificateHolder) && !z) {
                                    content = PdfEncryptor.getContent(recipientInformation, (PrivateKey) this.certificateKey, this.certificateKeyProvider);
                                    z = true;
                                }
                            }
                        } catch (Exception e) {
                            throw new ExceptionConverter(e);
                        }
                    }
                } else {
                    boolean z2 = false;
                    content = null;
                    for (int i9 = 0; i9 < pdfArray.size(); i9++) {
                        PdfObject pdfObject12 = pdfArray.getPdfObject(i9);
                        this.strings.remove(pdfObject12);
                        try {
                            RecipientInformation recipientInformation2 = new CMSEnvelopedData(pdfObject12.getBytes()).getRecipientInfos().get(this.externalDecryptionProcess.getCmsRecipientId());
                            if (recipientInformation2 != null) {
                                content = recipientInformation2.getContent(this.externalDecryptionProcess.getCmsRecipient());
                                z2 = true;
                            }
                        } catch (Exception e2) {
                            throw new ExceptionConverter(e2);
                        }
                    }
                    z = z2;
                }
                if (!z || content == null) {
                    throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("bad.certificate.and.key", new Object[0]));
                }
                try {
                    if ((i4 & 7) == 3) {
                        messageDigest = MessageDigest.getInstance("SHA-256");
                    } else {
                        messageDigest = MessageDigest.getInstance("SHA-1");
                    }
                    messageDigest.update(content, 0, 20);
                    for (int i10 = 0; i10 < pdfArray.size(); i10++) {
                        messageDigest.update(pdfArray.getPdfObject(i10).getBytes());
                    }
                    if ((i4 & 8) != 0) {
                        messageDigest.update(new byte[]{-1, -1, -1, -1});
                    }
                    i2 = i3;
                    bArr = null;
                    bArr2 = null;
                    int i11 = i4;
                    bArrDigest = messageDigest.digest();
                    i = i11;
                } catch (Exception e3) {
                    throw new ExceptionConverter(e3);
                }
            } catch (Exception e4) {
                throw new ExceptionConverter(e4);
            }
        } else {
            i = 0;
            i2 = 0;
            bArrDigest = null;
            bArr = null;
            bArr2 = null;
        }
        PdfEncryption pdfEncryption = new PdfEncryption();
        this.decrypt = pdfEncryption;
        pdfEncryption.setCryptoMode(i, i2);
        if (pdfObjectRelease.equals(PdfName.STANDARD)) {
            if (this.rValue == 5) {
                this.ownerPasswordUsed = this.decrypt.readKey(pdfDictionary, this.password);
                this.pValue = this.decrypt.getPermissions();
            } else {
                byte[] bArr3 = bArr;
                this.decrypt.setupByOwnerPassword(iSOBytes, this.password, bArr, bArr2, this.pValue);
                byte[] bArr4 = this.decrypt.userKey;
                int i12 = this.rValue;
                if (!equalsArray(bArr3, bArr4, (i12 == 3 || i12 == 4) ? 16 : 32)) {
                    this.decrypt.setupByUserPassword(iSOBytes, this.password, bArr2, this.pValue);
                    byte[] bArr5 = this.decrypt.userKey;
                    int i13 = this.rValue;
                    if (!equalsArray(bArr3, bArr5, (i13 == 3 || i13 == 4) ? 16 : 32)) {
                        throw new BadPasswordException(MessageLocalization.getComposedMessage("bad.user.password", new Object[0]));
                    }
                } else {
                    this.ownerPasswordUsed = true;
                }
            }
        } else if (pdfObjectRelease.equals(PdfName.PUBSEC)) {
            if ((i & 7) == 3) {
                this.decrypt.setKey(bArrDigest);
            } else {
                this.decrypt.setupByEncryptionKey(bArrDigest, i2);
            }
            this.ownerPasswordUsed = true;
        }
        for (int i14 = 0; i14 < this.strings.size(); i14++) {
            this.strings.get(i14).decrypt(this);
        }
        if (pdfObject.isIndirect()) {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            this.cryptoRef = pRIndirectReference;
            this.xrefObj.set(pRIndirectReference.getNumber(), null);
        }
        this.encryptionError = false;
    }

    public static PdfObject getPdfObjectRelease(PdfObject pdfObject) {
        PdfObject pdfObject2 = getPdfObject(pdfObject);
        releaseLastXrefPartial(pdfObject);
        return pdfObject2;
    }

    public static PdfObject getPdfObject(PdfObject pdfObject) {
        PdfObject pdfBoolean;
        if (pdfObject == null) {
            return null;
        }
        if (!pdfObject.isIndirect()) {
            return pdfObject;
        }
        try {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            int number = pRIndirectReference.getNumber();
            boolean z = pRIndirectReference.getReader().appendable;
            PdfObject pdfObject2 = pRIndirectReference.getReader().getPdfObject(number);
            if (pdfObject2 == null) {
                return null;
            }
            if (z) {
                int iType = pdfObject2.type();
                if (iType == 1) {
                    pdfBoolean = new PdfBoolean(((PdfBoolean) pdfObject2).booleanValue());
                } else if (iType == 4) {
                    pdfBoolean = new PdfName(pdfObject2.getBytes());
                } else {
                    if (iType == 8) {
                        pdfBoolean = new PdfNull();
                    }
                    pdfObject2.setIndRef(pRIndirectReference);
                }
                pdfObject2 = pdfBoolean;
                pdfObject2.setIndRef(pRIndirectReference);
            }
            return pdfObject2;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static PdfObject getPdfObjectRelease(PdfObject pdfObject, PdfObject pdfObject2) {
        PdfObject pdfObject3 = getPdfObject(pdfObject, pdfObject2);
        releaseLastXrefPartial(pdfObject);
        return pdfObject3;
    }

    public static PdfObject getPdfObject(PdfObject pdfObject, PdfObject pdfObject2) {
        PRIndirectReference indRef;
        PdfObject pdfBoolean;
        if (pdfObject == null) {
            return null;
        }
        if (pdfObject.isIndirect()) {
            return getPdfObject(pdfObject);
        }
        if (pdfObject2 != null && (indRef = pdfObject2.getIndRef()) != null && indRef.getReader().isAppendable()) {
            int iType = pdfObject.type();
            if (iType == 1) {
                pdfBoolean = new PdfBoolean(((PdfBoolean) pdfObject).booleanValue());
            } else {
                if (iType == 4) {
                    pdfBoolean = new PdfName(pdfObject.getBytes());
                } else if (iType == 8) {
                    pdfObject = new PdfNull();
                }
                pdfObject.setIndRef(indRef);
            }
            pdfObject = pdfBoolean;
            pdfObject.setIndRef(indRef);
        }
        return pdfObject;
    }

    public PdfObject getPdfObjectRelease(int i) {
        PdfObject pdfObject = getPdfObject(i);
        releaseLastXrefPartial();
        return pdfObject;
    }

    public PdfObject getPdfObject(int i) {
        try {
            this.lastXrefPartial = -1;
            if (i >= 0 && i < this.xrefObj.size()) {
                PdfObject pdfObject = this.xrefObj.get(i);
                if (this.partial && pdfObject == null) {
                    if (i * 2 >= this.xref.length) {
                        return null;
                    }
                    PdfObject singleObject = readSingleObject(i);
                    this.lastXrefPartial = -1;
                    if (singleObject != null) {
                        this.lastXrefPartial = i;
                    }
                    return singleObject;
                }
                return pdfObject;
            }
            return null;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public void resetLastXrefPartial() {
        this.lastXrefPartial = -1;
    }

    public void releaseLastXrefPartial() {
        int i;
        if (!this.partial || (i = this.lastXrefPartial) == -1) {
            return;
        }
        this.xrefObj.set(i, null);
        this.lastXrefPartial = -1;
    }

    public static void releaseLastXrefPartial(PdfObject pdfObject) {
        int i;
        if (pdfObject != null && pdfObject.isIndirect() && (pdfObject instanceof PRIndirectReference)) {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            PdfReader reader = pRIndirectReference.getReader();
            if (reader.partial && (i = reader.lastXrefPartial) != -1 && i == pRIndirectReference.getNumber()) {
                reader.xrefObj.set(reader.lastXrefPartial, null);
            }
            reader.lastXrefPartial = -1;
        }
    }

    private void setXrefPartialObject(int i, PdfObject pdfObject) {
        if (!this.partial || i < 0) {
            return;
        }
        this.xrefObj.set(i, pdfObject);
    }

    public PRIndirectReference addPdfObject(PdfObject pdfObject) {
        this.xrefObj.add(pdfObject);
        return new PRIndirectReference(this, this.xrefObj.size() - 1);
    }

    protected void readPages() throws IOException {
        PdfDictionary asDict = this.trailer.getAsDict(PdfName.ROOT);
        this.catalog = asDict;
        if (asDict == null) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("the.document.has.no.catalog.object", new Object[0]));
        }
        PdfDictionary asDict2 = asDict.getAsDict(PdfName.PAGES);
        this.rootPages = asDict2;
        if (asDict2 == null || !PdfName.PAGES.equals(this.rootPages.get(PdfName.TYPE))) {
            if (debugmode) {
                Logger logger = LOGGER;
                if (logger.isLogging(Level.ERROR)) {
                    logger.error(MessageLocalization.getComposedMessage("the.document.has.no.page.root", new Object[0]));
                }
            }
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("the.document.has.no.page.root", new Object[0]));
        }
        this.pageRefs = new PageRefs(this, (C05521) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    protected void readDocObjPartial() throws CMSException, IOException {
        ArrayList<PdfObject> arrayList = new ArrayList<>(this.xref.length / 2);
        this.xrefObj = arrayList;
        arrayList.addAll(Collections.nCopies(this.xref.length / 2, null));
        readDecryptedDocObj();
        LongHashtable longHashtable = this.objStmToOffset;
        if (longHashtable != null) {
            for (long j : longHashtable.getKeys()) {
                int i = (int) (2 * j);
                this.objStmToOffset.put(j, this.xref[i]);
                this.xref[i] = -1;
            }
        }
    }

    protected PdfObject readSingleObject(int i) throws IOException {
        this.strings.clear();
        int i2 = i * 2;
        long[] jArr = this.xref;
        long j = jArr[i2];
        PdfObject oneObjStm = null;
        if (j < 0) {
            return null;
        }
        int i3 = i2 + 1;
        if (jArr[i3] > 0) {
            j = this.objStmToOffset.get(jArr[i3]);
        }
        if (j == 0) {
            return null;
        }
        this.tokens.seek(j);
        this.tokens.nextValidToken();
        if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
            this.tokens.throwError(MessageLocalization.getComposedMessage("invalid.object.number", new Object[0]));
        }
        this.objNum = this.tokens.intValue();
        this.tokens.nextValidToken();
        if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
            this.tokens.throwError(MessageLocalization.getComposedMessage("invalid.generation.number", new Object[0]));
        }
        this.objGen = this.tokens.intValue();
        this.tokens.nextValidToken();
        if (!this.tokens.getStringValue().equals("obj")) {
            this.tokens.throwError(MessageLocalization.getComposedMessage("token.obj.expected", new Object[0]));
        }
        try {
            PdfObject pRObject = readPRObject();
            for (int i4 = 0; i4 < this.strings.size(); i4++) {
                this.strings.get(i4).decrypt(this);
            }
            if (pRObject.isStream()) {
                checkPRStreamLength((PRStream) pRObject);
            }
            oneObjStm = pRObject;
        } catch (IOException e) {
            if (debugmode) {
                Logger logger = LOGGER;
                if (logger.isLogging(Level.ERROR)) {
                    logger.error(e.getMessage(), e);
                }
            } else {
                throw e;
            }
        }
        long[] jArr2 = this.xref;
        if (jArr2[i3] > 0) {
            oneObjStm = readOneObjStm((PRStream) oneObjStm, (int) jArr2[i2]);
        }
        this.xrefObj.set(i, oneObjStm);
        return oneObjStm;
    }

    protected PdfObject readOneObjStm(PRStream pRStream, int i) throws IOException {
        PdfObject pRObject;
        int iIntValue = pRStream.getAsNumber(PdfName.FIRST).intValue();
        byte[] streamBytes = getStreamBytes(pRStream, this.tokens.getFile());
        PRTokeniser pRTokeniser = this.tokens;
        this.tokens = new PRTokeniser(new RandomAccessFileOrArray(new RandomAccessSourceFactory().createSource(streamBytes)));
        boolean zNextToken = true;
        int i2 = i + 1;
        int iIntValue2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                zNextToken = this.tokens.nextToken();
                if (!zNextToken) {
                    break;
                }
                if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
                    zNextToken = this.tokens.nextToken();
                    if (!zNextToken) {
                        break;
                    }
                    if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
                        iIntValue2 = this.tokens.intValue() + iIntValue;
                    }
                }
                zNextToken = false;
                break;
            } catch (Throwable th) {
                this.tokens = pRTokeniser;
                throw th;
            }
        }
        if (!zNextToken) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("error.reading.objstm", new Object[0]));
        }
        long j = iIntValue2;
        this.tokens.seek(j);
        this.tokens.nextToken();
        if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
            pRObject = new PdfNumber(this.tokens.getStringValue());
        } else {
            this.tokens.seek(j);
            pRObject = readPRObject();
        }
        this.tokens = pRTokeniser;
        return pRObject;
    }

    public double dumpPerc() {
        int i = 0;
        for (int i2 = 0; i2 < this.xrefObj.size(); i2++) {
            if (this.xrefObj.get(i2) != null) {
                i++;
            }
        }
        return (((double) i) * 100.0d) / ((double) this.xrefObj.size());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.cms.CMSException */
    protected void readDocObj() throws CMSException, IOException {
        PdfObject pRObject;
        ArrayList arrayList = new ArrayList();
        int i = 2;
        ArrayList<PdfObject> arrayList2 = new ArrayList<>(this.xref.length / 2);
        this.xrefObj = arrayList2;
        arrayList2.addAll(Collections.nCopies(this.xref.length / 2, null));
        while (true) {
            long[] jArr = this.xref;
            if (i < jArr.length) {
                long j = jArr[i];
                if (j > 0 && jArr[i + 1] <= 0) {
                    this.tokens.seek(j);
                    this.tokens.nextValidToken();
                    if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
                        this.tokens.throwError(MessageLocalization.getComposedMessage("invalid.object.number", new Object[0]));
                    }
                    this.objNum = this.tokens.intValue();
                    this.tokens.nextValidToken();
                    if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
                        this.tokens.throwError(MessageLocalization.getComposedMessage("invalid.generation.number", new Object[0]));
                    }
                    this.objGen = this.tokens.intValue();
                    this.tokens.nextValidToken();
                    if (!this.tokens.getStringValue().equals("obj")) {
                        this.tokens.throwError(MessageLocalization.getComposedMessage("token.obj.expected", new Object[0]));
                    }
                    try {
                        pRObject = readPRObject();
                        if (pRObject.isStream()) {
                            arrayList.add((PRStream) pRObject);
                        }
                    } catch (IOException e) {
                        if (debugmode) {
                            Logger logger = LOGGER;
                            if (logger.isLogging(Level.ERROR)) {
                                logger.error(e.getMessage(), e);
                            }
                            pRObject = null;
                        } else {
                            throw e;
                        }
                    }
                    this.xrefObj.set(i / 2, pRObject);
                }
                i += 2;
            } else {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    checkPRStreamLength((PRStream) arrayList.get(i2));
                }
                readDecryptedDocObj();
                HashMap<Integer, IntHashtable> map = this.objStmMark;
                if (map != null) {
                    for (Map.Entry<Integer, IntHashtable> entry : map.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        readObjStm((PRStream) this.xrefObj.get(iIntValue), entry.getValue());
                        this.xrefObj.set(iIntValue, null);
                    }
                    this.objStmMark = null;
                }
                this.xref = null;
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00da A[PHI: r12
      0x00da: PHI (r12v2 long) = (r12v1 long), (r12v5 long) binds: [B:20:0x0068, B:40:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    private void checkPRStreamLength(PRStream pRStream) throws IOException {
        long jIntValue;
        long j;
        long filePointer;
        long length = this.tokens.length();
        long offset = pRStream.getOffset();
        PdfObject pdfObjectRelease = getPdfObjectRelease(pRStream.get(PdfName.LENGTH));
        boolean z = true;
        if (pdfObjectRelease == null || pdfObjectRelease.type() != 2) {
            jIntValue = 0;
        } else {
            jIntValue = ((PdfNumber) pdfObjectRelease).intValue();
            long j2 = jIntValue + offset;
            if (j2 <= length - 20) {
                this.tokens.seek(j2);
                String string = this.tokens.readString(20);
                if (string.startsWith("\nendstream") || string.startsWith("\r\nendstream") || string.startsWith("\rendstream") || string.startsWith("endstream")) {
                    z = false;
                }
            }
        }
        if (z) {
            byte[] bArr = new byte[16];
            this.tokens.seek(offset);
            while (true) {
                filePointer = this.tokens.getFilePointer();
                if (!this.tokens.readLineSegment(bArr, false)) {
                    break;
                }
                if (!equalsn(bArr, endstream)) {
                    if (equalsn(bArr, endobj)) {
                        long j3 = filePointer - 16;
                        this.tokens.seek(j3);
                        int iIndexOf = this.tokens.readString(16).indexOf("endstream");
                        if (iIndexOf >= 0) {
                            filePointer = j3 + ((long) iIndexOf);
                        }
                    }
                }
                jIntValue = filePointer - offset;
                break;
            }
            this.tokens.seek(filePointer - 2);
            if (this.tokens.read() == 13) {
                jIntValue--;
            }
            this.tokens.seek(filePointer - 1);
            if (this.tokens.read() == 10) {
                jIntValue--;
            }
            j = jIntValue >= 0 ? jIntValue : 0L;
        }
        pRStream.setLength((int) j);
    }

    protected void readObjStm(PRStream pRStream, IntHashtable intHashtable) throws IOException {
        PdfObject pRObject;
        if (pRStream == null) {
            return;
        }
        int iIntValue = pRStream.getAsNumber(PdfName.FIRST).intValue();
        int iIntValue2 = pRStream.getAsNumber(PdfName.f350N).intValue();
        byte[] streamBytes = getStreamBytes(pRStream, this.tokens.getFile());
        PRTokeniser pRTokeniser = this.tokens;
        this.tokens = new PRTokeniser(new RandomAccessFileOrArray(new RandomAccessSourceFactory().createSource(streamBytes)));
        try {
            int[] iArr = new int[iIntValue2];
            int[] iArr2 = new int[iIntValue2];
            boolean zNextToken = true;
            for (int i = 0; i < iIntValue2; i++) {
                zNextToken = this.tokens.nextToken();
                if (!zNextToken) {
                    break;
                }
                if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
                    iArr2[i] = this.tokens.intValue();
                    zNextToken = this.tokens.nextToken();
                    if (!zNextToken) {
                        break;
                    } else if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
                        iArr[i] = this.tokens.intValue() + iIntValue;
                    }
                }
                zNextToken = false;
                break;
            }
            if (!zNextToken) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("error.reading.objstm", new Object[0]));
            }
            for (int i2 = 0; i2 < iIntValue2; i2++) {
                if (intHashtable.containsKey(i2)) {
                    this.tokens.seek(iArr[i2]);
                    this.tokens.nextToken();
                    if (this.tokens.getTokenType() == PRTokeniser.TokenType.NUMBER) {
                        pRObject = new PdfNumber(this.tokens.getStringValue());
                    } else {
                        this.tokens.seek(iArr[i2]);
                        pRObject = readPRObject();
                    }
                    this.xrefObj.set(iArr2[i2], pRObject);
                }
            }
            this.tokens = pRTokeniser;
        } catch (Throwable th) {
            this.tokens = pRTokeniser;
            throw th;
        }
    }

    public static PdfObject killIndirect(PdfObject pdfObject) {
        if (pdfObject == null || pdfObject.isNull()) {
            return null;
        }
        PdfObject pdfObjectRelease = getPdfObjectRelease(pdfObject);
        if (pdfObject.isIndirect()) {
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            PdfReader reader = pRIndirectReference.getReader();
            int number = pRIndirectReference.getNumber();
            reader.xrefObj.set(number, null);
            if (reader.partial) {
                reader.xref[number * 2] = -1;
            }
        }
        return pdfObjectRelease;
    }

    private void ensureXrefSize(int i) {
        if (i == 0) {
            return;
        }
        long[] jArr = this.xref;
        if (jArr == null) {
            this.xref = new long[i];
        } else if (jArr.length < i) {
            long[] jArr2 = new long[i];
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            this.xref = jArr2;
        }
    }

    protected void readXref() throws IOException {
        PdfDictionary xrefSection;
        this.hybridXref = false;
        this.newXrefType = false;
        PRTokeniser pRTokeniser = this.tokens;
        pRTokeniser.seek(pRTokeniser.getStartxref());
        this.tokens.nextToken();
        if (!this.tokens.getStringValue().equals("startxref")) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("startxref.not.found", new Object[0]));
        }
        this.tokens.nextToken();
        if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("startxref.is.not.followed.by.a.number", new Object[0]));
        }
        long jLongValue = this.tokens.longValue();
        this.lastXref = jLongValue;
        this.eofPos = this.tokens.getFilePointer();
        try {
            if (readXRefStream(jLongValue)) {
                this.newXrefType = true;
                return;
            }
            while (true) {
                PdfNumber pdfNumber = (PdfNumber) xrefSection.get(PdfName.PREV);
                if (pdfNumber == null) {
                    return;
                }
                if (pdfNumber.longValue() == jLongValue) {
                    throw new InvalidPdfException(MessageLocalization.getComposedMessage("trailer.prev.entry.points.to.its.own.cross.reference.section", new Object[0]));
                }
                jLongValue = pdfNumber.longValue();
                this.tokens.seek(jLongValue);
                xrefSection = readXrefSection();
            }
        } catch (Exception unused) {
        }
        this.xref = null;
        this.tokens.seek(jLongValue);
        xrefSection = readXrefSection();
        this.trailer = xrefSection;
    }

    protected PdfDictionary readXrefSection() throws IOException {
        this.tokens.nextValidToken();
        if (!this.tokens.getStringValue().equals("xref")) {
            this.tokens.throwError(MessageLocalization.getComposedMessage("xref.subsection.not.found", new Object[0]));
        }
        while (true) {
            this.tokens.nextValidToken();
            if (this.tokens.getStringValue().equals("trailer")) {
                break;
            }
            if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
                this.tokens.throwError(MessageLocalization.getComposedMessage("object.number.of.the.first.object.in.this.xref.subsection.not.found", new Object[0]));
            }
            int iIntValue = this.tokens.intValue();
            this.tokens.nextValidToken();
            if (this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
                this.tokens.throwError(MessageLocalization.getComposedMessage("number.of.entries.in.this.xref.subsection.not.found", new Object[0]));
            }
            int iIntValue2 = this.tokens.intValue() + iIntValue;
            if (iIntValue == 1) {
                long filePointer = this.tokens.getFilePointer();
                this.tokens.nextValidToken();
                long jLongValue = this.tokens.longValue();
                this.tokens.nextValidToken();
                int iIntValue3 = this.tokens.intValue();
                if (jLongValue == 0 && iIntValue3 == 65535) {
                    iIntValue--;
                    iIntValue2--;
                }
                this.tokens.seek(filePointer);
            }
            ensureXrefSize(iIntValue2 * 2);
            while (iIntValue < iIntValue2) {
                this.tokens.nextValidToken();
                long jLongValue2 = this.tokens.longValue();
                this.tokens.nextValidToken();
                this.tokens.intValue();
                this.tokens.nextValidToken();
                int i = iIntValue * 2;
                if (this.tokens.getStringValue().equals("n")) {
                    long[] jArr = this.xref;
                    if (jArr[i] == 0 && jArr[i + 1] == 0) {
                        jArr[i] = jLongValue2;
                    }
                } else if (this.tokens.getStringValue().equals("f")) {
                    long[] jArr2 = this.xref;
                    if (jArr2[i] == 0 && jArr2[i + 1] == 0) {
                        jArr2[i] = -1;
                    }
                } else {
                    this.tokens.throwError(MessageLocalization.getComposedMessage("invalid.cross.reference.entry.in.this.xref.subsection", new Object[0]));
                }
                iIntValue++;
            }
        }
        PdfDictionary pdfDictionary = (PdfDictionary) readPRObject();
        ensureXrefSize(((PdfNumber) pdfDictionary.get(PdfName.SIZE)).intValue() * 2);
        PdfObject pdfObject = pdfDictionary.get(PdfName.XREFSTM);
        if (pdfObject != null && pdfObject.isNumber()) {
            try {
                readXRefStream(((PdfNumber) pdfObject).intValue());
                this.newXrefType = true;
                this.hybridXref = true;
            } catch (IOException e) {
                this.xref = null;
                throw e;
            }
        }
        return pdfDictionary;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01d6  */
    protected boolean readXRefStream(long j) throws IOException {
        PdfArray pdfArray;
        long j2;
        int i;
        int i2;
        int[] iArr;
        this.tokens.seek(j);
        int i3 = 0;
        if (!this.tokens.nextToken() || this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
            return false;
        }
        int iIntValue = this.tokens.intValue();
        if (!this.tokens.nextToken() || this.tokens.getTokenType() != PRTokeniser.TokenType.NUMBER) {
            return false;
        }
        if (!this.tokens.nextToken() || !this.tokens.getStringValue().equals("obj")) {
            return false;
        }
        PdfObject pRObject = readPRObject();
        if (!pRObject.isStream()) {
            return false;
        }
        PRStream pRStream = (PRStream) pRObject;
        if (!PdfName.XREF.equals(pRStream.get(PdfName.TYPE))) {
            return false;
        }
        if (this.trailer == null) {
            PdfDictionary pdfDictionary = new PdfDictionary();
            this.trailer = pdfDictionary;
            pdfDictionary.putAll(pRStream);
        }
        pRStream.setLength(((PdfNumber) pRStream.get(PdfName.LENGTH)).intValue());
        int iIntValue2 = ((PdfNumber) pRStream.get(PdfName.SIZE)).intValue();
        PdfObject pdfObject = pRStream.get(PdfName.INDEX);
        int i4 = 2;
        int i5 = 1;
        if (pdfObject == null) {
            pdfArray = new PdfArray();
            pdfArray.add(new int[]{0, iIntValue2});
        } else {
            pdfArray = (PdfArray) pdfObject;
        }
        PdfArray pdfArray2 = (PdfArray) pRStream.get(PdfName.f408W);
        PdfObject pdfObject2 = pRStream.get(PdfName.PREV);
        long jLongValue = pdfObject2 != null ? ((PdfNumber) pdfObject2).longValue() : -1L;
        ensureXrefSize(iIntValue2 * 2);
        if (this.objStmMark == null && !this.partial) {
            this.objStmMark = new HashMap<>();
        }
        if (this.objStmToOffset == null && this.partial) {
            this.objStmToOffset = new LongHashtable();
        }
        byte[] streamBytes = getStreamBytes(pRStream, this.tokens.getFile());
        int[] iArr2 = new int[3];
        for (int i6 = 0; i6 < 3; i6++) {
            iArr2[i6] = pdfArray2.getAsNumber(i6).intValue();
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < pdfArray.size()) {
            int iIntValue3 = pdfArray.getAsNumber(i7).intValue();
            int iIntValue4 = pdfArray.getAsNumber(i7 + 1).intValue();
            ensureXrefSize((iIntValue3 + iIntValue4) * 2);
            while (true) {
                int i9 = iIntValue4 - 1;
                if (iIntValue4 > 0) {
                    if (iArr2[i3] > 0) {
                        int i10 = i3;
                        i = i10;
                        while (i10 < iArr2[i3]) {
                            int i11 = (i << 8) + (streamBytes[i8] & UByte.MAX_VALUE);
                            i10++;
                            i8++;
                            i = i11;
                        }
                    } else {
                        i = i5;
                    }
                    int i12 = i3;
                    byte[] bArr = streamBytes;
                    long j3 = 0;
                    while (i12 < iArr2[i5]) {
                        j3 = (j3 << 8) + ((long) (bArr[i8] & UByte.MAX_VALUE));
                        i12++;
                        i8++;
                        i5 = 1;
                    }
                    PdfArray pdfArray3 = pdfArray;
                    int i13 = 0;
                    int i14 = 0;
                    char c = 2;
                    while (i13 < iArr2[c]) {
                        int i15 = (i14 << 8) + (bArr[i8] & UByte.MAX_VALUE);
                        i13++;
                        i8++;
                        c = 2;
                        i14 = i15;
                    }
                    int i16 = iIntValue3 * 2;
                    long[] jArr = this.xref;
                    if (jArr[i16] == 0) {
                        int i17 = i16 + 1;
                        if (jArr[i17] != 0) {
                            i2 = i8;
                        } else if (i != 0) {
                            i2 = i8;
                            if (i == 1) {
                                iArr = iArr2;
                                jArr[i16] = j3;
                            } else if (i == 2) {
                                iArr = iArr2;
                                jArr[i16] = i14;
                                jArr[i17] = j3;
                                if (this.partial) {
                                    this.objStmToOffset.put(j3, 0L);
                                } else {
                                    Integer numValueOf = Integer.valueOf((int) j3);
                                    IntHashtable intHashtable = this.objStmMark.get(numValueOf);
                                    if (intHashtable == null) {
                                        IntHashtable intHashtable2 = new IntHashtable();
                                        intHashtable2.put(i14, 1);
                                        this.objStmMark.put(numValueOf, intHashtable2);
                                    } else {
                                        intHashtable.put(i14, 1);
                                    }
                                }
                            }
                        } else {
                            i2 = i8;
                            iArr = iArr2;
                            jArr[i16] = -1;
                        }
                        iArr = iArr2;
                    } else {
                        i2 = i8;
                        iArr = iArr2;
                    }
                    iIntValue3++;
                    iArr2 = iArr;
                    streamBytes = bArr;
                    pdfArray = pdfArray3;
                    i8 = i2;
                    i3 = 0;
                    i5 = 1;
                    iIntValue4 = i9;
                }
            }
            i7 += 2;
            i3 = 0;
            i4 = 2;
            i5 = 1;
        }
        int i18 = iIntValue * i4;
        int i19 = i18 + 1;
        long[] jArr2 = this.xref;
        if (i19 < jArr2.length && jArr2[i18] == 0 && jArr2[i19] == 0) {
            j2 = -1;
            jArr2[i18] = -1;
        } else {
            j2 = -1;
        }
        if (jLongValue == j2) {
            return true;
        }
        return readXRefStream(jLongValue);
    }

    protected void rebuildXref() throws IOException {
        int i;
        int i2 = 0;
        this.hybridXref = false;
        this.newXrefType = false;
        long j = 0;
        this.tokens.seek(0L);
        long[][] jArr = new long[1024][];
        String str = null;
        this.trailer = null;
        byte[] bArr = new byte[64];
        while (true) {
            long filePointer = this.tokens.getFilePointer();
            if (!this.tokens.readLineSegment(bArr, true)) {
                break;
            }
            if (bArr[i2] == 116) {
                if (PdfEncodings.convertToString(bArr, str).startsWith("trailer")) {
                    this.tokens.seek(filePointer);
                    this.tokens.nextToken();
                    long filePointer2 = this.tokens.getFilePointer();
                    try {
                        PdfDictionary pdfDictionary = (PdfDictionary) readPRObject();
                        if (pdfDictionary.get(PdfName.ROOT) != null) {
                            this.trailer = pdfDictionary;
                        } else {
                            this.tokens.seek(filePointer2);
                        }
                    } catch (Exception unused) {
                        this.tokens.seek(filePointer2);
                    }
                    i = i2;
                    jArr = jArr;
                    i2 = i;
                    str = null;
                }
            } else if (bArr[i2] < 48 || bArr[i2] > 57) {
                i = i2;
                jArr = jArr;
                i2 = i;
                str = null;
            } else {
                long[] jArrCheckObjectStart = PRTokeniser.checkObjectStart(bArr);
                if (jArrCheckObjectStart != null) {
                    long j2 = jArrCheckObjectStart[i2];
                    long j3 = jArrCheckObjectStart[1];
                    long[][] jArr2 = jArr;
                    if (j2 >= jArr.length) {
                        long[][] jArr3 = new long[(int) (2 * j2)][];
                        System.arraycopy(jArr2, 0, jArr3, 0, (int) j);
                        jArr = jArr3;
                    } else {
                        jArr = jArr2;
                    }
                    if (j2 >= j) {
                        j = 1 + j2;
                    }
                    int i3 = (int) j2;
                    if (jArr[i3] == null || j3 >= jArr[i3][1]) {
                        i = 0;
                        jArrCheckObjectStart[0] = filePointer;
                        jArr[i3] = jArrCheckObjectStart;
                    } else {
                        i = 0;
                    }
                    i2 = i;
                    str = null;
                }
            }
        }
        if (this.trailer == null) {
            throw new InvalidPdfException(MessageLocalization.getComposedMessage("trailer.not.found", new Object[i2]));
        }
        this.xref = new long[(int) (2 * j)];
        for (int i4 = i2; i4 < j; i4++) {
            long[] jArr4 = jArr[i4];
            if (jArr4 != null) {
                this.xref[i4 * 2] = jArr4[i2];
            }
        }
    }

    protected PdfDictionary readDictionary() throws IOException {
        PdfDictionary pdfDictionary = new PdfDictionary();
        while (true) {
            this.tokens.nextValidToken();
            if (this.tokens.getTokenType() == PRTokeniser.TokenType.END_DIC) {
                return pdfDictionary;
            }
            if (this.tokens.getTokenType() != PRTokeniser.TokenType.NAME) {
                PRTokeniser pRTokeniser = this.tokens;
                pRTokeniser.throwError(MessageLocalization.getComposedMessage("dictionary.key.1.is.not.a.name", pRTokeniser.getStringValue()));
            }
            PdfName pdfName = new PdfName(this.tokens.getStringValue(), false);
            PdfObject pRObject = readPRObject();
            int i = -pRObject.type();
            if (i == PRTokeniser.TokenType.END_DIC.ordinal()) {
                this.tokens.throwError(MessageLocalization.getComposedMessage("unexpected.gt.gt", new Object[0]));
            }
            if (i == PRTokeniser.TokenType.END_ARRAY.ordinal()) {
                this.tokens.throwError(MessageLocalization.getComposedMessage("unexpected.close.bracket", new Object[0]));
            }
            pdfDictionary.put(pdfName, pRObject);
        }
    }

    protected PdfArray readArray() throws IOException {
        PdfArray pdfArray = new PdfArray();
        while (true) {
            PdfObject pRObject = readPRObject();
            int i = -pRObject.type();
            if (i == PRTokeniser.TokenType.END_ARRAY.ordinal()) {
                return pdfArray;
            }
            if (i == PRTokeniser.TokenType.END_DIC.ordinal()) {
                this.tokens.throwError(MessageLocalization.getComposedMessage("unexpected.gt.gt", new Object[0]));
            }
            pdfArray.add(pRObject);
        }
    }

    protected PdfObject readPRObject() throws IOException {
        boolean zNextToken;
        this.tokens.nextValidToken();
        PRTokeniser.TokenType tokenType = this.tokens.getTokenType();
        switch (C05521.$SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[tokenType.ordinal()]) {
            case 1:
                this.readDepth++;
                PdfDictionary dictionary = readDictionary();
                this.readDepth--;
                long filePointer = this.tokens.getFilePointer();
                do {
                    zNextToken = this.tokens.nextToken();
                    if (zNextToken) {
                    }
                    if (zNextToken || !this.tokens.getStringValue().equals("stream")) {
                        this.tokens.seek(filePointer);
                        return dictionary;
                    }
                    while (true) {
                        int i = this.tokens.read();
                        if (i != 32 && i != 9 && i != 0 && i != 12) {
                            if (i != 10) {
                                i = this.tokens.read();
                            }
                            if (i != 10) {
                                this.tokens.backOnePosition(i);
                            }
                            PRStream pRStream = new PRStream(this, this.tokens.getFilePointer());
                            pRStream.putAll(dictionary);
                            pRStream.setObjNum(this.objNum, this.objGen);
                            return pRStream;
                        }
                    }
                } while (this.tokens.getTokenType() == PRTokeniser.TokenType.COMMENT);
                if (zNextToken) {
                }
                this.tokens.seek(filePointer);
                return dictionary;
            case 2:
                this.readDepth++;
                PdfArray array = readArray();
                this.readDepth--;
                return array;
            case 3:
                return new PdfNumber(this.tokens.getStringValue());
            case 4:
                PdfString hexWriting = new PdfString(this.tokens.getStringValue(), null).setHexWriting(this.tokens.isHexString());
                hexWriting.setObjNum(this.objNum, this.objGen);
                ArrayList<PdfString> arrayList = this.strings;
                if (arrayList != null) {
                    arrayList.add(hexWriting);
                }
                return hexWriting;
            case 5:
                PdfName pdfName = PdfName.staticNames.get(this.tokens.getStringValue());
                return (this.readDepth <= 0 || pdfName == null) ? new PdfName(this.tokens.getStringValue(), false) : pdfName;
            case 6:
                return new PRIndirectReference(this, this.tokens.getReference(), this.tokens.getGeneration());
            case 7:
                throw new IOException(MessageLocalization.getComposedMessage("unexpected.end.of.file", new Object[0]));
            default:
                String stringValue = this.tokens.getStringValue();
                if ("null".equals(stringValue)) {
                    if (this.readDepth == 0) {
                        return new PdfNull();
                    }
                    return PdfNull.PDFNULL;
                }
                if (PdfBoolean.TRUE.equals(stringValue)) {
                    if (this.readDepth == 0) {
                        return new PdfBoolean(true);
                    }
                    return PdfBoolean.PDFTRUE;
                }
                if (PdfBoolean.FALSE.equals(stringValue)) {
                    if (this.readDepth == 0) {
                        return new PdfBoolean(false);
                    }
                    return PdfBoolean.PDFFALSE;
                }
                return new PdfLiteral(-tokenType.ordinal(), this.tokens.getStringValue());
        }
    }

    /* JADX INFO: renamed from: com.itextpdf.text.pdf.PdfReader$1 */
    static /* synthetic */ class C05521 {
        static final /* synthetic */ int[] $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType;

        static {
            int[] iArr = new int[PRTokeniser.TokenType.values().length];
            $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType = iArr;
            try {
                iArr[PRTokeniser.TokenType.START_DIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.REF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$PRTokeniser$TokenType[PRTokeniser.TokenType.ENDOFFILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static byte[] FlateDecode(byte[] bArr) {
        byte[] bArrFlateDecode = FlateDecode(bArr, true);
        return bArrFlateDecode == null ? FlateDecode(bArr, false) : bArrFlateDecode;
    }

    public static byte[] decodePredictor(byte[] bArr, PdfObject pdfObject) {
        if (pdfObject == null || !pdfObject.isDictionary()) {
            return bArr;
        }
        PdfDictionary pdfDictionary = (PdfDictionary) pdfObject;
        PdfObject pdfObject2 = getPdfObject(pdfDictionary.get(PdfName.PREDICTOR));
        if (pdfObject2 == null || !pdfObject2.isNumber()) {
            return bArr;
        }
        int iIntValue = ((PdfNumber) pdfObject2).intValue();
        if (iIntValue < 10 && iIntValue != 2) {
            return bArr;
        }
        PdfObject pdfObject3 = getPdfObject(pdfDictionary.get(PdfName.COLUMNS));
        int iIntValue2 = (pdfObject3 == null || !pdfObject3.isNumber()) ? 1 : ((PdfNumber) pdfObject3).intValue();
        PdfObject pdfObject4 = getPdfObject(pdfDictionary.get(PdfName.COLORS));
        int iIntValue3 = (pdfObject4 == null || !pdfObject4.isNumber()) ? 1 : ((PdfNumber) pdfObject4).intValue();
        PdfObject pdfObject5 = getPdfObject(pdfDictionary.get(PdfName.BITSPERCOMPONENT));
        int iIntValue4 = (pdfObject5 == null || !pdfObject5.isNumber()) ? 8 : ((PdfNumber) pdfObject5).intValue();
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        int i = (iIntValue3 * iIntValue4) / 8;
        int i2 = (((iIntValue3 * iIntValue2) * iIntValue4) + 7) / 8;
        byte[] bArr2 = new byte[i2];
        byte[] bArr3 = new byte[i2];
        if (iIntValue == 2) {
            if (iIntValue4 == 8) {
                int length = bArr.length / i2;
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 * i2;
                    for (int i5 = i + 0; i5 < i2; i5++) {
                        int i6 = i4 + i5;
                        bArr[i6] = (byte) (bArr[i6] + bArr[i6 - i]);
                    }
                }
            }
            return bArr;
        }
        while (true) {
            try {
                int i7 = dataInputStream.read();
                if (i7 < 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                dataInputStream.readFully(bArr2, 0, i2);
                if (i7 != 0) {
                    if (i7 == 1) {
                        for (int i8 = i; i8 < i2; i8++) {
                            bArr2[i8] = (byte) (bArr2[i8] + bArr2[i8 - i]);
                        }
                    } else if (i7 == 2) {
                        for (int i9 = 0; i9 < i2; i9++) {
                            bArr2[i9] = (byte) (bArr2[i9] + bArr3[i9]);
                        }
                    } else if (i7 == 3) {
                        for (int i10 = 0; i10 < i; i10++) {
                            bArr2[i10] = (byte) (bArr2[i10] + (bArr3[i10] / 2));
                        }
                        for (int i11 = i; i11 < i2; i11++) {
                            bArr2[i11] = (byte) (bArr2[i11] + (((bArr2[i11 - i] & UByte.MAX_VALUE) + (bArr3[i11] & UByte.MAX_VALUE)) / 2));
                        }
                    } else {
                        if (i7 != 4) {
                            throw new RuntimeException(MessageLocalization.getComposedMessage("png.filter.unknown", new Object[0]));
                        }
                        for (int i12 = 0; i12 < i; i12++) {
                            bArr2[i12] = (byte) (bArr2[i12] + bArr3[i12]);
                        }
                        for (int i13 = i; i13 < i2; i13++) {
                            int i14 = i13 - i;
                            int i15 = bArr2[i14] & UByte.MAX_VALUE;
                            int i16 = bArr3[i13] & UByte.MAX_VALUE;
                            int i17 = bArr3[i14] & UByte.MAX_VALUE;
                            int i18 = (i15 + i16) - i17;
                            int iAbs = Math.abs(i18 - i15);
                            int iAbs2 = Math.abs(i18 - i16);
                            int iAbs3 = Math.abs(i18 - i17);
                            if (iAbs > iAbs2 || iAbs > iAbs3) {
                                i15 = iAbs2 <= iAbs3 ? i16 : i17;
                            }
                            bArr2[i13] = (byte) (bArr2[i13] + ((byte) i15));
                        }
                    }
                }
                try {
                    byteArrayOutputStream.write(bArr2);
                } catch (IOException unused) {
                }
                byte[] bArr4 = bArr3;
                bArr3 = bArr2;
                bArr2 = bArr4;
            } catch (Exception unused2) {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static byte[] FlateDecode(byte[] bArr, boolean z) {
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[z ? 4092 : 1];
        while (true) {
            try {
                int i = inflaterInputStream.read(bArr2);
                if (i >= 0) {
                    byteArrayOutputStream.write(bArr2, 0, i);
                } else {
                    inflaterInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Exception unused) {
                if (z) {
                    return null;
                }
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static byte[] ASCIIHexDecode(byte[] bArr) {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z = true;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length && (i = bArr[i3] & UByte.MAX_VALUE) != 62; i3++) {
            if (!PRTokeniser.isWhitespace(i)) {
                int hex = PRTokeniser.getHex(i);
                if (hex == -1) {
                    throw new RuntimeException(MessageLocalization.getComposedMessage("illegal.character.in.asciihexdecode", new Object[0]));
                }
                if (z) {
                    i2 = hex;
                } else {
                    byteArrayOutputStream.write((byte) ((i2 << 4) + hex));
                }
                z = !z;
            }
        }
        if (!z) {
            byteArrayOutputStream.write((byte) (i2 << 4));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] ASCII85Decode(byte[] bArr) {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int[] iArr = new int[5];
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length && (i = bArr[i3] & UByte.MAX_VALUE) != 126; i3++) {
            if (!PRTokeniser.isWhitespace(i)) {
                if (i == 122 && i2 == 0) {
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                } else {
                    if (i < 33 || i > 117) {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("illegal.character.in.ascii85decode", new Object[0]));
                    }
                    iArr[i2] = i - 33;
                    i2++;
                    if (i2 == 5) {
                        int i4 = 0;
                        for (int i5 = 0; i5 < 5; i5++) {
                            i4 = (i4 * 85) + iArr[i5];
                        }
                        byteArrayOutputStream.write((byte) (i4 >> 24));
                        byteArrayOutputStream.write((byte) (i4 >> 16));
                        byteArrayOutputStream.write((byte) (i4 >> 8));
                        byteArrayOutputStream.write((byte) i4);
                        i2 = 0;
                    }
                }
            }
        }
        if (i2 == 2) {
            byteArrayOutputStream.write((byte) (((((((((iArr[0] * 85) * 85) * 85) * 85) + (((iArr[1] * 85) * 85) * 85)) + 614125) + 7225) + 85) >> 24));
        } else if (i2 == 3) {
            int i6 = (iArr[0] * 85 * 85 * 85 * 85) + (iArr[1] * 85 * 85 * 85) + (iArr[2] * 85 * 85) + 7225 + 85;
            byteArrayOutputStream.write((byte) (i6 >> 24));
            byteArrayOutputStream.write((byte) (i6 >> 16));
        } else if (i2 == 4) {
            int i7 = (iArr[0] * 85 * 85 * 85 * 85) + (iArr[1] * 85 * 85 * 85) + (iArr[2] * 85 * 85) + (iArr[3] * 85) + 85;
            byteArrayOutputStream.write((byte) (i7 >> 24));
            byteArrayOutputStream.write((byte) (i7 >> 16));
            byteArrayOutputStream.write((byte) (i7 >> 8));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] LZWDecode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new LZWDecoder().decode(bArr, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean isRebuilt() {
        return this.rebuilt;
    }

    public PdfDictionary getPageN(int i) {
        PdfDictionary pageN = this.pageRefs.getPageN(i);
        if (pageN == null) {
            return null;
        }
        if (this.appendable) {
            pageN.setIndRef(this.pageRefs.getPageOrigRef(i));
        }
        return pageN;
    }

    public PdfDictionary getPageNRelease(int i) {
        PdfDictionary pageN = getPageN(i);
        this.pageRefs.releasePage(i);
        return pageN;
    }

    public void releasePage(int i) {
        this.pageRefs.releasePage(i);
    }

    public void resetReleasePage() {
        this.pageRefs.resetReleasePage();
    }

    public PRIndirectReference getPageOrigRef(int i) {
        return this.pageRefs.getPageOrigRef(i);
    }

    public byte[] getPageContent(int i, RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        PdfDictionary pageNRelease = getPageNRelease(i);
        if (pageNRelease == null) {
            return null;
        }
        PdfObject pdfObjectRelease = getPdfObjectRelease(pageNRelease.get(PdfName.CONTENTS));
        if (pdfObjectRelease == null) {
            return new byte[0];
        }
        if (pdfObjectRelease.isStream()) {
            return getStreamBytes((PRStream) pdfObjectRelease, randomAccessFileOrArray);
        }
        if (!pdfObjectRelease.isArray()) {
            return new byte[0];
        }
        PdfArray pdfArray = (PdfArray) pdfObjectRelease;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 < pdfArray.size(); i2++) {
            PdfObject pdfObjectRelease2 = getPdfObjectRelease(pdfArray.getPdfObject(i2));
            if (pdfObjectRelease2 != null && pdfObjectRelease2.isStream()) {
                byteArrayOutputStream.write(getStreamBytes((PRStream) pdfObjectRelease2, randomAccessFileOrArray));
                if (i2 != pdfArray.size() - 1) {
                    byteArrayOutputStream.write(10);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] getPageContent(PdfDictionary pdfDictionary) throws IOException {
        RandomAccessFileOrArray safeFile = null;
        if (pdfDictionary == null) {
            return null;
        }
        try {
            PdfObject pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.CONTENTS));
            if (pdfObjectRelease == null) {
                return new byte[0];
            }
            if (pdfObjectRelease.isStream()) {
                RandomAccessFileOrArray safeFile2 = ((PRStream) pdfObjectRelease).getReader().getSafeFile();
                safeFile2.reOpen();
                byte[] streamBytes = getStreamBytes((PRStream) pdfObjectRelease, safeFile2);
                if (safeFile2 != null) {
                    try {
                        safeFile2.close();
                    } catch (Exception unused) {
                    }
                }
                return streamBytes;
            }
            if (!pdfObjectRelease.isArray()) {
                return new byte[0];
            }
            PdfArray pdfArray = (PdfArray) pdfObjectRelease;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i = 0; i < pdfArray.size(); i++) {
                PdfObject pdfObjectRelease2 = getPdfObjectRelease(pdfArray.getPdfObject(i));
                if (pdfObjectRelease2 != null && pdfObjectRelease2.isStream()) {
                    if (safeFile == null) {
                        safeFile = ((PRStream) pdfObjectRelease2).getReader().getSafeFile();
                        safeFile.reOpen();
                    }
                    byteArrayOutputStream.write(getStreamBytes((PRStream) pdfObjectRelease2, safeFile));
                    if (i != pdfArray.size() - 1) {
                        byteArrayOutputStream.write(10);
                    }
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (safeFile != null) {
                try {
                    safeFile.close();
                } catch (Exception unused2) {
                }
            }
            return byteArray;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    safeFile.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    public PdfDictionary getPageResources(int i) {
        return getPageResources(getPageN(i));
    }

    public PdfDictionary getPageResources(PdfDictionary pdfDictionary) {
        return pdfDictionary.getAsDict(PdfName.RESOURCES);
    }

    public byte[] getPageContent(int i) throws IOException {
        RandomAccessFileOrArray safeFile = getSafeFile();
        try {
            safeFile.reOpen();
            return getPageContent(i, safeFile);
        } finally {
            try {
                safeFile.close();
            } catch (Exception unused) {
            }
        }
    }

    protected void killXref(PdfObject pdfObject) {
        if (pdfObject == null) {
            return;
        }
        if (!(pdfObject instanceof PdfIndirectReference) || pdfObject.isIndirect()) {
            int iType = pdfObject.type();
            if (iType == 5) {
                PdfArray pdfArray = (PdfArray) pdfObject;
                for (int i = 0; i < pdfArray.size(); i++) {
                    killXref(pdfArray.getPdfObject(i));
                }
                return;
            }
            if (iType == 6 || iType == 7) {
                PdfDictionary pdfDictionary = (PdfDictionary) pdfObject;
                Iterator<PdfName> it = pdfDictionary.getKeys().iterator();
                while (it.hasNext()) {
                    killXref(pdfDictionary.get(it.next()));
                }
                return;
            }
            if (iType != 10) {
                return;
            }
            int number = ((PRIndirectReference) pdfObject).getNumber();
            PdfObject pdfObject2 = this.xrefObj.get(number);
            this.xrefObj.set(number, null);
            this.freeXref = number;
            killXref(pdfObject2);
        }
    }

    public void setPageContent(int i, byte[] bArr) {
        setPageContent(i, bArr, -1);
    }

    public void setPageContent(int i, byte[] bArr, int i2) {
        setPageContent(i, bArr, i2, false);
    }

    public void setPageContent(int i, byte[] bArr, int i2, boolean z) {
        PdfDictionary pageN = getPageN(i);
        if (pageN == null) {
            return;
        }
        PdfObject pdfObject = pageN.get(PdfName.CONTENTS);
        this.freeXref = -1;
        if (z) {
            killXref(pdfObject);
        }
        if (this.freeXref == -1) {
            this.xrefObj.add(null);
            this.freeXref = this.xrefObj.size() - 1;
        }
        pageN.put(PdfName.CONTENTS, new PRIndirectReference(this, this.freeXref));
        this.xrefObj.set(this.freeXref, new PRStream(this, bArr, i2));
    }

    public static byte[] decodeBytes(byte[] bArr, PdfDictionary pdfDictionary) throws IOException {
        return decodeBytes(bArr, pdfDictionary, FilterHandlers.getDefaultFilterHandlers());
    }

    public static byte[] decodeBytes(byte[] bArr, PdfDictionary pdfDictionary, Map<PdfName, FilterHandlers.FilterHandler> map) throws IOException {
        PdfObject pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.FILTER));
        ArrayList<PdfObject> arrayList = new ArrayList<>();
        if (pdfObjectRelease != null) {
            if (pdfObjectRelease.isName()) {
                arrayList.add(pdfObjectRelease);
            } else if (pdfObjectRelease.isArray()) {
                arrayList = ((PdfArray) pdfObjectRelease).getArrayList();
            }
        }
        ArrayList<PdfObject> arrayList2 = new ArrayList<>();
        PdfObject pdfObjectRelease2 = getPdfObjectRelease(pdfDictionary.get(PdfName.DECODEPARMS));
        if (pdfObjectRelease2 == null || (!pdfObjectRelease2.isDictionary() && !pdfObjectRelease2.isArray())) {
            pdfObjectRelease2 = getPdfObjectRelease(pdfDictionary.get(PdfName.f313DP));
        }
        if (pdfObjectRelease2 != null) {
            if (pdfObjectRelease2.isDictionary()) {
                arrayList2.add(pdfObjectRelease2);
            } else if (pdfObjectRelease2.isArray()) {
                arrayList2 = ((PdfArray) pdfObjectRelease2).getArrayList();
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            PdfName pdfName = (PdfName) arrayList.get(i);
            FilterHandlers.FilterHandler filterHandler = map.get(pdfName);
            if (filterHandler == null) {
                throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("the.filter.1.is.not.supported", pdfName));
            }
            PdfDictionary pdfDictionary2 = null;
            if (i < arrayList2.size()) {
                PdfObject pdfObject = getPdfObject(arrayList2.get(i));
                if (pdfObject instanceof PdfDictionary) {
                    pdfDictionary2 = (PdfDictionary) pdfObject;
                } else if (pdfObject != null && !(pdfObject instanceof PdfNull) && (!(pdfObject instanceof PdfLiteral) || !Arrays.equals("null".getBytes(), ((PdfLiteral) pdfObject).getBytes()))) {
                    throw new UnsupportedPdfException(MessageLocalization.getComposedMessage("the.decode.parameter.type.1.is.not.supported", pdfObject.getClass().toString()));
                }
            }
            bArr = filterHandler.decode(bArr, pdfName, pdfDictionary2, pdfDictionary);
        }
        return bArr;
    }

    public static byte[] getStreamBytes(PRStream pRStream, RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        return decodeBytes(getStreamBytesRaw(pRStream, randomAccessFileOrArray), pRStream);
    }

    public static byte[] getStreamBytes(PRStream pRStream) throws IOException {
        RandomAccessFileOrArray safeFile = pRStream.getReader().getSafeFile();
        try {
            safeFile.reOpen();
            return getStreamBytes(pRStream, safeFile);
        } finally {
            try {
                safeFile.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] getStreamBytesRaw(PRStream pRStream, RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        PdfReader reader = pRStream.getReader();
        if (pRStream.getOffset() < 0) {
            return pRStream.getBytes();
        }
        byte[] bArr = new byte[pRStream.getLength()];
        randomAccessFileOrArray.seek(pRStream.getOffset());
        randomAccessFileOrArray.readFully(bArr);
        PdfEncryption decrypt = reader.getDecrypt();
        if (decrypt != null) {
            PdfObject pdfObjectRelease = getPdfObjectRelease(pRStream.get(PdfName.FILTER));
            ArrayList<PdfObject> arrayList = new ArrayList<>();
            if (pdfObjectRelease != null) {
                if (pdfObjectRelease.isName()) {
                    arrayList.add(pdfObjectRelease);
                } else if (pdfObjectRelease.isArray()) {
                    arrayList = ((PdfArray) pdfObjectRelease).getArrayList();
                }
            }
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                PdfObject pdfObjectRelease2 = getPdfObjectRelease(arrayList.get(i));
                if (pdfObjectRelease2 != null && pdfObjectRelease2.toString().equals("/Crypt")) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                decrypt.setHashKey(pRStream.getObjNum(), pRStream.getObjGen());
                return decrypt.decryptByteArray(bArr);
            }
        }
        return bArr;
    }

    public static byte[] getStreamBytesRaw(PRStream pRStream) throws IOException {
        RandomAccessFileOrArray safeFile = pRStream.getReader().getSafeFile();
        try {
            safeFile.reOpen();
            return getStreamBytesRaw(pRStream, safeFile);
        } finally {
            try {
                safeFile.close();
            } catch (Exception unused) {
            }
        }
    }

    public void eliminateSharedStreams() {
        PdfObject pdfObject;
        if (this.sharedStreams) {
            this.sharedStreams = false;
            if (this.pageRefs.size() == 1) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            IntHashtable intHashtable = new IntHashtable();
            for (int i = 1; i <= this.pageRefs.size(); i++) {
                PdfDictionary pageN = this.pageRefs.getPageN(i);
                if (pageN != null && (pdfObject = getPdfObject(pageN.get(PdfName.CONTENTS))) != null) {
                    if (pdfObject.isStream()) {
                        PRIndirectReference pRIndirectReference = (PRIndirectReference) pageN.get(PdfName.CONTENTS);
                        if (intHashtable.containsKey(pRIndirectReference.getNumber())) {
                            arrayList.add(pRIndirectReference);
                            arrayList2.add(new PRStream((PRStream) pdfObject, (PdfDictionary) null));
                        } else {
                            intHashtable.put(pRIndirectReference.getNumber(), 1);
                        }
                    } else if (pdfObject.isArray()) {
                        PdfArray pdfArray = (PdfArray) pdfObject;
                        for (int i2 = 0; i2 < pdfArray.size(); i2++) {
                            PRIndirectReference pRIndirectReference2 = (PRIndirectReference) pdfArray.getPdfObject(i2);
                            if (intHashtable.containsKey(pRIndirectReference2.getNumber())) {
                                arrayList.add(pRIndirectReference2);
                                arrayList2.add(new PRStream((PRStream) getPdfObject(pRIndirectReference2), (PdfDictionary) null));
                            } else {
                                intHashtable.put(pRIndirectReference2.getNumber(), 1);
                            }
                        }
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                this.xrefObj.add((PdfObject) arrayList2.get(i3));
                ((PRIndirectReference) arrayList.get(i3)).setNumber(this.xrefObj.size() - 1, 0);
            }
        }
    }

    public boolean isTampered() {
        return this.tampered;
    }

    public void setTampered(boolean z) {
        this.tampered = z;
        this.pageRefs.keepPages();
    }

    public byte[] getMetadata() throws IOException {
        PdfObject pdfObject = getPdfObject(this.catalog.get(PdfName.METADATA));
        if (!(pdfObject instanceof PRStream)) {
            return null;
        }
        RandomAccessFileOrArray safeFile = getSafeFile();
        try {
            safeFile.reOpen();
            return getStreamBytes((PRStream) pdfObject, safeFile);
        } finally {
            try {
                safeFile.close();
            } catch (Exception unused) {
            }
        }
    }

    public long getLastXref() {
        return this.lastXref;
    }

    public int getXrefSize() {
        return this.xrefObj.size();
    }

    public long getEofPos() {
        return this.eofPos;
    }

    public char getPdfVersion() {
        return this.pdfVersion;
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public long getPermissions() {
        return this.pValue;
    }

    public boolean is128Key() {
        return this.rValue == 3;
    }

    public PdfDictionary getTrailer() {
        return this.trailer;
    }

    PdfEncryption getDecrypt() {
        return this.decrypt;
    }

    static boolean equalsn(byte[] bArr, byte[] bArr2) {
        int length = bArr2.length;
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean existsName(PdfDictionary pdfDictionary, PdfName pdfName, PdfName pdfName2) {
        PdfObject pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(pdfName));
        if (pdfObjectRelease == null || !pdfObjectRelease.isName()) {
            return false;
        }
        return ((PdfName) pdfObjectRelease).equals(pdfName2);
    }

    static String getFontName(PdfDictionary pdfDictionary) {
        PdfObject pdfObjectRelease;
        if (pdfDictionary == null || (pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.BASEFONT))) == null || !pdfObjectRelease.isName()) {
            return null;
        }
        return PdfName.decodeName(pdfObjectRelease.toString());
    }

    static String getSubsetPrefix(PdfDictionary pdfDictionary) {
        String fontName;
        if (pdfDictionary == null || (fontName = getFontName(pdfDictionary)) == null || fontName.length() < 8 || fontName.charAt(6) != '+') {
            return null;
        }
        for (int i = 0; i < 6; i++) {
            char cCharAt = fontName.charAt(i);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                return null;
            }
        }
        return fontName;
    }

    public int shuffleSubsetNames() {
        PdfDictionary asDict;
        String subsetPrefix;
        int i = 0;
        for (int i2 = 1; i2 < this.xrefObj.size(); i2++) {
            PdfObject pdfObjectRelease = getPdfObjectRelease(i2);
            if (pdfObjectRelease != null && pdfObjectRelease.isDictionary()) {
                PdfDictionary pdfDictionary = (PdfDictionary) pdfObjectRelease;
                if (existsName(pdfDictionary, PdfName.TYPE, PdfName.FONT)) {
                    if (existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.TYPE1) || existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.MMTYPE1) || existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.TRUETYPE)) {
                        String subsetPrefix2 = getSubsetPrefix(pdfDictionary);
                        if (subsetPrefix2 != null) {
                            PdfName pdfName = new PdfName(BaseFont.createSubsetPrefix() + subsetPrefix2.substring(7));
                            pdfDictionary.put(PdfName.BASEFONT, pdfName);
                            setXrefPartialObject(i2, pdfDictionary);
                            i++;
                            PdfDictionary asDict2 = pdfDictionary.getAsDict(PdfName.FONTDESCRIPTOR);
                            if (asDict2 != null) {
                                asDict2.put(PdfName.FONTNAME, pdfName);
                            }
                        }
                    } else if (existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.TYPE0)) {
                        String subsetPrefix3 = getSubsetPrefix(pdfDictionary);
                        PdfArray asArray = pdfDictionary.getAsArray(PdfName.DESCENDANTFONTS);
                        if (asArray != null && !asArray.isEmpty() && (subsetPrefix = getSubsetPrefix((asDict = asArray.getAsDict(0)))) != null) {
                            String strCreateSubsetPrefix = BaseFont.createSubsetPrefix();
                            if (subsetPrefix3 != null) {
                                pdfDictionary.put(PdfName.BASEFONT, new PdfName(strCreateSubsetPrefix + subsetPrefix3.substring(7)));
                            }
                            setXrefPartialObject(i2, pdfDictionary);
                            PdfName pdfName2 = new PdfName(strCreateSubsetPrefix + subsetPrefix.substring(7));
                            asDict.put(PdfName.BASEFONT, pdfName2);
                            i++;
                            PdfDictionary asDict3 = asDict.getAsDict(PdfName.FONTDESCRIPTOR);
                            if (asDict3 != null) {
                                asDict3.put(PdfName.FONTNAME, pdfName2);
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    public int createFakeFontSubsets() {
        String fontName;
        int i = 0;
        for (int i2 = 1; i2 < this.xrefObj.size(); i2++) {
            PdfObject pdfObjectRelease = getPdfObjectRelease(i2);
            if (pdfObjectRelease != null && pdfObjectRelease.isDictionary()) {
                PdfDictionary pdfDictionary = (PdfDictionary) pdfObjectRelease;
                if (existsName(pdfDictionary, PdfName.TYPE, PdfName.FONT) && ((existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.TYPE1) || existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.MMTYPE1) || existsName(pdfDictionary, PdfName.SUBTYPE, PdfName.TRUETYPE)) && getSubsetPrefix(pdfDictionary) == null && (fontName = getFontName(pdfDictionary)) != null)) {
                    String str = BaseFont.createSubsetPrefix() + fontName;
                    PdfDictionary pdfDictionary2 = (PdfDictionary) getPdfObjectRelease(pdfDictionary.get(PdfName.FONTDESCRIPTOR));
                    if (pdfDictionary2 != null && (pdfDictionary2.get(PdfName.FONTFILE) != null || pdfDictionary2.get(PdfName.FONTFILE2) != null || pdfDictionary2.get(PdfName.FONTFILE3) != null)) {
                        PdfDictionary asDict = pdfDictionary.getAsDict(PdfName.FONTDESCRIPTOR);
                        PdfName pdfName = new PdfName(str);
                        pdfDictionary.put(PdfName.BASEFONT, pdfName);
                        asDict.put(PdfName.FONTNAME, pdfName);
                        setXrefPartialObject(i2, pdfDictionary);
                        i++;
                    }
                }
            }
        }
        return i;
    }

    private static PdfArray getNameArray(PdfObject pdfObject) {
        PdfObject pdfObjectRelease;
        PdfObject pdfObjectRelease2;
        if (pdfObject == null || (pdfObjectRelease = getPdfObjectRelease(pdfObject)) == null) {
            return null;
        }
        if (pdfObjectRelease.isArray()) {
            return (PdfArray) pdfObjectRelease;
        }
        if (pdfObjectRelease.isDictionary() && (pdfObjectRelease2 = getPdfObjectRelease(((PdfDictionary) pdfObjectRelease).get(PdfName.f307D))) != null && pdfObjectRelease2.isArray()) {
            return (PdfArray) pdfObjectRelease2;
        }
        return null;
    }

    public HashMap<Object, PdfObject> getNamedDestination() {
        return getNamedDestination(false);
    }

    public HashMap<Object, PdfObject> getNamedDestination(boolean z) {
        HashMap<Object, PdfObject> namedDestinationFromNames = getNamedDestinationFromNames(z);
        namedDestinationFromNames.putAll(getNamedDestinationFromStrings());
        return namedDestinationFromNames;
    }

    public HashMap<String, PdfObject> getNamedDestinationFromNames() {
        return new HashMap<>(getNamedDestinationFromNames(false));
    }

    public HashMap<Object, PdfObject> getNamedDestinationFromNames(boolean z) {
        PdfDictionary pdfDictionary;
        HashMap<Object, PdfObject> map = new HashMap<>();
        if (this.catalog.get(PdfName.DESTS) == null || (pdfDictionary = (PdfDictionary) getPdfObjectRelease(this.catalog.get(PdfName.DESTS))) == null) {
            return map;
        }
        for (PdfName pdfName : pdfDictionary.getKeys()) {
            PdfArray nameArray = getNameArray(pdfDictionary.get(pdfName));
            if (nameArray != null) {
                if (z) {
                    map.put(pdfName, nameArray);
                } else {
                    map.put(PdfName.decodeName(pdfName.toString()), nameArray);
                }
            }
        }
        return map;
    }

    public HashMap<String, PdfObject> getNamedDestinationFromStrings() {
        PdfDictionary pdfDictionary;
        PdfDictionary pdfDictionary2;
        if (this.catalog.get(PdfName.NAMES) != null && (pdfDictionary = (PdfDictionary) getPdfObjectRelease(this.catalog.get(PdfName.NAMES))) != null && (pdfDictionary2 = (PdfDictionary) getPdfObjectRelease(pdfDictionary.get(PdfName.DESTS))) != null) {
            HashMap<String, PdfObject> tree = PdfNameTree.readTree(pdfDictionary2);
            Iterator<Map.Entry<String, PdfObject>> it = tree.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, PdfObject> next = it.next();
                PdfArray nameArray = getNameArray(next.getValue());
                if (nameArray != null) {
                    next.setValue(nameArray);
                } else {
                    it.remove();
                }
            }
            return tree;
        }
        return new HashMap<>();
    }

    public void removeFields() {
        this.pageRefs.resetReleasePage();
        for (int i = 1; i <= this.pageRefs.size(); i++) {
            PdfDictionary pageN = this.pageRefs.getPageN(i);
            PdfArray asArray = pageN.getAsArray(PdfName.ANNOTS);
            if (asArray == null) {
                this.pageRefs.releasePage(i);
            } else {
                int i2 = 0;
                while (i2 < asArray.size()) {
                    PdfObject pdfObjectRelease = getPdfObjectRelease(asArray.getPdfObject(i2));
                    if (pdfObjectRelease != null && pdfObjectRelease.isDictionary() && PdfName.WIDGET.equals(((PdfDictionary) pdfObjectRelease).get(PdfName.SUBTYPE))) {
                        asArray.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                if (asArray.isEmpty()) {
                    pageN.remove(PdfName.ANNOTS);
                } else {
                    this.pageRefs.releasePage(i);
                }
            }
        }
        this.catalog.remove(PdfName.ACROFORM);
        this.pageRefs.resetReleasePage();
    }

    public void removeAnnotations() {
        this.pageRefs.resetReleasePage();
        for (int i = 1; i <= this.pageRefs.size(); i++) {
            PdfDictionary pageN = this.pageRefs.getPageN(i);
            if (pageN.get(PdfName.ANNOTS) == null) {
                this.pageRefs.releasePage(i);
            } else {
                pageN.remove(PdfName.ANNOTS);
            }
        }
        this.catalog.remove(PdfName.ACROFORM);
        this.pageRefs.resetReleasePage();
    }

    public ArrayList<PdfAnnotation.PdfImportedLink> getLinks(int i) {
        this.pageRefs.resetReleasePage();
        ArrayList<PdfAnnotation.PdfImportedLink> arrayList = new ArrayList<>();
        PdfDictionary pageN = this.pageRefs.getPageN(i);
        if (pageN.get(PdfName.ANNOTS) != null) {
            PdfArray asArray = pageN.getAsArray(PdfName.ANNOTS);
            for (int i2 = 0; i2 < asArray.size(); i2++) {
                PdfDictionary pdfDictionary = (PdfDictionary) getPdfObjectRelease(asArray.getPdfObject(i2));
                if (PdfName.LINK.equals(pdfDictionary.get(PdfName.SUBTYPE))) {
                    arrayList.add(new PdfAnnotation.PdfImportedLink(pdfDictionary));
                }
            }
        }
        this.pageRefs.releasePage(i);
        this.pageRefs.resetReleasePage();
        return arrayList;
    }

    private void iterateBookmarks(PdfObject pdfObject, HashMap<Object, PdfObject> map) {
        while (pdfObject != null) {
            replaceNamedDestination(pdfObject, map);
            PdfDictionary pdfDictionary = (PdfDictionary) getPdfObjectRelease(pdfObject);
            PdfObject pdfObject2 = pdfDictionary.get(PdfName.FIRST);
            if (pdfObject2 != null) {
                iterateBookmarks(pdfObject2, map);
            }
            pdfObject = pdfDictionary.get(PdfName.NEXT);
        }
    }

    public void makeRemoteNamedDestinationsLocal() {
        if (this.remoteToLocalNamedDestinations) {
            return;
        }
        this.remoteToLocalNamedDestinations = true;
        HashMap<Object, PdfObject> namedDestination = getNamedDestination(true);
        if (namedDestination.isEmpty()) {
            return;
        }
        for (int i = 1; i <= this.pageRefs.size(); i++) {
            PdfObject pdfObject = this.pageRefs.getPageN(i).get(PdfName.ANNOTS);
            PdfArray pdfArray = (PdfArray) getPdfObject(pdfObject);
            int i2 = this.lastXrefPartial;
            releaseLastXrefPartial();
            if (pdfArray == null) {
                this.pageRefs.releasePage(i);
            } else {
                boolean z = false;
                for (int i3 = 0; i3 < pdfArray.size(); i3++) {
                    PdfObject pdfObject2 = pdfArray.getPdfObject(i3);
                    if (convertNamedDestination(pdfObject2, namedDestination) && !pdfObject2.isIndirect()) {
                        z = true;
                    }
                }
                if (z) {
                    setXrefPartialObject(i2, pdfArray);
                }
                if (!z || pdfObject.isIndirect()) {
                    this.pageRefs.releasePage(i);
                }
            }
        }
    }

    private boolean convertNamedDestination(PdfObject pdfObject, HashMap<Object, PdfObject> map) {
        PdfObject pdfObject2;
        PdfObject pdfObjectRelease;
        PdfObject pdfObject3 = getPdfObject(pdfObject);
        int i = this.lastXrefPartial;
        releaseLastXrefPartial();
        if (pdfObject3 == null || !pdfObject3.isDictionary() || (pdfObject2 = getPdfObject(((PdfDictionary) pdfObject3).get(PdfName.f285A))) == null) {
            return false;
        }
        int i2 = this.lastXrefPartial;
        releaseLastXrefPartial();
        PdfDictionary pdfDictionary = (PdfDictionary) pdfObject2;
        if (!PdfName.GOTOR.equals((PdfName) getPdfObjectRelease(pdfDictionary.get(PdfName.f382S))) || (pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.f307D))) == null) {
            return false;
        }
        boolean zIsName = pdfObjectRelease.isName();
        PdfObject string = pdfObjectRelease;
        if (!zIsName) {
            string = pdfObjectRelease.isString() ? pdfObjectRelease.toString() : null;
        }
        if (((PdfArray) map.get(string)) == null) {
            return false;
        }
        pdfDictionary.remove(PdfName.f320F);
        pdfDictionary.remove(PdfName.NEWWINDOW);
        pdfDictionary.put(PdfName.f382S, PdfName.GOTO);
        setXrefPartialObject(i2, pdfObject2);
        setXrefPartialObject(i, pdfObject3);
        return true;
    }

    public void consolidateNamedDestinations() {
        if (this.consolidateNamedDestinations) {
            return;
        }
        this.consolidateNamedDestinations = true;
        HashMap<Object, PdfObject> namedDestination = getNamedDestination(true);
        if (namedDestination.isEmpty()) {
            return;
        }
        for (int i = 1; i <= this.pageRefs.size(); i++) {
            PdfObject pdfObject = this.pageRefs.getPageN(i).get(PdfName.ANNOTS);
            PdfArray pdfArray = (PdfArray) getPdfObject(pdfObject);
            int i2 = this.lastXrefPartial;
            releaseLastXrefPartial();
            if (pdfArray == null) {
                this.pageRefs.releasePage(i);
            } else {
                boolean z = false;
                for (int i3 = 0; i3 < pdfArray.size(); i3++) {
                    PdfObject pdfObject2 = pdfArray.getPdfObject(i3);
                    if (replaceNamedDestination(pdfObject2, namedDestination) && !pdfObject2.isIndirect()) {
                        z = true;
                    }
                }
                if (z) {
                    setXrefPartialObject(i2, pdfArray);
                }
                if (!z || pdfObject.isIndirect()) {
                    this.pageRefs.releasePage(i);
                }
            }
        }
        PdfDictionary pdfDictionary = (PdfDictionary) getPdfObjectRelease(this.catalog.get(PdfName.OUTLINES));
        if (pdfDictionary == null) {
            return;
        }
        iterateBookmarks(pdfDictionary.get(PdfName.FIRST), namedDestination);
    }

    private boolean replaceNamedDestination(PdfObject pdfObject, HashMap<Object, PdfObject> map) {
        PdfObject pdfObject2 = getPdfObject(pdfObject);
        int i = this.lastXrefPartial;
        releaseLastXrefPartial();
        if (pdfObject2 == null || !pdfObject2.isDictionary()) {
            return false;
        }
        PdfDictionary pdfDictionary = (PdfDictionary) pdfObject2;
        PdfObject pdfObjectRelease = getPdfObjectRelease(pdfDictionary.get(PdfName.DEST));
        Object string = null;
        if (pdfObjectRelease != null) {
            boolean zIsName = pdfObjectRelease.isName();
            PdfObject string2 = pdfObjectRelease;
            if (!zIsName) {
                string2 = pdfObjectRelease.isString() ? pdfObjectRelease.toString() : null;
            }
            PdfArray pdfArray = (PdfArray) map.get(string2);
            if (pdfArray == null) {
                return false;
            }
            pdfDictionary.put(PdfName.DEST, pdfArray);
            setXrefPartialObject(i, pdfObject2);
            return true;
        }
        PdfObject pdfObject3 = getPdfObject(pdfDictionary.get(PdfName.f285A));
        if (pdfObject3 == null) {
            return false;
        }
        int i2 = this.lastXrefPartial;
        releaseLastXrefPartial();
        PdfDictionary pdfDictionary2 = (PdfDictionary) pdfObject3;
        if (!PdfName.GOTO.equals((PdfName) getPdfObjectRelease(pdfDictionary2.get(PdfName.f382S)))) {
            return false;
        }
        PdfObject pdfObjectRelease2 = getPdfObjectRelease(pdfDictionary2.get(PdfName.f307D));
        if (pdfObjectRelease2 != null) {
            if (pdfObjectRelease2.isName()) {
                string = pdfObjectRelease2;
            } else if (pdfObjectRelease2.isString()) {
                string = pdfObjectRelease2.toString();
            }
        }
        PdfArray pdfArray2 = (PdfArray) map.get(string);
        if (pdfArray2 == null) {
            return false;
        }
        pdfDictionary2.put(PdfName.f307D, pdfArray2);
        setXrefPartialObject(i2, pdfObject3);
        setXrefPartialObject(i, pdfObject2);
        return true;
    }

    protected static PdfDictionary duplicatePdfDictionary(PdfDictionary pdfDictionary, PdfDictionary pdfDictionary2, PdfReader pdfReader) {
        if (pdfDictionary2 == null) {
            pdfDictionary2 = new PdfDictionary(pdfDictionary.size());
        }
        for (PdfName pdfName : pdfDictionary.getKeys()) {
            pdfDictionary2.put(pdfName, duplicatePdfObject(pdfDictionary.get(pdfName), pdfReader));
        }
        return pdfDictionary2;
    }

    protected static PdfObject duplicatePdfObject(PdfObject pdfObject, PdfReader pdfReader) {
        if (pdfObject == null) {
            return null;
        }
        int iType = pdfObject.type();
        if (iType == 5) {
            PdfArray pdfArray = (PdfArray) pdfObject;
            PdfArray pdfArray2 = new PdfArray(pdfArray.size());
            ListIterator<PdfObject> listIterator = pdfArray.listIterator();
            while (listIterator.hasNext()) {
                pdfArray2.add(duplicatePdfObject(listIterator.next(), pdfReader));
            }
            return pdfArray2;
        }
        if (iType == 6) {
            return duplicatePdfDictionary((PdfDictionary) pdfObject, null, pdfReader);
        }
        if (iType != 7) {
            if (iType != 10) {
                return pdfObject;
            }
            PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject;
            return new PRIndirectReference(pdfReader, pRIndirectReference.getNumber(), pRIndirectReference.getGeneration());
        }
        PRStream pRStream = (PRStream) pdfObject;
        PRStream pRStream2 = new PRStream(pRStream, (PdfDictionary) null, pdfReader);
        duplicatePdfDictionary(pRStream, pRStream2, pdfReader);
        return pRStream2;
    }

    public void close() {
        try {
            this.tokens.close();
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    protected void removeUnusedNode(PdfObject pdfObject, boolean[] zArr) {
        Object[] objArr;
        int iIntValue;
        PdfName[] pdfNameArr;
        PdfDictionary pdfDictionary;
        int number;
        int number2;
        ArrayList<PdfObject> arrayList;
        Stack stack = new Stack();
        stack.push(pdfObject);
        while (!stack.empty()) {
            Object objPop = stack.pop();
            if (objPop != null) {
                ArrayList<PdfObject> arrayList2 = null;
                if (objPop instanceof PdfObject) {
                    PdfObject pdfObject2 = (PdfObject) objPop;
                    int iType = pdfObject2.type();
                    if (iType == 5) {
                        arrayList = ((PdfArray) pdfObject2).getArrayList();
                        pdfDictionary = null;
                        pdfNameArr = null;
                    } else if (iType == 6 || iType == 7) {
                        PdfDictionary pdfDictionary2 = (PdfDictionary) pdfObject2;
                        PdfName[] pdfNameArr2 = new PdfName[pdfDictionary2.size()];
                        pdfDictionary2.getKeys().toArray(pdfNameArr2);
                        pdfNameArr = pdfNameArr2;
                        pdfDictionary = pdfDictionary2;
                        arrayList = null;
                    } else if (iType == 10) {
                        PRIndirectReference pRIndirectReference = (PRIndirectReference) pdfObject2;
                        int number3 = pRIndirectReference.getNumber();
                        if (!zArr[number3]) {
                            zArr[number3] = true;
                            stack.push(getPdfObjectRelease(pRIndirectReference));
                        }
                    }
                    iIntValue = 0;
                    arrayList2 = arrayList;
                    objArr = null;
                } else {
                    objArr = (Object[]) objPop;
                    if (objArr[0] instanceof ArrayList) {
                        ArrayList<PdfObject> arrayList3 = (ArrayList) objArr[0];
                        iIntValue = ((Integer) objArr[1]).intValue();
                        pdfNameArr = null;
                        arrayList2 = arrayList3;
                        pdfDictionary = null;
                    } else {
                        PdfName[] pdfNameArr3 = (PdfName[]) objArr[0];
                        PdfDictionary pdfDictionary3 = (PdfDictionary) objArr[1];
                        iIntValue = ((Integer) objArr[2]).intValue();
                        pdfNameArr = pdfNameArr3;
                        pdfDictionary = pdfDictionary3;
                    }
                }
                if (arrayList2 != null) {
                    while (iIntValue < arrayList2.size()) {
                        PdfObject pdfObject3 = arrayList2.get(iIntValue);
                        if (pdfObject3.isIndirect() && ((number = ((PRIndirectReference) pdfObject3).getNumber()) >= this.xrefObj.size() || (!this.partial && this.xrefObj.get(number) == null))) {
                            arrayList2.set(iIntValue, PdfNull.PDFNULL);
                            iIntValue++;
                        } else {
                            if (objArr == null) {
                                stack.push(new Object[]{arrayList2, Integer.valueOf(iIntValue + 1)});
                            } else {
                                objArr[1] = Integer.valueOf(iIntValue + 1);
                                stack.push(objArr);
                            }
                            stack.push(pdfObject3);
                            break;
                        }
                    }
                } else {
                    while (iIntValue < pdfNameArr.length) {
                        PdfName pdfName = pdfNameArr[iIntValue];
                        PdfObject pdfObject4 = pdfDictionary.get(pdfName);
                        if (pdfObject4.isIndirect() && ((number2 = ((PRIndirectReference) pdfObject4).getNumber()) < 0 || number2 >= this.xrefObj.size() || (!this.partial && this.xrefObj.get(number2) == null))) {
                            pdfDictionary.put(pdfName, PdfNull.PDFNULL);
                            iIntValue++;
                        } else {
                            if (objArr == null) {
                                stack.push(new Object[]{pdfNameArr, pdfDictionary, Integer.valueOf(iIntValue + 1)});
                            } else {
                                objArr[2] = Integer.valueOf(iIntValue + 1);
                                stack.push(objArr);
                            }
                            stack.push(pdfObject4);
                            break;
                        }
                    }
                }
            }
        }
    }

    public int removeUnusedObjects() {
        int size = this.xrefObj.size();
        boolean[] zArr = new boolean[size];
        removeUnusedNode(this.trailer, zArr);
        int i = 0;
        if (this.partial) {
            for (int i2 = 1; i2 < size; i2++) {
                if (!zArr[i2]) {
                    long[] jArr = this.xref;
                    int i3 = i2 * 2;
                    jArr[i3] = -1;
                    jArr[i3 + 1] = 0;
                    this.xrefObj.set(i2, null);
                    i++;
                }
            }
        } else {
            for (int i4 = 1; i4 < size; i4++) {
                if (!zArr[i4]) {
                    this.xrefObj.set(i4, null);
                    i++;
                }
            }
        }
        return i;
    }

    public AcroFields getAcroFields() {
        return new AcroFields(this, null);
    }

    public String getJavaScript(RandomAccessFileOrArray randomAccessFileOrArray) throws IOException {
        PdfDictionary pdfDictionary;
        PdfObject pdfObjectRelease;
        PdfDictionary pdfDictionary2 = (PdfDictionary) getPdfObjectRelease(this.catalog.get(PdfName.NAMES));
        if (pdfDictionary2 == null || (pdfDictionary = (PdfDictionary) getPdfObjectRelease(pdfDictionary2.get(PdfName.JAVASCRIPT))) == null) {
            return null;
        }
        HashMap<String, PdfObject> tree = PdfNameTree.readTree(pdfDictionary);
        String[] strArr = (String[]) tree.keySet().toArray(new String[tree.size()]);
        Arrays.sort(strArr);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            PdfDictionary pdfDictionary3 = (PdfDictionary) getPdfObjectRelease(tree.get(str));
            if (pdfDictionary3 != null && (pdfObjectRelease = getPdfObjectRelease(pdfDictionary3.get(PdfName.f344JS))) != null) {
                if (pdfObjectRelease.isString()) {
                    stringBuffer.append(((PdfString) pdfObjectRelease).toUnicodeString()).append('\n');
                } else if (pdfObjectRelease.isStream()) {
                    byte[] streamBytes = getStreamBytes((PRStream) pdfObjectRelease, randomAccessFileOrArray);
                    if (streamBytes.length >= 2 && streamBytes[0] == -2 && streamBytes[1] == -1) {
                        stringBuffer.append(PdfEncodings.convertToString(streamBytes, PdfObject.TEXT_UNICODE));
                    } else {
                        stringBuffer.append(PdfEncodings.convertToString(streamBytes, PdfObject.TEXT_PDFDOCENCODING));
                    }
                    stringBuffer.append('\n');
                }
            }
        }
        return stringBuffer.toString();
    }

    public String getJavaScript() throws IOException {
        RandomAccessFileOrArray safeFile = getSafeFile();
        try {
            safeFile.reOpen();
            return getJavaScript(safeFile);
        } finally {
            try {
                safeFile.close();
            } catch (Exception unused) {
            }
        }
    }

    public void selectPages(String str) {
        selectPages(SequenceList.expand(str, getNumberOfPages()));
    }

    public void selectPages(List<Integer> list) {
        selectPages(list, true);
    }

    protected void selectPages(List<Integer> list, boolean z) {
        this.pageRefs.selectPages(list);
        if (z) {
            removeUnusedObjects();
        }
    }

    @Override // com.itextpdf.text.pdf.interfaces.PdfViewerPreferences
    public void setViewerPreferences(int i) {
        this.viewerPreferences.setViewerPreferences(i);
        setViewerPreferences(this.viewerPreferences);
    }

    @Override // com.itextpdf.text.pdf.interfaces.PdfViewerPreferences
    public void addViewerPreference(PdfName pdfName, PdfObject pdfObject) {
        this.viewerPreferences.addViewerPreference(pdfName, pdfObject);
        setViewerPreferences(this.viewerPreferences);
    }

    public void setViewerPreferences(PdfViewerPreferencesImp pdfViewerPreferencesImp) {
        pdfViewerPreferencesImp.addToCatalog(this.catalog);
    }

    public int getSimpleViewerPreferences() {
        return PdfViewerPreferencesImp.getViewerPreferences(this.catalog).getPageLayoutAndMode();
    }

    public boolean isAppendable() {
        return this.appendable;
    }

    public void setAppendable(boolean z) {
        this.appendable = z;
        if (z) {
            getPdfObject(this.trailer.get(PdfName.ROOT));
        }
    }

    public boolean isNewXrefType() {
        return this.newXrefType;
    }

    public long getFileLength() {
        return this.fileLength;
    }

    public boolean isHybridXref() {
        return this.hybridXref;
    }

    static class PageRefs {
        private boolean keepPages;
        private int lastPageRead;
        private ArrayList<PdfDictionary> pageInh;
        private Set<PdfObject> pagesNodes;
        private final PdfReader reader;
        private ArrayList<PRIndirectReference> refsn;
        private IntHashtable refsp;
        private int sizep;

        /* synthetic */ PageRefs(PdfReader pdfReader, C05521 c05521) throws IOException {
            this(pdfReader);
        }

        private PageRefs(PdfReader pdfReader) throws IOException {
            this.lastPageRead = -1;
            this.pagesNodes = new HashSet();
            this.reader = pdfReader;
            if (pdfReader.partial) {
                this.refsp = new IntHashtable();
                this.sizep = ((PdfNumber) PdfReader.getPdfObjectRelease(pdfReader.rootPages.get(PdfName.COUNT))).intValue();
            } else {
                readPages();
            }
        }

        PageRefs(PageRefs pageRefs, PdfReader pdfReader) {
            this.lastPageRead = -1;
            this.pagesNodes = new HashSet();
            this.reader = pdfReader;
            this.sizep = pageRefs.sizep;
            if (pageRefs.refsn != null) {
                this.refsn = new ArrayList<>(pageRefs.refsn);
                for (int i = 0; i < this.refsn.size(); i++) {
                    ArrayList<PRIndirectReference> arrayList = this.refsn;
                    arrayList.set(i, (PRIndirectReference) PdfReader.duplicatePdfObject(arrayList.get(i), pdfReader));
                }
                return;
            }
            this.refsp = (IntHashtable) pageRefs.refsp.clone();
        }

        int size() {
            ArrayList<PRIndirectReference> arrayList = this.refsn;
            if (arrayList != null) {
                return arrayList.size();
            }
            return this.sizep;
        }

        void readPages() throws IOException {
            if (this.refsn != null) {
                return;
            }
            this.refsp = null;
            this.refsn = new ArrayList<>();
            this.pageInh = new ArrayList<>();
            iteratePages((PRIndirectReference) this.reader.catalog.get(PdfName.PAGES));
            this.pageInh = null;
            this.reader.rootPages.put(PdfName.COUNT, new PdfNumber(this.refsn.size()));
        }

        void reReadPages() throws IOException {
            this.refsn = null;
            readPages();
        }

        public PdfDictionary getPageN(int i) {
            return (PdfDictionary) PdfReader.getPdfObject(getPageOrigRef(i));
        }

        public PdfDictionary getPageNRelease(int i) {
            PdfDictionary pageN = getPageN(i);
            releasePage(i);
            return pageN;
        }

        public PRIndirectReference getPageOrigRefRelease(int i) {
            PRIndirectReference pageOrigRef = getPageOrigRef(i);
            releasePage(i);
            return pageOrigRef;
        }

        public PRIndirectReference getPageOrigRef(int i) {
            int i2 = i - 1;
            if (i2 < 0) {
                return null;
            }
            try {
                if (i2 >= size()) {
                    return null;
                }
                ArrayList<PRIndirectReference> arrayList = this.refsn;
                if (arrayList != null) {
                    return arrayList.get(i2);
                }
                int i3 = this.refsp.get(i2);
                if (i3 == 0) {
                    PRIndirectReference singlePage = getSinglePage(i2);
                    if (this.reader.lastXrefPartial == -1) {
                        this.lastPageRead = -1;
                    } else {
                        this.lastPageRead = i2;
                    }
                    this.reader.lastXrefPartial = -1;
                    this.refsp.put(i2, singlePage.getNumber());
                    if (this.keepPages) {
                        this.lastPageRead = -1;
                    }
                    return singlePage;
                }
                if (this.lastPageRead != i2) {
                    this.lastPageRead = -1;
                }
                if (this.keepPages) {
                    this.lastPageRead = -1;
                }
                return new PRIndirectReference(this.reader, i3);
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        }

        void keepPages() {
            IntHashtable intHashtable = this.refsp;
            if (intHashtable == null || this.keepPages) {
                return;
            }
            this.keepPages = true;
            intHashtable.clear();
        }

        public void releasePage(int i) {
            int i2;
            if (this.refsp != null && (i2 = i - 1) >= 0 && i2 < size() && i2 == this.lastPageRead) {
                this.lastPageRead = -1;
                this.reader.lastXrefPartial = this.refsp.get(i2);
                this.reader.releaseLastXrefPartial();
                this.refsp.remove(i2);
            }
        }

        public void resetReleasePage() {
            if (this.refsp == null) {
                return;
            }
            this.lastPageRead = -1;
        }

        void insertPage(int i, PRIndirectReference pRIndirectReference) {
            int i2 = i - 1;
            ArrayList<PRIndirectReference> arrayList = this.refsn;
            if (arrayList != null) {
                if (i2 >= arrayList.size()) {
                    this.refsn.add(pRIndirectReference);
                    return;
                } else {
                    this.refsn.add(i2, pRIndirectReference);
                    return;
                }
            }
            this.sizep++;
            this.lastPageRead = -1;
            if (i2 >= size()) {
                this.refsp.put(size(), pRIndirectReference.getNumber());
                return;
            }
            IntHashtable intHashtable = new IntHashtable((this.refsp.size() + 1) * 2);
            Iterator<IntHashtable.Entry> entryIterator = this.refsp.getEntryIterator();
            while (entryIterator.hasNext()) {
                IntHashtable.Entry next = entryIterator.next();
                int key = next.getKey();
                if (key >= i2) {
                    key++;
                }
                intHashtable.put(key, next.getValue());
            }
            intHashtable.put(i2, pRIndirectReference.getNumber());
            this.refsp = intHashtable;
        }

        private void pushPageAttributes(PdfDictionary pdfDictionary) {
            PdfDictionary pdfDictionary2 = new PdfDictionary();
            if (!this.pageInh.isEmpty()) {
                ArrayList<PdfDictionary> arrayList = this.pageInh;
                pdfDictionary2.putAll(arrayList.get(arrayList.size() - 1));
            }
            for (int i = 0; i < PdfReader.pageInhCandidates.length; i++) {
                PdfObject pdfObject = pdfDictionary.get(PdfReader.pageInhCandidates[i]);
                if (pdfObject != null) {
                    pdfDictionary2.put(PdfReader.pageInhCandidates[i], pdfObject);
                }
            }
            this.pageInh.add(pdfDictionary2);
        }

        private void popPageAttributes() {
            ArrayList<PdfDictionary> arrayList = this.pageInh;
            arrayList.remove(arrayList.size() - 1);
        }

        private void iteratePages(PRIndirectReference pRIndirectReference) throws IOException {
            if (!this.pagesNodes.add(PdfReader.getPdfObject(pRIndirectReference))) {
                throw new InvalidPdfException(MessageLocalization.getComposedMessage("illegal.pages.tree", new Object[0]));
            }
            PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObject(pRIndirectReference);
            if (pdfDictionary == null) {
                return;
            }
            PdfArray asArray = pdfDictionary.getAsArray(PdfName.KIDS);
            if (asArray == null) {
                pdfDictionary.put(PdfName.TYPE, PdfName.PAGE);
                ArrayList<PdfDictionary> arrayList = this.pageInh;
                PdfDictionary pdfDictionary2 = arrayList.get(arrayList.size() - 1);
                for (PdfName pdfName : pdfDictionary2.getKeys()) {
                    if (pdfDictionary.get(pdfName) == null) {
                        pdfDictionary.put(pdfName, pdfDictionary2.get(pdfName));
                    }
                }
                if (pdfDictionary.get(PdfName.MEDIABOX) == null) {
                    pdfDictionary.put(PdfName.MEDIABOX, new PdfArray(new float[]{0.0f, 0.0f, PageSize.LETTER.getRight(), PageSize.LETTER.getTop()}));
                }
                this.refsn.add(pRIndirectReference);
                return;
            }
            pdfDictionary.put(PdfName.TYPE, PdfName.PAGES);
            pushPageAttributes(pdfDictionary);
            for (int i = 0; i < asArray.size(); i++) {
                PdfObject pdfObject = asArray.getPdfObject(i);
                if (!pdfObject.isIndirect()) {
                    while (i < asArray.size()) {
                        asArray.remove(i);
                    }
                    break;
                }
                iteratePages((PRIndirectReference) pdfObject);
            }
            popPageAttributes();
        }

        protected PRIndirectReference getSinglePage(int i) {
            PdfDictionary pdfDictionary = new PdfDictionary();
            PdfDictionary pdfDictionary2 = this.reader.rootPages;
            int i2 = 0;
            while (true) {
                for (int i3 = 0; i3 < PdfReader.pageInhCandidates.length; i3++) {
                    PdfObject pdfObject = pdfDictionary2.get(PdfReader.pageInhCandidates[i3]);
                    if (pdfObject != null) {
                        pdfDictionary.put(PdfReader.pageInhCandidates[i3], pdfObject);
                    }
                }
                ListIterator<PdfObject> listIterator = ((PdfArray) PdfReader.getPdfObjectRelease(pdfDictionary2.get(PdfName.KIDS))).listIterator();
                while (listIterator.hasNext()) {
                    PRIndirectReference pRIndirectReference = (PRIndirectReference) listIterator.next();
                    PdfDictionary pdfDictionary3 = (PdfDictionary) PdfReader.getPdfObject(pRIndirectReference);
                    int i4 = this.reader.lastXrefPartial;
                    PdfObject pdfObjectRelease = PdfReader.getPdfObjectRelease(pdfDictionary3.get(PdfName.COUNT));
                    this.reader.lastXrefPartial = i4;
                    int iIntValue = ((pdfObjectRelease == null || pdfObjectRelease.type() != 2) ? 1 : ((PdfNumber) pdfObjectRelease).intValue()) + i2;
                    if (i < iIntValue) {
                        if (pdfObjectRelease == null) {
                            pdfDictionary3.mergeDifferent(pdfDictionary);
                            return pRIndirectReference;
                        }
                        this.reader.releaseLastXrefPartial();
                        pdfDictionary2 = pdfDictionary3;
                        break;
                    }
                    this.reader.releaseLastXrefPartial();
                    i2 = iIntValue;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void selectPages(List<Integer> list) {
            IntHashtable intHashtable = new IntHashtable();
            ArrayList arrayList = new ArrayList();
            int size = size();
            for (Integer num : list) {
                int iIntValue = num.intValue();
                if (iIntValue >= 1 && iIntValue <= size && intHashtable.put(iIntValue, 1) == 0) {
                    arrayList.add(num);
                }
            }
            if (this.reader.partial) {
                for (int i = 1; i <= size; i++) {
                    getPageOrigRef(i);
                    resetReleasePage();
                }
            }
            PRIndirectReference pRIndirectReference = (PRIndirectReference) this.reader.catalog.get(PdfName.PAGES);
            PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObject(pRIndirectReference);
            ArrayList<PRIndirectReference> arrayList2 = new ArrayList<>(arrayList.size());
            PdfArray pdfArray = new PdfArray();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                int iIntValue2 = ((Integer) arrayList.get(i2)).intValue();
                PRIndirectReference pageOrigRef = getPageOrigRef(iIntValue2);
                resetReleasePage();
                pdfArray.add(pageOrigRef);
                arrayList2.add(pageOrigRef);
                getPageN(iIntValue2).put(PdfName.PARENT, pRIndirectReference);
            }
            AcroFields acroFields = this.reader.getAcroFields();
            boolean z = acroFields.getFields().size() > 0;
            for (int i3 = 1; i3 <= size; i3++) {
                if (!intHashtable.containsKey(i3)) {
                    if (z) {
                        acroFields.removeFieldsFromPage(i3);
                    }
                    int number = getPageOrigRef(i3).getNumber();
                    this.reader.xrefObj.set(number, null);
                    if (this.reader.partial) {
                        int i4 = number * 2;
                        this.reader.xref[i4] = -1;
                        this.reader.xref[i4 + 1] = 0;
                    }
                }
            }
            pdfDictionary.put(PdfName.COUNT, new PdfNumber(arrayList.size()));
            pdfDictionary.put(PdfName.KIDS, pdfArray);
            this.refsp = null;
            this.refsn = arrayList2;
        }
    }

    PdfIndirectReference getCryptoRef() {
        if (this.cryptoRef == null) {
            return null;
        }
        return new PdfIndirectReference(0, this.cryptoRef.getNumber(), this.cryptoRef.getGeneration());
    }

    public boolean hasUsageRights() {
        PdfDictionary asDict = this.catalog.getAsDict(PdfName.PERMS);
        if (asDict == null) {
            return false;
        }
        return asDict.contains(PdfName.f403UR) || asDict.contains(PdfName.UR3);
    }

    public void removeUsageRights() {
        PdfDictionary asDict = this.catalog.getAsDict(PdfName.PERMS);
        if (asDict == null) {
            return;
        }
        asDict.remove(PdfName.f403UR);
        asDict.remove(PdfName.UR3);
        if (asDict.size() == 0) {
            this.catalog.remove(PdfName.PERMS);
        }
    }

    public int getCertificationLevel() {
        PdfDictionary asDict;
        PdfArray asArray;
        PdfDictionary asDict2;
        PdfDictionary asDict3;
        PdfNumber asNumber;
        PdfDictionary asDict4 = this.catalog.getAsDict(PdfName.PERMS);
        if (asDict4 == null || (asDict = asDict4.getAsDict(PdfName.DOCMDP)) == null || (asArray = asDict.getAsArray(PdfName.REFERENCE)) == null || asArray.size() == 0 || (asDict2 = asArray.getAsDict(0)) == null || (asDict3 = asDict2.getAsDict(PdfName.TRANSFORMPARAMS)) == null || (asNumber = asDict3.getAsNumber(PdfName.f363P)) == null) {
            return 0;
        }
        return asNumber.intValue();
    }

    public final boolean isOpenedWithFullPermissions() {
        return !this.encrypted || this.ownerPasswordUsed || unethicalreading;
    }

    public int getCryptoMode() {
        PdfEncryption pdfEncryption = this.decrypt;
        if (pdfEncryption == null) {
            return -1;
        }
        return pdfEncryption.getCryptoMode();
    }

    public boolean isMetadataEncrypted() {
        PdfEncryption pdfEncryption = this.decrypt;
        if (pdfEncryption == null) {
            return false;
        }
        return pdfEncryption.isMetadataEncrypted();
    }

    public byte[] computeUserPassword() {
        if (this.encrypted && this.ownerPasswordUsed) {
            return this.decrypt.computeUserPassword(this.password);
        }
        return null;
    }
}
