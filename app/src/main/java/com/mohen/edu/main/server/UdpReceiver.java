package com.mohen.edu.main.server;

import java.net.DatagramPacket;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UdpReceiver {
    private SocketReceiver[] socketReceivers;
    private List<Integer> usableReceiveIndex = new ArrayList();

    public UdpReceiver(int i) {
        this.socketReceivers = new SocketReceiver[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.socketReceivers[i2] = new SocketReceiver(new DatagramPacket(new byte[2048], 0, 2048));
            this.usableReceiveIndex.add(Integer.valueOf(i2));
        }
    }

    public SocketReceiver popReceiveable() {
        int i = 0;
        while (true) {
            SocketReceiver[] socketReceiverArr = this.socketReceivers;
            if (i >= socketReceiverArr.length) {
                return null;
            }
            SocketReceiver socketReceiver = socketReceiverArr[i];
            if (socketReceiver.isReceiveable()) {
                return socketReceiver;
            }
            i++;
        }
    }

    public SocketReceiver popUnReceiveable() {
        int i = 0;
        while (true) {
            SocketReceiver[] socketReceiverArr = this.socketReceivers;
            if (i >= socketReceiverArr.length) {
                return null;
            }
            SocketReceiver socketReceiver = socketReceiverArr[i];
            if (!socketReceiver.isReceiveable()) {
                return socketReceiver;
            }
            i++;
        }
    }

    public void release(SocketReceiver socketReceiver) {
        socketReceiver.setDataLength(0);
        socketReceiver.setReceiveable(true);
    }
}
