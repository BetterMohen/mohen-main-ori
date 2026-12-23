package com.mohen.edu.main.newbc;

import android.util.Log;
import com.mohen.edu.main.core.Configure;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastUdpSocket {
    private static List<BroadcastUdpSocket> instanceList = new ArrayList();
    DatagramPacket dp;
    private InetAddress inetAddress;
    private MulticastSocket multicastSocket;
    private ExecutorService pool;
    private DatagramSocket receiveSocket;
    private boolean start;
    private BroadcastUdpReceiver udpReceiver;
    private int imageBufferLength = 3;
    private int bufferHead = 0;
    private int curFrame = 0;
    private int port = 0;
    private int queueSize = 100;
    byte[] buf = new byte[Configure.UDP_RECEIVE_LENGTH];
    private boolean isStart = false;
    private int FRAME_POS = 1;
    private int TYPE_POS = 5;
    private int X_POS = 6;
    private int Y_POS = 8;
    private int DATALGRAMCOUNT_POS = 14;
    private int DATAGRAMNUM_POS = 15;
    private int CURDATALENGHT_POS = 16;
    private boolean receiveKeyFrame = false;

    public BroadcastUdpSocket(String str, int i) throws IOException {
        this.multicastSocket = null;
        this.inetAddress = null;
        byte[] bArr = this.buf;
        this.dp = new DatagramPacket(bArr, 0, bArr.length);
        this.udpReceiver = null;
        this.udpReceiver = new BroadcastUdpReceiver(this.queueSize);
        this.start = true;
        this.multicastSocket = new MulticastSocket(i);
        this.inetAddress = InetAddress.getByName(str);
        Log.d("johnson", "BroadcastUdpSocket broadcast ip is " + str + ", port is " + i);
        this.multicastSocket.setBroadcast(true);
        this.multicastSocket.setReceiveBufferSize(Configure.UDP_RECEIVE_LENGTH);
        this.multicastSocket.setSendBufferSize(Configure.UDP_RECEIVE_LENGTH);
        this.multicastSocket.setTimeToLive(1);
        this.multicastSocket.joinGroup(this.inetAddress);
        start();
    }

    private void start() {
        Thread thread = new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.BroadcastUdpSocket.1
            @Override // java.lang.Runnable
            public void run() {
                while (BroadcastUdpSocket.this.start) {
                    try {
                        BroadcastUdpSocket.this.readData();
                    } catch (SocketException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readData() throws SocketException {
        DatagramPacket receiveObject;
        Log.d("johnson", "readData~");
        BroadcastSocketReceiver broadcastSocketReceiverPopReceiveable = this.udpReceiver.popReceiveable();
        if (broadcastSocketReceiverPopReceiveable == null) {
            receiveObject = this.dp;
        } else {
            receiveObject = broadcastSocketReceiverPopReceiveable.getReceiveObject();
        }
        try {
            this.multicastSocket.receive(receiveObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.d("johnson", "receiver is " + broadcastSocketReceiverPopReceiveable);
        if (broadcastSocketReceiverPopReceiveable == null) {
            return;
        }
        new DecodeDFI(receiveObject.getData(), broadcastSocketReceiverPopReceiveable).start();
    }

    class DecodeDFI extends Thread {
        private byte[] data;
        private BroadcastSocketReceiver receiver;

        public DecodeDFI(byte[] bArr, BroadcastSocketReceiver broadcastSocketReceiver) {
            this.data = bArr;
            this.receiver = broadcastSocketReceiver;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
        }
    }

    public void onDestory() {
        this.start = false;
        instanceList.remove(this);
        DatagramSocket datagramSocket = this.receiveSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.receiveSocket = null;
        }
    }
}
