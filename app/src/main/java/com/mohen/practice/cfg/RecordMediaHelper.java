package com.mohen.practice.cfg;

import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class RecordMediaHelper {
    public static final int MSG_COUNT_PROGRESS = 0;
    private static RecordMediaHelper mMediaHelper;
    private MediaPlayerCallback mCallback;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.cfg.RecordMediaHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 0) {
                Log.d("johnson", "MSG_COUNT_PROGRESS");
                if (RecordMediaHelper.this.mediaPlayer != null) {
                    int currentPosition = (RecordMediaHelper.this.mediaPlayer.getCurrentPosition() * 100) / RecordMediaHelper.this.mediaPlayer.getDuration();
                    if (RecordMediaHelper.this.mCallback != null) {
                        Log.d("johnson", "play progress is " + currentPosition);
                        RecordMediaHelper.this.mCallback.playProgress(currentPosition);
                    }
                    RecordMediaHelper.this.mHandler.sendEmptyMessageDelayed(0, 500L);
                }
            }
        }
    };
    private MediaPlayer mediaPlayer;

    public interface MediaPlayerCallback {
        void playBreak();

        void playComplete();

        void playProgress(int progress);
    }

    private RecordMediaHelper() {
    }

    public static RecordMediaHelper getInstance() {
        if (mMediaHelper == null) {
            mMediaHelper = new RecordMediaHelper();
        }
        return mMediaHelper;
    }

    public void init(final MediaPlayerCallback mCallback) {
        this.mCallback = mCallback;
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mohen.practice.cfg.RecordMediaHelper.2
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
        return this.mediaPlayer.isPlaying();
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
        }
    }

    public MediaPlayer getMediaPlayer() {
        return this.mediaPlayer;
    }

    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }
}
