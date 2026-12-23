package org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ogg;

import java.io.IOException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ExtractorInput;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.SeekMap;

/* JADX INFO: loaded from: classes3.dex */
interface OggSeeker {
    SeekMap createSeekMap();

    long read(ExtractorInput extractorInput) throws InterruptedException, IOException;

    void startSeek(long j);
}
