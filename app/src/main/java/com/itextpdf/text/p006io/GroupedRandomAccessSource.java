package com.itextpdf.text.p006io;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class GroupedRandomAccessSource implements RandomAccessSource {
    private SourceEntry currentSourceEntry;
    private final long size;
    private final SourceEntry[] sources;

    protected void sourceInUse(RandomAccessSource randomAccessSource) throws IOException {
    }

    protected void sourceReleased(RandomAccessSource randomAccessSource) throws IOException {
    }

    public GroupedRandomAccessSource(RandomAccessSource[] randomAccessSourceArr) throws IOException {
        this.sources = new SourceEntry[randomAccessSourceArr.length];
        long length = 0;
        for (int i = 0; i < randomAccessSourceArr.length; i++) {
            this.sources[i] = new SourceEntry(i, randomAccessSourceArr[i], length);
            length += randomAccessSourceArr[i].length();
        }
        this.size = length;
        SourceEntry sourceEntry = this.sources[randomAccessSourceArr.length - 1];
        this.currentSourceEntry = sourceEntry;
        sourceInUse(sourceEntry.source);
    }

    protected int getStartingSourceIndex(long j) {
        if (j >= this.currentSourceEntry.firstByte) {
            return this.currentSourceEntry.index;
        }
        return 0;
    }

    private SourceEntry getSourceEntryForOffset(long j) throws IOException {
        if (j >= this.size) {
            return null;
        }
        if (j >= this.currentSourceEntry.firstByte && j <= this.currentSourceEntry.lastByte) {
            return this.currentSourceEntry;
        }
        sourceReleased(this.currentSourceEntry.source);
        int startingSourceIndex = getStartingSourceIndex(j);
        while (true) {
            SourceEntry[] sourceEntryArr = this.sources;
            if (startingSourceIndex >= sourceEntryArr.length) {
                return null;
            }
            if (j >= sourceEntryArr[startingSourceIndex].firstByte && j <= this.sources[startingSourceIndex].lastByte) {
                SourceEntry sourceEntry = this.sources[startingSourceIndex];
                this.currentSourceEntry = sourceEntry;
                sourceInUse(sourceEntry.source);
                return this.currentSourceEntry;
            }
            startingSourceIndex++;
        }
    }

    @Override // com.itextpdf.text.p006io.RandomAccessSource
    public int get(long j) throws IOException {
        SourceEntry sourceEntryForOffset = getSourceEntryForOffset(j);
        if (sourceEntryForOffset == null) {
            return -1;
        }
        return sourceEntryForOffset.source.get(sourceEntryForOffset.offsetN(j));
    }

    @Override // com.itextpdf.text.p006io.RandomAccessSource
    public int get(long j, byte[] bArr, int i, int i2) throws IOException {
        SourceEntry sourceEntryForOffset = getSourceEntryForOffset(j);
        if (sourceEntryForOffset == null) {
            return -1;
        }
        int i3 = i2;
        long jOffsetN = sourceEntryForOffset.offsetN(j);
        while (i3 > 0 && sourceEntryForOffset != null && jOffsetN <= sourceEntryForOffset.source.length()) {
            int i4 = sourceEntryForOffset.source.get(jOffsetN, bArr, i, i3);
            if (i4 == -1) {
                break;
            }
            i += i4;
            j += (long) i4;
            i3 -= i4;
            jOffsetN = 0;
            sourceEntryForOffset = getSourceEntryForOffset(j);
        }
        if (i3 == i2) {
            return -1;
        }
        return i2 - i3;
    }

    @Override // com.itextpdf.text.p006io.RandomAccessSource
    public long length() {
        return this.size;
    }

    @Override // com.itextpdf.text.p006io.RandomAccessSource
    public void close() throws IOException {
        for (SourceEntry sourceEntry : this.sources) {
            sourceEntry.source.close();
        }
    }

    private static class SourceEntry {
        final long firstByte;
        final int index;
        final long lastByte;
        final RandomAccessSource source;

        public SourceEntry(int i, RandomAccessSource randomAccessSource, long j) {
            this.index = i;
            this.source = randomAccessSource;
            this.firstByte = j;
            this.lastByte = (j + randomAccessSource.length()) - 1;
        }

        public long offsetN(long j) {
            return j - this.firstByte;
        }
    }
}
