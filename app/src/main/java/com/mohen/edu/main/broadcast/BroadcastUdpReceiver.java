package com.mohen.edu.main.broadcast;

import com.mohen.edu.main.core.Configure;
import java.net.DatagramPacket;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastUdpReceiver {
    private BroadcastSocketReceiver[] socketReceivers;
    private List<Integer> usableReceiveIndex;
    private int curIndex = 0;
    private int curDealIndex = 0;

    public BroadcastUdpReceiver(int i) {
        this.socketReceivers = new BroadcastSocketReceiver[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.socketReceivers[i2] = new BroadcastSocketReceiver(new DatagramPacket(new byte[Configure.UDP_RECEIVE_BUFFER], 0, Configure.UDP_RECEIVE_BUFFER));
        }
    }

    public BroadcastSocketReceiver popReceiveable() {
        int i = 0;
        while (true) {
            BroadcastSocketReceiver[] broadcastSocketReceiverArr = this.socketReceivers;
            if (i >= broadcastSocketReceiverArr.length) {
                return null;
            }
            BroadcastSocketReceiver broadcastSocketReceiver = broadcastSocketReceiverArr[(this.curIndex + i) % broadcastSocketReceiverArr.length];
            if (broadcastSocketReceiver.isReceiveable) {
                this.curIndex = ((i + this.curIndex) + 1) % this.socketReceivers.length;
                return broadcastSocketReceiver;
            }
            i++;
        }
    }
}
