package com.mohen.edu.main.server;

import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.StringUtil;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UdpSocket {
    private static UdpSocket instance;
    private static List<UdpSocket> instanceList = new ArrayList();
    private MulticastSocket broadSocket;
    byte[] buf;
    DatagramPacket dp;
    private InetAddress inetAddress;
    private int port;
    private int queueSize;
    private DatagramSocket receiveSocket;
    private boolean start;
    private UdpReceiver udpReceiver;

    public UdpSocket(String str, int i) throws IOException {
        this.broadSocket = null;
        this.inetAddress = null;
        this.port = 0;
        this.queueSize = 300;
        this.udpReceiver = null;
        this.buf = new byte[2048];
        byte[] bArr = this.buf;
        this.dp = new DatagramPacket(bArr, 0, bArr.length);
        this.start = true;
        this.port = Configure.PORT.DETECT_PORT;
        if (this.broadSocket == null) {
            MulticastSocket multicastSocket = new MulticastSocket((SocketAddress) null);
            this.broadSocket = multicastSocket;
            multicastSocket.setTimeToLive(1);
            this.broadSocket.joinGroup(InetAddress.getByName("239.10.0.10"));
            this.broadSocket.setReuseAddress(true);
            this.broadSocket.bind(new InetSocketAddress(i));
        }
        this.broadSocket.setBroadcast(true);
        this.broadSocket.setReceiveBufferSize(Configure.REMOTEDESKTOP.UDP_RECEIVE_LENGTH);
        this.broadSocket.setSendBufferSize(Configure.REMOTEDESKTOP.UDP_RECEIVE_LENGTH);
        if (!StringUtil.isNull(str)) {
            this.inetAddress = InetAddress.getByName(str);
        }
        this.udpReceiver = new UdpReceiver(this.queueSize);
    }

    public UdpSocket(String str, int i, int i2) throws IOException {
        NetworkInterface networkInterfaceNextElement = null;
        this.broadSocket = null;
        this.inetAddress = null;
        this.port = 0;
        this.queueSize = 300;
        this.udpReceiver = null;
        this.buf = new byte[2048];
        byte[] bArr = this.buf;
        this.dp = new DatagramPacket(bArr, 0, bArr.length);
        this.start = true;
        str = StringUtil.isNull(str) ? "239.10.0.10" : str;
        this.port = Configure.PORT.DETECT_PORT;
        this.queueSize = i2;
        if (this.broadSocket == null) {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                networkInterfaceNextElement = networkInterfaces.nextElement();
                Log.d("johnson", "eht0 getname is " + networkInterfaceNextElement.getName());
                if (networkInterfaceNextElement.getName().equals("eth0") || networkInterfaceNextElement.getName().equals("wlan0")) {
                    break;
                }
            }
            InetAddress byName = InetAddress.getByName(str);
            MulticastSocket multicastSocket = new MulticastSocket(i);
            this.broadSocket = multicastSocket;
            multicastSocket.setTimeToLive(1);
            this.broadSocket.joinGroup(new InetSocketAddress(byName, i), networkInterfaceNextElement);
        }
        this.broadSocket.setBroadcast(true);
        this.broadSocket.setReceiveBufferSize(Configure.REMOTEDESKTOP.UDP_RECEIVE_LENGTH);
        this.broadSocket.setSendBufferSize(Configure.REMOTEDESKTOP.UDP_RECEIVE_LENGTH);
        if (!StringUtil.isNull(str)) {
            this.inetAddress = InetAddress.getByName(str);
        }
        this.udpReceiver = new UdpReceiver(i2);
    }

    public static UdpSocket getInstance(String str, int i) throws IOException {
        for (int i2 = 0; i2 < instanceList.size(); i2++) {
            UdpSocket udpSocket = instanceList.get(i2);
            if (udpSocket.port == i) {
                return udpSocket;
            }
        }
        UdpSocket udpSocket2 = new UdpSocket(str, i);
        instanceList.add(udpSocket2);
        return udpSocket2;
    }

    public SocketReceiver readData() throws SocketException {
        DatagramPacket datagramPacket;
        try {
            SocketReceiver socketReceiverPopReceiveable = this.udpReceiver.popReceiveable();
            if (socketReceiverPopReceiveable == null) {
                datagramPacket = this.dp;
            } else {
                datagramPacket = (DatagramPacket) socketReceiverPopReceiveable.getReceiveObject();
            }
            this.broadSocket.receive(datagramPacket);
            return socketReceiverPopReceiveable;
        } catch (IOException unused) {
            return null;
        }
    }

    public SocketReceiver readUdpData() throws InterruptedException {
        DatagramPacket datagramPacket;
        SocketReceiver socketReceiverPopReceiveable = null;
        try {
            socketReceiverPopReceiveable = this.udpReceiver.popReceiveable();
            if (socketReceiverPopReceiveable == null) {
                datagramPacket = this.dp;
            } else {
                datagramPacket = (DatagramPacket) socketReceiverPopReceiveable.getReceiveObject();
            }
            this.broadSocket.receive(datagramPacket);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return socketReceiverPopReceiveable;
    }

    public void sendData() throws SocketException {
        byte[] dataFromUDPSendDataQueue = MoHenApplication.getDataFromUDPSendDataQueue();
        if (dataFromUDPSendDataQueue != null) {
            try {
                this.broadSocket.send(new DatagramPacket(dataFromUDPSendDataQueue, 0, dataFromUDPSendDataQueue.length, this.inetAddress, this.port));
            } catch (IOException e) {
                throw new SocketException(e);
            }
        }
    }

    public void onDestory() {
        this.start = false;
        this.broadSocket.close();
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            Log.i(getClass().getSimpleName(), str);
        }
    }
}
