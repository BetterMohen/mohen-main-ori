package org.mozilla.thirdparty.com.google.android.exoplayer2.text;

import org.mozilla.thirdparty.com.google.android.exoplayer2.decoder.Decoder;

/* JADX INFO: loaded from: classes3.dex */
public interface SubtitleDecoder extends Decoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> {
    void setPositionUs(long j);
}
