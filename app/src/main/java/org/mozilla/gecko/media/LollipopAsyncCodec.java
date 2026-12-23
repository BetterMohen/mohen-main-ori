package org.mozilla.gecko.media;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.mozilla.gecko.util.HardwareCodecCapabilityUtils;

/* JADX INFO: loaded from: classes3.dex */
final class LollipopAsyncCodec implements AsyncCodec {
    private final MediaCodec mCodec;

    private class CodecCallback extends MediaCodec.Callback {
        private final Forwarder mForwarder;

        private class Forwarder extends Handler {
            private static final int MSG_ERROR = 4;
            private static final int MSG_INPUT_BUFFER_AVAILABLE = 1;
            private static final int MSG_OUTPUT_BUFFER_AVAILABLE = 2;
            private static final int MSG_OUTPUT_FORMAT_CHANGE = 3;
            private final AsyncCodec.Callbacks mTarget;

            private Forwarder(Looper looper, AsyncCodec.Callbacks callbacks) {
                super(looper);
                this.mTarget = callbacks;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    this.mTarget.onInputBufferAvailable(LollipopAsyncCodec.this, message.arg1);
                    return;
                }
                if (i == 2) {
                    this.mTarget.onOutputBufferAvailable(LollipopAsyncCodec.this, message.arg1, (MediaCodec.BufferInfo) message.obj);
                    return;
                }
                if (i == 3) {
                    this.mTarget.onOutputFormatChanged(LollipopAsyncCodec.this, (MediaFormat) message.obj);
                } else if (i == 4) {
                    this.mTarget.onError(LollipopAsyncCodec.this, message.arg1);
                } else {
                    super.handleMessage(message);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void onInput(int i) {
                notify(obtainMessage(1, i, 0));
            }

            private void notify(Message message) {
                if (Looper.myLooper() == getLooper()) {
                    handleMessage(message);
                } else {
                    sendMessage(message);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void onOutput(int i, MediaCodec.BufferInfo bufferInfo) {
                notify(obtainMessage(2, i, 0, bufferInfo));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void onOutputFormatChanged(MediaFormat mediaFormat) {
                notify(obtainMessage(3, mediaFormat));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void onError(MediaCodec.CodecException codecException) {
                codecException.printStackTrace();
                if (Build.VERSION.SDK_INT >= 23) {
                    notify(obtainMessage(4, Integer.valueOf(codecException.getErrorCode())));
                } else {
                    notify(obtainMessage(4, codecException.getLocalizedMessage()));
                }
            }
        }

        private CodecCallback(AsyncCodec.Callbacks callbacks, Handler handler) {
            Looper looper = handler == null ? null : handler.getLooper();
            looper = looper == null ? Looper.myLooper() : looper;
            this.mForwarder = new Forwarder(looper == null ? Looper.getMainLooper() : looper, callbacks);
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            this.mForwarder.onInput(i);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            this.mForwarder.onOutput(i, bufferInfo);
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            this.mForwarder.onOutputFormatChanged(mediaFormat);
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            this.mForwarder.onError(codecException);
        }
    }

    LollipopAsyncCodec(String str) throws IOException {
        this.mCodec = MediaCodec.createByCodecName(str);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void setCallbacks(AsyncCodec.Callbacks callbacks, Handler handler) {
        if (callbacks == null) {
            return;
        }
        this.mCodec.setCallback(new CodecCallback(callbacks, handler));
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void configure(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.mCodec.configure(mediaFormat, surface, mediaCrypto, i);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public boolean isAdaptivePlaybackSupported(String str) {
        return HardwareCodecCapabilityUtils.checkSupportsAdaptivePlayback(this.mCodec, str);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public boolean isTunneledPlaybackSupported(String str) {
        try {
            return this.mCodec.getCodecInfo().getCapabilitiesForType(str).isFeatureSupported("tunneled-playback");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void start() {
        this.mCodec.start();
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void stop() {
        this.mCodec.stop();
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void flush() {
        this.mCodec.flush();
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void resumeReceivingInputs() {
        this.mCodec.start();
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void setBitrate(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("video-bitrate", i);
        this.mCodec.setParameters(bundle);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void release() {
        this.mCodec.release();
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public ByteBuffer getInputBuffer(int i) {
        return this.mCodec.getInputBuffer(i);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public ByteBuffer getOutputBuffer(int i) {
        return this.mCodec.getOutputBuffer(i);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        if ((i4 & 1) != 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mCodec.setParameters(bundle);
        }
        this.mCodec.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void queueSecureInputBuffer(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        this.mCodec.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
    }

    @Override // org.mozilla.gecko.media.AsyncCodec
    public void releaseOutputBuffer(int i, boolean z) {
        this.mCodec.releaseOutputBuffer(i, z);
    }
}
