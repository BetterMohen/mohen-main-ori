package org.mozilla.gecko.media;

import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.List;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ExoPlaybackException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.RendererCapabilities;
import org.mozilla.thirdparty.com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoHlsAudioRenderer extends GeckoHlsRendererBase {
    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleReconfiguration(DecoderInputBuffer decoderInputBuffer) {
    }

    public GeckoHlsAudioRenderer(GeckoHlsPlayer.ComponentEventDispatcher componentEventDispatcher) {
        super(1, componentEventDispatcher);
        assertTrue(Build.VERSION.SDK_INT >= 16);
        this.LOGTAG = getClass().getSimpleName();
        this.DEBUG = false;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(Format format) {
        String str = format.sampleMimeType;
        if (!MimeTypes.isAudio(str)) {
            return RendererCapabilities.create(0);
        }
        List<MediaCodecInfo> decoderInfos = null;
        try {
            decoderInfos = MediaCodecSelector.DEFAULT.getDecoderInfos(str, false, false);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            Log.e(this.LOGTAG, e.getMessage());
        }
        boolean z = true;
        if (decoderInfos == null || decoderInfos.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        MediaCodecInfo mediaCodecInfo = decoderInfos.get(0);
        if (Build.VERSION.SDK_INT >= 21 && ((format.sampleRate != -1 && !mediaCodecInfo.isAudioSampleRateSupportedV21(format.sampleRate)) || (format.channelCount != -1 && !mediaCodecInfo.isAudioChannelCountSupportedV21(format.channelCount)))) {
            z = false;
        }
        return RendererCapabilities.create(z ? 4 : 3, 8, 0);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected final void createInputBuffer() {
        this.mInputBuffer = null;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void resetRenderer() {
        this.mInputBuffer = null;
        this.mInitialized = false;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleFormatRead(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        onInputFormatChanged(this.mFormatHolder.format);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleEndOfStream(DecoderInputBuffer decoderInputBuffer) {
        this.mInputStreamEnded = true;
        this.mDemuxedInputSamples.offer(GeckoHLSSample.EOS);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleSamplePreparation(DecoderInputBuffer decoderInputBuffer) {
        int iLimit = decoderInputBuffer.data.limit();
        byte[] bArr = new byte[iLimit];
        decoderInputBuffer.data.get(bArr, 0, iLimit);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.mInputBuffer = decoderInputBuffer.data;
        this.mInputBuffer.clear();
        MediaCodec.CryptoInfo frameworkCryptoInfoV16 = decoderInputBuffer.isEncrypted() ? decoderInputBuffer.cryptoInfo.getFrameworkCryptoInfoV16() : null;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, iLimit, decoderInputBuffer.timeUs, (decoderInputBuffer.isKeyFrame() ? 1 : 0) | 0 | (decoderInputBuffer.isEndOfStream() ? 4 : 0));
        assertTrue(this.mFormats.size() >= 0);
        this.mDemuxedInputSamples.offer(GeckoHLSSample.create(byteBufferWrap, bufferInfo, frameworkCryptoInfoV16, this.mFormats.size() - 1));
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected boolean clearInputSamplesQueue() {
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "clearInputSamplesQueue");
        }
        this.mDemuxedInputSamples.clear();
        return true;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void notifyPlayerInputFormatChanged(Format format) {
        this.mPlayerEventDispatcher.onAudioInputFormatChanged(format);
    }
}
