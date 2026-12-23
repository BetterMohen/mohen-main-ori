package com.mohen.edu.main.newbc;

import android.util.Log;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class UdpReceiver {
    private byte[] buf = new byte[10240];
    private boolean flag = true;
    private String ip;
    private ReceiverCallback mCallback;
    private DatagramPacket mPacket;
    private DatagramSocket mSocket;
    private int port;

    public interface ReceiverCallback {
        void receive(byte[] bArr, String str);
    }

    public void setReceiverCallback(ReceiverCallback receiverCallback) {
        this.mCallback = receiverCallback;
    }

    public UdpReceiver(int i) {
        Log.d("johnson", "udp receive port is " + i);
        this.port = i;
    }

    public void init() {
        try {
            this.mSocket = new DatagramSocket(this.port);
            new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.UdpReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    UdpReceiver.this.startReceive();
                }
            }).start();
        } catch (SocketException e) {
            e.printStackTrace();
        }
    }

    public void startReceive() {
        while (this.flag) {
            try {
                byte[] bArr = this.buf;
                DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
                this.mPacket = datagramPacket;
                this.mSocket.receive(datagramPacket);
                Log.d("johnson", "udpReceiver receive repare package");
                if (this.mCallback != null) {
                    int length = this.mPacket.getLength();
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(this.mPacket.getData(), 0, bArr2, 0, length);
                    DataUtils.ReadUInt16(bArr2[2], bArr2[3]);
                    this.mCallback.receive(bArr2, this.mPacket.getAddress().getHostAddress().toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void stop() {
        this.flag = false;
        DatagramSocket datagramSocket = this.mSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
    }
}
