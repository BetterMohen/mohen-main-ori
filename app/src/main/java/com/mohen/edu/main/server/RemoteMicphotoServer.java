package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.ScreencapManager;
import android.app.Service;
import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.PixelFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.jlink.policy.MDMPolicy;
import com.knc.superhramanager.SuperHRAManager;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.jni.HardwareProperties;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.BuBuGaoScreenCapUtil;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.HuaWeiC5ScreenCapUtil;
import com.mohen.edu.main.util.M10Utils;
import com.mohen.edu.main.util.SeeWoScreenCapUtil;
import com.mohen.practice.cfg.PracticeHelper;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class RemoteMicphotoServer extends Service {
    public static final String KEY_CAPTURE = "captureing";
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    public static final String TAG = "RemoteMic";
    private int bitmapWidth;
    private Map<String, Client> clients;
    private CSDKManager csdkManager;
    private int deepth;
    private int height;
    private boolean isListenRomoteServer;
    private ScreencapManager mCapManager;
    private IntentFilter mFilter;
    private SuperHRAManager mSuperManager;
    private NotificationManager notificationManager;
    private ServerSocket serverSocket;
    private Socket socket;
    private boolean startScreenCap;
    private int time;
    private int width;
    private String capScreenPath = "";
    private Bitmap bubugaoImage = null;
    private byte[] imageDesc = null;
    byte[] arrayOfByte = null;
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    File file = new File("/dev/graphics/fb0");
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.RemoteMicphotoServer.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                RemoteMicphotoServer.this.setCapScreenPath(intent.getStringExtra("path"));
                return;
            }
            if (intent.getAction().toString().equals(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                RemoteMicphotoServer.this.setCapScreenPath(intent.getStringExtra(SeeWoScreenCapUtil.CAP_FINISH_KEY));
            } else if (intent.getAction().toString().equals(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                RemoteMicphotoServer.this.bubugaoImage = RemoteMicphotoServer.getBubugaoCapImage((Uri) intent.getParcelableExtra("uri"), context);
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectDiskReads().detectDiskWrites().detectNetwork().build());
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectLeakedSqlLiteObjects().penaltyDeath().build());
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
        if (DevicesModel.getDeviceStyle() == -1 || DevicesModel.getDeviceStyle() == 35) {
            return;
        }
        this.isListenRomoteServer = true;
        this.bitmapWidth = getScreenWidth();
        this.time = 0;
        try {
            this.serverSocket = new ServerSocket(Configure.PORT.REMOTE_DESKTOP_MIC_PORT);
            this.clients = new HashMap();
        } catch (IOException e) {
            e.printStackTrace();
        }
        new Thread(new Runnable() { // from class: com.mohen.edu.main.server.RemoteMicphotoServer.1
            @Override // java.lang.Runnable
            public void run() {
                if (RemoteMicphotoServer.this.serverSocket != null) {
                    RemoteMicphotoServer.this.listen();
                }
            }
        }).start();
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            initBroadcast();
        } else if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap_service");
        } else if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
        } else if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperManager = new SuperHRAManager(this);
        }
        this.isListenRomoteServer = true;
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void listen() {
        while (this.isListenRomoteServer) {
            try {
                Log.d("RemoteMic", "while circle~" + this.isListenRomoteServer + ", serverSocket close is " + this.serverSocket.isClosed());
                Socket socket = this.socket;
                if (socket == null || socket.isClosed()) {
                    Socket socketAccept = this.serverSocket.accept();
                    this.socket = socketAccept;
                    socketAccept.setKeepAlive(true);
                    getProperInfoFromServer(this.socket);
                } else {
                    this.isListenRomoteServer = false;
                    this.startScreenCap = false;
                    Log.d("RemoteMic", "serverSocket close");
                }
            } catch (IOException e) {
                e.printStackTrace();
                this.isListenRomoteServer = false;
                this.startScreenCap = false;
                Log.d("RemoteMic", "listen exception");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initImageDesc() {
        if (this.imageDesc == null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getMetrics(displayMetrics);
            this.height = displayMetrics.heightPixels;
            this.width = displayMetrics.widthPixels;
            int pixelFormat = defaultDisplay.getPixelFormat();
            PixelFormat pixelFormat2 = new PixelFormat();
            PixelFormat.getPixelFormatInfo(pixelFormat, pixelFormat2);
            int i = pixelFormat2.bytesPerPixel;
            this.deepth = i;
            byte[] bArr = new byte[this.height * this.width * i];
            this.arrayOfByte = bArr;
            int length = bArr.length;
            this.imageDesc = new byte[16];
            byte[] bArrIntToByte = ByteUtil.intToByte(16);
            for (int i2 = 0; i2 < 4; i2++) {
                this.imageDesc[i2] = bArrIntToByte[i2];
            }
            byte[] bArrIntToByte2 = ByteUtil.intToByte(this.width);
            for (int i3 = 0; i3 < 4; i3++) {
                this.imageDesc[i3 + 4] = bArrIntToByte2[i3];
            }
            byte[] bArrIntToByte3 = ByteUtil.intToByte(this.height);
            for (int i4 = 0; i4 < 4; i4++) {
                this.imageDesc[i4 + 8] = bArrIntToByte3[i4];
            }
            byte[] bArrIntToByte4 = ByteUtil.intToByte(length);
            for (int i5 = 0; i5 < 4; i5++) {
                this.imageDesc[i5 + 12] = bArrIntToByte4[i5];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendImageDesc(OutputStream outputStream, byte[] bArr) {
        try {
            Log.d("RemoteMic", "will sendImage");
            byte[] bArrIntToByte = ByteUtil.intToByte(bArr.length);
            for (int i = 0; i < 4; i++) {
                this.imageDesc[i + 12] = bArrIntToByte[i];
            }
            outputStream.write(this.imageDesc);
            outputStream.flush();
            Log.d("RemoteMic", "send image end");
        } catch (Exception e) {
            e.printStackTrace();
            this.isListenRomoteServer = true;
            Log.d("RemoteMic", "send image exception");
            restart();
        }
    }

    private static InputStream readAsRoot(File file) {
        try {
            Process processExec = Runtime.getRuntime().exec("su");
            byte[] bytes = ("cat " + file.getAbsolutePath() + StringUtils.LF).getBytes();
            OutputStream outputStream = processExec.getOutputStream();
            outputStream.write(bytes);
            outputStream.flush();
            outputStream.close();
            return processExec.getInputStream();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.d("johnson", "###############onDestory");
        this.isListenRomoteServer = false;
        Map<String, Client> map = this.clients;
        if (map == null) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            Socket socket = this.clients.get(it.next()).socket;
            try {
                socket.shutdownInput();
                socket.shutdownOutput();
                Log.d("RemoteMic", "socket will close " + Log.getStackTraceString(new Throwable()));
                socket.close();
            } catch (Exception unused) {
            }
        }
        try {
            this.serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            endBroadcast();
        }
        super.onDestroy();
    }

    public class Client implements Runnable {
        private String ip;
        private Socket socket;

        public Client(Socket socket, String str) {
            this.socket = socket;
            this.ip = str;
        }

        /* JADX WARN: Code duplicated, block: B:279:0x04e3  */
        /* JADX WARN: Code duplicated, block: B:300:0x05b8 A[Catch: Exception -> 0x0604, TryCatch #0 {Exception -> 0x0604, blocks: (B:3:0x0004, B:5:0x0027, B:7:0x002d, B:9:0x0033, B:11:0x0039, B:13:0x003f, B:15:0x0045, B:17:0x004b, B:19:0x0051, B:21:0x0057, B:23:0x005d, B:25:0x0063, B:27:0x0069, B:29:0x0071, B:31:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0091, B:39:0x0099, B:42:0x00a3, B:44:0x00aa, B:46:0x00b1, B:48:0x00b9, B:50:0x00c1, B:52:0x00c9, B:54:0x00d1, B:56:0x00d9, B:58:0x00e1, B:60:0x00e9, B:63:0x00f3, B:65:0x00fb, B:68:0x0104, B:70:0x010c, B:72:0x0114, B:74:0x011c, B:76:0x0124, B:78:0x012c, B:80:0x0134, B:82:0x013c, B:84:0x0144, B:87:0x014d, B:90:0x0156, B:92:0x0164, B:94:0x016c, B:96:0x0172, B:98:0x0178, B:100:0x017e, B:102:0x0184, B:104:0x018a, B:106:0x0190, B:108:0x0196, B:110:0x019c, B:112:0x01a2, B:114:0x01aa, B:116:0x01b0, B:118:0x01b6, B:120:0x01be, B:122:0x01c6, B:124:0x01ce, B:126:0x01d6, B:128:0x01de, B:130:0x01e6, B:132:0x01ee, B:134:0x01f6, B:136:0x01fe, B:139:0x0207, B:141:0x020f, B:143:0x0217, B:145:0x021f, B:147:0x0227, B:150:0x0230, B:152:0x0238, B:157:0x0278, B:160:0x0287, B:162:0x028d, B:164:0x0293, B:166:0x0299, B:168:0x029f, B:170:0x02a5, B:172:0x02ab, B:174:0x02b1, B:176:0x02b7, B:178:0x02bf, B:180:0x02c7, B:182:0x02cf, B:184:0x02d7, B:186:0x02dd, B:188:0x02e5, B:190:0x02ed, B:192:0x02f5, B:195:0x02ff, B:197:0x0307, B:199:0x0313, B:200:0x031f, B:203:0x032d, B:205:0x033e, B:298:0x05ad, B:300:0x05b8, B:304:0x05cc, B:303:0x05c8, B:206:0x034f, B:207:0x0356, B:209:0x035e, B:211:0x036a, B:213:0x0378, B:214:0x0381, B:215:0x0388, B:218:0x0396, B:220:0x03a7, B:221:0x03b8, B:222:0x03bf, B:224:0x03c7, B:226:0x03d3, B:227:0x03df, B:230:0x03ed, B:232:0x03fe, B:233:0x040f, B:234:0x0416, B:236:0x041d, B:238:0x0424, B:240:0x042c, B:242:0x0434, B:244:0x043c, B:246:0x0444, B:249:0x044e, B:251:0x0456, B:252:0x0466, B:254:0x046e, B:255:0x047e, B:257:0x0486, B:259:0x048e, B:262:0x0497, B:264:0x049f, B:267:0x04a8, B:269:0x04b0, B:271:0x04b8, B:274:0x04c1, B:275:0x04c7, B:276:0x04cf, B:278:0x04d7, B:280:0x04e7, B:283:0x0510, B:285:0x0518, B:287:0x0549, B:288:0x0566, B:290:0x0572, B:291:0x057e, B:294:0x058b, B:296:0x059c, B:305:0x05f7, B:153:0x0243, B:155:0x024b, B:156:0x0273), top: B:310:0x0004 }] */
        /* JADX WARN: Code duplicated, block: B:302:0x05c6  */
        /* JADX WARN: Code duplicated, block: B:303:0x05c8 A[Catch: Exception -> 0x0604, TryCatch #0 {Exception -> 0x0604, blocks: (B:3:0x0004, B:5:0x0027, B:7:0x002d, B:9:0x0033, B:11:0x0039, B:13:0x003f, B:15:0x0045, B:17:0x004b, B:19:0x0051, B:21:0x0057, B:23:0x005d, B:25:0x0063, B:27:0x0069, B:29:0x0071, B:31:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0091, B:39:0x0099, B:42:0x00a3, B:44:0x00aa, B:46:0x00b1, B:48:0x00b9, B:50:0x00c1, B:52:0x00c9, B:54:0x00d1, B:56:0x00d9, B:58:0x00e1, B:60:0x00e9, B:63:0x00f3, B:65:0x00fb, B:68:0x0104, B:70:0x010c, B:72:0x0114, B:74:0x011c, B:76:0x0124, B:78:0x012c, B:80:0x0134, B:82:0x013c, B:84:0x0144, B:87:0x014d, B:90:0x0156, B:92:0x0164, B:94:0x016c, B:96:0x0172, B:98:0x0178, B:100:0x017e, B:102:0x0184, B:104:0x018a, B:106:0x0190, B:108:0x0196, B:110:0x019c, B:112:0x01a2, B:114:0x01aa, B:116:0x01b0, B:118:0x01b6, B:120:0x01be, B:122:0x01c6, B:124:0x01ce, B:126:0x01d6, B:128:0x01de, B:130:0x01e6, B:132:0x01ee, B:134:0x01f6, B:136:0x01fe, B:139:0x0207, B:141:0x020f, B:143:0x0217, B:145:0x021f, B:147:0x0227, B:150:0x0230, B:152:0x0238, B:157:0x0278, B:160:0x0287, B:162:0x028d, B:164:0x0293, B:166:0x0299, B:168:0x029f, B:170:0x02a5, B:172:0x02ab, B:174:0x02b1, B:176:0x02b7, B:178:0x02bf, B:180:0x02c7, B:182:0x02cf, B:184:0x02d7, B:186:0x02dd, B:188:0x02e5, B:190:0x02ed, B:192:0x02f5, B:195:0x02ff, B:197:0x0307, B:199:0x0313, B:200:0x031f, B:203:0x032d, B:205:0x033e, B:298:0x05ad, B:300:0x05b8, B:304:0x05cc, B:303:0x05c8, B:206:0x034f, B:207:0x0356, B:209:0x035e, B:211:0x036a, B:213:0x0378, B:214:0x0381, B:215:0x0388, B:218:0x0396, B:220:0x03a7, B:221:0x03b8, B:222:0x03bf, B:224:0x03c7, B:226:0x03d3, B:227:0x03df, B:230:0x03ed, B:232:0x03fe, B:233:0x040f, B:234:0x0416, B:236:0x041d, B:238:0x0424, B:240:0x042c, B:242:0x0434, B:244:0x043c, B:246:0x0444, B:249:0x044e, B:251:0x0456, B:252:0x0466, B:254:0x046e, B:255:0x047e, B:257:0x0486, B:259:0x048e, B:262:0x0497, B:264:0x049f, B:267:0x04a8, B:269:0x04b0, B:271:0x04b8, B:274:0x04c1, B:275:0x04c7, B:276:0x04cf, B:278:0x04d7, B:280:0x04e7, B:283:0x0510, B:285:0x0518, B:287:0x0549, B:288:0x0566, B:290:0x0572, B:291:0x057e, B:294:0x058b, B:296:0x059c, B:305:0x05f7, B:153:0x0243, B:155:0x024b, B:156:0x0273), top: B:310:0x0004 }] */
        /* JADX WARN: Code duplicated, block: B:313:0x05ad A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            byte[] bArr;
            HardwareProperties hardwareProperties;
            byte[] bytesFromFile;
            byte[] bArrMatrixScaleBitmap;
            try {
                OutputStream outputStream = this.socket.getOutputStream();
                int i = 23;
                int i2 = 11;
                int i3 = 22;
                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 35 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 24 || DevicesModel.getDeviceStyle() == 12 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 13) {
                    bArr = null;
                    hardwareProperties = null;
                } else {
                    hardwareProperties = new HardwareProperties();
                    bArr = null;
                }
                while (RemoteMicphotoServer.this.startScreenCap) {
                    if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == i3 || DevicesModel.getDeviceStyle() == i2 || DevicesModel.getDeviceStyle() == i || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                        Thread.sleep(200L);
                    } else if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
                        if (RemoteMicphotoServer.this.time != 0) {
                            Log.d("RemoteMic", "will sleep " + RemoteMicphotoServer.this.time);
                            Thread.sleep(RemoteMicphotoServer.this.time);
                        }
                    } else if (RemoteMicphotoServer.this.time != 0) {
                        Thread.sleep(RemoteMicphotoServer.this.time);
                    }
                    RemoteMicphotoServer.this.initImageDesc();
                    if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == i3 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == i || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 47) {
                        if (MoHenApplication.moHenSelf.isControlHand()) {
                            RemoteMicphotoServer.this.deleteHangCache();
                            File file = new File(HangUtils.captureScreen(RemoteMicphotoServer.this, Environment.getExternalStorageDirectory().toString() + "/Android/data"));
                            if (file.exists()) {
                                bytesFromFile = FileUtil.getBytesFromFile(file);
                                Log.d("johnson", "hang capture data is " + bytesFromFile);
                                if (bytesFromFile != null) {
                                    if (RemoteMicphotoServer.this.bitmapWidth == RemoteMicphotoServer.this.getScreenWidth()) {
                                        bArrMatrixScaleBitmap = bytesFromFile;
                                    } else {
                                        bArrMatrixScaleBitmap = matrixScaleBitmap(bytesFromFile);
                                    }
                                    Log.d("RemoteMic", "socket status is " + this.socket.isClosed());
                                    RemoteMicphotoServer.this.sendImageDesc(outputStream, bArrMatrixScaleBitmap);
                                    outputStream.write(bArrMatrixScaleBitmap);
                                    outputStream.flush();
                                    bArr = bytesFromFile;
                                } else {
                                    Log.d("RemoteMic", "data null");
                                    RemoteMicphotoServer.this.restart();
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else if (RemoteMicphotoServer.this.getCapScreenPath().equals("")) {
                            HuaWeiC5ScreenCapUtil.capScreen(RemoteMicphotoServer.this);
                            RemoteMicphotoServer.this.setCapScreenPath(RemoteMicphotoServer.KEY_CAPTURE);
                        } else if (!RemoteMicphotoServer.this.getCapScreenPath().equals(RemoteMicphotoServer.KEY_CAPTURE)) {
                            if (new File(RemoteMicphotoServer.this.getCapScreenPath()).exists()) {
                                bytesFromFile = FileUtil.getBytesFromFile(RemoteMicphotoServer.this.capScreenPath);
                                RemoteMicphotoServer.this.setCapScreenPath("");
                                if (bytesFromFile != null) {
                                    if (RemoteMicphotoServer.this.bitmapWidth == RemoteMicphotoServer.this.getScreenWidth()) {
                                        bArrMatrixScaleBitmap = bytesFromFile;
                                    } else {
                                        bArrMatrixScaleBitmap = matrixScaleBitmap(bytesFromFile);
                                    }
                                    Log.d("RemoteMic", "socket status is " + this.socket.isClosed());
                                    RemoteMicphotoServer.this.sendImageDesc(outputStream, bArrMatrixScaleBitmap);
                                    outputStream.write(bArrMatrixScaleBitmap);
                                    outputStream.flush();
                                    bArr = bytesFromFile;
                                } else {
                                    Log.d("RemoteMic", "data null");
                                    RemoteMicphotoServer.this.restart();
                                    return;
                                }
                            } else {
                                RemoteMicphotoServer.this.setCapScreenPath("");
                            }
                        }
                    } else if (DevicesModel.getDeviceStyle() == 40) {
                        if (RemoteMicphotoServer.this.getCapScreenPath().equals("")) {
                            HuaWeiC5ScreenCapUtil.capScreenC5E(RemoteMicphotoServer.this);
                            RemoteMicphotoServer.this.setCapScreenPath(RemoteMicphotoServer.KEY_CAPTURE);
                        } else if (!RemoteMicphotoServer.this.getCapScreenPath().equals(RemoteMicphotoServer.KEY_CAPTURE)) {
                            if (new File(RemoteMicphotoServer.this.getCapScreenPath()).exists()) {
                                bytesFromFile = FileUtil.getBytesFromFile(RemoteMicphotoServer.this.capScreenPath);
                                RemoteMicphotoServer.this.setCapScreenPath("");
                                if (bytesFromFile != null) {
                                    if (RemoteMicphotoServer.this.bitmapWidth == RemoteMicphotoServer.this.getScreenWidth()) {
                                        bArrMatrixScaleBitmap = bytesFromFile;
                                    } else {
                                        bArrMatrixScaleBitmap = matrixScaleBitmap(bytesFromFile);
                                    }
                                    Log.d("RemoteMic", "socket status is " + this.socket.isClosed());
                                    RemoteMicphotoServer.this.sendImageDesc(outputStream, bArrMatrixScaleBitmap);
                                    outputStream.write(bArrMatrixScaleBitmap);
                                    outputStream.flush();
                                    bArr = bytesFromFile;
                                } else {
                                    Log.d("RemoteMic", "data null");
                                    RemoteMicphotoServer.this.restart();
                                    return;
                                }
                            } else {
                                RemoteMicphotoServer.this.setCapScreenPath("");
                            }
                        }
                    } else if (DevicesModel.getDeviceStyle() == 10) {
                        if (RemoteMicphotoServer.this.getCapScreenPath().equals("")) {
                            if (MDMPolicy.getInstance(RemoteMicphotoServer.this).captureScreen(Configure.XKP_CAP_PATH)) {
                                RemoteMicphotoServer.this.setCapScreenPath(Configure.XKP_CAP_PATH);
                            } else {
                                RemoteMicphotoServer.this.setCapScreenPath(RemoteMicphotoServer.KEY_CAPTURE);
                            }
                        } else if (!RemoteMicphotoServer.this.getCapScreenPath().equals(RemoteMicphotoServer.KEY_CAPTURE)) {
                            if (new File(RemoteMicphotoServer.this.getCapScreenPath()).exists()) {
                                bytesFromFile = FileUtil.getBytesFromFile(RemoteMicphotoServer.this.getCapScreenPath());
                                RemoteMicphotoServer.this.setCapScreenPath("");
                                if (bytesFromFile != null) {
                                    if (RemoteMicphotoServer.this.bitmapWidth == RemoteMicphotoServer.this.getScreenWidth()) {
                                        bArrMatrixScaleBitmap = bytesFromFile;
                                    } else {
                                        bArrMatrixScaleBitmap = matrixScaleBitmap(bytesFromFile);
                                    }
                                    Log.d("RemoteMic", "socket status is " + this.socket.isClosed());
                                    RemoteMicphotoServer.this.sendImageDesc(outputStream, bArrMatrixScaleBitmap);
                                    outputStream.write(bArrMatrixScaleBitmap);
                                    outputStream.flush();
                                    bArr = bytesFromFile;
                                } else {
                                    Log.d("RemoteMic", "data null");
                                    RemoteMicphotoServer.this.restart();
                                    return;
                                }
                            } else {
                                RemoteMicphotoServer.this.setCapScreenPath("");
                            }
                        }
                    } else {
                        if (DevicesModel.getDeviceStyle() == 11) {
                            if (RemoteMicphotoServer.this.getCapScreenPath().equals("")) {
                                SeeWoScreenCapUtil.capScreen(RemoteMicphotoServer.this);
                                RemoteMicphotoServer.this.setCapScreenPath(RemoteMicphotoServer.KEY_CAPTURE);
                            } else if (!RemoteMicphotoServer.this.getCapScreenPath().equals(RemoteMicphotoServer.KEY_CAPTURE)) {
                                if (new File(RemoteMicphotoServer.this.getCapScreenPath()).exists()) {
                                    bytesFromFile = FileUtil.getBytesFromFile(RemoteMicphotoServer.this.capScreenPath);
                                    RemoteMicphotoServer.this.setCapScreenPath("");
                                } else {
                                    RemoteMicphotoServer.this.setCapScreenPath("");
                                }
                            }
                        } else if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
                            bytesFromFile = RemoteMicphotoServer.this.mCapManager.getScreencap();
                            Log.d("RemoteMic", "get picture data is " + bytesFromFile);
                        } else if (DevicesModel.getDeviceStyle() == 42) {
                            bytesFromFile = BitmapUtil.bitmapToBytes(RemoteMicphotoServer.this.csdkManager.captureScreen());
                        } else if (DevicesModel.getDeviceStyle() == 46) {
                            bytesFromFile = BitmapUtil.bitmapToBytes(RemoteMicphotoServer.this.mSuperManager.captureScreen());
                        } else if (DevicesModel.getDeviceStyle() == 13 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 24) {
                            bytesFromFile = bArr;
                        } else if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
                            if (RemoteMicphotoServer.this.bubugaoImage != null) {
                                bytesFromFile = BitmapUtil.bitmapToBytes(RemoteMicphotoServer.this.bubugaoImage);
                            } else {
                                bytesFromFile = bArr;
                            }
                        } else {
                            bytesFromFile = (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) ? RemoteMicphotoServer.this.captureScreen() : hardwareProperties.native_screencap();
                        }
                        if (bytesFromFile != null) {
                            if (RemoteMicphotoServer.this.bitmapWidth == RemoteMicphotoServer.this.getScreenWidth()) {
                                bArrMatrixScaleBitmap = bytesFromFile;
                            } else {
                                bArrMatrixScaleBitmap = matrixScaleBitmap(bytesFromFile);
                            }
                            Log.d("RemoteMic", "socket status is " + this.socket.isClosed());
                            RemoteMicphotoServer.this.sendImageDesc(outputStream, bArrMatrixScaleBitmap);
                            outputStream.write(bArrMatrixScaleBitmap);
                            outputStream.flush();
                            bArr = bytesFromFile;
                        } else {
                            Log.d("RemoteMic", "data null");
                            RemoteMicphotoServer.this.restart();
                            return;
                        }
                    }
                    i = 23;
                    i2 = 11;
                    i3 = 22;
                }
            } catch (Exception e) {
                e.printStackTrace();
                Log.d("RemoteMic", "Client exception");
                RemoteMicphotoServer.this.restart();
            }
        }

        private byte[] matrixScaleBitmap(byte[] bArr) {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            if (bitmapDecodeByteArray == null) {
                return null;
            }
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            float f = RemoteMicphotoServer.this.bitmapWidth / width;
            Matrix matrix = new Matrix();
            matrix.postScale(f, f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.recycle();
            }
            if (bitmapCreateBitmap != null) {
                bitmapCreateBitmap.recycle();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public void close() {
            try {
                RemoteMicphotoServer.this.release();
                this.socket.shutdownOutput();
                this.socket.shutdownInput();
                this.socket.close();
            } catch (IOException unused) {
            }
            RemoteMicphotoServer.this.clients.remove(this.ip);
        }
    }

    private void getProperInfoFromServer(Socket socket) {
        Log.d("RemoteMic", "getProperInfoFromServer receive msg");
        byte[] bArr = new byte[20];
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = socket.getInputStream();
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        String[] strArrSplit = new String(bArr, 0, i).split("@");
                        if (Integer.parseInt(strArrSplit[0]) > getScreenWidth()) {
                            this.bitmapWidth = getScreenWidth();
                        } else {
                            this.bitmapWidth = Integer.parseInt(strArrSplit[0]);
                        }
                        this.time = Integer.parseInt(strArrSplit[1]);
                        Log.d("RemoteMic", "receive width = " + this.bitmapWidth + ", time = " + this.time);
                        beginSendScreenToClient(socket);
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    this.bitmapWidth = getScreenWidth();
                    this.time = 0;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    private void beginSendScreenToClient(Socket socket) {
        Log.d("RemoteMic", "getProperInfo beginSendScreenToClient");
        String hostAddress = socket.getInetAddress().getHostAddress();
        if (this.clients.containsKey(hostAddress)) {
            this.clients.get(hostAddress).close();
            this.clients.remove(hostAddress);
        }
        this.startScreenCap = true;
        Client client = new Client(socket, hostAddress);
        new Thread(client).start();
        this.clients.put(hostAddress, client);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getScreenWidth() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        this.width = i;
        return i;
    }

    private void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mFilter.addAction(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mFilter.addAction(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        registerReceiver(this.mReceiver, this.mFilter);
    }

    private void endBroadcast() {
        try {
            Log.d("johnson", "#####endBroadcast");
            unregisterReceiver(this.mReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Bitmap getBubugaoCapImage(Uri uri, Context context) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        InputStream inputStream = null;
        try {
            if (uri == null) {
                return null;
            }
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        return bitmapDecodeStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                inputStreamOpenInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        Log.d("johnson", "###################release");
        int i = 0;
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 34) {
            if (MoHenApplication.moHenSelf.isControlHand()) {
                try {
                    File[] fileArrListFiles = new File(Environment.getExternalStorageDirectory().toString() + "/Android/data").listFiles();
                    while (i < fileArrListFiles.length) {
                        if (fileArrListFiles[i].isFile() && fileArrListFiles[i].getName().endsWith(PracticeHelper.FORMAT_ANSWER_INPUT)) {
                            Log.d("johnson", "delete file " + fileArrListFiles[i].getName());
                            fileArrListFiles[i].delete();
                        }
                        i++;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            try {
                File[] fileArrListFiles2 = new File(HuaWeiC5ScreenCapUtil.CAP_VALUE).listFiles();
                while (i < fileArrListFiles2.length) {
                    fileArrListFiles2[i].delete();
                    i++;
                }
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (DevicesModel.getDeviceStyle() == 40) {
            try {
                File[] fileArrListFiles3 = new File(HuaWeiC5ScreenCapUtil.CAP_VALUE_C5E).listFiles();
                while (i < fileArrListFiles3.length) {
                    if (fileArrListFiles3[i].getName().endsWith(PracticeHelper.FORMAT_ANSWER_INPUT) && fileArrListFiles3[i].getName().startsWith("Screenhot")) {
                        fileArrListFiles3[i].delete();
                    }
                    i++;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public String getCapScreenPath() {
        return this.capScreenPath;
    }

    public void setCapScreenPath(String str) {
        this.capScreenPath = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restart() {
        Log.d("RemoteMic", "will restart");
        try {
            Socket socket = this.socket;
            if (socket != null) {
                if (!socket.isInputShutdown()) {
                    this.socket.shutdownInput();
                }
                if (!this.socket.isOutputShutdown()) {
                    this.socket.shutdownOutput();
                }
                this.socket.close();
            }
            this.isListenRomoteServer = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] captureScreen() {
        try {
            Log.d("RemoteMic", "RemoteMicphotoServer captureScreen");
            boolean z = true;
            Bundle bundleExecuteMohenApi = M10Utils.executeMohenApi(this, "getScreencap", true);
            if (bundleExecuteMohenApi == null || !bundleExecuteMohenApi.getBoolean("result", false)) {
                z = false;
            }
            Log.i("RemoteMic", "操作结果: " + z);
            if (!z) {
                return null;
            }
            String string = bundleExecuteMohenApi.getString("data_base64");
            Log.i("RemoteMic", "Screenshot data: " + string.length());
            return Base64.getDecoder().decode(string);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteHangCache() {
        try {
            File[] fileArrListFiles = new File(Environment.getExternalStorageDirectory().toString() + "/Android/data").listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile() && fileArrListFiles[i].getName().endsWith(PracticeHelper.FORMAT_ANSWER_INPUT)) {
                    Log.d("johnson", "delete file " + fileArrListFiles[i].getName());
                    fileArrListFiles[i].delete();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
