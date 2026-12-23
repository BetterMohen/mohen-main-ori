package com.mohen.edu.main.video;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.view.CustomVideoView;

/* JADX INFO: loaded from: classes2.dex */
public class VideoOnlyPlayerActivity extends BaseActivity {
    private ImageView ivVideoAllBackground;
    private RelativeLayout rlLoadingProgress;
    private CustomVideoView vvPlayer;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_only_player);
        switchLayout();
        init();
    }

    private void switchLayout() {
        this.ivVideoAllBackground = (ImageView) findViewById(R.id.ivVideoAllBackground);
        this.vvPlayer = (CustomVideoView) findViewById(R.id.cvvPlayer);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivVideoAllBackground.setImageResource(R.drawable.video_all_background);
            this.vvPlayer.setBackgroundResource(R.drawable.video_player_background);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivVideoAllBackground.setImageResource(R.drawable.video_all_background_eyes);
            this.vvPlayer.setBackgroundResource(R.drawable.video_player_background_eyes);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.rlLoadingProgress = relativeLayout;
        relativeLayout.setVisibility(0);
    }

    private void init() {
        Uri uri = Uri.parse(getIntent().getStringExtra("url"));
        this.vvPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.mohen.edu.main.video.VideoOnlyPlayerActivity.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.mohen.edu.main.video.VideoOnlyPlayerActivity.1.1
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                        if (i != 3) {
                            return true;
                        }
                        Log.d("johnson", "onPrepare onInfo");
                        VideoOnlyPlayerActivity.this.vvPlayer.setBackgroundColor(0);
                        if (VideoOnlyPlayerActivity.this.rlLoadingProgress == null) {
                            return true;
                        }
                        VideoOnlyPlayerActivity.this.rlLoadingProgress.setVisibility(8);
                        return true;
                    }
                });
                mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.mohen.edu.main.video.VideoOnlyPlayerActivity.1.2
                    @Override // android.media.MediaPlayer.OnSeekCompleteListener
                    public void onSeekComplete(MediaPlayer mediaPlayer2) {
                    }
                });
            }
        });
        this.vvPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mohen.edu.main.video.VideoOnlyPlayerActivity.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
            }
        });
        this.vvPlayer.setPlayPauseListener(new CustomVideoView.PlayPauseListener() { // from class: com.mohen.edu.main.video.VideoOnlyPlayerActivity.3
            @Override // com.mohen.edu.main.view.CustomVideoView.PlayPauseListener
            public void onPlay() {
                Log.d("johnson", "videoplayer onPlay");
            }

            @Override // com.mohen.edu.main.view.CustomVideoView.PlayPauseListener
            public void onPause() {
                Log.d("johnson", "videoplayer onPause");
            }
        });
        this.vvPlayer.setVideoURI(uri);
        this.vvPlayer.setMediaController(new MediaController(this));
        this.vvPlayer.requestFocus();
        this.vvPlayer.start();
        Log.d("johnson", "set video start");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.vvPlayer.isPlaying()) {
            this.vvPlayer.pause();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            CustomVideoView customVideoView = this.vvPlayer;
            if (customVideoView != null && customVideoView.isPlaying()) {
                this.vvPlayer.pause();
            }
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
