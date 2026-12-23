package org.mozilla.thirdparty.com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class DummyExtractorOutput implements ExtractorOutput {
    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ExtractorOutput
    public void endTracks() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ExtractorOutput
    public TrackOutput track(int i, int i2) {
        return new DummyTrackOutput();
    }
}
