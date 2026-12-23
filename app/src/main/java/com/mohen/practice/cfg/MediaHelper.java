package com.mohen.practice.cfg;

import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.mohen.practice.utils.MD5Utils;

/* JADX INFO: loaded from: classes2.dex */
public class MediaHelper {
    public static final int MSG_COUNT_PROGRESS = 0;
    public static final int TYPE_FROM_ANSWER = 1;
    public static final int TYPE_FROM_ATTACH = 0;
    private static MediaHelper mMediaHelper;
    private MediaPlayerCallback mCallback;
    private MediaPlayer mediaPlayer;
    private String playSignString = null;
    private int tiId = 0;
    private int index = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.cfg.MediaHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 0) {
                Log.d("johnson", "MSG_COUNT_PROGRESS");
                if (MediaHelper.this.mediaPlayer != null) {
                    int currentPosition = (MediaHelper.this.mediaPlayer.getCurrentPosition() * 100) / MediaHelper.this.mediaPlayer.getDuration();
                    if (MediaHelper.this.mCallback != null) {
                        Log.d("johnson", "play progress is " + currentPosition);
                        MediaHelper.this.mCallback.playProgress(currentPosition, MediaHelper.this.tiId, MediaHelper.this.index);
                    }
                    MediaHelper.this.mHandler.sendEmptyMessageDelayed(0, 500L);
                }
            }
        }
    };

    public interface MediaPlayerCallback {
        void playBreak();

        void playComplete();

        void playProgress(int progress);

        void playProgress(int progress, int tiId, int index);
    }

    private MediaHelper() {
    }

    public static MediaHelper getInstance() {
        if (mMediaHelper == null) {
            mMediaHelper = new MediaHelper();
        }
        return mMediaHelper;
    }

    public void init(final MediaPlayerCallback mCallback) {
        this.mCallback = mCallback;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mohen.practice.cfg.MediaHelper.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer arg0) {
                MediaPlayerCallback mediaPlayerCallback = mCallback;
                if (mediaPlayerCallback != null) {
                    mediaPlayerCallback.playComplete();
                }
            }
        });
    }

    public void pauseUpdate() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(0);
        }
    }

    public void keepUpdate() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendEmptyMessage(0);
        }
    }

    public void play(String path) {
        try {
            if (this.mediaPlayer.isPlaying()) {
                stop();
            }
            this.mediaPlayer.setDataSource(path);
            this.mediaPlayer.prepare();
            this.mediaPlayer.start();
            this.mHandler.sendEmptyMessage(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void play(String path, int tiId, int index) {
        try {
            this.tiId = tiId;
            this.index = index;
            if (this.mediaPlayer.isPlaying()) {
                stop();
            }
            this.mediaPlayer.setDataSource(path);
            this.mediaPlayer.prepare();
            this.mediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pause() {
        if (this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.pause();
        }
    }

    public void restart() {
        if (this.mediaPlayer.isPlaying()) {
            return;
        }
        this.mediaPlayer.start();
    }

    public void stop() {
        if (this.mediaPlayer.isPlaying()) {
            this.mediaPlayer.stop();
            this.mediaPlayer.reset();
        }
    }

    public boolean isPlaying() {
        boolean zIsPlaying = this.mediaPlayer.isPlaying();
        Log.d("johnosn", "Media isPlaying is " + zIsPlaying);
        return zIsPlaying;
    }

    public void reset() {
        this.mediaPlayer.reset();
    }

    public void release() {
        if (this.mediaPlayer != null) {
            MediaPlayerCallback mediaPlayerCallback = this.mCallback;
            if (mediaPlayerCallback != null) {
                mediaPlayerCallback.playBreak();
            }
            this.mediaPlayer.release();
            this.mediaPlayer = null;
            setPlaySignString(null);
        }
    }

    public MediaPlayer getMediaPlayer() {
        return this.mediaPlayer;
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }

    public String getPlaySignString() {
        return this.playSignString;
    }

    public void setPlaySignString(String playSignString) {
        this.playSignString = playSignString;
    }

    public static String makePlaySignString(String uid, int type, int id, int position, int sid, String practiceInfo) {
        return MD5Utils.stringToMD5(uid + "_" + type + "_" + id + "_" + position + "_" + sid + "_" + practiceInfo);
    }
}
