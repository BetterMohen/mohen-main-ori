package com.mohen.edu.main.imagedata;

import android.os.Parcel;
import android.os.Parcelable;
import com.mohen.edu.main.util.ByteUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImageData implements Parcelable {
    public static final Parcelable.Creator<ImageData> CREATOR = new Parcelable.Creator<ImageData>() { // from class: com.mohen.edu.main.imagedata.ImageData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageData createFromParcel(Parcel parcel) {
            return new ImageData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageData[] newArray(int i) {
            return new ImageData[i];
        }
    };
    private HashMap<Integer, ImageDataPackage> dataImageDataPackage;
    private byte[] datas;
    private ImageDataPackage endImageDataPackage;
    private ImageDataPackage headImageDataPackage;
    private boolean[] indexs;
    private int frame = -1;
    private boolean start = false;
    private boolean end = false;
    private List<Integer> indexList = new ArrayList();
    private List<Integer> allIndexs = new ArrayList();
    private boolean isComplete = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public ImageData(Parcel parcel) {
    }

    public ImageData() {
        init();
    }

    private ImageData(ImageDataPackage imageDataPackage) {
        this.headImageDataPackage = imageDataPackage;
        if (this.indexs == null) {
            int dataPackageNum = imageDataPackage.getDataPackageNum();
            this.indexs = new boolean[dataPackageNum];
            for (byte b = 0; b < dataPackageNum; b = (byte) (b + 1)) {
                this.indexs[b] = false;
            }
        }
    }

    public void dealData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < this.dataImageDataPackage.size(); i++) {
            try {
                ImageDataPackage imageDataPackage = this.dataImageDataPackage.get(Integer.valueOf(i));
                if (imageDataPackage != null) {
                    byteArrayOutputStream.write(imageDataPackage.getData(), 0, imageDataPackage.getDataPackageDataLength());
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        this.datas = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
    }

    private void init() {
        this.headImageDataPackage = null;
        this.dataImageDataPackage = new HashMap<>();
        this.endImageDataPackage = null;
        this.indexList = new ArrayList();
        this.datas = null;
        this.indexs = null;
        this.start = false;
        this.end = false;
        this.isComplete = false;
    }

    public void init(ImageDataPackage imageDataPackage) {
        init();
        this.start = true;
        this.frame = imageDataPackage.getFrameFlag();
    }

    public boolean isStart() {
        return this.start;
    }

    public boolean isEnd() {
        return this.end;
    }

    public void reset() {
        init();
    }

    public static ImageData getInstance(ImageDataPackage imageDataPackage) {
        if (imageDataPackage.controll == ImageDataPackage.CONTROL.FRAME_HEAD) {
            return new ImageData(imageDataPackage);
        }
        return null;
    }

    public ImageDataPackage getHeadImageDataPackage() {
        return this.headImageDataPackage;
    }

    public void setHeadImageDataPackage(ImageDataPackage imageDataPackage) {
        this.headImageDataPackage = imageDataPackage;
        int dataPackageNum = imageDataPackage.getDataPackageNum();
        this.isComplete = false;
        this.start = true;
        this.indexs = new boolean[dataPackageNum];
        for (int i = 0; i < dataPackageNum; i++) {
            this.indexs[i] = false;
            this.allIndexs.add(Integer.valueOf(i));
        }
    }

    public HashMap<Integer, ImageDataPackage> getDataImageDataPackage() {
        return this.dataImageDataPackage;
    }

    public void setDataImageDataPackage(HashMap<Integer, ImageDataPackage> map) {
        this.dataImageDataPackage = map;
    }

    public ImageDataPackage getEndImageDataPackage() {
        return this.endImageDataPackage;
    }

    public void setEndImageDataPackage(ImageDataPackage imageDataPackage) {
        this.endImageDataPackage = imageDataPackage;
    }

    public byte[] getDatas() {
        return this.datas;
    }

    public void setDatas(byte[] bArr) {
        this.datas = bArr;
    }

    public boolean isComplete() {
        if (this.dataImageDataPackage.size() == this.headImageDataPackage.getDataPackageNum()) {
            dealData();
            this.isComplete = true;
        }
        return this.isComplete;
    }

    public void setComplete(boolean z) {
        this.isComplete = z;
    }

    public void setFrame(int i) {
        this.frame = i;
    }

    public int getFrame() {
        return this.frame;
    }

    public boolean isDiscard() {
        ImageDataPackage imageDataPackage;
        return (this.isComplete || this.endImageDataPackage == null || (imageDataPackage = this.headImageDataPackage) == null || imageDataPackage.type != ImageDataPackage.TYPE.CHANGE_FRAME) ? false : true;
    }

    public boolean checkComplete() throws ImageDataException {
        if (this.indexs == null) {
            return this.isComplete;
        }
        boolean z = this.isComplete;
        if (z) {
            return z;
        }
        for (int i = 0; i < this.indexList.size(); i++) {
            int iIntValue = this.indexList.get(i).intValue();
            boolean[] zArr = this.indexs;
            if (iIntValue < zArr.length) {
                zArr[iIntValue] = true;
            }
        }
        byte[] bArr = new byte[this.indexs.length];
        byte b = 0;
        int i2 = 0;
        while (true) {
            boolean[] zArr2 = this.indexs;
            if (b >= zArr2.length) {
                break;
            }
            if (!zArr2[b]) {
                this.isComplete = false;
                bArr[i2] = b;
                i2++;
            }
            b = (byte) (b + 1);
        }
        if (i2 <= 0) {
            this.isComplete = true;
            dealData();
            return this.isComplete;
        }
        int i3 = (i2 * 1) + 10;
        byte[] bArr2 = new byte[i3];
        byte[] bArrIntToByte = ByteUtil.intToByte(i3);
        for (int i4 = 0; i4 < 4; i4++) {
            bArr2[i4] = bArrIntToByte[i4];
        }
        bArr2[4] = 4;
        bArr2[5] = 4;
        byte[] bArrIntToByte2 = ByteUtil.intToByte(this.headImageDataPackage.getFrameFlag());
        for (int i5 = 6; i5 < 10; i5++) {
            bArr2[i5] = bArrIntToByte2[i5 - 6];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            bArr2[i6 + 10] = bArr[i6];
        }
        throw new ImageDataException(500, bArr2);
    }

    public void addImageDataPackageData(ImageDataPackage imageDataPackage) {
        byte index = imageDataPackage.getIndex();
        this.dataImageDataPackage.put(Integer.valueOf(index), imageDataPackage);
        this.indexList.add(Integer.valueOf(index));
    }
}
