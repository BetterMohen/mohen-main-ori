package org.mozilla.gecko.media;

import android.media.MediaCodec;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoHLSSample {
    public static final GeckoHLSSample EOS;

    @WrapForJNI
    public final MediaCodec.CryptoInfo cryptoInfo;

    @WrapForJNI
    public long duration = Long.MAX_VALUE;

    @WrapForJNI
    public final int formatIndex;

    @WrapForJNI
    public final MediaCodec.BufferInfo info;
    private ByteBuffer mBuffer;

    static {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, 0, Long.MIN_VALUE, 4);
        EOS = new GeckoHLSSample(null, bufferInfo, null, 0);
    }

    @WrapForJNI
    public void writeToByteBuffer(ByteBuffer byteBuffer) throws IOException {
        if (this.mBuffer == null || byteBuffer == null || this.info.size <= 0) {
            return;
        }
        byteBuffer.put(this.mBuffer);
    }

    @WrapForJNI
    public boolean isEOS() {
        return (this.info.flags & 4) != 0;
    }

    @WrapForJNI
    public boolean isKeyFrame() {
        return (this.info.flags & 1) != 0;
    }

    public static GeckoHLSSample create(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, MediaCodec.CryptoInfo cryptoInfo, int i) {
        return new GeckoHLSSample(byteBuffer, bufferInfo, cryptoInfo, i);
    }

    private GeckoHLSSample(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, MediaCodec.CryptoInfo cryptoInfo, int i) {
        this.formatIndex = i;
        this.mBuffer = byteBuffer;
        this.info = bufferInfo;
        this.cryptoInfo = cryptoInfo;
    }

    public String toString() {
        if (isEOS()) {
            return "EOS GeckoHLSSample";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{ info=").append("{ offset=").append(this.info.offset).append(", size=").append(this.info.size).append(", pts=").append(this.info.presentationTimeUs).append(", duration=").append(this.duration).append(", flags=").append(Integer.toHexString(this.info.flags)).append(" }").append(" }");
        return sb.toString();
    }
}
