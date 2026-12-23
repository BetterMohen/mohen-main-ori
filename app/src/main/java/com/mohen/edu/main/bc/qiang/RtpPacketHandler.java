package com.mohen.edu.main.bc.qiang;

import java.net.DatagramPacket;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class RtpPacketHandler {
    private static final int RTP_HEADER_LENGTH = 12;
    private static final String TAG = "RtpPacketHandler";
    private static int endBit;
    private static int fFlag;
    private static byte nalHeader;
    private static int nalType;
    private static int nri;
    private static int packetType;
    private static byte[] payload;
    private static int sequenceNumber;
    private static int startBit;
    private static int timestamp;
    private static List<byte[]> tsPackets = new ArrayList();

    public RtpPacketHandler(DatagramPacket datagramPacket) {
        handleRtpPacket(datagramPacket);
    }

    public void handleRtpPacket(DatagramPacket datagramPacket) {
        int length = datagramPacket.getLength();
        byte[] data = datagramPacket.getData();
        sequenceNumber = ((data[2] & UByte.MAX_VALUE) << 8) | (data[3] & UByte.MAX_VALUE);
        timestamp = ((data[4] & UByte.MAX_VALUE) << 24) | ((data[5] & UByte.MAX_VALUE) << 16) | ((data[6] & UByte.MAX_VALUE) << 8) | (data[7] & UByte.MAX_VALUE);
        byte[] bArr = new byte[length - 12];
        payload = bArr;
        System.arraycopy(data, 12, bArr, 0, bArr.length);
        byte[] bArr2 = payload;
        int i = (bArr2[0] & ByteCompanionObject.MIN_VALUE) >> 7;
        fFlag = i;
        int i2 = (bArr2[0] & 96) >> 5;
        nri = i2;
        packetType = bArr2[0] & 31;
        startBit = (bArr2[1] & ByteCompanionObject.MIN_VALUE) >> 7;
        endBit = (bArr2[1] & 64) >> 6;
        int i3 = bArr2[1] & 31;
        nalType = i3;
        nalHeader = (byte) (i3 | (i << 7) | (i2 << 5));
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    public int getTimestamp() {
        return timestamp;
    }

    public byte[] getPayload() {
        return payload;
    }

    public int getPacketType() {
        return packetType;
    }

    public int getStartBit() {
        return startBit;
    }

    public int getEndBit() {
        return endBit;
    }

    public byte getNalHeader() {
        return nalHeader;
    }
}
