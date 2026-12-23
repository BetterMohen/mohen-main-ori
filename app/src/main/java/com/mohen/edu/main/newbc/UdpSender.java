package com.mohen.edu.main.newbc;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public class UdpSender {
    private String ip;
    private InetAddress mNetAddress;
    private DatagramPacket mPacket;
    private DatagramSocket mSocket;
    private int port;

    public UdpSender(String str, int i) {
        this.ip = str;
        this.port = i;
    }

    public void init() {
        try {
            this.mSocket = new DatagramSocket();
            this.mNetAddress = InetAddress.getByName(this.ip);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendData(byte[] bArr, int i) {
        try {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, i, this.mNetAddress, this.port);
            this.mPacket = datagramPacket;
            this.mSocket.send(datagramPacket);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        try {
            DatagramSocket datagramSocket = this.mSocket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
