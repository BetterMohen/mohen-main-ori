package org.mozilla.gecko.media;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ExoPlaybackException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.FormatHolder;
import org.mozilla.thirdparty.com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmInitData;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GeckoHlsRendererBase extends BaseRenderer {
    protected static final int QUEUED_INPUT_SAMPLE_DURATION_THRESHOLD = 1000000;
    protected boolean DEBUG;
    protected String LOGTAG;
    private DecoderInputBuffer mBufferForRead;
    protected ConcurrentLinkedQueue<GeckoHLSSample> mDemuxedInputSamples;
    protected long mFirstSampleStartTime;
    private final DecoderInputBuffer mFlagsOnlyBuffer;
    protected final FormatHolder mFormatHolder;
    protected ArrayList<Format> mFormats;
    protected boolean mInitialized;
    protected ByteBuffer mInputBuffer;
    protected boolean mInputStreamEnded;
    protected GeckoHlsPlayer.ComponentEventDispatcher mPlayerEventDispatcher;
    protected boolean mWaitingForData;

    protected boolean canReconfigure(Format format, Format format2) {
        return false;
    }

    protected abstract boolean clearInputSamplesQueue();

    protected abstract void createInputBuffer() throws ExoPlaybackException;

    protected abstract void handleEndOfStream(DecoderInputBuffer decoderInputBuffer);

    protected abstract void handleFormatRead(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException;

    protected abstract void handleReconfiguration(DecoderInputBuffer decoderInputBuffer);

    protected abstract void handleSamplePreparation(DecoderInputBuffer decoderInputBuffer);

    protected abstract void notifyPlayerInputFormatChanged(Format format);

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer
    protected void onEnabled(boolean z) {
    }

    protected void prepareReconfiguration() {
    }

    protected abstract void resetRenderer();

    protected void updateCSDInfo(Format format) {
    }

    protected void assertTrue(boolean z) {
        if (this.DEBUG && !z) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public GeckoHlsRendererBase(int i, GeckoHlsPlayer.ComponentEventDispatcher componentEventDispatcher) {
        super(i);
        this.mFormatHolder = new FormatHolder();
        this.mDemuxedInputSamples = new ConcurrentLinkedQueue<>();
        this.mInputBuffer = null;
        this.mFormats = new ArrayList<>();
        this.mInitialized = false;
        this.mWaitingForData = true;
        this.mInputStreamEnded = false;
        this.mFirstSampleStartTime = Long.MIN_VALUE;
        this.mBufferForRead = new DecoderInputBuffer(1);
        this.mFlagsOnlyBuffer = DecoderInputBuffer.newFlagsOnlyInstance();
        this.mPlayerEventDispatcher = componentEventDispatcher;
    }

    private boolean isQueuedEnoughData() {
        if (this.mDemuxedInputSamples.isEmpty()) {
            return false;
        }
        Iterator<GeckoHLSSample> it = this.mDemuxedInputSamples.iterator();
        long j = it.hasNext() ? it.next().info.presentationTimeUs : 0L;
        long j2 = j;
        while (it.hasNext()) {
            j2 = it.next().info.presentationTimeUs;
        }
        return Math.abs(j2 - j) > 1000000;
    }

    public Format getFormat(int i) {
        assertTrue(i >= 0);
        Format format = i < this.mFormats.size() ? this.mFormats.get(i) : null;
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "getFormat : index = " + i + ", format : " + format);
        }
        return format;
    }

    public synchronized long getFirstSamplePTS() {
        return this.mFirstSampleStartTime;
    }

    public synchronized ConcurrentLinkedQueue<GeckoHLSSample> getQueuedSamples(int i) {
        ConcurrentLinkedQueue<GeckoHLSSample> concurrentLinkedQueue;
        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        int size = this.mDemuxedInputSamples.size();
        for (int i2 = 0; i2 < size && i2 < i; i2++) {
            concurrentLinkedQueue.offer(this.mDemuxedInputSamples.poll());
        }
        GeckoHLSSample geckoHLSSamplePeek = concurrentLinkedQueue.isEmpty() ? null : concurrentLinkedQueue.peek();
        if (geckoHLSSamplePeek == null) {
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "getQueuedSamples isEmpty, mWaitingForData = true !");
            }
            this.mWaitingForData = true;
        } else if (this.mFirstSampleStartTime == Long.MIN_VALUE) {
            this.mFirstSampleStartTime = geckoHLSSamplePeek.info.presentationTimeUs;
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "mFirstSampleStartTime = " + this.mFirstSampleStartTime);
            }
        }
        return concurrentLinkedQueue;
    }

    protected void handleDrmInitChanged(Format format, Format format2) {
        if (format != null) {
            DrmInitData drmInitData = format.drmInitData;
        }
        DrmInitData drmInitData2 = format2.drmInitData;
    }

    protected void onInputFormatChanged(Format format) throws ExoPlaybackException {
        Format format2;
        try {
            ArrayList<Format> arrayList = this.mFormats;
            format2 = arrayList.get(arrayList.size() - 1);
        } catch (IndexOutOfBoundsException unused) {
            format2 = null;
        }
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "[onInputFormatChanged] old : " + format2 + " => new : " + format);
        }
        this.mFormats.add(format);
        handleDrmInitChanged(format2, format);
        if (this.mInitialized && canReconfigure(format2, format)) {
            prepareReconfiguration();
        } else {
            resetRenderer();
            maybeInitRenderer();
        }
        updateCSDInfo(format);
        notifyPlayerInputFormatChanged(format);
    }

    protected void maybeInitRenderer() throws ExoPlaybackException {
        if (this.mInitialized || this.mFormats.size() == 0) {
            return;
        }
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "Initializing ... ");
        }
        try {
            createInputBuffer();
            this.mInitialized = true;
        } catch (OutOfMemoryError e) {
            throw ExoPlaybackException.createForRenderer(new RuntimeException(e), getIndex(), this.mFormats.isEmpty() ? null : getFormat(this.mFormats.size() - 1), 4);
        }
    }

    protected synchronized boolean feedInputBuffersQueue() throws ExoPlaybackException {
        if (this.mInitialized && !this.mInputStreamEnded && !isQueuedEnoughData()) {
            this.mBufferForRead.data = this.mInputBuffer;
            if (this.mBufferForRead.data != null) {
                this.mBufferForRead.clear();
            }
            handleReconfiguration(this.mBufferForRead);
            try {
                int source = readSource(this.mFormatHolder, this.mBufferForRead, false);
                if (source == -3) {
                    return false;
                }
                if (source == -5) {
                    handleFormatRead(this.mBufferForRead);
                    return true;
                }
                if (this.mBufferForRead.isEndOfStream()) {
                    if (this.DEBUG) {
                        Log.d(this.LOGTAG, "Now we're at the End Of Stream.");
                    }
                    handleEndOfStream(this.mBufferForRead);
                    return false;
                }
                this.mBufferForRead.flip();
                handleSamplePreparation(this.mBufferForRead);
                maybeNotifyDataArrived();
                return true;
            } catch (Exception e) {
                Log.e(this.LOGTAG, "[feedInput] Exception when readSource :", e);
                return false;
            }
        }
        return false;
    }

    private void maybeNotifyDataArrived() {
        if (this.mWaitingForData && isQueuedEnoughData()) {
            if (this.DEBUG) {
                Log.d(this.LOGTAG, "onDataArrived");
            }
            this.mPlayerEventDispatcher.onDataArrived(getTrackType());
            this.mWaitingForData = false;
        }
    }

    private void readFormat() throws ExoPlaybackException {
        this.mFlagsOnlyBuffer.clear();
        if (readSource(this.mFormatHolder, this.mFlagsOnlyBuffer, true) == -5) {
            onInputFormatChanged(this.mFormatHolder.format);
        }
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer
    protected void onDisabled() {
        this.mFormats.clear();
        resetRenderer();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.mFormats.size() != 0;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.mInputStreamEnded;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.BaseRenderer
    protected synchronized void onPositionReset(long j, boolean z) {
        if (this.DEBUG) {
            Log.d(this.LOGTAG, "onPositionReset : positionUs = " + j);
        }
        this.mInputStreamEnded = false;
        if (this.mInitialized) {
            clearInputSamplesQueue();
        }
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) throws ExoPlaybackException {
        if (this.mInputStreamEnded) {
            return;
        }
        if (this.mFormats.size() == 0) {
            readFormat();
        }
        maybeInitRenderer();
        while (feedInputBuffersQueue()) {
        }
    }
}
