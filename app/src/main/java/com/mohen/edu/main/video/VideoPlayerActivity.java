package com.mohen.edu.main.video;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.MediaController;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.JSBridge;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.RichFile;
import com.mohen.edu.main.view.CustomVideoView;
import com.mohen.practice.cfg.PracticeHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPlayerActivity extends BaseActivity {
    private String content;
    private IHttpService iHttpService;
    private ImageView ivVideoAllBackground;
    private VideoData mCurVideoData;
    private PlayTimer thread;
    private CustomVideoView vvPlayer;
    private List<VideoData> dataList = new ArrayList();
    private int seekTo = 0;
    private boolean playStart = false;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                VideoPlayerActivity videoPlayerActivity = VideoPlayerActivity.this;
                videoPlayerActivity.unbindService(videoPlayerActivity.conn);
            }
            VideoPlayerActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                VideoPlayerActivity.this.iHttpService.registorCallback(VideoPlayerActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VideoPlayerActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 104) {
                return;
            }
            VideoPlayerActivity.this.sendBroadcast(new Intent(JSBridge.BROADCAST_FROM_TAI));
            VideoPlayerActivity.this.finish();
        }
    };
    private int timer = 0;

    static /* synthetic */ int access$312(VideoPlayerActivity videoPlayerActivity, int i) {
        int i2 = videoPlayerActivity.timer + i;
        videoPlayerActivity.timer = i2;
        return i2;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_player_layout);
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
    }

    private void init() {
        this.content = getIntent().getStringExtra("content");
        Uri uri = Uri.parse(getIntent().getStringExtra("url"));
        this.vvPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.1.1
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                        if (i != 3) {
                            return true;
                        }
                        Log.d("johnson", "onPrepare onInfo");
                        VideoPlayerActivity.this.vvPlayer.setBackgroundColor(0);
                        return true;
                    }
                });
                mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.1.2
                    @Override // android.media.MediaPlayer.OnSeekCompleteListener
                    public void onSeekComplete(MediaPlayer mediaPlayer2) {
                        VideoPlayerActivity.this.seekTo = mediaPlayer2.getCurrentPosition();
                    }
                });
            }
        });
        this.vvPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                if (VideoPlayerActivity.this.mCurVideoData != null) {
                    VideoPlayerActivity.this.mCurVideoData.setPlayTime(VideoPlayerActivity.this.timer);
                    VideoPlayerActivity.this.dataList.add(VideoPlayerActivity.this.mCurVideoData);
                    VideoPlayerActivity.this.stop();
                }
            }
        });
        this.vvPlayer.setPlayPauseListener(new CustomVideoView.PlayPauseListener() { // from class: com.mohen.edu.main.video.VideoPlayerActivity.3
            @Override // com.mohen.edu.main.view.CustomVideoView.PlayPauseListener
            public void onPlay() {
                Log.d("johnson", "videoplayer onPlay");
                if (!VideoPlayerActivity.this.playStart) {
                    VideoPlayerActivity.this.playStart = true;
                    return;
                }
                VideoPlayerActivity.this.start();
                VideoPlayerActivity.this.mCurVideoData = new VideoData();
                VideoPlayerActivity.this.mCurVideoData.setTimes(System.currentTimeMillis());
                VideoPlayerActivity.this.mCurVideoData.setSeekTo(VideoPlayerActivity.this.seekTo);
            }

            @Override // com.mohen.edu.main.view.CustomVideoView.PlayPauseListener
            public void onPause() {
                Log.d("johnson", "videoplayer onPause");
                if (VideoPlayerActivity.this.mCurVideoData != null) {
                    VideoPlayerActivity.this.mCurVideoData.setPlayTime(VideoPlayerActivity.this.timer);
                    VideoPlayerActivity.this.dataList.add(VideoPlayerActivity.this.mCurVideoData);
                    VideoPlayerActivity.this.stop();
                }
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
        Log.d("johnson", "keyCode is " + i);
        if (i != 4) {
            return false;
        }
        this.vvPlayer.pause();
        MoHenApplication.moHenSelf.showToast("正在提交观看数据，请稍等...");
        if (this.dataList.size() != 0) {
            needSubmit();
            return false;
        }
        finish();
        return false;
    }

    private void needSubmit() {
        try {
            RichFile richFile = new RichFile();
            richFile.addFile(0, "MHURLVIDEO_ANS", null, PracticeHelper.SUBMIT_TYPE_SIGN);
            richFile.addFile(0, JsonUtil.transferVideoData(this.dataList), null, "data");
            richFile.outPut(ContentParser.getVideoUseDataPath(getMyInfo().getUserId(), ContentParser.parserBmpId(this.content)));
            Log.d("johnson", "needSubmit data " + richFile.toString());
            submitData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void submitData() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subAnswer"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(ContentParser.parserBmpId(this.content)));
        serviceIntent.putExtra("file", ContentParser.getVideoUseDataPath(getMyInfo().getUserId(), ContentParser.parserBmpId(this.content)));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 104);
        bindService(serviceIntent, this.conn, 1);
    }

    private class PlayTimer extends Thread {
        public boolean stop;

        private PlayTimer() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.stop) {
                try {
                    Thread.sleep(1000L);
                    VideoPlayerActivity.access$312(VideoPlayerActivity.this, 1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start() {
        if (this.thread == null) {
            PlayTimer playTimer = new PlayTimer();
            this.thread = playTimer;
            playTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stop() {
        PlayTimer playTimer = this.thread;
        if (playTimer != null) {
            playTimer.stop = true;
            this.thread = null;
        }
    }
}
