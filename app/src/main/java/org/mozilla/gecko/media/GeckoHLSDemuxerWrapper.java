package org.mozilla.gecko.media;

import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoHLSDemuxerWrapper {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "GeckoHLSDemuxerWrapper";
    private BaseHlsPlayer mPlayer;

    private static void assertTrue(boolean z) {
    }

    public enum TrackType {
        UNDEFINED(0),
        AUDIO(1),
        VIDEO(2),
        TEXT(3);

        private int mType;

        TrackType(int i) {
            this.mType = i;
        }

        public int value() {
            return this.mType;
        }
    }

    public static class Callbacks extends JNIObject implements BaseHlsPlayer.DemuxerCallbacks {
        @Override // org.mozilla.gecko.media.BaseHlsPlayer.DemuxerCallbacks
        @WrapForJNI
        public native void onError(int i);

        @Override // org.mozilla.gecko.media.BaseHlsPlayer.DemuxerCallbacks
        @WrapForJNI
        public native void onInitialized(boolean z, boolean z2);

        @WrapForJNI(calledFrom = "gecko")
        Callbacks() {
        }

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected void disposeNative() {
            throw new UnsupportedOperationException();
        }
    }

    private BaseHlsPlayer.TrackType getPlayerTrackType(int i) {
        if (i == TrackType.AUDIO.value()) {
            return BaseHlsPlayer.TrackType.AUDIO;
        }
        if (i == TrackType.VIDEO.value()) {
            return BaseHlsPlayer.TrackType.VIDEO;
        }
        if (i == TrackType.TEXT.value()) {
            return BaseHlsPlayer.TrackType.TEXT;
        }
        return BaseHlsPlayer.TrackType.UNDEFINED;
    }

    @WrapForJNI
    public long getBuffered() {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.getBufferedPosition();
    }

    @WrapForJNI(calledFrom = "gecko")
    public static GeckoHLSDemuxerWrapper create(int i, BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks) {
        return new GeckoHLSDemuxerWrapper(i, demuxerCallbacks);
    }

    @WrapForJNI
    public int getNumberOfTracks(int i) {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.getNumberOfTracks(getPlayerTrackType(i));
    }

    @WrapForJNI
    public GeckoAudioInfo getAudioInfo(int i) {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.getAudioInfo(i);
    }

    @WrapForJNI
    public GeckoVideoInfo getVideoInfo(int i) {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.getVideoInfo(i);
    }

    @WrapForJNI
    public boolean seek(long j) {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.seek(j);
    }

    GeckoHLSDemuxerWrapper(int i, BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks) {
        this.mPlayer = null;
        assertTrue(demuxerCallbacks != null);
        try {
            BaseHlsPlayer player = GeckoPlayerFactory.getPlayer(i);
            this.mPlayer = player;
            if (player != null) {
                player.addDemuxerWrapperCallbackListener(demuxerCallbacks);
            }
        } catch (Exception e) {
            Log.e(LOGTAG, "Constructing GeckoHLSDemuxerWrapper ... error", e);
            demuxerCallbacks.onError(BaseHlsPlayer.DemuxerError.UNKNOWN.code());
        }
    }

    @WrapForJNI
    private GeckoHLSSample[] getSamples(int i, int i2) {
        assertTrue(this.mPlayer != null);
        ConcurrentLinkedQueue<GeckoHLSSample> samples = this.mPlayer.getSamples(getPlayerTrackType(i), i2);
        assertTrue(samples.size() <= i2);
        return (GeckoHLSSample[]) samples.toArray(new GeckoHLSSample[samples.size()]);
    }

    @WrapForJNI
    private long getNextKeyFrameTime() {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.getNextKeyFrameTime();
    }

    @WrapForJNI
    private boolean isLiveStream() {
        assertTrue(this.mPlayer != null);
        return this.mPlayer.isLiveStream();
    }

    @WrapForJNI
    private void destroy() {
        if (this.mPlayer != null) {
            release();
        }
    }

    private void release() {
        assertTrue(this.mPlayer != null);
        GeckoPlayerFactory.removePlayer(this.mPlayer);
        this.mPlayer.release();
        this.mPlayer = null;
    }
}
