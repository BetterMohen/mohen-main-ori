package org.mozilla.gecko.media;

import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ExoPlaybackException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.RendererCapabilities;
import org.mozilla.thirdparty.com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import org.mozilla.thirdparty.com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoHlsVideoRenderer extends GeckoHlsRendererBase {
    private byte[] mCSDInfo;
    private CodecMaxValues mCodecMaxValues;
    private ConcurrentLinkedQueue<GeckoHLSSample> mDemuxedNoDurationSamples;
    private RECONFIGURATION_STATE mRendererReconfigurationState;
    private boolean mRendererReconfigured;
    private Format[] mStreamFormats;

    private enum RECONFIGURATION_STATE {
        NONE,
        WRITE_PENDING,
        QUEUE_PENDING
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer, org.mozilla.thirdparty.com.google.android.exoplayer2.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public GeckoHlsVideoRenderer(GeckoHlsPlayer.ComponentEventDispatcher componentEventDispatcher) {
        super(2, componentEventDispatcher);
        this.mRendererReconfigurationState = RECONFIGURATION_STATE.NONE;
        this.mDemuxedNoDurationSamples = new ConcurrentLinkedQueue<>();
        this.mCSDInfo = null;
        assertTrue(Build.VERSION.SDK_INT >= 16);
        this.LOGTAG = getClass().getSimpleName();
        this.DEBUG = false;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(Format format) {
        List<MediaCodecInfo> decoderInfos;
        String str = format.sampleMimeType;
        if (!MimeTypes.isVideo(str)) {
            return RendererCapabilities.create(0);
        }
        MediaCodecInfo mediaCodecInfo = null;
        try {
            decoderInfos = MediaCodecSelector.DEFAULT.getDecoderInfos(str, false, false);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            Log.e(this.LOGTAG, e.getMessage());
            decoderInfos = null;
        }
        if (decoderInfos == null || decoderInfos.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        boolean zIsVideoSizeAndRateSupportedV21 = false;
        for (MediaCodecInfo mediaCodecInfo2 : decoderInfos) {
            if (mediaCodecInfo2.isCodecSupported(format)) {
                zIsVideoSizeAndRateSupportedV21 = true;
                mediaCodecInfo = mediaCodecInfo2;
            }
        }
        if (zIsVideoSizeAndRateSupportedV21 && format.width > 0 && format.height > 0) {
            if (Build.VERSION.SDK_INT < 21) {
                try {
                    zIsVideoSizeAndRateSupportedV21 = format.width * format.height <= MediaCodecUtil.maxH264DecodableFrameSize();
                } catch (MediaCodecUtil.DecoderQueryException e2) {
                    Log.e(this.LOGTAG, e2.getMessage());
                }
                if (!zIsVideoSizeAndRateSupportedV21 && this.DEBUG) {
                    Log.d(this.LOGTAG, "Check [legacyFrameSize, " + format.width + "x" + format.height + LatexConstant.Bracket_Right);
                }
            } else {
                zIsVideoSizeAndRateSupportedV21 = mediaCodecInfo.isVideoSizeAndRateSupportedV21(format.width, format.height, format.frameRate);
            }
        }
        return RendererCapabilities.create(zIsVideoSizeAndRateSupportedV21 ? 4 : 3, (mediaCodecInfo == null || !mediaCodecInfo.adaptive) ? 8 : 16, 0);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected final void createInputBuffer() throws ExoPlaybackException {
        assertTrue(this.mFormats.size() > 0);
        CodecMaxValues codecMaxValues = getCodecMaxValues(this.mFormats.get(this.mFormats.size() - 1), this.mStreamFormats);
        this.mCodecMaxValues = codecMaxValues;
        try {
            this.mInputBuffer = ByteBuffer.wrap(new byte[codecMaxValues.inputSize]);
        } catch (OutOfMemoryError e) {
            Log.e(this.LOGTAG, "cannot allocate input buffer of size " + this.mCodecMaxValues.inputSize, e);
            throw ExoPlaybackException.createForRenderer(new Exception(e), getIndex(), this.mFormats.isEmpty() ? null : getFormat(this.mFormats.size() - 1), 4);
        }
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void resetRenderer() {
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "[resetRenderer] mInitialized = " + this.mInitialized);
        }
        if (this.mInitialized) {
            this.mRendererReconfigured = false;
            this.mRendererReconfigurationState = RECONFIGURATION_STATE.NONE;
            this.mInputBuffer = null;
            this.mCSDInfo = null;
            this.mInitialized = false;
        }
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleReconfiguration(DecoderInputBuffer decoderInputBuffer) {
        assertTrue(this.mFormats.size() > 0);
        if (this.mRendererReconfigurationState == RECONFIGURATION_STATE.WRITE_PENDING) {
            if (decoderInputBuffer.data == null) {
                if (this.DEBUG) {
                    Log.d(this.LOGTAG, "[feedInput][WRITE_PENDING] bufferForRead.data is not initialized.");
                    return;
                }
                return;
            }
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "[feedInput][WRITE_PENDING] put initialization data");
            }
            Format format = this.mFormats.get(this.mFormats.size() - 1);
            for (int i = 0; i < format.initializationData.size(); i++) {
                decoderInputBuffer.data.put(format.initializationData.get(i));
            }
            this.mRendererReconfigurationState = RECONFIGURATION_STATE.QUEUE_PENDING;
        }
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleFormatRead(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.mRendererReconfigurationState == RECONFIGURATION_STATE.QUEUE_PENDING) {
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "[feedInput][QUEUE_PENDING] 2 formats in a row.");
            }
            decoderInputBuffer.clear();
            this.mRendererReconfigurationState = RECONFIGURATION_STATE.WRITE_PENDING;
        }
        onInputFormatChanged(this.mFormatHolder.format);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleEndOfStream(DecoderInputBuffer decoderInputBuffer) {
        if (this.mRendererReconfigurationState == RECONFIGURATION_STATE.QUEUE_PENDING) {
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "[feedInput][QUEUE_PENDING] isEndOfStream.");
            }
            decoderInputBuffer.clear();
            this.mRendererReconfigurationState = RECONFIGURATION_STATE.WRITE_PENDING;
        }
        this.mInputStreamEnded = true;
        calculatDuration(GeckoHLSSample.EOS);
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void handleSamplePreparation(DecoderInputBuffer decoderInputBuffer) {
        byte[] bArr = this.mCSDInfo;
        int length = bArr != null ? bArr.length : 0;
        int iLimit = decoderInputBuffer.data.limit();
        int i = decoderInputBuffer.isKeyFrame() ? length + iLimit : iLimit;
        byte[] bArr2 = new byte[i];
        if (decoderInputBuffer.isKeyFrame()) {
            System.arraycopy(this.mCSDInfo, 0, bArr2, 0, length);
            decoderInputBuffer.data.get(bArr2, length, iLimit);
        } else {
            decoderInputBuffer.data.get(bArr2, 0, iLimit);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
        this.mInputBuffer = decoderInputBuffer.data;
        this.mInputBuffer.clear();
        MediaCodec.CryptoInfo frameworkCryptoInfoV16 = decoderInputBuffer.isEncrypted() ? decoderInputBuffer.cryptoInfo.getFrameworkCryptoInfoV16() : null;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, i, decoderInputBuffer.timeUs, (decoderInputBuffer.isKeyFrame() ? 1 : 0) | 0 | (decoderInputBuffer.isEndOfStream() ? 4 : 0));
        assertTrue(this.mFormats.size() > 0);
        calculatDuration(GeckoHLSSample.create(byteBufferWrap, bufferInfo, frameworkCryptoInfoV16, this.mFormats.size() - 1));
        this.mRendererReconfigurationState = RECONFIGURATION_STATE.NONE;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase, org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer
    protected void onPositionReset(long j, boolean z) {
        super.onPositionReset(j, z);
        if (this.mInitialized && this.mRendererReconfigured && this.mFormats.size() != 0) {
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "[onPositionReset] WRITE_PENDING");
            }
            this.mRendererReconfigurationState = RECONFIGURATION_STATE.WRITE_PENDING;
        }
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected boolean clearInputSamplesQueue() {
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "clearInputSamplesQueue");
        }
        this.mDemuxedInputSamples.clear();
        this.mDemuxedNoDurationSamples.clear();
        return true;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected boolean canReconfigure(Format format, Format format2) {
        boolean z = areAdaptationCompatible(format, format2) && format2.width <= this.mCodecMaxValues.width && format2.height <= this.mCodecMaxValues.height && format2.maxInputSize <= this.mCodecMaxValues.inputSize;
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "[canReconfigure] : " + z);
        }
        return z;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void prepareReconfiguration() {
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "[onInputFormatChanged] starting reconfiguration !");
        }
        this.mRendererReconfigured = true;
        this.mRendererReconfigurationState = RECONFIGURATION_STATE.WRITE_PENDING;
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void updateCSDInfo(Format format) {
        int length = 0;
        for (int i = 0; i < format.initializationData.size(); i++) {
            length += format.initializationData.get(i).length;
        }
        this.mCSDInfo = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < format.initializationData.size(); i2++) {
            byte[] bArr = format.initializationData.get(i2);
            System.arraycopy(bArr, 0, this.mCSDInfo, length2, bArr.length);
            length2 += bArr.length;
        }
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "mCSDInfo [" + Utils.bytesToHex(this.mCSDInfo) + LatexConstant.Bracket_Right);
        }
    }

    @Override // org.mozilla.gecko.media.GeckoHlsRendererBase
    protected void notifyPlayerInputFormatChanged(Format format) {
        this.mPlayerEventDispatcher.onVideoInputFormatChanged(format);
    }

    private void calculateSamplesWithin(GeckoHLSSample[] geckoHLSSampleArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = -2; i3 < 14; i3++) {
                int i4 = i2 + i3;
                if (i4 >= 0 && i4 < i && geckoHLSSampleArr[i4].info.presentationTimeUs > geckoHLSSampleArr[i2].info.presentationTimeUs) {
                    geckoHLSSampleArr[i2].duration = Math.min(geckoHLSSampleArr[i2].duration, geckoHLSSampleArr[i4].info.presentationTimeUs - geckoHLSSampleArr[i2].info.presentationTimeUs);
                }
            }
        }
    }

    private void calculatDuration(GeckoHLSSample geckoHLSSample) {
        if (geckoHLSSample != null) {
            this.mDemuxedNoDurationSamples.offer(geckoHLSSample);
        }
        int size = this.mDemuxedNoDurationSamples.size();
        int i = size >= 17 ? 17 : size;
        GeckoHLSSample[] geckoHLSSampleArr = (GeckoHLSSample[]) this.mDemuxedNoDurationSamples.toArray(new GeckoHLSSample[size]);
        if (i >= 17 && !this.mInputStreamEnded) {
            calculateSamplesWithin(geckoHLSSampleArr, i);
            this.mDemuxedInputSamples.offer(this.mDemuxedNoDurationSamples.poll());
            return;
        }
        if (!this.mInputStreamEnded) {
            return;
        }
        calculateSamplesWithin(geckoHLSSampleArr, size);
        long j = 33333;
        while (true) {
            GeckoHLSSample geckoHLSSamplePoll = this.mDemuxedNoDurationSamples.poll();
            if (geckoHLSSamplePoll == null) {
                return;
            }
            if (geckoHLSSamplePoll.duration == Long.MAX_VALUE) {
                geckoHLSSamplePoll.duration = j;
                if (this.DEBUG) {
                    Log.d(this.LOGTAG, "Adjust the PTS of the last sample to " + geckoHLSSamplePoll.duration + " (us)");
                }
            }
            j = geckoHLSSamplePoll.duration;
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "last loop to offer samples - PTS : " + geckoHLSSamplePoll.info.presentationTimeUs + ", Duration : " + geckoHLSSamplePoll.duration + ", isEOS : " + geckoHLSSamplePoll.isEOS());
            }
            this.mDemuxedInputSamples.offer(geckoHLSSamplePoll);
        }
    }

    public long getNextKeyFrameTime() {
        for (GeckoHLSSample geckoHLSSample : this.mDemuxedInputSamples) {
            if (geckoHLSSample != null && (geckoHLSSample.info.flags & 1) != 0) {
                return geckoHLSSample.info.presentationTimeUs;
            }
        }
        return Long.MAX_VALUE;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer
    protected void onStreamChanged(Format[] formatArr, long j) {
        this.mStreamFormats = formatArr;
    }

    private static CodecMaxValues getCodecMaxValues(Format format, Format[] formatArr) {
        int iMax = format.width;
        int iMax2 = format.height;
        int maxInputSize = getMaxInputSize(format);
        for (Format format2 : formatArr) {
            if (areAdaptationCompatible(format, format2)) {
                iMax = Math.max(iMax, format2.width);
                iMax2 = Math.max(iMax2, format2.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(format2));
            }
        }
        return new CodecMaxValues(iMax, iMax2, maxInputSize);
    }

    private static int getMaxInputSize(Format format) {
        if (format.maxInputSize != -1) {
            return format.maxInputSize;
        }
        if (format.width == -1 || format.height == -1) {
            return -1;
        }
        String str = format.sampleMimeType;
        str.hashCode();
        if (str.equals(MimeTypes.VIDEO_H264)) {
            return ((((((format.width + 15) / 16) * ((format.height + 15) / 16)) * 16) * 16) * 3) / 4;
        }
        return -1;
    }

    private static boolean areAdaptationCompatible(Format format, Format format2) {
        return format.sampleMimeType.equals(format2.sampleMimeType) && getRotationDegrees(format) == getRotationDegrees(format2);
    }

    private static int getRotationDegrees(Format format) {
        if (format.rotationDegrees == -1) {
            return 0;
        }
        return format.rotationDegrees;
    }

    private static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.inputSize = i3;
        }
    }
}
