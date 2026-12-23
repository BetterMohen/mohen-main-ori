package com.mohen.edu.main.sync.write;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

/* JADX INFO: loaded from: classes2.dex */
public class MulticastSendThread extends Thread {
    private byte[] data;
    private InetAddress localhost;
    private MulticastSocket socket;

    public MulticastSendThread(String str, int i, byte[] bArr) throws IOException {
        this.localhost = InetAddress.getByName(str);
        MulticastSocket multicastSocket = new MulticastSocket(i);
        this.socket = multicastSocket;
        multicastSocket.joinGroup(this.localhost);
        this.data = bArr;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            byte[] bArr = this.data;
            this.socket.send(new DatagramPacket(bArr, bArr.length, this.localhost, SyncWriteConfig.SYNC_WRITE_PORT));
            this.socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
