package com.mohen.edu.main.imagedata;

import android.util.Log;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.StringUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ImageDataPackage {
    private static int CHANGE_CHUNK_KEY_FRAME = 4;
    private static int CHANGE_CHUNK_NUM_LENGTH = 2;
    private static int COTROLLER_LENGTH = 1;
    private static int DATALENGTH_LENGTH = 4;
    private static int DATAPACKAGENUM_LENGTH = 1;
    private static int DATAPACKAGE_LENGTH = 4;
    private static int DATASERIAL_FLAG_LENGHT = 1;
    private static int FRAME_FLAG_LENGTH = 4;
    private static int PER_DATAPACKAGE_LENGTH = 2;
    private byte[] changeChunkInfos;
    private int changeChunkKeyFrame;
    private int changeChunkNum;
    public CONTROL controll;
    private byte[] data;
    private int dataLength;
    private int dataPackageDataLength;
    private int dataPackageLength;
    private int dataPackageNum;
    private int frameFlag;
    private byte[] index;
    public TYPE type;

    public enum CONTROL {
        FRAME_HEAD,
        FRAME_DATA,
        FRAME_END
    }

    public enum TYPE {
        NULL,
        KEY_FRAME,
        CHANGE_FRAME
    }

    public ImageDataPackage() {
        this.index = new byte[1];
    }

    public ImageDataPackage(byte[] bArr) {
        this.index = new byte[1];
        byte b = bArr[0];
        int i = COTROLLER_LENGTH + 0;
        this.frameFlag = ByteUtil.bytesToInt(bArr, i);
        int i2 = i + FRAME_FLAG_LENGTH;
        if (b == 2) {
            decodeFrameHead(bArr, i2);
        } else if (b == 3) {
            decodeFrameData(bArr, i2);
        } else {
            if (b != 5) {
                return;
            }
            decodeFrameEnd(bArr, i2);
        }
    }

    private void decodeFrameData(byte[] bArr, int i) {
        this.controll = CONTROL.FRAME_DATA;
        this.index[0] = bArr[i];
        int i2 = i + DATASERIAL_FLAG_LENGHT;
        int iBytesToShort = ByteUtil.bytesToShort(bArr, i2);
        this.dataPackageDataLength = iBytesToShort;
        int i3 = i2 + PER_DATAPACKAGE_LENGTH;
        this.data = Arrays.copyOfRange(bArr, i3, iBytesToShort + i3);
    }

    private void decodeFrameEnd(byte[] bArr, int i) {
        this.controll = CONTROL.FRAME_END;
    }

    private void decodeFrameHead(byte[] bArr, int i) {
        try {
            this.controll = CONTROL.FRAME_HEAD;
            byte b = bArr[i];
            int i2 = i + 1;
            if (b == 0) {
                this.type = TYPE.KEY_FRAME;
            } else if (b == 1) {
                this.type = TYPE.CHANGE_FRAME;
            } else if (b == 2) {
                this.type = TYPE.NULL;
                return;
            }
            if (this.type == TYPE.CHANGE_FRAME) {
                this.changeChunkKeyFrame = ByteUtil.bytesToInt(bArr, i2);
                i2 += CHANGE_CHUNK_KEY_FRAME;
            }
            this.dataLength = ByteUtil.bytesToInt(bArr, i2);
            int i3 = i2 + DATALENGTH_LENGTH;
            this.dataPackageNum = bArr[i3];
            int i4 = i3 + DATAPACKAGENUM_LENGTH;
            if (this.type == TYPE.CHANGE_FRAME) {
                int iBytesToShort = ByteUtil.bytesToShort(bArr, i4);
                this.changeChunkNum = iBytesToShort;
                int i5 = i4 + CHANGE_CHUNK_NUM_LENGTH;
                this.changeChunkInfos = Arrays.copyOfRange(bArr, i5, (iBytesToShort * 2) + i5);
            }
        } catch (Exception unused) {
            log(bArr.length + "  buf length");
        }
    }

    public static int getDataPackageHeadLength() {
        return COTROLLER_LENGTH + FRAME_FLAG_LENGTH + DATASERIAL_FLAG_LENGHT + PER_DATAPACKAGE_LENGTH;
    }

    public int getFrameFlag() {
        return this.frameFlag;
    }

    public void setFrameFlag(int i) {
        this.frameFlag = i;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public void setDataLength(int i) {
        this.dataLength = i;
    }

    public int getDataPackageLength() {
        return this.dataPackageLength;
    }

    public void setDataPackageLength(int i) {
        this.dataPackageLength = i;
    }

    public int getDataPackageNum() {
        return this.dataPackageNum;
    }

    public void setDataPackageNum(int i) {
        this.dataPackageNum = i;
    }

    public int getDataPackageDataLength() {
        return this.dataPackageDataLength;
    }

    public void setDataPackageDataLength(int i) {
        this.dataPackageDataLength = i;
    }

    public byte getIndex() {
        return this.index[0];
    }

    public void setIndex(byte[] bArr) {
        this.index = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public int getChangeChunkNum() {
        return this.changeChunkNum;
    }

    public void setChangeChunkNum(int i) {
        this.changeChunkNum = i;
    }

    public byte[] getChangeChunkInfos() {
        return this.changeChunkInfos;
    }

    public void setChangeChunkInfos(byte[] bArr) {
        this.changeChunkInfos = bArr;
    }

    public int getChangeChunkKeyFrame() {
        return this.changeChunkKeyFrame;
    }

    public void setChangeChunkKeyFrame(int i) {
        this.changeChunkKeyFrame = i;
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i(getClass().getSimpleName(), str);
    }
}
