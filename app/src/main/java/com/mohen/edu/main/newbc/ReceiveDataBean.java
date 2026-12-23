package com.mohen.edu.main.newbc;

/* JADX INFO: loaded from: classes.dex */
public class ReceiveDataBean {
    private long SSRC;
    private byte[] data;
    private int fixCount;
    private boolean isRepair;
    private int sequence;
    private String serverIP;
    private int status;
    private long tick;

    public ReceiveDataBean() {
        this.status = 0;
        this.isRepair = false;
    }

    public ReceiveDataBean(int i, long j, byte[] bArr, String str, long j2, int i2, int i3, boolean z) {
        this.sequence = i;
        this.SSRC = j;
        this.data = bArr;
        this.serverIP = str;
        this.tick = j2;
        this.fixCount = i2;
        this.status = i3;
        this.isRepair = z;
    }

    public int getSequence() {
        return this.sequence;
    }

    public void setSequence(int i) {
        this.sequence = i;
    }

    public long getSSRC() {
        return this.SSRC;
    }

    public void setSSRC(long j) {
        this.SSRC = j;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public String getServerIP() {
        return this.serverIP;
    }

    public void setServerIP(String str) {
        this.serverIP = str;
    }

    public long getTick() {
        return this.tick;
    }

    public void setTick(long j) {
        this.tick = j;
    }

    public int getFixCount() {
        return this.fixCount;
    }

    public void setFixCount(int i) {
        this.fixCount = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isRepair() {
        return this.isRepair;
    }

    public void setRepair(boolean z) {
        this.isRepair = z;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReceiveDataBean) && ((ReceiveDataBean) obj).getSequence() == getSequence();
    }
}
