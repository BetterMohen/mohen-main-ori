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
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class ReceiveDataService extends Service {
    private SendDataCallback mCallback;
    private InetAddress mInetAddress;
    private UdpSender mSender;
    private MulticastSocket multicastSocket;
    private DatagramPacket packet;
    private Thread receiveThread;
    private String ip = "239.0.0.111";
    private int port = 5888;
    private String SERVER_IP = null;
    private int REPARE_PORT = 5888 + 3;
    private byte[] buffer = new byte[Configure.UDP_RECEIVE_BUFFER];
    private boolean keepReceive = true;
    private List<ReceiveDataBean> receives = new ArrayList();
    private MyBinder myBinder = new MyBinder();
    private long LastSSRC = 0;
    private int MaxBufferCount = 100;
    private List<ReceiveDataBean> bufferlist = new ArrayList();
    private int reset = 0;
    private ReceiveDataBean lastPack = null;

    public interface SendDataCallback {
        void getRepareSequence(int i);

        void sendData(ReceiveDataBean receiveDataBean);
    }

    public class MyBinder extends Binder {
        public MyBinder() {
        }

        public ReceiveDataService getService() {
            return ReceiveDataService.this;
        }
    }

    public void setSendDataCallback(SendDataCallback sendDataCallback) {
        this.mCallback = sendDataCallback;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.myBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("johnson", "service onCreate");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    private void init() {
        Log.d("johnson", "service init");
        try {
            this.bufferlist.clear();
            for (int i = 0; i < this.MaxBufferCount; i++) {
                this.bufferlist.add(null);
            }
            byte[] bArr = this.buffer;
            this.packet = new DatagramPacket(bArr, 0, bArr.length);
            this.multicastSocket = new MulticastSocket(this.port);
            this.mInetAddress = InetAddress.getByName(this.ip);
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
        Thread thread = new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.ReceiveDataService.1
            @Override // java.lang.Runnable
            public void run() {
                while (ReceiveDataService.this.keepReceive) {
                    try {
                        ReceiveDataService.this.multicastSocket.receive(ReceiveDataService.this.packet);
                        int length = ReceiveDataService.this.packet.getLength();
                        byte[] bArr = new byte[length];
                        System.arraycopy(ReceiveDataService.this.packet.getData(), 0, bArr, 0, length);
                        if (ReceiveDataService.this.SERVER_IP == null) {
                            ReceiveDataService receiveDataService = ReceiveDataService.this;
                            receiveDataService.SERVER_IP = receiveDataService.packet.getAddress().getHostAddress().toString();
                            ReceiveDataService.this.mSender = new UdpSender(ReceiveDataService.this.SERVER_IP, ReceiveDataService.this.REPARE_PORT);
                            ReceiveDataService.this.mSender.init();
                        }
                        if ((bArr[0] & UByte.MAX_VALUE) != 169) {
                            int iReadUInt16 = DataUtils.ReadUInt16(bArr[2], bArr[3]);
                            Log.d("johnson", "will receive data " + iReadUInt16);
                            ReceiveDataBean receiveDataBean = new ReceiveDataBean(iReadUInt16, DataUtils.ReadUInt32(ReceiveDataService.this.buffer[8], ReceiveDataService.this.buffer[9], ReceiveDataService.this.buffer[10], ReceiveDataService.this.buffer[11]), bArr, ReceiveDataService.this.packet.getAddress().getHostAddress().toString(), System.currentTimeMillis(), 0, 0, true);
                            ReceiveDataBean receiveDataBean2 = (ReceiveDataBean) ReceiveDataService.this.bufferlist.get(receiveDataBean.getSequence() % ReceiveDataService.this.MaxBufferCount);
                            if (receiveDataBean2 == null || receiveDataBean2.getSequence() != receiveDataBean.getSequence()) {
                                if (ReceiveDataService.this.lastPack != null) {
                                    int sequence = receiveDataBean.getSequence();
                                    if (receiveDataBean.getSequence() < ReceiveDataService.this.lastPack.getSequence()) {
                                        sequence += 65536;
                                    }
                                    int sequence2 = (sequence - ReceiveDataService.this.lastPack.getSequence()) - 1;
                                    if (sequence2 < 20 && sequence2 > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (int i = 0; i < sequence2; i++) {
                                            int sequence3 = ((ReceiveDataService.this.lastPack.getSequence() + i) + 1) % 65536;
                                            arrayList.add(sequence3 + "");
                                            ReceiveDataService.this.checkBuffer(new ReceiveDataBean(sequence3, 0L, null, "", System.currentTimeMillis(), 0, 0, false));
                                        }
                                        arrayList.add(LatexConstant.Colon + ReceiveDataService.this.port);
                                        byte[] bytes = JsonUtil.transferStringJson(arrayList).getBytes();
                                        if (ReceiveDataService.this.mSender != null) {
                                            ReceiveDataService.this.mSender.sendData(bytes, bytes.length);
                                        }
                                    }
                                }
                                ReceiveDataService.this.checkBuffer(receiveDataBean);
                                ReceiveDataService.this.lastPack = receiveDataBean;
                                if (ReceiveDataService.this.packet != null) {
                                    ReceiveDataService.this.packet.setLength(ReceiveDataService.this.buffer.length);
                                }
                            } else {
                                ReceiveDataService.this.bufferlist.set(receiveDataBean.getSequence() % ReceiveDataService.this.MaxBufferCount, receiveDataBean);
                                Log.d("johnson", "repare packet sequence is " + receiveDataBean.getSequence());
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
            }
        });
        this.receiveThread = thread;
        thread.setPriority(10);
        this.receiveThread.start();
    }

    private synchronized void parserData(byte[] bArr, String str) {
        byte b = bArr[0];
        Boolean.parseBoolean(((b >> 5) & 1) + "");
        Boolean.parseBoolean(((b >> 4) & 1) + "");
        Boolean.parseBoolean(((bArr[1] >> 7) & 1) + "");
        DataUtils.ReadUInt16(bArr[2], bArr[3]);
        byte[] bArr2 = this.buffer;
        DataUtils.ReadUInt32(bArr2[8], bArr2[9], bArr2[10], bArr2[11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBuffer(ReceiveDataBean receiveDataBean) {
        ReceiveDataBean receiveDataBean2 = this.bufferlist.get(receiveDataBean.getSequence() % this.MaxBufferCount);
        if (receiveDataBean2 != null) {
            Log.d("johnson", "checkbuffer sequence is " + receiveDataBean2.getSequence());
        }
        if (receiveDataBean2 != null && receiveDataBean2.getData() != null && this.mCallback != null) {
            Log.d("johnson", "send data to play " + receiveDataBean2.getSequence());
            this.mCallback.sendData(receiveDataBean2);
        }
        this.bufferlist.set(receiveDataBean.getSequence() % this.MaxBufferCount, receiveDataBean);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.keepReceive = false;
        MulticastSocket multicastSocket = this.multicastSocket;
        if (multicastSocket != null) {
            multicastSocket.close();
        }
    }
}
