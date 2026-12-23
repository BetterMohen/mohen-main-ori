package org.mozilla.geckoview;

import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.ClassGroupActivity;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ImageResource;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class MediaSession {
    private static final String ACTIVATED_EVENT = "GeckoView:MediaSession:Activated";
    private static final String DEACTIVATED_EVENT = "GeckoView:MediaSession:Deactivated";
    private static final boolean DEBUG = false;
    private static final String FEATURES_EVENT = "GeckoView:MediaSession:Features";
    private static final String FULLSCREEN_EVENT = "GeckoView:MediaSession:Fullscreen";
    private static final String LOGTAG = "MediaSession";
    private static final String METADATA_EVENT = "GeckoView:MediaSession:Metadata";
    private static final String MUTE_AUDIO_EVENT = "GeckoView:MediaSession:MuteAudio";
    private static final String NEXT_TRACK_EVENT = "GeckoView:MediaSession:NextTrack";
    private static final String PAUSE_EVENT = "GeckoView:MediaSession:Pause";
    private static final String PLAYBACK_NONE_EVENT = "GeckoView:MediaSession:Playback:None";
    private static final String PLAYBACK_PAUSED_EVENT = "GeckoView:MediaSession:Playback:Paused";
    private static final String PLAYBACK_PLAYING_EVENT = "GeckoView:MediaSession:Playback:Playing";
    private static final String PLAY_EVENT = "GeckoView:MediaSession:Play";
    private static final String POSITION_STATE_EVENT = "GeckoView:MediaSession:PositionState";
    private static final String PREV_TRACK_EVENT = "GeckoView:MediaSession:PrevTrack";
    private static final String SEEK_BACKWARD_EVENT = "GeckoView:MediaSession:SeekBackward";
    private static final String SEEK_FORWARD_EVENT = "GeckoView:MediaSession:SeekForward";
    private static final String SEEK_TO_EVENT = "GeckoView:MediaSession:SeekTo";
    private static final String SKIP_AD_EVENT = "GeckoView:MediaSession:SkipAd";
    private static final String STOP_EVENT = "GeckoView:MediaSession:Stop";
    private boolean mIsActive;
    private final GeckoSession mSession;

    public interface Delegate {
        default void onActivated(GeckoSession geckoSession, MediaSession mediaSession) {
        }

        default void onDeactivated(GeckoSession geckoSession, MediaSession mediaSession) {
        }

        default void onFeatures(GeckoSession geckoSession, MediaSession mediaSession, long j) {
        }

        default void onFullscreen(GeckoSession geckoSession, MediaSession mediaSession, boolean z, ElementMetadata elementMetadata) {
        }

        default void onMetadata(GeckoSession geckoSession, MediaSession mediaSession, Metadata metadata) {
        }

        default void onPause(GeckoSession geckoSession, MediaSession mediaSession) {
        }

        default void onPlay(GeckoSession geckoSession, MediaSession mediaSession) {
        }

        default void onPositionState(GeckoSession geckoSession, MediaSession mediaSession, PositionState positionState) {
        }

        default void onStop(GeckoSession geckoSession, MediaSession mediaSession) {
        }
    }

    protected MediaSession(GeckoSession geckoSession) {
        this.mSession = geckoSession;
    }

    public boolean isActive() {
        return this.mIsActive;
    }

    void setActive(boolean z) {
        this.mIsActive = z;
    }

    public void pause() {
        this.mSession.getEventDispatcher().dispatch(PAUSE_EVENT, null);
    }

    public void stop() {
        this.mSession.getEventDispatcher().dispatch(STOP_EVENT, null);
    }

    public void play() {
        this.mSession.getEventDispatcher().dispatch(PLAY_EVENT, null);
    }

    public void seekTo(double d, boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putDouble("time", d);
        geckoBundle.putBoolean("fast", z);
        this.mSession.getEventDispatcher().dispatch(SEEK_TO_EVENT, geckoBundle);
    }

    public void seekForward() {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putDouble("offset", 0.0d);
        this.mSession.getEventDispatcher().dispatch(SEEK_FORWARD_EVENT, geckoBundle);
    }

    public void seekBackward() {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putDouble("offset", 0.0d);
        this.mSession.getEventDispatcher().dispatch(SEEK_BACKWARD_EVENT, geckoBundle);
    }

    public void nextTrack() {
        this.mSession.getEventDispatcher().dispatch(NEXT_TRACK_EVENT, null);
    }

    public void previousTrack() {
        this.mSession.getEventDispatcher().dispatch(PREV_TRACK_EVENT, null);
    }

    public void skipAd() {
        this.mSession.getEventDispatcher().dispatch(SKIP_AD_EVENT, null);
    }

    public void muteAudio(boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean("mute", z);
        this.mSession.getEventDispatcher().dispatch(MUTE_AUDIO_EVENT, geckoBundle);
    }

    public static class ElementMetadata {
        public final int audioTrackCount;
        public final double duration;
        public final long height;
        public final String source;
        public final int videoTrackCount;
        public final long width;

        public ElementMetadata(String str, double d, long j, long j2, int i, int i2) {
            this.source = str;
            this.duration = d;
            this.width = j;
            this.height = j2;
            this.audioTrackCount = i;
            this.videoTrackCount = i2;
        }

        static ElementMetadata fromBundle(GeckoBundle geckoBundle) {
            return new ElementMetadata(geckoBundle.getString(HtmlTags.SRC), geckoBundle.getDouble("duration", 0.0d), geckoBundle.getLong(HtmlTags.WIDTH, 0L), geckoBundle.getLong(HtmlTags.HEIGHT, 0L), geckoBundle.getInt("audioTrackCount", 0), geckoBundle.getInt("videoTrackCount", 0));
        }
    }

    public static class Metadata {
        public final String album;
        public final String artist;
        public final Image artwork;
        public final String title;

        protected Metadata(String str, String str2, String str3, Image image) {
            this.title = str;
            this.artist = str2;
            this.album = str3;
            this.artwork = image;
        }

        static final class Builder {
            private final GeckoBundle mBundle;

            public Builder(GeckoBundle geckoBundle) {
                this.mBundle = new GeckoBundle(geckoBundle);
            }

            public Builder(Metadata metadata) {
                this.mBundle = metadata.toBundle();
            }

            Builder title(String str) {
                this.mBundle.putString("title", str);
                return this;
            }

            Builder artist(String str) {
                this.mBundle.putString("artist", str);
                return this;
            }

            Builder album(String str) {
                this.mBundle.putString("album", str);
                return this;
            }
        }

        static Metadata fromBundle(GeckoBundle geckoBundle) {
            GeckoBundle[] bundleArray = geckoBundle.getBundleArray("artwork");
            ImageResource.Collection.Builder builder = new ImageResource.Collection.Builder();
            for (GeckoBundle geckoBundle2 : bundleArray) {
                builder.add(ImageResource.fromBundle(geckoBundle2));
            }
            return new Metadata(geckoBundle.getString("title"), geckoBundle.getString("artist"), geckoBundle.getString("album"), new Image(builder.build()));
        }

        GeckoBundle toBundle() {
            GeckoBundle geckoBundle = new GeckoBundle(3);
            geckoBundle.putString("title", this.title);
            geckoBundle.putString("artist", this.artist);
            geckoBundle.putString("album", this.album);
            return geckoBundle;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Metadata {");
            sb.append(", title=").append(this.title).append(", artist=").append(this.artist).append(", album=").append(this.album).append(", artwork=").append(this.artwork).append("}");
            return sb.toString();
        }
    }

    public static class PositionState {
        public final double duration;
        public final double playbackRate;
        public final double position;

        protected PositionState(double d, double d2, double d3) {
            this.duration = d;
            this.position = d2;
            this.playbackRate = d3;
        }

        static PositionState fromBundle(GeckoBundle geckoBundle) {
            return new PositionState(geckoBundle.getDouble("duration"), geckoBundle.getDouble("position"), geckoBundle.getDouble("playbackRate"));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PositionState {");
            sb.append("duration=").append(this.duration).append(", position=").append(this.position).append(", playbackRate=").append(this.playbackRate).append("}");
            return sb.toString();
        }
    }

    public static class Feature {
        public static final long FOCUS = 512;
        public static final long NEXT_TRACK = 128;
        public static final long NONE = 0;
        public static final long PAUSE = 2;
        public static final long PLAY = 1;
        public static final long PREVIOUS_TRACK = 256;
        public static final long SEEK_BACKWARD = 32;
        public static final long SEEK_FORWARD = 16;
        public static final long SEEK_TO = 8;
        public static final long SKIP_AD = 64;
        public static final long STOP = 4;

        static long fromBundle(GeckoBundle geckoBundle) {
            return (geckoBundle.getBoolean("play") ? 1L : 0L) | 0 | (geckoBundle.getBoolean("pause") ? 2L : 0L) | (geckoBundle.getBoolean("stop") ? 4L : 0L) | (geckoBundle.getBoolean("seekto") ? 8L : 0L) | (geckoBundle.getBoolean("seekforward") ? 16L : 0L) | (geckoBundle.getBoolean("seekbackward") ? 32L : 0L) | (geckoBundle.getBoolean("nexttrack") ? 128L : 0L) | (geckoBundle.getBoolean("previoustrack") ? 256L : 0L) | (geckoBundle.getBoolean("skipad") ? 64L : 0L) | (geckoBundle.getBoolean("focus") ? 512L : 0L);
        }
    }

    static class Handler extends GeckoSessionHandler<Delegate> {
        private final MediaSession mMediaSession;
        private final GeckoSession mSession;

        public Handler(GeckoSession geckoSession) {
            super("GeckoViewMediaControl", geckoSession, new String[]{MediaSession.ACTIVATED_EVENT, MediaSession.DEACTIVATED_EVENT, MediaSession.METADATA_EVENT, MediaSession.FULLSCREEN_EVENT, MediaSession.POSITION_STATE_EVENT, MediaSession.PLAYBACK_NONE_EVENT, MediaSession.PLAYBACK_PAUSED_EVENT, MediaSession.PLAYBACK_PLAYING_EVENT, MediaSession.FEATURES_EVENT});
            this.mSession = geckoSession;
            this.mMediaSession = new MediaSession(geckoSession);
        }

        @Override // org.mozilla.geckoview.GeckoSessionHandler
        public void handleMessage(Delegate delegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            if (MediaSession.ACTIVATED_EVENT.equals(str)) {
                this.mMediaSession.setActive(true);
                delegate.onActivated(this.mSession, this.mMediaSession);
                return;
            }
            if (MediaSession.DEACTIVATED_EVENT.equals(str)) {
                this.mMediaSession.setActive(false);
                delegate.onDeactivated(this.mSession, this.mMediaSession);
                return;
            }
            if (MediaSession.METADATA_EVENT.equals(str)) {
                delegate.onMetadata(this.mSession, this.mMediaSession, Metadata.fromBundle(geckoBundle.getBundle(TtmlNode.TAG_METADATA)));
                return;
            }
            if (MediaSession.POSITION_STATE_EVENT.equals(str)) {
                delegate.onPositionState(this.mSession, this.mMediaSession, PositionState.fromBundle(geckoBundle.getBundle(ClassGroupActivity.KEY_SATUS)));
                return;
            }
            if (MediaSession.PLAYBACK_NONE_EVENT.equals(str)) {
                delegate.onStop(this.mSession, this.mMediaSession);
                return;
            }
            if (MediaSession.PLAYBACK_PAUSED_EVENT.equals(str)) {
                delegate.onPause(this.mSession, this.mMediaSession);
                return;
            }
            if (MediaSession.PLAYBACK_PLAYING_EVENT.equals(str)) {
                delegate.onPlay(this.mSession, this.mMediaSession);
                return;
            }
            if (MediaSession.FEATURES_EVENT.equals(str)) {
                delegate.onFeatures(this.mSession, this.mMediaSession, Feature.fromBundle(geckoBundle.getBundle("features")));
            } else if (MediaSession.FULLSCREEN_EVENT.equals(str) && this.mMediaSession.isActive()) {
                delegate.onFullscreen(this.mSession, this.mMediaSession, geckoBundle.getBoolean("enabled"), ElementMetadata.fromBundle(geckoBundle.getBundle(TtmlNode.TAG_METADATA)));
            }
        }
    }
}
