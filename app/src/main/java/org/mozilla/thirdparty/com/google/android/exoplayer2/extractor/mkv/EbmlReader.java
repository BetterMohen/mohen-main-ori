package org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.mkv;

import java.io.IOException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes3.dex */
interface EbmlReader {
    void init(EbmlProcessor ebmlProcessor);

    boolean read(ExtractorInput extractorInput) throws InterruptedException, IOException;

    void reset();
}
