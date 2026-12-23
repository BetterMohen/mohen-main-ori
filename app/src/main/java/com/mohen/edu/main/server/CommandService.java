package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcelable;
import android.util.Log;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.ActiveClass;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.wifisettings.app.AppContants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CommandService extends Service {
    public static final String BROADCASTRECEIVER = "com.mohen.lshq.commandreceiver";
    public static final String BROADCAST_NEW_SEND_ANSWER = "com.mohen.edu.command.practice";
    public static final String BROADCAST_RECEIVE_DATA = "com.mohen.lshq.commandreceiver.receive";
    public static final String HOMEWORK_BROADCAST = "com.mohen.edu.new.news.homework";
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    private Intent broadIntent;
    private List<ActiveClass> classList;
    private List<byte[]> dataList;
    private ActionCollection mAction;
    private DbManager mManager;
    private Notification notifi;
    private NotificationManager notificationManager;
    private PendingIntent pendingIntent;
    private TcpSocket socket;
    private UserInfo user;
    private State state = State.IDLE;
    private boolean isRunn = true;
    private boolean isExit = true;
    private UdpSocket udp = null;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.CommandService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Parcelable parcelableExtra;
            String action = intent.getAction();
            if (action.equals(CommandService.BROADCAST_RECEIVE_DATA)) {
                CommandService.this.addDataToTcpSendQueue(intent.getByteArrayExtra("datas"));
                return;
            }
            if (action.equals(CommandService.BROADCAST_NEW_SEND_ANSWER)) {
                CommandService.this.socket.sendDataJson(intent.getStringExtra("data"));
                return;
            }
            if (action.equals(CommandService.HOMEWORK_BROADCAST) || action.toString().equals("android.net.wifi.WIFI_STATE_CHANGED") || !action.toString().equals("android.net.wifi.STATE_CHANGE") || (parcelableExtra = intent.getParcelableExtra("networkInfo")) == null) {
                return;
            }
            if (((NetworkInfo) parcelableExtra).getState() == NetworkInfo.State.CONNECTED) {
                CommandService.this.handler.sendEmptyMessage(100);
            }
        }
    };
    private Handler handler = new Handler() { // from class: com.mohen.edu.main.server.CommandService.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (MoHenApplication.moHenSelf.isUserExit()) {
                return;
            }
            switch (AnonymousClass4.$SwitchMap$com$mohen$edu$main$server$CommandService$State[CommandService.this.state.ordinal()]) {
                case 1:
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText("正在查找教师机...").setSmallIcon(R.drawable.icon_connect).build();
                    break;
                case 2:
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText("找到教师机").setSmallIcon(R.drawable.icon_connect).build();
                    CommandService.this.detectedTeacherPC();
                    break;
                case 3:
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText("开始连接").setSmallIcon(R.drawable.icon_connect).build();
                    break;
                case 4:
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText(AppContants.WIFI_STATE_ON_CONNECTING).setSmallIcon(R.drawable.icon_connect).build();
                    break;
                case 5:
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText(AppContants.WIFI_STATE_CONNECT).setSmallIcon(R.drawable.icon_connect).build();
                    break;
                case 6:
                    if (CommandService.this.socket != null) {
                        CommandService.this.socket.onDestory();
                        CommandService.this.socket = null;
                    }
                    CommandService.this.onPause();
                    CommandService.this.notifi = new Notification.Builder(CommandService.this).setContentTitle("教学模式").setContentText(AppContants.WIFI_STATE_UNCONNECT).setSmallIcon(R.drawable.icon_connect).build();
                    break;
            }
            if (message.what != 100 || MoHenApplication.moHenSelf.isConnected()) {
                return;
            }
            CommandService.this.detecteServer();
        }
    };

    private enum State {
        IDLE,
        CONNECTING,
        CONNECTED,
        REFUSE,
        DETECTING,
        DETECTED,
        DETECTEDERROR
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("johnson", "commandService onCreate");
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
        this.isRunn = true;
        this.isExit = true;
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        cursorQuery.moveToFirst();
        this.user = new UserInfo(cursorQuery);
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.icon_connect);
        this.notifi = builder.getNotification();
        this.pendingIntent = PendingIntent.getActivity(this, 0, new Intent(), 134217728);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(BROADCAST_RECEIVE_DATA);
        intentFilter.addAction(HOMEWORK_BROADCAST);
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        registerReceiver(this.receiver, intentFilter);
        this.mManager = DbManager.getInstance(this);
        this.mAction = ActionCollection.getInstance();
        this.classList = this.mManager.parserMyActiveClass(this, this.user.getUserKey());
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCommand(byte[] bArr) {
        if (this.broadIntent == null) {
            this.broadIntent = new Intent(BROADCASTRECEIVER);
        }
        this.broadIntent.putExtra("command", bArr);
        sendBroadcast(this.broadIntent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 1;
        }
        if (this.user == null) {
            stopSelf();
        }
        Log.d("johnson", "commandService onStartCommand");
        detecteServer();
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detecteServer() {
        Log.d("johnson", "detectServer");
        notifiState(State.DETECTING);
        UserInfo userInfo = this.user;
        if (userInfo != null) {
            this.mManager.updateUserConnectInfo(this, userInfo.getUserKey(), 0, "");
            this.mManager.updateUserCourseAndKnowledgeId(this, this.user.getUserKey(), "", "");
        }
        Configure.setTeacherControl(true);
        MoHenApplication.moHenSelf.setConnected(false);
        MoHenApplication.moHenSelf.setTeacherId("");
        SysInfo.saveSysInfo(this, MoHenApplication.moHenSelf.getTeacherId());
        new SubmitSysInfo(this).submit();
        sendBroadcast(new Intent(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE));
        try {
            if (getConnectActiveClass(this.user.getUserClassId()) != null) {
                MoHenApplication.moHenSelf.setmCurActiveClass(getConnectActiveClass(this.user.getUserClassId()));
                sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        new Thread(new Runnable() { // from class: com.mohen.edu.main.server.CommandService.1
            @Override // java.lang.Runnable
            public void run() {
                Log.d("johnson", "connect thread start");
                try {
                    CommandService.this.udp = new UdpSocket(null, Configure.PORT.DETECT_PORT, 1);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                Log.d("johnson", "while start");
                while (CommandService.this.isExit) {
                    try {
                        SocketReceiver data = CommandService.this.udp.readData();
                        if (data != null) {
                            try {
                                if (CommandService.this.isExit) {
                                    Log.d("johnson", "get receive object");
                                    if (CommandService.this.decodeDetectData((DatagramPacket) data.getReceiveObject())) {
                                        Log.d("johnson", "state detected");
                                        CommandService.this.notifiState(State.DETECTED);
                                        CommandService.this.udp.onDestory();
                                        return;
                                    }
                                    continue;
                                } else {
                                    continue;
                                }
                            } catch (Exception e3) {
                                Log.d("johnson", "exception one");
                                e3.printStackTrace();
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean decodeDetectData(DatagramPacket datagramPacket) {
        byte[] data = datagramPacket.getData();
        if (data == null) {
            return false;
        }
        boolean z = data[0] == 0;
        int iBytesToInt = ByteUtil.bytesToInt(data, 1);
        try {
            String str = new String(data, 5, iBytesToInt, "utf8");
            Log.d("johnson", "teacher send classId is " + str + ", my class id is " + this.user.getUserClassId());
            if (StringUtil.isNull(str) || !isClassIdBelongList(str)) {
                return false;
            }
            int iBytesToInt2 = ByteUtil.bytesToInt(data, iBytesToInt + 5);
            int i = iBytesToInt + 9;
            String str2 = new String(data, i, iBytesToInt2, "utf8");
            Log.d("johnson", "remote addr is " + str2);
            int iBytesToInt3 = ByteUtil.bytesToInt(data, i + iBytesToInt2);
            int i2 = iBytesToInt + 13 + iBytesToInt2;
            Configure.COURSE = new String(data, i2, iBytesToInt3, "utf8");
            Configure.DEBUG_IP = datagramPacket.getAddress().getHostAddress();
            Log.d("johnson", "debug ip is " + Configure.DEBUG_IP);
            MoHenApplication.moHenSelf.setTeacherIp(Configure.DEBUG_IP);
            String courseId = setCourseId(Configure.COURSE);
            int i3 = i2 + iBytesToInt3;
            String str3 = new String(data, i3, 24, "utf8");
            this.mAction.setCurKnowledgeId(str3);
            String str4 = new String(data, i3 + 24, 24, "utf-8");
            Log.d("johnson", "teacherID is " + str4);
            MoHenApplication.moHenSelf.setTeacherId(str4);
            this.mManager.updateUserCourseAndKnowledgeId(this, this.user.getUserKey(), courseId, str3);
            sendIpToClient(z, str2);
            if (getConnectActiveClass(str) != null) {
                MoHenApplication.moHenSelf.setmCurActiveClass(getConnectActiveClass(str));
                sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO));
            }
            return true;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private void sendIpToClient(boolean z, String str) {
        Log.d("johnson", "sendIpToClient isUdp is " + z + ", remoteAddress is " + str);
        try {
            byte[] bytes = str.getBytes("utf8");
            byte[] bytes2 = Configure.DEBUG_IP.getBytes("utf8");
            byte[] bArr = new byte[bytes2.length + 5 + 1 + 4 + bytes.length];
            byte[] bArrIntToByte = ByteUtil.intToByte(bytes2.length);
            byte[] bArrIntToByte2 = ByteUtil.intToByte(bytes.length);
            bArr[0] = 126;
            int i = 0;
            while (i < 4) {
                int i2 = i + 1;
                bArr[i2] = bArrIntToByte[i];
                i = i2;
            }
            for (int i3 = 0; i3 < bytes2.length; i3++) {
                bArr[i3 + 5] = bytes2[i3];
            }
            bArr[bytes2.length + 5] = (byte) (z ? 0 : 1);
            for (int i4 = 0; i4 < 4; i4++) {
                bArr[bytes2.length + 5 + 1 + i4] = bArrIntToByte2[i4];
            }
            for (int i5 = 0; i5 < bytes.length; i5++) {
                bArr[bytes2.length + 5 + 1 + 4 + i5] = bytes[i5];
            }
            sendCommand(bArr);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifiTryConnect() {
        notifiState(State.REFUSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detectedTeacherPC() {
        notifiState(State.IDLE);
        schudle();
        sendSelfInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDataToTcpSendQueue(byte[] bArr) {
        TcpSocket tcpSocket;
        if (bArr == null || bArr.length <= 0 || (tcpSocket = this.socket) == null) {
            return;
        }
        try {
            tcpSocket.addDataToTCPSendDataQueue(bArr);
        } catch (SocketException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void sendSelfInfo() {
        try {
            byte[] bytes = this.user.getUserNumber().getBytes("utf8");
            byte[] bArr = new byte[bytes.length + 1];
            int i = 0;
            bArr[0] = 6;
            while (i < bytes.length) {
                int i2 = i + 1;
                bArr[i2] = bytes[i];
                i = i2;
            }
            addDataToTcpSendQueue(bArr);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifiState(State state) {
        if (this.state == state) {
            return;
        }
        this.state = state;
        this.handler.sendEmptyMessage(0);
    }

    private void schudle() {
        notifiState(State.CONNECTING);
        try {
            this.socket = new TcpSocket(Configure.DEBUG_IP, Configure.PORT.CONNETC_PORT);
            this.isRunn = true;
            new Thread(new ReceiveThread()).start();
            new Thread(new ConnectThread()).start();
            notifiState(State.CONNECTED);
            MoHenApplication.moHenSelf.setConnected(true);
            FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " connect to teacher\n");
            SysInfo.saveSysInfo(this, MoHenApplication.moHenSelf.getTeacherId());
            new SubmitSysInfo(this).submit();
            Configure.setTeacherControl(true);
            this.mManager.updateUserConnectInfo(this, this.user.getUserKey(), 1, Configure.DEBUG_IP);
            MoHenApplication.askSoftwareIsApply(this);
            sendBroadcast(new Intent(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE));
        } catch (Exception unused) {
            notifiState(State.REFUSE);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        TcpSocket tcpSocket = this.socket;
        if (tcpSocket != null) {
            tcpSocket.onDestory();
        }
        Log.d("johnson", "commandService onStartCommand");
        this.isRunn = false;
        this.isExit = false;
        stopForeground(true);
        try {
            unregisterReceiver(this.receiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.server.CommandService$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$server$CommandService$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$com$mohen$edu$main$server$CommandService$State = iArr;
            try {
                iArr[State.DETECTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$server$CommandService$State[State.DETECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$server$CommandService$State[State.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$server$CommandService$State[State.CONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$server$CommandService$State[State.CONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$server$CommandService$State[State.REFUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPause() {
        Configure.DEBUG_IP = null;
        this.isRunn = false;
        sendCommand(new byte[]{125});
        detecteServer();
    }

    private class ReceiveThread implements Runnable {
        private ReceiveThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (CommandService.this.isRunn) {
                try {
                    if (CommandService.this.socket == null) {
                        throw new SocketException("");
                    }
                    CommandService commandService = CommandService.this;
                    commandService.dataList = commandService.socket.decodeData();
                    if (CommandService.this.dataList != null && CommandService.this.dataList.size() > 0) {
                        for (int i = 0; i < CommandService.this.dataList.size(); i++) {
                            CommandService commandService2 = CommandService.this;
                            commandService2.sendCommand((byte[]) commandService2.dataList.get(i));
                        }
                    }
                } catch (SocketException unused) {
                    Logger.debug("reconnect 1");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                } catch (IOException e) {
                    e.printStackTrace();
                    Logger.debug("reconnect 2");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                } catch (Exception unused2) {
                    Logger.debug("reconnect 3");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                }
            }
        }
    }

    private class ConnectThread implements Runnable {
        private ConnectThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] bArrIntToByte = ByteUtil.intToByte(254);
            Logger.debug("connect thread " + CommandService.this.isRunn);
            while (CommandService.this.isRunn) {
                try {
                    if (CommandService.this.socket != null) {
                        CommandService.this.socket.sendData(bArrIntToByte);
                        Thread.sleep(3000L);
                    }
                } catch (SocketException unused) {
                    Logger.debug("reconnect 5");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                } catch (IOException e) {
                    e.printStackTrace();
                    Logger.debug("reconnect 4");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                } catch (InterruptedException unused2) {
                    Logger.debug("reconnect 3");
                    Thread.interrupted();
                    CommandService.this.notifiTryConnect();
                }
            }
        }
    }

    private String setCourseId(String str) {
        List<NewCourse> courseList = this.mManager.getCourseList(this);
        String id = "";
        for (int i = 0; i < courseList.size(); i++) {
            if (str.equals(courseList.get(i).getName())) {
                id = courseList.get(i).getId();
                this.mAction.setCurCourseId(courseList.get(i).getId());
            }
        }
        return id;
    }

    private boolean isClassIdBelongList(String str) {
        List<ActiveClass> list = this.classList;
        if (list != null && list.size() != 0) {
            for (int i = 0; i < this.classList.size(); i++) {
                if (str.equalsIgnoreCase(this.classList.get(i).getClassId())) {
                    return true;
                }
            }
        }
        return false;
    }

    private ActiveClass getConnectActiveClass(String str) {
        List<ActiveClass> list = this.classList;
        if (list != null && list.size() != 0) {
            for (int i = 0; i < this.classList.size(); i++) {
                if (str.equalsIgnoreCase(this.classList.get(i).getClassId())) {
                    return this.classList.get(i);
                }
            }
        }
        return null;
    }
}
