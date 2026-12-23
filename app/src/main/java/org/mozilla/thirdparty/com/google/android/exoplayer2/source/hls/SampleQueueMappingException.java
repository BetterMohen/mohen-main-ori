package org.mozilla.thirdparty.com.google.android.exoplayer2.source.hls;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super("Unable to bind a sample queue to TrackGroup with mime type " + str + LatexConstant.DECIMAL_POINT);
    }
}
