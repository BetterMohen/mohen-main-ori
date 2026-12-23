package com.mohen.edu.main.broadcast;

import android.util.Log;
import com.mohen.edu.main.util.StringUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MutilImage {
    public byte[] data;
    public BroadcastSocketReceiver[] receviers;
    public int frame = -1;
    public int dataPackageNum = -1;
    private int bufferLength = 251;
    public int receivedPacket = 0;
    public int type = 0;
    public int X = 0;
    public int Y = 0;
    private int DATA_START_POS = 18;

    public void releaseBuf() throws Exception {
        this.frame = -1;
        this.receivedPacket = 0;
        for (int i = 0; i < this.dataPackageNum; i++) {
            BroadcastSocketReceiver[] broadcastSocketReceiverArr = this.receviers;
            if (broadcastSocketReceiverArr[i] != null) {
                broadcastSocketReceiverArr[i].isReceiveable = true;
                this.receviers[i] = null;
            }
        }
        this.dataPackageNum = 0;
    }

    public void showImage() {
        byte[] data;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < this.dataPackageNum; i++) {
            try {
                BroadcastSocketReceiver broadcastSocketReceiver = this.receviers[i];
                if (broadcastSocketReceiver != null && broadcastSocketReceiver.getReceiveObject() != null && (data = broadcastSocketReceiver.getReceiveObject().getData()) != null) {
                    byteArrayOutputStream.write(data, this.DATA_START_POS, broadcastSocketReceiver.getDataLength());
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        this.data = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
    }

    public void init() {
        int i = this.bufferLength;
        this.receviers = new BroadcastSocketReceiver[i];
        this.dataPackageNum = i;
        try {
            releaseBuf();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.dataPackageNum = 0;
        this.frame = 0;
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i("MutilImage", str);
    }
}
