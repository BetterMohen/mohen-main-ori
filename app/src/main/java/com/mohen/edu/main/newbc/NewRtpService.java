package com.mohen.edu.main.newbc;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.mohen.edu.main.core.Configure;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NewRtpService extends Service {
    public static final String TAG = "johnson";
    private SendDataCallback mCallback;
    private InetAddress mInetAddress;
    private UdpReceiver mUdpReceiver;
    private UdpSender mUdpSender;
    private MulticastSocket multicastSocket;
    private DatagramPacket packet;
    private Thread receiveThread;
    private String BROADCAST_IP = "239.0.0.111";
    private int PORT = 5888;
    private String UDP_IP = "192.168.60.149";
    private int UDP_PORT = 6000;
    private MyBinder myBinder = new MyBinder();
    private byte[] buffer = new byte[Configure.UDP_RECEIVE_BUFFER];
    private boolean keepReceive = true;
    private boolean sendThread = true;
    private List<ReceiveDataBean> dataList = new ArrayList();
    private List<ReceiveDataBean> lostSeq = new ArrayList();
    private int receiveNumber = 0;
    private int missNumber = 0;
    private int repairNumber = 0;
    private ReceiveDataBean lastPack = null;

    public interface SendDataCallback {
        void getMissData(ReceiveDataBean receiveDataBean);

        void getPlayData(ReceiveDataBean receiveDataBean);

        void getUdpBroadcastData(ReceiveDataBean receiveDataBean, boolean z);

        void getUdpRepairData(ReceiveDataBean receiveDataBean);

        void updateData(int i, int i2, int i3);
    }

    static /* synthetic */ int access$1008(NewRtpService newRtpService) {
        int i = newRtpService.missNumber;
        newRtpService.missNumber = i + 1;
        return i;
    }

    static /* synthetic */ int access$208(NewRtpService newRtpService) {
        int i = newRtpService.repairNumber;
        newRtpService.repairNumber = i + 1;
        return i;
    }

    static /* synthetic */ int access$808(NewRtpService newRtpService) {
        int i = newRtpService.receiveNumber;
        newRtpService.receiveNumber = i + 1;
        return i;
    }

    public class MyBinder extends Binder {
        public MyBinder() {
        }

        public NewRtpService getService() {
            return NewRtpService.this;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra("data"));
            this.BROADCAST_IP = jSONObject.getString(NewInitActivity.KEY_BROADCAST_IP);
            this.PORT = jSONObject.getInt(NewInitActivity.KEY_PORT);
            this.UDP_IP = jSONObject.getString(NewInitActivity.KEY_UDP_IP);
            this.UDP_PORT = jSONObject.getInt(NewInitActivity.KEY_UDP_PORT);
            UdpReceiver udpReceiver = new UdpReceiver(this.UDP_PORT - 3);
            this.mUdpReceiver = udpReceiver;
            udpReceiver.setReceiverCallback(new UdpReceiver.ReceiverCallback() { // from class: com.mohen.edu.main.newbc.NewRtpService.1
                @Override // com.mohen.edu.main.newbc.UdpReceiver.ReceiverCallback
                public void receive(byte[] bArr, String str) {
                    try {
                        int iReadUInt16 = DataUtils.ReadUInt16(bArr[2], bArr[3]);
                        Log.d("johnson", "lost udp receive repair " + iReadUInt16);
                        ReceiveDataBean receiveDataBean = new ReceiveDataBean(iReadUInt16, DataUtils.ReadUInt32(bArr[8], bArr[9], bArr[10], bArr[11]), bArr, str, System.currentTimeMillis(), 0, 1, true);
                        int iIndexOf = NewRtpService.this.dataList.indexOf(receiveDataBean);
                        if (iIndexOf != -1) {
                            Log.d("johnson", "lost dataList repair set " + receiveDataBean.getSequence() + " valid");
                            if (((ReceiveDataBean) NewRtpService.this.dataList.get(iIndexOf)).getData() == null) {
                                NewRtpService.this.dataList.set(iIndexOf, receiveDataBean);
                                if (NewRtpService.this.mCallback != null) {
                                    NewRtpService.this.mCallback.getUdpRepairData(receiveDataBean);
                                }
                                NewRtpService.access$208(NewRtpService.this);
                            } else {
                                Log.d("johnson", "lost dataList " + iIndexOf + " not null");
                            }
                        } else {
                            Log.d("johnson", "lost data " + receiveDataBean.getSequence() + " is not exist");
                        }
                        Log.d("johnson", "lost seq will remove " + receiveDataBean.getSequence());
                        NewRtpService.this.lostSeq.remove(receiveDataBean);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            this.mUdpReceiver.init();
            UdpSender udpSender = new UdpSender(this.UDP_IP, this.UDP_PORT);
            this.mUdpSender = udpSender;
            udpSender.init();
            startSendThreadByPackageSize();
            init();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this.myBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    public void setSendDataCallback(SendDataCallback sendDataCallback) {
        this.mCallback = sendDataCallback;
    }

    private void init() {
        try {
            this.dataList.clear();
            byte[] bArr = this.buffer;
            this.packet = new DatagramPacket(bArr, 0, bArr.length);
            this.multicastSocket = new MulticastSocket(this.PORT);
            this.mInetAddress = InetAddress.getByName(this.BROADCAST_IP);
            Log.d("johnson", "broadcast ip " + this.BROADCAST_IP + ", port is " + this.PORT);
            this.multicastSocket.setBroadcast(true);
            this.multicastSocket.setReceiveBufferSize(1048576);
            this.multicastSocket.setSendBufferSize(1048576);
            this.multicastSocket.setTimeToLive(1);
            this.multicastSocket.setNetworkInterface(NetworkInterface.getByName("wlan0"));
            this.multicastSocket.joinGroup(this.mInetAddress);
            createReceiveThread();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createReceiveThread() {
        Thread thread = new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.NewRtpService.2
            @Override // java.lang.Runnable
            public void run() {
                while (NewRtpService.this.keepReceive) {
                    try {
                        NewRtpService.this.multicastSocket.receive(NewRtpService.this.packet);
                        int length = NewRtpService.this.packet.getLength();
                        byte[] bArr = new byte[length];
                        System.arraycopy(NewRtpService.this.packet.getData(), 0, bArr, 0, length);
                        int iReadUInt16 = DataUtils.ReadUInt16(bArr[2], bArr[3]);
                        Log.d("johnson", "broadcast receive data " + iReadUInt16);
                        ReceiveDataBean receiveDataBean = new ReceiveDataBean(iReadUInt16, DataUtils.ReadUInt32(NewRtpService.this.buffer[8], NewRtpService.this.buffer[9], NewRtpService.this.buffer[10], NewRtpService.this.buffer[11]), bArr, NewRtpService.this.packet.getAddress().getHostAddress().toString(), System.currentTimeMillis(), 0, 1, false);
                        NewRtpService.access$808(NewRtpService.this);
                        if (NewRtpService.this.mCallback != null) {
                            NewRtpService.this.mCallback.getUdpBroadcastData(receiveDataBean, true);
                        }
                        if (NewRtpService.this.lastPack != null) {
                            int sequence = receiveDataBean.getSequence() - NewRtpService.this.lastPack.getSequence();
                            if (sequence > 500) {
                                NewRtpService.this.lastPack = receiveDataBean;
                            } else if (sequence == 1) {
                                Log.d("johnson", "dataList add 2 " + receiveDataBean.getSequence() + " valid");
                                NewRtpService.this.dataList.add(receiveDataBean);
                                NewRtpService.this.lastPack = receiveDataBean;
                            } else if (sequence >= 0) {
                                int i = 0;
                                while (i < sequence - 1) {
                                    i++;
                                    int sequence2 = NewRtpService.this.lastPack.getSequence() + i;
                                    if (sequence2 <= 65535) {
                                        ReceiveDataBean receiveDataBean2 = new ReceiveDataBean(sequence2, 0L, null, NewRtpService.this.packet.getAddress().getHostAddress().toString(), System.currentTimeMillis(), 0, 0, true);
                                        if (NewRtpService.this.mCallback != null) {
                                            NewRtpService.this.mCallback.getUdpBroadcastData(receiveDataBean2, false);
                                            NewRtpService.this.mCallback.getMissData(receiveDataBean2);
                                        }
                                        Log.d("johnson", "dataList add 4 " + receiveDataBean.getSequence() + " invalid");
                                        NewRtpService.this.dataList.add(receiveDataBean2);
                                        NewRtpService.this.lostSeq.add(receiveDataBean2);
                                        NewRtpService.access$1008(NewRtpService.this);
                                    }
                                }
                                int size = NewRtpService.this.lostSeq.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    if (((ReceiveDataBean) NewRtpService.this.lostSeq.get(i2)).getFixCount() >= 3) {
                                        NewRtpService.this.lostSeq.remove(i2);
                                        break;
                                    }
                                }
                                int size2 = NewRtpService.this.lostSeq.size();
                                StringBuilder sb = new StringBuilder();
                                StringBuilder sb2 = new StringBuilder();
                                for (int i3 = 0; i3 < size2; i3++) {
                                    int fixCount = ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getFixCount();
                                    if (fixCount < 3) {
                                        if (i3 == size2 - 1) {
                                            sb.append("@" + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getSequence());
                                            sb2.append("@" + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getSequence() + LatexConstant.Colon + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getFixCount());
                                        } else {
                                            sb.append("@" + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getSequence() + LatexConstant.COMMA);
                                            sb2.append("@" + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getSequence() + ",:" + ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).getFixCount());
                                        }
                                        ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).setFixCount(fixCount + 1);
                                    } else {
                                        ((ReceiveDataBean) NewRtpService.this.lostSeq.get(i3)).setFixCount(fixCount + 1);
                                    }
                                }
                                Log.d("johnson", "send lost info:" + sb2.toString());
                                byte[] bytes = sb.toString().getBytes();
                                if (NewRtpService.this.mUdpSender != null) {
                                    NewRtpService.this.mUdpSender.sendData(bytes, bytes.length);
                                }
                                Log.d("johnson", "dataList add 5 " + receiveDataBean.getSequence() + " valid");
                                NewRtpService.this.dataList.add(receiveDataBean);
                                NewRtpService.this.lastPack = receiveDataBean;
                            } else {
                                Log.d("johnson", "dataList add 3 " + receiveDataBean.getSequence() + " valid");
                                NewRtpService.this.dataList.add(receiveDataBean);
                                NewRtpService.this.lastPack = receiveDataBean;
                            }
                        } else {
                            Log.d("johnson", "dataList add 1 " + receiveDataBean.getSequence() + " valid");
                            NewRtpService.this.dataList.add(receiveDataBean);
                            NewRtpService.this.lastPack = receiveDataBean;
                        }
                        if (NewRtpService.this.mCallback != null) {
                            NewRtpService.this.mCallback.updateData(NewRtpService.this.receiveNumber, NewRtpService.this.missNumber, NewRtpService.this.repairNumber);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.d("johnson", "broadcast exception " + Log.getStackTraceString(new Throwable()));
                        return;
                    }
                }
            }
        });
        this.receiveThread = thread;
        thread.setPriority(10);
        this.receiveThread.start();
    }

    private void startSendThreadByPackageSize() {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.NewRtpService.3
            @Override // java.lang.Runnable
            public void run() {
                while (NewRtpService.this.sendThread) {
                    try {
                        if (NewRtpService.this.dataList.size() != 0) {
                            Log.d("johnson", "dataList 0 is " + NewRtpService.this.dataList.get(0));
                            if (NewRtpService.this.dataList.get(0) == null) {
                                Log.d("johnson", "dataList will remove " + NewRtpService.this.dataList.get(0));
                                NewRtpService.this.dataList.remove(0);
                            } else if (((ReceiveDataBean) NewRtpService.this.dataList.get(0)).getData() == null) {
                                if (NewRtpService.this.dataList.size() > 200) {
                                    Log.d("johnson", "exceed 200 forbid " + ((ReceiveDataBean) NewRtpService.this.dataList.get(0)).getSequence());
                                    Log.d("johnson", "dataList will remove " + ((ReceiveDataBean) NewRtpService.this.dataList.get(0)).getSequence());
                                    NewRtpService.this.dataList.remove(0);
                                }
                            } else if (NewRtpService.this.mCallback != null) {
                                NewRtpService.this.mCallback.getPlayData((ReceiveDataBean) NewRtpService.this.dataList.get(0));
                                Log.d("johnson", "dataList will remove " + ((ReceiveDataBean) NewRtpService.this.dataList.get(0)).getSequence());
                                NewRtpService.this.dataList.remove(0);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
            }
        }).start();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        try {
            this.keepReceive = false;
            MulticastSocket multicastSocket = this.multicastSocket;
            if (multicastSocket != null) {
                multicastSocket.close();
            }
            this.sendThread = false;
            UdpSender udpSender = this.mUdpSender;
            if (udpSender != null) {
                udpSender.stop();
            }
            UdpReceiver udpReceiver = this.mUdpReceiver;
            if (udpReceiver != null) {
                udpReceiver.stop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
