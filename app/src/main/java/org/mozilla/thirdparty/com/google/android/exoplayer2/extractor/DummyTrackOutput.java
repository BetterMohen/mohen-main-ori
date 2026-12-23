package org.mozilla.thirdparty.com.google.android.exoplayer2.extractor;

import java.io.EOFException;
import java.io.IOException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes3.dex */
public final class DummyTrackOutput implements TrackOutput {
    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.TrackOutput
    public void format(Format format) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.TrackOutput
    public void sampleMetadata(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.TrackOutput
    public int sampleData(ExtractorInput extractorInput, int i, boolean z) throws InterruptedException, IOException {
        int iSkip = extractorInput.skip(i);
        if (iSkip != -1) {
            return iSkip;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(i);
    }
}
