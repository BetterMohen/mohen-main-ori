package org.mozilla.gecko.media;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.geckoview.BuildConfig;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultLoadControl;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ExoPlaybackException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.ExoPlayer;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;
import org.mozilla.thirdparty.com.google.android.exoplayer2.PlaybackParameters;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Player;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Timeline;
import org.mozilla.thirdparty.com.google.android.exoplayer2.source.MediaSource;
import org.mozilla.thirdparty.com.google.android.exoplayer2.source.MediaSourceEventListener;
import org.mozilla.thirdparty.com.google.android.exoplayer2.source.TrackGroup;
import org.mozilla.thirdparty.com.google.android.exoplayer2.source.TrackGroupArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.source.hls.HlsMediaSource;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.TrackSelection;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DefaultAllocator;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DefaultHttpDataSourceFactory;
import org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.HttpDataSource;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoHlsPlayer implements BaseHlsPlayer, Player.EventListener {
    private static final boolean DEBUG = false;
    private static final int DEFAULT_MAX_BUFFER_MS = 10000;
    private static final int DEFAULT_MIN_BUFFER_MS = 5000;
    private static final String LOGTAG = "GeckoHlsPlayer";
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private ComponentEventDispatcher mComponentEventDispatcher;
    private ComponentListener mComponentListener;
    private BaseHlsPlayer.DemuxerCallbacks mDemuxerCallbacks;
    private long mDurationUs;
    private Handler mMainHandler;
    private MediaSource mMediaSource;
    private ExoPlayer mPlayer;
    private GeckoHlsRendererBase[] mRenderers;
    private BaseHlsPlayer.ResourceCallbacks mResourceCallbacks;
    private SourceEventListener mSourceEventListener;
    private HandlerThread mThread;
    private DefaultTrackSelector mTrackSelector;
    private static final DefaultBandwidthMeter BANDWIDTH_METER = new DefaultBandwidthMeter.Builder(null).build();
    private static final AtomicInteger sPlayerId = new AtomicInteger(0);
    private boolean mExoplayerSuspended = false;
    private MediaDecoderPlayState mMediaDecoderPlayState = MediaDecoderPlayState.PLAY_STATE_PREPARING;
    private volatile boolean mIsTimelineStatic = false;
    private GeckoHlsVideoRenderer mVRenderer = null;
    private GeckoHlsAudioRenderer mARenderer = null;
    private RendererController mRendererController = new RendererController(true, true);
    private HlsMediaTracksInfo mTracksInfo = new HlsMediaTracksInfo();
    private boolean mIsPlayerInitDone = false;
    private boolean mIsDemuxerInitDone = false;
    private boolean mReleasing = false;
    private final int mPlayerId = sPlayerId.incrementAndGet();

    private enum MediaDecoderPlayState {
        PLAY_STATE_PREPARING,
        PLAY_STATE_PAUSED,
        PLAY_STATE_PLAYING
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertTrue(boolean z) {
    }

    private static String getAdaptiveSupportString(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return "NO";
        }
        if (i2 != 8) {
            return i2 != 16 ? "?" : "YES";
        }
        return "YES_NOT_SEAMLESS";
    }

    private static String getFormatSupportString(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i != 3) {
            return i != 4 ? "?" : "YES";
        }
        return "NO_EXCEEDS_CAPABILITIES";
    }

    private static String getStateString(int i) {
        if (i == 1) {
            return "I";
        }
        if (i == 2) {
            return "B";
        }
        if (i != 3) {
            return i != 4 ? "?" : "E";
        }
        return "R";
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private class RendererController {
        private final boolean mEnableA;
        private final boolean mEnableV;

        RendererController(boolean z, boolean z2) {
            this.mEnableV = z;
            this.mEnableA = z2;
        }

        boolean isVideoRendererEnabled() {
            return this.mEnableV;
        }

        boolean isAudioRendererEnabled() {
            return this.mEnableA;
        }
    }

    private class HlsMediaTracksInfo {
        private int mNumVideoTracks = 0;
        private int mNumAudioTracks = 0;
        private boolean mVideoInfoUpdated = false;
        private boolean mAudioInfoUpdated = false;
        private boolean mVideoDataArrived = false;
        private boolean mAudioDataArrived = false;

        HlsMediaTracksInfo() {
        }

        public void reset() {
            this.mNumVideoTracks = 0;
            this.mNumAudioTracks = 0;
            this.mVideoInfoUpdated = false;
            this.mAudioInfoUpdated = false;
            this.mVideoDataArrived = false;
            this.mAudioDataArrived = false;
        }

        public void updateNumOfVideoTracks(int i) {
            this.mNumVideoTracks = i;
        }

        public void updateNumOfAudioTracks(int i) {
            this.mNumAudioTracks = i;
        }

        public boolean hasVideo() {
            return this.mNumVideoTracks > 0;
        }

        public boolean hasAudio() {
            return this.mNumAudioTracks > 0;
        }

        public int getNumOfVideoTracks() {
            return this.mNumVideoTracks;
        }

        public int getNumOfAudioTracks() {
            return this.mNumAudioTracks;
        }

        public void onVideoInfoUpdated() {
            this.mVideoInfoUpdated = true;
        }

        public void onAudioInfoUpdated() {
            this.mAudioInfoUpdated = true;
        }

        public void onDataArrived(int i) {
            if (i == 2) {
                this.mVideoDataArrived = true;
            } else if (i == 1) {
                this.mAudioDataArrived = true;
            }
        }

        public boolean videoReady() {
            return !hasVideo() || (this.mVideoInfoUpdated && this.mVideoDataArrived);
        }

        public boolean audioReady() {
            return !hasAudio() || (this.mAudioInfoUpdated && this.mAudioDataArrived);
        }
    }

    protected void checkInitDone() {
        if (this.mIsDemuxerInitDone) {
            return;
        }
        assertTrue(this.mDemuxerCallbacks != null);
        if (this.mTracksInfo.videoReady() && this.mTracksInfo.audioReady()) {
            BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks = this.mDemuxerCallbacks;
            if (demuxerCallbacks != null) {
                demuxerCallbacks.onInitialized(this.mTracksInfo.hasAudio(), this.mTracksInfo.hasVideo());
            }
            this.mIsDemuxerInitDone = true;
        }
    }

    private final class SourceEventListener implements MediaSourceEventListener {
        private SourceEventListener() {
        }

        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.source.MediaSourceEventListener
        public void onLoadStarted(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.isPlayerThread());
            synchronized (GeckoHlsPlayer.this) {
                if (mediaLoadData.dataType != 1) {
                    return;
                }
                if (GeckoHlsPlayer.this.mResourceCallbacks != null && loadEventInfo.uri != null && !GeckoHlsPlayer.this.mReleasing) {
                    GeckoHlsPlayer.this.mResourceCallbacks.onLoad(loadEventInfo.uri.toString());
                }
            }
        }
    }

    public final class ComponentEventDispatcher {
        public ComponentEventDispatcher() {
        }

        public void onDataArrived(final int i) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.mComponentListener != null);
            if (GeckoHlsPlayer.this.mComponentListener != null) {
                GeckoHlsPlayer.this.runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$ComponentEventDispatcher$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m308x8bf18bdd(i);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onDataArrived$0$org-mozilla-gecko-media-GeckoHlsPlayer$ComponentEventDispatcher */
        /* synthetic */ void m308x8bf18bdd(int i) {
            GeckoHlsPlayer.this.mComponentListener.onDataArrived(i);
        }

        public void onVideoInputFormatChanged(final Format format) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.mComponentListener != null);
            if (GeckoHlsPlayer.this.mComponentListener != null) {
                GeckoHlsPlayer.this.runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$ComponentEventDispatcher$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m309x6c90dca9(format);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoInputFormatChanged$1$org-mozilla-gecko-media-GeckoHlsPlayer$ComponentEventDispatcher */
        /* synthetic */ void m309x6c90dca9(Format format) {
            GeckoHlsPlayer.this.mComponentListener.onVideoInputFormatChanged(format);
        }

        public void onAudioInputFormatChanged(final Format format) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.mComponentListener != null);
            if (GeckoHlsPlayer.this.mComponentListener != null) {
                GeckoHlsPlayer.this.runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$ComponentEventDispatcher$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m307x4f774885(format);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: lambda$onAudioInputFormatChanged$2$org-mozilla-gecko-media-GeckoHlsPlayer$ComponentEventDispatcher */
        /* synthetic */ void m307x4f774885(Format format) {
            GeckoHlsPlayer.this.mComponentListener.onAudioInputFormatChanged(format);
        }
    }

    public final class ComponentListener {
        public ComponentListener() {
        }

        public void onDataArrived(int i) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.isPlayerThread());
            synchronized (GeckoHlsPlayer.this) {
                if (GeckoHlsPlayer.this.mIsPlayerInitDone) {
                    GeckoHlsPlayer.this.mTracksInfo.onDataArrived(i);
                    if (!GeckoHlsPlayer.this.mReleasing) {
                        GeckoHlsPlayer.this.mResourceCallbacks.onDataArrived();
                    }
                    GeckoHlsPlayer.this.checkInitDone();
                }
            }
        }

        public void onVideoInputFormatChanged(Format format) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.isPlayerThread());
            synchronized (GeckoHlsPlayer.this) {
                if (GeckoHlsPlayer.this.mIsPlayerInitDone) {
                    GeckoHlsPlayer.this.mTracksInfo.onVideoInfoUpdated();
                    GeckoHlsPlayer.this.checkInitDone();
                }
            }
        }

        public void onAudioInputFormatChanged(Format format) {
            GeckoHlsPlayer.assertTrue(GeckoHlsPlayer.this.isPlayerThread());
            synchronized (GeckoHlsPlayer.this) {
                if (GeckoHlsPlayer.this.mIsPlayerInitDone) {
                    GeckoHlsPlayer.this.mTracksInfo.onAudioInfoUpdated();
                    GeckoHlsPlayer.this.checkInitDone();
                }
            }
        }
    }

    private HlsMediaSource.Factory buildDataSourceFactory(Context context, DefaultBandwidthMeter defaultBandwidthMeter) {
        return new HlsMediaSource.Factory(new DefaultDataSourceFactory(context, defaultBandwidthMeter, buildHttpDataSourceFactory(defaultBandwidthMeter)));
    }

    private HttpDataSource.Factory buildHttpDataSourceFactory(DefaultBandwidthMeter defaultBandwidthMeter) {
        return new DefaultHttpDataSourceFactory(BuildConfig.USER_AGENT_GECKOVIEW_MOBILE, defaultBandwidthMeter, 8000, 8000, true);
    }

    private long getDuration() {
        return ((Long) awaitPlayerThread(new Callable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m2208lambda$getDuration$0$orgmozillageckomediaGeckoHlsPlayer();
            }
        })).longValue();
    }

    /* JADX INFO: renamed from: lambda$getDuration$0$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ Long m2208lambda$getDuration$0$orgmozillageckomediaGeckoHlsPlayer() throws Exception {
        long jMax = 0;
        if (this.mPlayer != null && !isLiveStream()) {
            jMax = Math.max(0L, this.mPlayer.getDuration() * 1000);
        }
        return Long.valueOf(jMax);
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public int getId() {
        return this.mPlayerId;
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void addDemuxerWrapperCallbackListener(BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks) {
        this.mDemuxerCallbacks = demuxerCallbacks;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public synchronized void onLoadingChanged(boolean z) {
        assertTrue(isPlayerThread());
        if (!z) {
            if (this.mMediaDecoderPlayState != MediaDecoderPlayState.PLAY_STATE_PLAYING) {
                suspendExoplayer();
            }
            this.mComponentEventDispatcher.onDataArrived(0);
        }
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public synchronized void onPlayerStateChanged(boolean z, int i) {
        assertTrue(isPlayerThread());
        if (i == 3 && !this.mExoplayerSuspended && this.mMediaDecoderPlayState == MediaDecoderPlayState.PLAY_STATE_PLAYING) {
            resumeExoplayer();
        }
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int i) {
        assertTrue(isPlayerThread());
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        assertTrue(isPlayerThread());
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public synchronized void onPlayerError(ExoPlaybackException exoPlaybackException) {
        assertTrue(isPlayerThread());
        this.mIsPlayerInitDone = false;
        if (this.mReleasing) {
            return;
        }
        BaseHlsPlayer.ResourceCallbacks resourceCallbacks = this.mResourceCallbacks;
        if (resourceCallbacks != null) {
            resourceCallbacks.onError(BaseHlsPlayer.ResourceError.PLAYER.code());
        }
        BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks = this.mDemuxerCallbacks;
        if (demuxerCallbacks != null) {
            demuxerCallbacks.onError(BaseHlsPlayer.DemuxerError.PLAYER.code());
        }
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public synchronized void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        assertTrue(isPlayerThread());
        this.mTracksInfo.reset();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < trackGroupArray.length; i3++) {
            TrackGroup trackGroup = trackGroupArray.get(i3);
            for (int i4 = 0; i4 < trackGroup.length; i4++) {
                Format format = trackGroup.getFormat(i4);
                if (format.sampleMimeType != null) {
                    if (this.mRendererController.isVideoRendererEnabled() && format.sampleMimeType.startsWith(new String("video"))) {
                        i++;
                    } else if (this.mRendererController.isAudioRendererEnabled() && format.sampleMimeType.startsWith(new String("audio"))) {
                        i2++;
                    }
                }
            }
        }
        this.mTracksInfo.updateNumOfVideoTracks(i);
        this.mTracksInfo.updateNumOfAudioTracks(i2);
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.Player.EventListener
    public synchronized void onTimelineChanged(Timeline timeline, int i) {
        assertTrue(isPlayerThread());
        Timeline.Window window = new Timeline.Window();
        boolean z = true;
        if (timeline.isEmpty() || timeline.getWindow(timeline.getWindowCount() - 1, window).isDynamic) {
            z = false;
        }
        this.mIsTimelineStatic = z;
        int periodCount = timeline.getPeriodCount();
        int windowCount = timeline.getWindowCount();
        Timeline.Period period = new Timeline.Period();
        for (int i2 = 0; i2 < Math.min(periodCount, 3); i2++) {
            timeline.getPeriod(i2, period);
            if (this.mDurationUs < period.getDurationUs()) {
                this.mDurationUs = period.getDurationUs();
            }
        }
        for (int i3 = 0; i3 < Math.min(windowCount, 3); i3++) {
            timeline.getWindow(i3, window);
            if (this.mDurationUs < window.getDurationUs()) {
                this.mDurationUs = window.getDurationUs();
            }
        }
    }

    private static String getTrackStatusString(TrackSelection trackSelection, TrackGroup trackGroup, int i) {
        return getTrackStatusString((trackSelection == null || trackSelection.getTrackGroup() != trackGroup || trackSelection.indexOf(i) == -1) ? false : true);
    }

    private void createExoPlayer(String str) {
        assertTrue(isPlayerThread());
        Context applicationContext = GeckoAppShell.getApplicationContext();
        this.mComponentListener = new ComponentListener();
        this.mComponentEventDispatcher = new ComponentEventDispatcher();
        this.mDurationUs = 0L;
        DefaultBandwidthMeter defaultBandwidthMeter = BANDWIDTH_METER;
        this.mTrackSelector = new DefaultTrackSelector(new AdaptiveTrackSelection.Factory(defaultBandwidthMeter));
        this.mRenderers = new GeckoHlsRendererBase[2];
        this.mVRenderer = new GeckoHlsVideoRenderer(this.mComponentEventDispatcher);
        GeckoHlsAudioRenderer geckoHlsAudioRenderer = new GeckoHlsAudioRenderer(this.mComponentEventDispatcher);
        this.mARenderer = geckoHlsAudioRenderer;
        GeckoHlsRendererBase[] geckoHlsRendererBaseArr = this.mRenderers;
        geckoHlsRendererBaseArr[0] = this.mVRenderer;
        geckoHlsRendererBaseArr[1] = geckoHlsAudioRenderer;
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(applicationContext, this.mRenderers).setTrackSelector(this.mTrackSelector).setLoadControl(new DefaultLoadControl.Builder().setAllocator(new DefaultAllocator(true, 65536)).setBufferDurationsMs(5000, 10000, 2500, 5000).createDefaultLoadControl()).build();
        this.mPlayer = exoPlayerBuild;
        exoPlayerBuild.addListener(this);
        this.mMediaSource = buildDataSourceFactory(applicationContext, defaultBandwidthMeter).createMediaSource(Uri.parse(str));
        SourceEventListener sourceEventListener = new SourceEventListener();
        this.mSourceEventListener = sourceEventListener;
        this.mMediaSource.addEventListener(this.mMainHandler, sourceEventListener);
        this.mPlayer.setPlayWhenReady(false);
        this.mPlayer.prepare(this.mMediaSource);
        this.mIsPlayerInitDone = true;
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void init(final String str, final BaseHlsPlayer.ResourceCallbacks resourceCallbacks) {
        boolean z = true;
        assertTrue(resourceCallbacks != null);
        if (this.mIsPlayerInitDone) {
            z = false;
        }
        assertTrue(z);
        HandlerThread handlerThread = new HandlerThread("GeckoHlsPlayerThread");
        this.mThread = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.mThread.getLooper());
        this.mMainHandler = handler;
        handler.post(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2209lambda$init$1$orgmozillageckomediaGeckoHlsPlayer(resourceCallbacks, str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$init$1$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2209lambda$init$1$orgmozillageckomediaGeckoHlsPlayer(BaseHlsPlayer.ResourceCallbacks resourceCallbacks, String str) {
        this.mResourceCallbacks = resourceCallbacks;
        createExoPlayer(str);
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public boolean isLiveStream() {
        return !this.mIsTimelineStatic;
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized ConcurrentLinkedQueue<GeckoHLSSample> getSamples(BaseHlsPlayer.TrackType trackType, int i) {
        if (trackType == BaseHlsPlayer.TrackType.VIDEO) {
            GeckoHlsVideoRenderer geckoHlsVideoRenderer = this.mVRenderer;
            return geckoHlsVideoRenderer != null ? geckoHlsVideoRenderer.getQueuedSamples(i) : new ConcurrentLinkedQueue<>();
        }
        if (trackType == BaseHlsPlayer.TrackType.AUDIO) {
            GeckoHlsAudioRenderer geckoHlsAudioRenderer = this.mARenderer;
            return geckoHlsAudioRenderer != null ? geckoHlsAudioRenderer.getQueuedSamples(i) : new ConcurrentLinkedQueue<>();
        }
        return new ConcurrentLinkedQueue<>();
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public long getBufferedPosition() {
        return ((Long) awaitPlayerThread(new Callable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m306xf619ed8f();
            }
        })).longValue();
    }

    /* JADX INFO: renamed from: lambda$getBufferedPosition$2$org-mozilla-gecko-media-GeckoHlsPlayer */
    /* synthetic */ Long m306xf619ed8f() throws Exception {
        ExoPlayer exoPlayer = this.mPlayer;
        return Long.valueOf(exoPlayer != null ? Math.max(0L, exoPlayer.getBufferedPosition() * 1000) : 0L);
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized int getNumberOfTracks(BaseHlsPlayer.TrackType trackType) {
        if (trackType == BaseHlsPlayer.TrackType.VIDEO) {
            return this.mTracksInfo.getNumOfVideoTracks();
        }
        if (trackType != BaseHlsPlayer.TrackType.AUDIO) {
            return 0;
        }
        return this.mTracksInfo.getNumOfAudioTracks();
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public GeckoVideoInfo getVideoInfo(int i) {
        synchronized (this) {
            if (this.mVRenderer == null) {
                Log.e(LOGTAG, "no render to get video info from. Index : " + i);
                return null;
            }
            if (!this.mTracksInfo.hasVideo()) {
                return null;
            }
            Format format = this.mVRenderer.getFormat(i);
            if (format == null) {
                return null;
            }
            return new GeckoVideoInfo(format.width, format.height, format.width, format.height, format.rotationDegrees, format.stereoMode, getDuration(), format.sampleMimeType, null, null);
        }
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public GeckoAudioInfo getAudioInfo(int i) {
        synchronized (this) {
            if (this.mARenderer == null) {
                Log.e(LOGTAG, "no render to get audio info from. Index : " + i);
                return null;
            }
            if (!this.mTracksInfo.hasAudio()) {
                return null;
            }
            Format format = this.mARenderer.getFormat(i);
            if (format == null) {
                return null;
            }
            assertTrue(!MimeTypes.AUDIO_RAW.equals(format.sampleMimeType));
            return new GeckoAudioInfo(format.sampleRate, format.channelCount, 16, 0, getDuration(), format.sampleMimeType, format.initializationData.isEmpty() ? null : format.initializationData.get(0));
        }
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public boolean seek(final long j) {
        synchronized (this) {
            if (this.mPlayer == null) {
                Log.d(LOGTAG, "Seek operation won't be performed as no player exists!");
                return false;
            }
            return ((Boolean) awaitPlayerThread(new Callable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda8
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.m2214lambda$seek$3$orgmozillageckomediaGeckoHlsPlayer(j);
                }
            })).booleanValue();
        }
    }

    /* JADX INFO: renamed from: lambda$seek$3$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ Boolean m2214lambda$seek$3$orgmozillageckomediaGeckoHlsPlayer(long j) throws Exception {
        if (this.mExoplayerSuspended) {
            resumeExoplayer();
        }
        try {
            Long lValueOf = Long.MAX_VALUE;
            for (GeckoHlsRendererBase geckoHlsRendererBase : this.mRenderers) {
                if ((geckoHlsRendererBase == this.mVRenderer && this.mRendererController.isVideoRendererEnabled() && this.mTracksInfo.hasVideo()) || (geckoHlsRendererBase == this.mARenderer && this.mRendererController.isAudioRendererEnabled() && this.mTracksInfo.hasAudio())) {
                    lValueOf = Long.valueOf(Math.min(lValueOf.longValue(), geckoHlsRendererBase.getFirstSamplePTS()));
                }
            }
            assertTrue((lValueOf.longValue() == Long.MAX_VALUE || lValueOf.longValue() == Long.MIN_VALUE) ? false : true);
            this.mPlayer.seekTo((j / 1000) - (lValueOf.longValue() / 1000));
            return true;
        } catch (Exception unused) {
            if (this.mReleasing) {
                return false;
            }
            BaseHlsPlayer.DemuxerCallbacks demuxerCallbacks = this.mDemuxerCallbacks;
            if (demuxerCallbacks != null) {
                demuxerCallbacks.onError(BaseHlsPlayer.DemuxerError.UNKNOWN.code());
            }
            return false;
        }
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized long getNextKeyFrameTime() {
        GeckoHlsVideoRenderer geckoHlsVideoRenderer;
        geckoHlsVideoRenderer = this.mVRenderer;
        return geckoHlsVideoRenderer != null ? geckoHlsVideoRenderer.getNextKeyFrameTime() : Long.MAX_VALUE;
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void suspend() {
        runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2215lambda$suspend$4$orgmozillageckomediaGeckoHlsPlayer();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$suspend$4$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2215lambda$suspend$4$orgmozillageckomediaGeckoHlsPlayer() {
        if (this.mExoplayerSuspended || this.mMediaDecoderPlayState == MediaDecoderPlayState.PLAY_STATE_PLAYING) {
            return;
        }
        suspendExoplayer();
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void resume() {
        runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2213lambda$resume$5$orgmozillageckomediaGeckoHlsPlayer();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$resume$5$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2213lambda$resume$5$orgmozillageckomediaGeckoHlsPlayer() {
        if (this.mExoplayerSuspended && this.mMediaDecoderPlayState == MediaDecoderPlayState.PLAY_STATE_PLAYING) {
            resumeExoplayer();
        }
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void play() {
        runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2211lambda$play$6$orgmozillageckomediaGeckoHlsPlayer();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$play$6$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2211lambda$play$6$orgmozillageckomediaGeckoHlsPlayer() {
        if (this.mMediaDecoderPlayState == MediaDecoderPlayState.PLAY_STATE_PLAYING) {
            return;
        }
        this.mMediaDecoderPlayState = MediaDecoderPlayState.PLAY_STATE_PLAYING;
        resumeExoplayer();
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public synchronized void pause() {
        runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2210lambda$pause$7$orgmozillageckomediaGeckoHlsPlayer();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$pause$7$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2210lambda$pause$7$orgmozillageckomediaGeckoHlsPlayer() {
        if (this.mMediaDecoderPlayState != MediaDecoderPlayState.PLAY_STATE_PLAYING) {
            return;
        }
        this.mMediaDecoderPlayState = MediaDecoderPlayState.PLAY_STATE_PAUSED;
        suspendExoplayer();
    }

    private void suspendExoplayer() {
        assertTrue(isPlayerThread());
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer == null) {
            return;
        }
        this.mExoplayerSuspended = true;
        exoPlayer.setPlayWhenReady(false);
    }

    private void resumeExoplayer() {
        assertTrue(isPlayerThread());
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer == null) {
            return;
        }
        this.mExoplayerSuspended = false;
        exoPlayer.setPlayWhenReady(true);
    }

    @Override // org.mozilla.gecko.media.BaseHlsPlayer
    public void release() {
        synchronized (this) {
            if (this.mReleasing) {
                return;
            }
            this.mReleasing = true;
            runOnPlayerThread(new Runnable() { // from class: org.mozilla.gecko.media.GeckoHlsPlayer$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m2212lambda$release$8$orgmozillageckomediaGeckoHlsPlayer();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$release$8$org-mozilla-gecko-media-GeckoHlsPlayer, reason: not valid java name */
    /* synthetic */ void m2212lambda$release$8$orgmozillageckomediaGeckoHlsPlayer() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.removeListener(this);
            this.mPlayer.stop();
            this.mPlayer.release();
            this.mVRenderer = null;
            this.mARenderer = null;
            this.mPlayer = null;
        }
        HandlerThread handlerThread = this.mThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mThread = null;
        }
        this.mDemuxerCallbacks = null;
        this.mResourceCallbacks = null;
        this.mIsPlayerInitDone = false;
        this.mIsDemuxerInitDone = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOnPlayerThread(Runnable runnable) {
        assertTrue(this.mMainHandler != null);
        if (isPlayerThread()) {
            runnable.run();
        } else {
            this.mMainHandler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlayerThread() {
        return Thread.currentThread() == this.mMainHandler.getLooper().getThread();
    }

    private <T> T awaitPlayerThread(Callable<T> callable) {
        assertTrue(!isPlayerThread());
        try {
            FutureTask futureTask = new FutureTask(callable);
            this.mMainHandler.post(futureTask);
            return (T) futureTask.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
