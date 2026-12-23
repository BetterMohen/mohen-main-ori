package com.mohen.edu.main.video;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public class VideoComplexPlayerActivity extends BaseActivity implements View.OnClickListener {
    private static final String TAG = "VideoComplexPlayerActivity";
    private static int mCurrentPlayTime;
    private ImageView mBack;
    private Handler mHandler;
    private MediaPlayer mMediaPlayer;
    private String mPath;
    private ImageView mStartAndStop;
    private SurfaceHolder mSurfaceHolder;
    private TextView mVedioCurrentTimeTextView;
    private SeekBar mVedioSeek;
    private TextView mVedioSettings;
    private TextView mVedioTotalTimeTextView;
    private SurfaceView mVideoPlaySurfaceview;
    private boolean isInitFinish = false;
    private final int GET_VIDEO_PLAY_TIME_KEY = 1;
    private final int GONS_VIEW_KEY = 2;
    private int mTotalPlayTime = 0;
    SimpleDateFormat mTimeFormat = new SimpleDateFormat("mm:ss");

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initVedioSeekListener();
        initHandler();
        this.mHandler.sendEmptyMessageDelayed(2, 8000L);
        this.mPath = new File(getExternalCacheDir(), "demo.mp4").getAbsolutePath();
        initMediaPalyer();
        initSurfaceviewStateListener();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        pausePlay();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        startPlay();
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back) {
            finish();
        } else {
            if (id != R.id.start_and_stop) {
                return;
            }
            if (this.mMediaPlayer.isPlaying()) {
                pausePlay();
            } else {
                startPlay();
            }
        }
    }

    private void initHandler() {
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i = message.what;
                if (i == 1) {
                    if (VideoComplexPlayerActivity.this.mMediaPlayer != null) {
                        int unused = VideoComplexPlayerActivity.mCurrentPlayTime = VideoComplexPlayerActivity.this.mMediaPlayer.getCurrentPosition();
                        VideoComplexPlayerActivity.this.mVedioSeek.setProgress(VideoComplexPlayerActivity.mCurrentPlayTime / 1000);
                        VideoComplexPlayerActivity.this.mVedioCurrentTimeTextView.setText(VideoComplexPlayerActivity.this.mTimeFormat.format(Integer.valueOf(VideoComplexPlayerActivity.mCurrentPlayTime)));
                    }
                    VideoComplexPlayerActivity.this.mHandler.sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                if (i != 2) {
                    return;
                }
                VideoComplexPlayerActivity.this.mStartAndStop.setVisibility(8);
                VideoComplexPlayerActivity.this.mVedioSettings.setVisibility(8);
                VideoComplexPlayerActivity.this.mVedioTotalTimeTextView.setVisibility(8);
                VideoComplexPlayerActivity.this.mVedioCurrentTimeTextView.setVisibility(8);
                VideoComplexPlayerActivity.this.mBack.setVisibility(8);
                VideoComplexPlayerActivity.this.mVedioSeek.setVisibility(8);
            }
        };
    }

    private void initVedioSeekListener() {
        this.mVedioSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                VideoComplexPlayerActivity.this.mMediaPlayer.seekTo(seekBar.getProgress() * 1000);
                int unused = VideoComplexPlayerActivity.mCurrentPlayTime = VideoComplexPlayerActivity.this.mMediaPlayer.getCurrentPosition();
                VideoComplexPlayerActivity.this.mVedioCurrentTimeTextView.setText(VideoComplexPlayerActivity.this.mTimeFormat.format(Integer.valueOf(VideoComplexPlayerActivity.mCurrentPlayTime)));
            }
        });
    }

    private void initSurfaceviewStateListener() {
        SurfaceHolder holder = this.mVideoPlaySurfaceview.getHolder();
        this.mSurfaceHolder = holder;
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.3
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                VideoComplexPlayerActivity.this.mMediaPlayer.setDisplay(surfaceHolder);
                VideoComplexPlayerActivity videoComplexPlayerActivity = VideoComplexPlayerActivity.this;
                videoComplexPlayerActivity.setPlayVideo(videoComplexPlayerActivity.mPath);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                Log.e(VideoComplexPlayerActivity.TAG, "surfaceChanged触发: width=" + i2 + HtmlTags.HEIGHT + i3);
            }
        });
    }

    private void initMediaPalyer() {
        this.mMediaPlayer = new MediaPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayVideo(String str) {
        try {
            this.mMediaPlayer.setDataSource(str);
            this.mMediaPlayer.setVideoScalingMode(1);
            this.mMediaPlayer.setLooping(true);
            this.mMediaPlayer.prepareAsync();
            this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    VideoComplexPlayerActivity.this.isInitFinish = true;
                    VideoComplexPlayerActivity.this.mMediaPlayer.start();
                    VideoComplexPlayerActivity.this.mHandler.sendEmptyMessage(1);
                    VideoComplexPlayerActivity videoComplexPlayerActivity = VideoComplexPlayerActivity.this;
                    videoComplexPlayerActivity.mTotalPlayTime = videoComplexPlayerActivity.mMediaPlayer.getDuration();
                    if (VideoComplexPlayerActivity.this.mTotalPlayTime == -1) {
                        Toast.makeText(VideoComplexPlayerActivity.this, "视频文件时间异常", 0).show();
                        VideoComplexPlayerActivity.this.finish();
                    }
                    VideoComplexPlayerActivity.this.mVedioSeek.setMax(VideoComplexPlayerActivity.this.mTotalPlayTime / 1000);
                    TextView textView = VideoComplexPlayerActivity.this.mVedioTotalTimeTextView;
                    VideoComplexPlayerActivity videoComplexPlayerActivity2 = VideoComplexPlayerActivity.this;
                    textView.setText(videoComplexPlayerActivity2.formatTime(videoComplexPlayerActivity2.mTotalPlayTime));
                }
            });
            this.mMediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.5
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
                    VideoComplexPlayerActivity.this.changeVideoSize();
                    VideoComplexPlayerActivity.this.seekTo(VideoComplexPlayerActivity.mCurrentPlayTime);
                }
            });
            this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.6
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return false;
                }
            });
            this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mohen.edu.main.video.VideoComplexPlayerActivity.7
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void changeVideoSize() {
        int videoWidth = this.mMediaPlayer.getVideoWidth();
        int videoHeight = this.mMediaPlayer.getVideoHeight();
        int i = getResources().getDisplayMetrics().widthPixels;
        int i2 = getResources().getDisplayMetrics().heightPixels;
        Log.e(TAG, "changeVideoSize: deviceHeight=" + i2 + "deviceWidth=" + i);
        float f = getResources().getConfiguration().orientation == 1 ? i / i2 : i2 / i;
        if (videoWidth > videoHeight) {
            int i3 = getResources().getConfiguration().orientation;
        } else if (getResources().getConfiguration().orientation == 1) {
            Math.abs((videoWidth / i2) - f);
        }
    }

    private void startPlay() {
        if (this.mMediaPlayer.isPlaying()) {
            return;
        }
        this.mMediaPlayer.start();
    }

    private void stopPlay() {
        if (this.mMediaPlayer.isPlaying()) {
            this.mMediaPlayer.stop();
        }
    }

    private void pausePlay() {
        if (this.mMediaPlayer.isPlaying()) {
            this.mMediaPlayer.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekTo(int i) {
        this.mMediaPlayer.seekTo(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatTime(long j) {
        return this.mTimeFormat.format(Long.valueOf(j));
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.mMediaPlayer.stop();
            }
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
    }
}
