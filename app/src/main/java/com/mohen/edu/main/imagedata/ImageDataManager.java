package com.mohen.edu.main.imagedata;

import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.StringUtil;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class ImageDataManager {
    private int recevieIndex = 0;
    private int completeIndex = 0;
    private int keyFrameFlag = 0;
    private boolean isDeal = false;
    private LinkedBlockingQueue<byte[]> datagramPacketQueue = new LinkedBlockingQueue<>();
    private ImageData[] mImageDatas = new ImageData[2];

    private class DealDataThread implements Runnable {
        private DealDataThread() {
        }

        /* synthetic */ DealDataThread(ImageDataManager imageDataManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageDataManager.this.isDeal = true;
            while (ImageDataManager.this.isDeal) {
                ImageDataManager.this.dealDatagramPcket();
            }
        }
    }

    private void sendTcp(byte[] bArr) {
        log("send tcp " + (ByteUtil.bytesToInt(bArr, 0) - 10));
    }

    public ImageDataManager() {
        int i = 0;
        while (true) {
            ImageData[] imageDataArr = this.mImageDatas;
            if (i >= imageDataArr.length) {
                return;
            }
            imageDataArr[i] = new ImageData();
            i++;
        }
    }

    public void addDatagramPacket(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.datagramPacketQueue.offer(bArr);
    }

    public void dealDatagramPcket() {
        byte[] bArrPoll = this.datagramPacketQueue.poll();
        if (bArrPoll == null) {
            return;
        }
        addImageData(bArrPoll);
    }

    private void addImageData(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        ImageDataPackage imageDataPackage = new ImageDataPackage(bArr);
        ImageData imageDataFindImageDataFromQueue = findImageDataFromQueue(imageDataPackage);
        if (imageDataFindImageDataFromQueue == null) {
            imageDataFindImageDataFromQueue = genericImageData(imageDataPackage);
        }
        if (imageDataFindImageDataFromQueue == null) {
            return;
        }
        int i = AnonymousClass1.$SwitchMap$com$mohen$edu$main$imagedata$ImageDataPackage$CONTROL[imageDataPackage.controll.ordinal()];
        if (i == 1) {
            imageDataFindImageDataFromQueue.setHeadImageDataPackage(imageDataPackage);
            log("recevied 帧头  帧编号：" + imageDataPackage.getFrameFlag());
            if (imageDataPackage.type == ImageDataPackage.TYPE.NULL) {
                imageDataFindImageDataFromQueue.setComplete(true);
                dealNullFrame();
            }
            checkImageComplete(imageDataFindImageDataFromQueue);
            return;
        }
        if (i == 2) {
            log("recevied 数据包  帧编号：" + imageDataPackage.getFrameFlag());
            imageDataFindImageDataFromQueue.addImageDataPackageData(imageDataPackage);
        } else {
            if (i != 3) {
                return;
            }
            log("recevied 帧尾  帧编号：" + imageDataPackage.getFrameFlag());
            imageDataFindImageDataFromQueue.setEndImageDataPackage(imageDataPackage);
            checkImageComplete(imageDataFindImageDataFromQueue);
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.imagedata.ImageDataManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$imagedata$ImageDataPackage$CONTROL;

        static {
            int[] iArr = new int[ImageDataPackage.CONTROL.values().length];
            $SwitchMap$com$mohen$edu$main$imagedata$ImageDataPackage$CONTROL = iArr;
            try {
                iArr[ImageDataPackage.CONTROL.FRAME_HEAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$imagedata$ImageDataPackage$CONTROL[ImageDataPackage.CONTROL.FRAME_DATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$imagedata$ImageDataPackage$CONTROL[ImageDataPackage.CONTROL.FRAME_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private ImageData findImageDataFromQueue(ImageDataPackage imageDataPackage) {
        for (ImageData imageData : this.mImageDatas) {
            if (imageDataPackage.getFrameFlag() == imageData.getFrame()) {
                return imageData;
            }
        }
        return null;
    }

    private ImageData genericImageData(ImageDataPackage imageDataPackage) {
        int frameFlag = imageDataPackage.getFrameFlag();
        ImageData[] imageDataArr = this.mImageDatas;
        int length = this.recevieIndex;
        if (length == 0) {
            length = imageDataArr.length;
        }
        ImageData imageData = imageDataArr[length - 1];
        if (imageData != null && imageData.isStart() && frameFlag < imageData.getFrame()) {
            return null;
        }
        doCheckcompleteIndexComplete();
        ImageData imageData2 = this.mImageDatas[this.recevieIndex];
        imageData2.init(imageDataPackage);
        log("当前的接收帧编号：" + imageDataPackage.getFrameFlag() + "  当前等待完成的帧编号：" + this.mImageDatas[this.completeIndex].getFrame());
        int i = this.recevieIndex + 1;
        this.recevieIndex = i;
        if (i == this.mImageDatas.length) {
            this.recevieIndex = 0;
        }
        return imageData2;
    }

    private void dealNullFrame() {
        doCheckcompleteIndexComplete();
        int i = this.recevieIndex + 1;
        this.recevieIndex = i;
        if (i == this.mImageDatas.length) {
            this.recevieIndex = 0;
        }
    }

    private void checkImageComplete(ImageData imageData) {
        try {
            imageData.checkComplete();
        } catch (ImageDataException e) {
            sendTcp(e.getMesg());
        }
    }

    private void doCheckcompleteIndexComplete() {
        ImageData imageData = this.mImageDatas[this.recevieIndex];
        if (imageData.getHeadImageDataPackage() == null || !imageData.isComplete()) {
            return;
        }
        ImageDataPackage.TYPE type = imageData.getHeadImageDataPackage().type;
        byte[] bArr = {(byte) type.ordinal()};
        if (type == ImageDataPackage.TYPE.KEY_FRAME) {
            this.keyFrameFlag = imageData.getHeadImageDataPackage().getFrameFlag();
            log("收到完整的关键帧  " + this.keyFrameFlag);
            MoHenApplication.addImageToCache(new byte[][]{bArr, imageData.getHeadImageDataPackage().getChangeChunkInfos(), imageData.getDatas()});
        } else {
            int changeChunkKeyFrame = imageData.getHeadImageDataPackage().getChangeChunkKeyFrame();
            if (changeChunkKeyFrame == this.keyFrameFlag) {
                MoHenApplication.addImageToCache(new byte[][]{bArr, imageData.getHeadImageDataPackage().getChangeChunkInfos(), imageData.getDatas()});
                log("收到完整的差帧 " + imageData.getHeadImageDataPackage().getFrameFlag() + "-----" + changeChunkKeyFrame);
            } else {
                log("完整的差帧 " + imageData.getHeadImageDataPackage().getFrameFlag() + "-----" + changeChunkKeyFrame);
            }
        }
        imageData.reset();
        setNextComplete();
    }

    private void setNextComplete() {
        int i = this.completeIndex + 1;
        this.completeIndex = i;
        if (i == this.mImageDatas.length) {
            this.completeIndex = 0;
        }
    }

    public void runDealDataThread() {
        this.isDeal = true;
        new Thread(new DealDataThread(this, null)).start();
    }

    public void close() {
        this.isDeal = false;
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i(getClass().getSimpleName(), str);
    }
}
