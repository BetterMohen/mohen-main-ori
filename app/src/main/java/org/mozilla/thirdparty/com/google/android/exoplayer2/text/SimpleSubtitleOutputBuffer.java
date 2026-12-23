package org.mozilla.thirdparty.com.google.android.exoplayer2.text;

/* JADX INFO: loaded from: classes3.dex */
final class SimpleSubtitleOutputBuffer extends SubtitleOutputBuffer {
    private final SimpleSubtitleDecoder owner;

    public SimpleSubtitleOutputBuffer(SimpleSubtitleDecoder simpleSubtitleDecoder) {
        this.owner = simpleSubtitleDecoder;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.text.SubtitleOutputBuffer, org.mozilla.thirdparty.com.google.android.exoplayer2.decoder.OutputBuffer
    public final void release() {
        this.owner.releaseOutputBuffer((SubtitleOutputBuffer) this);
    }
}
