package com.itextpdf.text.pdf.fonts.otf;

import com.itextpdf.text.pdf.RandomAccessFileOrArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class GlyphPositioningTableReader extends OpenTypeFontTableReader {
    public GlyphPositioningTableReader(RandomAccessFileOrArray randomAccessFileOrArray, int i) throws IOException {
        super(randomAccessFileOrArray, i);
    }

    public void read() throws FontReadingException {
        startReadingTable();
    }

    @Override // com.itextpdf.text.pdf.fonts.otf.OpenTypeFontTableReader
    protected void readSubTable(int i, int i2) throws IOException {
        if (i == 1) {
            readLookUpType_1(i2);
            return;
        }
        if (i == 4) {
            readLookUpType_4(i2);
        } else if (i == 8) {
            readLookUpType_8(i2);
        } else {
            System.err.println("The lookupType " + i + " is not yet supported by GlyphPositioningTableReader");
        }
    }

    private void readLookUpType_1(int i) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        if (s == 1) {
            LOG.debug("Reading `Look Up Type 1, Format 1` ....");
            short s2 = this.f473rf.readShort();
            short s3 = this.f473rf.readShort();
            if ((s3 & 1) == 1) {
                LOG.debug("xPlacement=" + ((int) this.f473rf.readShort()));
            }
            if ((s3 & 2) == 2) {
                LOG.debug("yPlacement=" + ((int) this.f473rf.readShort()));
            }
            LOG.debug("glyphCodes=" + readCoverageFormat(i + s2));
            return;
        }
        System.err.println("The PosFormat " + ((int) s) + " for `LookupType 1` is not yet supported by GlyphPositioningTableReader");
    }

    private void readLookUpType_4(int i) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        if (s == 1) {
            LOG.debug("Reading `Look Up Type 4, Format 1` ....");
            short s2 = this.f473rf.readShort();
            short s3 = this.f473rf.readShort();
            short s4 = this.f473rf.readShort();
            short s5 = this.f473rf.readShort();
            short s6 = this.f473rf.readShort();
            LOG.debug("markCoverages=" + readCoverageFormat(s2 + i));
            LOG.debug("baseCoverages=" + readCoverageFormat(s3 + i));
            readMarkArrayTable(s5 + i);
            readBaseArrayTable(i + s6, s4);
            return;
        }
        System.err.println("The posFormat " + ((int) s) + " is not supported by GlyphPositioningTableReader");
    }

    private void readLookUpType_8(int i) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        if (s == 3) {
            LOG.debug("Reading `Look Up Type 8, Format 3` ....");
            readChainingContextPositioningFormat_3(i);
        } else {
            System.err.println("The posFormat " + ((int) s) + " for `Look Up Type 8` is not supported by GlyphPositioningTableReader");
        }
    }

    private void readChainingContextPositioningFormat_3(int i) throws IOException {
        short s = this.f473rf.readShort();
        LOG.debug("backtrackGlyphCount=" + ((int) s));
        ArrayList arrayList = new ArrayList(s);
        for (int i2 = 0; i2 < s; i2++) {
            arrayList.add(Integer.valueOf(this.f473rf.readShort()));
        }
        short s2 = this.f473rf.readShort();
        LOG.debug("inputGlyphCount=" + ((int) s2));
        ArrayList arrayList2 = new ArrayList(s2);
        for (int i3 = 0; i3 < s2; i3++) {
            arrayList2.add(Integer.valueOf(this.f473rf.readShort()));
        }
        short s3 = this.f473rf.readShort();
        LOG.debug("lookaheadGlyphCount=" + ((int) s3));
        ArrayList arrayList3 = new ArrayList(s3);
        for (int i4 = 0; i4 < s3; i4++) {
            arrayList3.add(Integer.valueOf(this.f473rf.readShort()));
        }
        short s4 = this.f473rf.readShort();
        LOG.debug("posCount=" + ((int) s4));
        ArrayList arrayList4 = new ArrayList(s4);
        for (int i5 = 0; i5 < s4; i5++) {
            short s5 = this.f473rf.readShort();
            short s6 = this.f473rf.readShort();
            LOG.debug("sequenceIndex=" + ((int) s5) + ", lookupListIndex=" + ((int) s6));
            arrayList4.add(new PosLookupRecord(s5, s6));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LOG.debug("backtrackGlyphs=" + readCoverageFormat(((Integer) it.next()).intValue() + i));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            LOG.debug("inputGlyphs=" + readCoverageFormat(((Integer) it2.next()).intValue() + i));
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            LOG.debug("lookaheadGlyphs=" + readCoverageFormat(((Integer) it3.next()).intValue() + i));
        }
    }

    private void readMarkArrayTable(int i) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < s; i2++) {
            arrayList.add(readMarkRecord());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            readAnchorTable(((MarkRecord) it.next()).markAnchorOffset + i);
        }
    }

    private MarkRecord readMarkRecord() throws IOException {
        return new MarkRecord(this.f473rf.readShort(), this.f473rf.readShort());
    }

    private void readAnchorTable(int i) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        if (s != 1) {
            System.err.println("The extra features of the AnchorFormat " + ((int) s) + " will not be used");
        }
        this.f473rf.readShort();
        this.f473rf.readShort();
    }

    private void readBaseArrayTable(int i, int i2) throws IOException {
        this.f473rf.seek(i);
        short s = this.f473rf.readShort();
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < s; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                hashSet.add(Integer.valueOf(this.f473rf.readShort()));
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            readAnchorTable(((Integer) it.next()).intValue() + i);
        }
    }

    static class MarkRecord {
        final int markAnchorOffset;
        final int markClass;

        public MarkRecord(int i, int i2) {
            this.markClass = i;
            this.markAnchorOffset = i2;
        }
    }

    static class PosLookupRecord {
        final int lookupListIndex;
        final int sequenceIndex;

        public PosLookupRecord(int i, int i2) {
            this.sequenceIndex = i;
            this.lookupListIndex = i2;
        }
    }
}
