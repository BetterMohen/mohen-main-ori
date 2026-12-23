package com.mohen.edu.main.newbc;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.text.Html;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.videolan.libvlc.IVLCVout;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public class NewVlcActivity extends Activity implements IVLCVout.OnNewVideoLayoutListener, View.OnClickListener {
    private static int CURRENT_SIZE = 2;
    private static final boolean ENABLE_SUBTITLES = true;
    public static final int MSG_LOSS_REPAIR = 1;
    public static final int MSG_RECEIVE = 0;
    public static final int MSG_UPDATE_INFO = 2;
    private static final int REQUEST_STORAGE_PERMISSION = 1;
    private static final int SURFACE_16_9 = 3;
    private static final int SURFACE_4_3 = 4;
    private static final int SURFACE_BEST_FIT = 0;
    private static final int SURFACE_FILL = 2;
    private static final int SURFACE_FIT_SCREEN = 1;
    private static final int SURFACE_ORIGINAL = 5;
    private Button btnStop;
    private Button btnViewLoss;
    private Button btnViewReveive;
    private NewRtpService.MyBinder mBinder;
    private LibVLC mLibVLC;
    private DatagramPacket mPacket;
    private ScrollView mScrollView;
    private ScrollView mScrollViewLoss;
    private PowerManager.WakeLock mWakeLock;
    private MediaPlayer mediaPlayer;
    private PowerManager pManager;
    private InetAddress serverAddress;
    private DatagramSocket socket;
    private TextView tvInfo;
    private TextView tvInfoLoss;
    private TextView tvLoss;
    private TextView tvLossPercent;
    private TextView tvReceive;
    private TextView tvUdpReceive;
    private FrameLayout mVideoSurfaceFrame = null;
    private SurfaceView mVideoSurface = null;
    private SurfaceView mSubtitlesSurface = null;
    private View.OnLayoutChangeListener mOnLayoutChangeListener = null;
    private int mVideoHeight = 0;
    private int mVideoWidth = 0;
    private int mVideoVisibleHeight = 0;
    private int mVideoVisibleWidth = 0;
    private int mVideoSarNum = 0;
    private int mVideoSarDen = 0;
    private String SERVER_IP = "192.168.60.148";
    private String BROADCAST_IP = "239.0.0.111";
    private int PORT = 5888;
    private String UDP_IP = "192.168.60.149";
    private int UDP_PORT = 6000;
    private int maxTimeOut = 100;
    private int type = 1;
    private String sendAddress = "127.0.0.1";
    private int broReceive = 0;
    private int broLoss = 0;
    private int udpReceive = 0;
    private int lossPercent = 0;
    private String playSettings = "000";
    private StringBuilder receiveSb = new StringBuilder();
    private StringBuilder lossRepairSb = new StringBuilder();
    private boolean debug = true;
    private Map<Integer, Boolean> lossRepairInfo = new LinkedHashMap();
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                NewVlcActivity.this.tvInfo.setText(Html.fromHtml(NewVlcActivity.this.receiveSb.toString()));
                if (NewVlcActivity.this.receiveSb.length() > 10000) {
                    NewVlcActivity.this.receiveSb = new StringBuilder();
                    return;
                }
                return;
            }
            if (message.what == 1) {
                NewVlcActivity.this.showLossRepaireInfo();
                sendEmptyMessageDelayed(1, 500L);
            } else if (message.what == 2) {
                NewVlcActivity.this.tvReceive.setText(NewVlcActivity.this.getString(R.string.broad_receive, new Object[]{NewVlcActivity.this.broReceive + ""}));
                NewVlcActivity.this.tvLoss.setText(NewVlcActivity.this.getString(R.string.broad_loss, new Object[]{NewVlcActivity.this.broLoss + ""}));
                NewVlcActivity.this.tvUdpReceive.setText(NewVlcActivity.this.getString(R.string.udp_repair, new Object[]{NewVlcActivity.this.udpReceive + ""}));
                NewVlcActivity.this.tvLossPercent.setText(NewVlcActivity.this.getString(R.string.loss_percent, new Object[]{NewVlcActivity.this.lossPercent + "%"}));
            }
        }
    };
    private ServiceConnection connection = new ServiceConnection() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.3
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            NewVlcActivity.this.mBinder = (NewRtpService.MyBinder) iBinder;
            NewVlcActivity.this.mBinder.getService().setSendDataCallback(new NewRtpService.SendDataCallback() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.3.1
                @Override // com.mohen.edu.main.newbc.NewRtpService.SendDataCallback
                public void getPlayData(ReceiveDataBean receiveDataBean) {
                    NewVlcActivity.this.addDataAndSend(receiveDataBean);
                }

                @Override // com.mohen.edu.main.newbc.NewRtpService.SendDataCallback
                public void getUdpBroadcastData(ReceiveDataBean receiveDataBean, boolean z) {
                    try {
                        if (receiveDataBean.getData() != null) {
                            Log.d("johnson", "full sendAllData " + receiveDataBean);
                            if (NewVlcActivity.this.receiveSb != null && receiveDataBean != null) {
                                NewVlcActivity.this.receiveSb.append(NewVlcActivity.getGreenText(receiveDataBean.getSequence() + LatexConstant.COMMA));
                            }
                        } else {
                            Log.d("johnson", "empty sendAllData " + receiveDataBean);
                            if (NewVlcActivity.this.receiveSb != null && receiveDataBean != null) {
                                NewVlcActivity.this.receiveSb.append(NewVlcActivity.getRedText(receiveDataBean.getSequence() + LatexConstant.COMMA));
                            }
                        }
                        NewVlcActivity.this.mHandler.sendEmptyMessage(0);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mohen.edu.main.newbc.NewRtpService.SendDataCallback
                public void getMissData(ReceiveDataBean receiveDataBean) {
                    NewVlcActivity.this.lossRepairInfo.put(Integer.valueOf(receiveDataBean.getSequence()), false);
                }

                @Override // com.mohen.edu.main.newbc.NewRtpService.SendDataCallback
                public void getUdpRepairData(ReceiveDataBean receiveDataBean) {
                    NewVlcActivity.this.lossRepairInfo.put(Integer.valueOf(receiveDataBean.getSequence()), true);
                }

                @Override // com.mohen.edu.main.newbc.NewRtpService.SendDataCallback
                public void updateData(int i, int i2, int i3) {
                    NewVlcActivity.this.setBroReceive(i);
                    NewVlcActivity.this.setBroLoss(i2);
                    NewVlcActivity.this.setUdpReceive(i3);
                    NewVlcActivity.this.setLossPercent((NewVlcActivity.this.broLoss * 100) / (NewVlcActivity.this.broReceive + NewVlcActivity.this.broLoss));
                    NewVlcActivity.this.mHandler.sendEmptyMessage(2);
                }
            });
        }
    };
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.mohen.broadcast.CLOSE")) {
                Log.d("johnson", "receive broadcast close me");
                NewVlcActivity.this.close();
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_vlc_layout);
        Log.d("johnson", "NewVlcMainPlay onCreate");
        initView();
        this.mVideoSurfaceFrame = (FrameLayout) findViewById(R.id.video_surface_frame);
        this.mVideoSurface = (SurfaceView) findViewById(R.id.video_surface);
        SurfaceView surfaceView = (SurfaceView) ((ViewStub) findViewById(R.id.subtitles_stub)).inflate();
        this.mSubtitlesSurface = surfaceView;
        surfaceView.setZOrderMediaOverlay(true);
        this.mSubtitlesSurface.getHolder().setFormat(-3);
        ArrayList arrayList = new ArrayList();
        arrayList.add("-vvv");
        arrayList.add("--rtsp-tcp");
        arrayList.add("--drop-late-frames");
        arrayList.add("--skip-frames");
        arrayList.add("--clock-jitter=1");
        arrayList.add("--clock-synchro=1");
        this.mLibVLC = new LibVLC(this, arrayList);
        this.mediaPlayer = new MediaPlayer(this.mLibVLC);
    }

    private void initView() {
        int intExtra = getIntent().getIntExtra(NewInitActivity.KEY_PLAN_TYPE, 1);
        this.type = intExtra;
        if (intExtra == 1) {
            Log.d("johnson", "intent getip is " + getIntent().getStringExtra(NewInitActivity.KEY_BROADCAST_IP));
            Log.d("johnson", "intent getport is " + getIntent().getStringExtra(NewInitActivity.KEY_PORT));
            Log.d("johnson", "intent getUDP ip is " + getIntent().getStringExtra(NewInitActivity.KEY_UDP_IP));
            Log.d("johnson", "intent getUDP port is " + getIntent().getStringExtra(NewInitActivity.KEY_UDP_PORT));
            Log.d("johnson", "intent debug is " + getIntent().getBooleanExtra(NewInitActivity.KEY_DEBUG, false));
            this.BROADCAST_IP = getIntent().getStringExtra(NewInitActivity.KEY_BROADCAST_IP);
            this.PORT = Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_PORT));
            Log.d("johnson", "port is " + this.PORT);
            this.UDP_IP = getIntent().getStringExtra(NewInitActivity.KEY_UDP_IP);
            this.UDP_PORT = Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_UDP_PORT));
            this.debug = getIntent().getBooleanExtra(NewInitActivity.KEY_DEBUG, false);
        } else if (intExtra == 2) {
            this.SERVER_IP = getIntent().getStringExtra(NewInitActivity.KEY_SERVER_IP);
            this.BROADCAST_IP = getIntent().getStringExtra(NewInitActivity.KEY_BROADCAST_IP);
            this.PORT = Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_PORT));
            this.maxTimeOut = Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_MAX_TIMEOUT));
        } else if (intExtra == 3) {
            this.SERVER_IP = getIntent().getStringExtra(NewInitActivity.KEY_SERVER_IP);
            this.PORT = Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_PORT));
        }
        this.mScrollView = (ScrollView) findViewById(R.id.scrollView);
        Log.d("johnson", "mScrollView is " + this.mScrollView);
        this.tvInfo = (TextView) findViewById(R.id.tvInfo);
        this.mScrollViewLoss = (ScrollView) findViewById(R.id.scrollViewLoss);
        this.tvInfoLoss = (TextView) findViewById(R.id.tvInfoLoss);
        this.btnViewReveive = (Button) findViewById(R.id.btnViewReceive);
        this.btnViewLoss = (Button) findViewById(R.id.btnViewLoss);
        this.btnStop = (Button) findViewById(R.id.btnStop);
        this.btnViewReveive.setOnClickListener(this);
        this.btnViewLoss.setOnClickListener(this);
        this.btnStop.setOnClickListener(this);
        this.tvReceive = (TextView) findViewById(R.id.tvBroReceive);
        this.tvLoss = (TextView) findViewById(R.id.tvBroLoss);
        this.tvUdpReceive = (TextView) findViewById(R.id.tvUdpReceive);
        this.tvLossPercent = (TextView) findViewById(R.id.tvLossPercent);
        if (!this.debug) {
            this.btnViewReveive.setVisibility(8);
            this.btnViewLoss.setVisibility(8);
            this.tvReceive.setVisibility(8);
            this.tvLoss.setVisibility(8);
            this.tvUdpReceive.setVisibility(8);
            this.tvLossPercent.setVisibility(8);
            return;
        }
        this.btnViewReveive.setVisibility(0);
        this.btnViewLoss.setVisibility(0);
        this.tvReceive.setVisibility(0);
        this.tvLoss.setVisibility(0);
        this.tvUdpReceive.setVisibility(0);
        this.tvLossPercent.setVisibility(0);
    }

    private void init() {
        try {
            initUdp(this.sendAddress);
            Log.d("johnson", "will bind service");
            Intent intent = new Intent(this, (Class<?>) NewRtpService.class);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NewInitActivity.KEY_PLAN_TYPE, this.type);
            jSONObject.put(NewInitActivity.KEY_SERVER_IP, this.SERVER_IP);
            jSONObject.put(NewInitActivity.KEY_BROADCAST_IP, this.BROADCAST_IP);
            jSONObject.put(NewInitActivity.KEY_UDP_IP, this.UDP_IP);
            jSONObject.put(NewInitActivity.KEY_UDP_PORT, this.UDP_PORT);
            jSONObject.put(NewInitActivity.KEY_PORT, this.PORT);
            intent.putExtra("data", jSONObject.toString());
            bindService(intent, this.connection, 1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btnViewReceive) {
            Log.d("johnson", "mScrollView is " + this.mScrollView);
            if (this.mScrollView.getVisibility() == 8) {
                this.mScrollView.setVisibility(0);
            } else {
                this.mScrollView.setVisibility(8);
            }
            this.mScrollViewLoss.setVisibility(8);
            return;
        }
        if (view.getId() == R.id.btnViewLoss) {
            if (this.mScrollViewLoss.getVisibility() == 8) {
                this.mScrollViewLoss.setVisibility(0);
            } else {
                this.mScrollViewLoss.setVisibility(8);
            }
            this.mScrollView.setVisibility(8);
            this.mHandler.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLossRepaireInfo() {
        try {
            this.lossRepairSb = new StringBuilder();
            if (this.lossRepairInfo.size() > 200) {
                this.lossRepairInfo.clear();
            }
            for (Map.Entry<Integer, Boolean> entry : this.lossRepairInfo.entrySet()) {
                Integer key = entry.getKey();
                if (entry.getValue().booleanValue()) {
                    this.lossRepairSb.append(getGreenText(key + LatexConstant.COMMA));
                } else {
                    this.lossRepairSb.append(getRedText(key + LatexConstant.COMMA));
                }
            }
            this.tvInfoLoss.setText(Html.fromHtml(this.lossRepairSb.toString()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        try {
            startInitVlc();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            View.OnLayoutChangeListener onLayoutChangeListener = this.mOnLayoutChangeListener;
            if (onLayoutChangeListener != null) {
                this.mVideoSurfaceFrame.removeOnLayoutChangeListener(onLayoutChangeListener);
                this.mOnLayoutChangeListener = null;
            }
            this.mediaPlayer.stop();
            this.mediaPlayer.getVLCVout().detachViews();
            this.mediaPlayer.release();
            this.mLibVLC.release();
            unbindService(this.connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void startInitVlc() {
        try {
            IVLCVout vLCVout = this.mediaPlayer.getVLCVout();
            vLCVout.setVideoView(this.mVideoSurface);
            SurfaceView surfaceView = this.mSubtitlesSurface;
            if (surfaceView != null) {
                vLCVout.setSubtitlesView(surfaceView);
            }
            vLCVout.attachViews(this);
            Media media = new Media(this.mLibVLC, Uri.parse("rtp://" + this.sendAddress + LatexConstant.Colon + (this.PORT + 1)));
            this.mediaPlayer.setMedia(media);
            media.release();
            this.mediaPlayer.play();
            if (this.mOnLayoutChangeListener == null) {
                this.mOnLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.2
                    private final Runnable mRunnable = new Runnable() { // from class: com.mohen.edu.main.newbc.NewVlcActivity.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            NewVlcActivity.this.updateVideoSurfaces();
                        }
                    };

                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                            return;
                        }
                        NewVlcActivity.this.mHandler.removeCallbacks(this.mRunnable);
                        NewVlcActivity.this.mHandler.post(this.mRunnable);
                    }
                };
            }
            this.mVideoSurfaceFrame.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initUdp(String str) {
        try {
            this.socket = new DatagramSocket();
            this.serverAddress = InetAddress.getByName(str);
        } catch (SocketException e) {
            e.printStackTrace();
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
        }
    }

    public void addDataAndSend(ReceiveDataBean receiveDataBean) {
        try {
            if (receiveDataBean.getData() != null) {
                Log.d("johnson", "will play " + receiveDataBean.getSequence() + ", length is " + receiveDataBean.getData().length + ", data is " + printData(receiveDataBean.getData()));
                DatagramPacket datagramPacket = new DatagramPacket(receiveDataBean.getData(), receiveDataBean.getData().length, this.serverAddress, this.PORT + 1);
                this.mPacket = datagramPacket;
                this.socket.send(datagramPacket);
            }
        } catch (Exception e) {
            e.printStackTrace();
            DatagramSocket datagramSocket = this.socket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        }
    }

    private String printData(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length && i < 5; i++) {
            sb.append(((int) bArr[i]) + LatexConstant.COMMA);
        }
        sb.append("...");
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i2 > bArr.length - 6) {
                sb.append(((int) bArr[i2]) + LatexConstant.COMMA);
            }
        }
        return sb.toString();
    }

    public int getBroReceive() {
        return this.broReceive;
    }

    public void setBroReceive(int i) {
        this.broReceive = i;
    }

    public int getBroLoss() {
        return this.broLoss;
    }

    public void setBroLoss(int i) {
        this.broLoss = i;
    }

    public int getUdpReceive() {
        return this.udpReceive;
    }

    public void setUdpReceive(int i) {
        this.udpReceive = i;
    }

    public int getLossPercent() {
        return this.lossPercent;
    }

    public void setLossPercent(int i) {
        this.lossPercent = i;
    }

    public static String getGreenText(String str) {
        return "<font color='#00ff00'>" + str + "</font>";
    }

    public static String getRedText(String str) {
        return "<font color='#ff0000'>" + str + "</font>";
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        hideAllBar();
        if (this.pManager == null) {
            this.pManager = (PowerManager) getSystemService("power");
        }
        if (this.mWakeLock == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = this.pManager.newWakeLock(536870922, "BaseActivity:mohen");
            this.mWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.mohen.broadcast.CLOSE");
        registerReceiver(this.receiver, intentFilter);
        init();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.mWakeLock.release();
        }
        unregisterReceiver(this.receiver);
        unbindService(this.connection);
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        finish();
    }

    protected void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    private void changeMediaPlayerLayout(int i, int i2) {
        int i3 = CURRENT_SIZE;
        if (i3 == 0) {
            this.mediaPlayer.setAspectRatio(null);
            this.mediaPlayer.setScale(0.0f);
            return;
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                this.mediaPlayer.setAspectRatio("16:9");
                this.mediaPlayer.setScale(0.0f);
                return;
            } else if (i3 == 4) {
                this.mediaPlayer.setAspectRatio("4:3");
                this.mediaPlayer.setScale(0.0f);
                return;
            } else {
                if (i3 != 5) {
                    return;
                }
                this.mediaPlayer.setAspectRatio(null);
                this.mediaPlayer.setScale(1.0f);
                return;
            }
        }
        Media.VideoTrack currentVideoTrack = this.mediaPlayer.getCurrentVideoTrack();
        if (currentVideoTrack == null) {
            return;
        }
        boolean z = currentVideoTrack.orientation == 5 || currentVideoTrack.orientation == 6;
        if (CURRENT_SIZE == 1) {
            int i4 = currentVideoTrack.width;
            int i5 = currentVideoTrack.height;
            if (z) {
                i5 = i4;
                i4 = i5;
            }
            if (currentVideoTrack.sarNum != currentVideoTrack.sarDen) {
                i4 = (i4 * currentVideoTrack.sarNum) / currentVideoTrack.sarDen;
            }
            float f = i4;
            float f2 = i5;
            float f3 = i;
            float f4 = i2;
            this.mediaPlayer.setScale(f3 / f4 >= f / f2 ? f3 / f : f4 / f2);
            this.mediaPlayer.setAspectRatio(null);
            return;
        }
        this.mediaPlayer.setScale(0.0f);
        this.mediaPlayer.setAspectRatio(!z ? "" + i + LatexConstant.Colon + i2 : "" + i2 + LatexConstant.Colon + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[PHI: r0
      0x00d2: PHI (r0v9 double) = (r0v8 double), (r0v8 double), (r0v30 double), (r0v32 double) binds: [B:48:0x00d0, B:45:0x00cb, B:42:0x00c6, B:39:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5 A[PHI: r0
      0x00d5: PHI (r0v10 double) = (r0v8 double), (r0v8 double), (r0v30 double), (r0v32 double) binds: [B:48:0x00d0, B:45:0x00cb, B:42:0x00c6, B:39:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    public void updateVideoSurfaces() {
        double d;
        double d2;
        int width = getWindow().getDecorView().getWidth();
        int height = getWindow().getDecorView().getHeight();
        if (width * height == 0) {
            return;
        }
        this.mediaPlayer.getVLCVout().setWindowSize(width, height);
        ViewGroup.LayoutParams layoutParams = this.mVideoSurface.getLayoutParams();
        if (this.mVideoWidth * this.mVideoHeight == 0) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.mVideoSurface.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.mVideoSurfaceFrame.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.mVideoSurfaceFrame.setLayoutParams(layoutParams2);
            changeMediaPlayerLayout(width, height);
            return;
        }
        if (layoutParams.width == layoutParams.height && layoutParams.width == -1) {
            this.mediaPlayer.setAspectRatio(null);
            this.mediaPlayer.setScale(0.0f);
        }
        double d3 = width;
        double d4 = height;
        boolean z = getResources().getConfiguration().orientation == 1;
        if ((width > height && z) || (width < height && !z)) {
            d3 = d4;
            d4 = d3;
        }
        int i = this.mVideoSarDen;
        int i2 = this.mVideoSarNum;
        if (i == i2) {
            int i3 = this.mVideoVisibleWidth;
            d = i3;
            d2 = ((double) i3) / ((double) this.mVideoVisibleHeight);
        } else {
            d = (((double) this.mVideoVisibleWidth) * ((double) i2)) / ((double) i);
            d2 = d / ((double) this.mVideoVisibleHeight);
        }
        double d5 = d3 / d4;
        int i4 = CURRENT_SIZE;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 3) {
                    d2 = 1.7777777777777777d;
                    if (d5 < 1.7777777777777777d) {
                        d4 = d3 / d2;
                    } else {
                        d3 = d4 * d2;
                    }
                } else if (i4 == 4) {
                    d2 = 1.3333333333333333d;
                    if (d5 < 1.3333333333333333d) {
                        d4 = d3 / d2;
                    } else {
                        d3 = d4 * d2;
                    }
                } else if (i4 == 5) {
                    d4 = this.mVideoVisibleHeight;
                    d3 = d;
                }
            } else if (d5 >= d2) {
                d4 = d3 / d2;
            } else {
                d3 = d4 * d2;
            }
        } else if (d5 < d2) {
            d4 = d3 / d2;
        } else {
            d3 = d4 * d2;
        }
        layoutParams.width = (int) Math.ceil((((double) this.mVideoWidth) * d3) / ((double) this.mVideoVisibleWidth));
        layoutParams.height = (int) Math.ceil((((double) this.mVideoHeight) * d4) / ((double) this.mVideoVisibleHeight));
        this.mVideoSurface.setLayoutParams(layoutParams);
        SurfaceView surfaceView = this.mSubtitlesSurface;
        if (surfaceView != null) {
            surfaceView.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams3 = this.mVideoSurfaceFrame.getLayoutParams();
        layoutParams3.width = (int) Math.floor(d3);
        layoutParams3.height = (int) Math.floor(d4);
        this.mVideoSurfaceFrame.setLayoutParams(layoutParams3);
        this.mVideoSurface.invalidate();
        SurfaceView surfaceView2 = this.mSubtitlesSurface;
        if (surfaceView2 != null) {
            surfaceView2.invalidate();
        }
    }

    @Override // org.videolan.libvlc.IVLCVout.OnNewVideoLayoutListener
    public void onNewVideoLayout(IVLCVout iVLCVout, int i, int i2, int i3, int i4, int i5, int i6) {
        Log.d("johnson", "onNewVideoLayout~");
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        this.mVideoVisibleWidth = i3;
        this.mVideoVisibleHeight = i4;
        this.mVideoSarNum = i5;
        this.mVideoSarDen = i6;
        updateVideoSurfaces();
    }
}
