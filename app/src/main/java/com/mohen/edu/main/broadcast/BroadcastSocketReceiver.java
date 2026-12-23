package com.mohen.edu.main.broadcast;

import java.net.DatagramPacket;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastSocketReceiver {
    private int dataLength;
    public boolean isReceiveable = true;
    private DatagramPacket receiveDatagramPacket;

    public BroadcastSocketReceiver(DatagramPacket datagramPacket) {
        this.receiveDatagramPacket = datagramPacket;
    }

    public DatagramPacket getReceiveObject() {
        return this.receiveDatagramPacket;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public boolean isReceiveable() {
        return this.isReceiveable;
    }

    public void setDataLength(int i) {
        this.dataLength = i;
    }

    public void setReceiveable(boolean z) {
        this.isReceiveable = z;
    }
}
