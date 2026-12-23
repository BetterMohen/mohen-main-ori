package org.mozilla.gecko.media;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.mozilla.geckoview.WebExtension;
import org.opencv.core.Core;

/* JADX INFO: loaded from: classes3.dex */
public interface BaseHlsPlayer {

    public interface DemuxerCallbacks {
        void onError(int i);

        void onInitialized(boolean z, boolean z2);
    }

    public interface ResourceCallbacks {
        void onDataArrived();

        void onError(int i);

        void onLoad(String str);
    }

    public enum TrackType {
        UNDEFINED,
        AUDIO,
        VIDEO,
        TEXT
    }

    void addDemuxerWrapperCallbackListener(DemuxerCallbacks demuxerCallbacks);

    GeckoAudioInfo getAudioInfo(int i);

    long getBufferedPosition();

    int getId();

    long getNextKeyFrameTime();

    int getNumberOfTracks(TrackType trackType);

    ConcurrentLinkedQueue<GeckoHLSSample> getSamples(TrackType trackType, int i);

    GeckoVideoInfo getVideoInfo(int i);

    void init(String str, ResourceCallbacks resourceCallbacks);

    boolean isLiveStream();

    void pause();

    void play();

    void release();

    void resume();

    boolean seek(long j);

    void suspend();

    public enum ResourceError {
        BASE(-100),
        UNKNOWN(WebExtension.InstallException.ErrorCodes.ERROR_POSTPONED),
        PLAYER(-102),
        UNSUPPORTED(-103);

        private int mNumVal;

        ResourceError(int i) {
            this.mNumVal = i;
        }

        public int code() {
            return this.mNumVal;
        }
    }

    public enum DemuxerError {
        BASE(-200),
        UNKNOWN(Core.StsBadSize),
        PLAYER(Core.StsDivByZero),
        UNSUPPORTED(Core.StsInplaceNotSupported);

        private int mNumVal;

        DemuxerError(int i) {
            this.mNumVal = i;
        }

        public int code() {
            return this.mNumVal;
        }
    }
}
