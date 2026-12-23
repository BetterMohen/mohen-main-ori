package com.mohen.edu.main.bc.qiang;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import android.view.Surface;
import com.itextpdf.text.DocWriter;
import com.itextpdf.text.pdf.ByteBuffer;
import com.mohen.edu.main.R;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.time.DurationKt;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public class StreamReceiver extends Service {
    private static final int LISTEN_PORT = 21317;
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    private static final int PORT = 5891;
    private static final String TAG = "johnson";
    private static MediaCodec mMediaCodec;
    private static Surface mSurface;
    private ExecutorService dealWithExecutorService;
    private ExecutorService decodeExecutorService;
    private ExecutorService getPacketExecutorService;
    private DatagramSocket lostDataSendSocket;
    private NotificationManager notificationManager;
    private DatagramSocket remoteReceiveSocket;
    private static final byte[] SPS_NAL = {0, 0, 0, 1};
    private static final byte[] SPS = {0, 0, 0, 1, 103, 77, 64, 50, -20, -64, DocWriter.LT, 1, 19, -14, -62, 0, 0, 3, 0, 2, 0, 0, 3, 0, 53, 30, ByteBuffer.ZERO, 99, 52, 0};
    private static final byte[] PPS = {0, 0, 0, 1, 104, -23, 123, 44, ByteCompanionObject.MIN_VALUE};
    private static MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
    private static int currentSequenceNumber = 0;
    private static int currentFrameTimestamp = 0;
    private static final int NUM_THREADS = Runtime.getRuntime().availableProcessors() - 2;
    private static int packetType = -1;
    private static int failedCount = 0;
    private static InetAddress remoteAddress = null;
    private static ConcurrentSkipListMap<Integer, DatagramPacket> frameMapList = new ConcurrentSkipListMap<>();
    private static boolean firstTimestamp = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public static void setSurface(Surface surface) {
        Log.d("johnson", "StreamReceiver surface is " + surface);
        try {
            if (surface != null) {
                mSurface = surface;
                initMediaPlayer();
            } else {
                MediaCodec mediaCodec = mMediaCodec;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    mMediaCodec = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.getPacketExecutorService = Executors.newSingleThreadExecutor();
        this.dealWithExecutorService = Executors.newSingleThreadExecutor();
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
        this.decodeExecutorService = Executors.newFixedThreadPool(NUM_THREADS);
        initSocket();
        performStartStreaming();
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    private void initSocket() {
        try {
            this.remoteReceiveSocket = new DatagramSocket(21317);
            DatagramSocket datagramSocket = new DatagramSocket();
            this.lostDataSendSocket = datagramSocket;
            datagramSocket.setReuseAddress(true);
            this.lostDataSendSocket.setReceiveBufferSize(2048000);
            this.lostDataSendSocket.setSendBufferSize(2048000);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void sendLostSequenceNumber(InetAddress inetAddress, int i, StringBuilder sb) {
        try {
            byte[] bytes = sb.toString().getBytes();
            this.lostDataSendSocket.send(new DatagramPacket(bytes, bytes.length, inetAddress, i));
        } catch (IOException e) {
            this.lostDataSendSocket.close();
            throw new RuntimeException(e);
        }
    }

    private void performStartStreaming() {
        this.getPacketExecutorService.submit(new Runnable() { // from class: com.mohen.edu.main.bc.qiang.StreamReceiver$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.streamThread();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void streamThread() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z = false;
        while (!Thread.currentThread().isInterrupted()) {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[1500], 1500);
            try {
                this.remoteReceiveSocket.receive(datagramPacket);
                byte[] data = datagramPacket.getData();
                Log.d("johnson", "receive data " + data.length);
                if (packetType == -1) {
                    if (data[12] == 71) {
                        packetType = 1;
                    } else {
                        packetType = 2;
                    }
                }
                if ((data[0] & UByte.MAX_VALUE) == 168) {
                    int i = (data[3] & UByte.MAX_VALUE) | ((data[2] & UByte.MAX_VALUE) << 8);
                    Log.i("johnson", "findSequenceNumber: " + i);
                    frameMapList.put(Integer.valueOf(i), datagramPacket);
                } else {
                    if (currentSequenceNumber == 0) {
                        currentSequenceNumber = ((data[2] & UByte.MAX_VALUE) << 8) | (data[3] & UByte.MAX_VALUE);
                    }
                    int i2 = ((data[2] & UByte.MAX_VALUE) << 8) | (data[3] & UByte.MAX_VALUE);
                    int i3 = currentSequenceNumber;
                    if (i2 > i3 && i2 != i3 + 1 && i2 != 0) {
                        Log.i("johnson", "currentSequenceNumber: " + i2 + " PreviewSequenceNumber: " + currentSequenceNumber + " packageLost: " + ((i2 - currentSequenceNumber) - 1));
                        int i4 = i2 - currentSequenceNumber;
                        if (i4 > 1 && i4 < 50) {
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = currentSequenceNumber + 1; i5 < i2; i5++) {
                                sb.append(String.format("%04d,", Integer.valueOf(i5)));
                            }
                            sendLostSequenceNumber(remoteAddress, PORT, sb);
                        }
                    }
                    currentSequenceNumber = i2;
                    int i6 = (data[7] & UByte.MAX_VALUE) | ((data[4] & UByte.MAX_VALUE) << 24) | ((data[5] & UByte.MAX_VALUE) << 16) | ((data[6] & UByte.MAX_VALUE) << 8);
                    if (currentFrameTimestamp == 0) {
                        firstTimestamp = true;
                        currentFrameTimestamp = i6;
                    }
                    if (firstTimestamp) {
                        if (currentFrameTimestamp != i6) {
                            firstTimestamp = false;
                            currentFrameTimestamp = i6;
                        } else {
                            Log.i("johnson", "drop packet, firstTimestamp: " + firstTimestamp + " currentFrameTimestamp: " + currentFrameTimestamp);
                        }
                    }
                    frameMapList.put(Integer.valueOf(i2), datagramPacket);
                    if (remoteAddress == null) {
                        remoteAddress = datagramPacket.getAddress();
                        Log.i("johnson", "remoteAddress: " + remoteAddress.getHostAddress());
                    }
                    int i7 = packetType;
                    if (i7 == 1) {
                        dealWithMpegTSPacket(byteArrayOutputStream, datagramPacket);
                    } else if (i7 == 2 && !z) {
                        this.dealWithExecutorService.submit(new Runnable() { // from class: com.mohen.edu.main.bc.qiang.StreamReceiver$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.dealWithRtpPackets();
                            }
                        });
                        z = true;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void dealWithMpegTSPacket(ByteArrayOutputStream byteArrayOutputStream, DatagramPacket datagramPacket) {
        for (byte[] bArr : H264StreamParser.getTSBuffer(datagramPacket)) {
            if (bArr[1] == 65) {
                if (currentFrameTimestamp != 0) {
                    final byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.decodeExecutorService.submit(new Runnable() { // from class: com.mohen.edu.main.bc.qiang.StreamReceiver$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            StreamReceiver.lambda$dealWithMpegTSPacket$0(byteArray);
                        }
                    });
                }
                currentFrameTimestamp = ((1 & bArr[21]) << 25) | ((bArr[22] & UByte.MAX_VALUE) << 24) | ((bArr[23] & UByte.MAX_VALUE) << 16) | (bArr[24] & 65280) | (bArr[25] & UByte.MAX_VALUE);
                byteArrayOutputStream.reset();
                byteArrayOutputStream.write(bArr, 32, bArr.length - 32);
            } else if (bArr[1] == 1) {
                if (currentFrameTimestamp == 0) {
                    Log.i("johnson", "currentFrameTimestamp is 0");
                } else if (((bArr[3] & 240) >> 4) == 3) {
                    int i = (bArr[4] & UByte.MAX_VALUE) + 5;
                    byteArrayOutputStream.write(bArr, i, bArr.length - i);
                } else {
                    byteArrayOutputStream.write(bArr, 4, bArr.length - 4);
                }
            }
        }
    }

    static /* synthetic */ void lambda$dealWithMpegTSPacket$0(byte[] bArr) {
        try {
            decodeStream(bArr, currentFrameTimestamp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealWithRtpPackets() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iIntValue = 0;
        int i = 0;
        while (!Thread.currentThread().isInterrupted()) {
            if (!frameMapList.isEmpty()) {
                try {
                    Map.Entry<Integer, DatagramPacket> entryFirstEntry = frameMapList.firstEntry();
                    if (iIntValue == 0) {
                        ((Integer) ((Map.Entry) Objects.requireNonNull(entryFirstEntry)).getKey()).intValue();
                    } else if (iIntValue == 65535 || ((Integer) ((Map.Entry) Objects.requireNonNull(entryFirstEntry)).getKey()).intValue() >= iIntValue + 49 || entryFirstEntry.getKey().intValue() <= iIntValue + 1 || i >= 100) {
                        i = 0;
                    } else {
                        Thread.sleep(10L);
                        i++;
                    }
                    iIntValue = entryFirstEntry.getKey().intValue();
                    dealWithRtpPacket(byteArrayOutputStream, entryFirstEntry.getValue());
                    frameMapList.remove(entryFirstEntry.getKey());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private void dealWithRtpPacket(ByteArrayOutputStream byteArrayOutputStream, DatagramPacket datagramPacket) throws IOException {
        RtpPacketHandler rtpPacketHandler = new RtpPacketHandler(datagramPacket);
        int timestamp = rtpPacketHandler.getTimestamp();
        byte[] payload = rtpPacketHandler.getPayload();
        int length = payload.length;
        int packetType2 = rtpPacketHandler.getPacketType();
        int startBit = rtpPacketHandler.getStartBit();
        int endBit = rtpPacketHandler.getEndBit();
        int i = currentFrameTimestamp;
        if (i == timestamp) {
            if (packetType2 == 28) {
                if (startBit == 1) {
                    byte nalHeader = rtpPacketHandler.getNalHeader();
                    byteArrayOutputStream.write(SPS_NAL);
                    byteArrayOutputStream.write(nalHeader);
                    byteArrayOutputStream.write(payload, 2, length - 2);
                    return;
                }
                if (endBit == 1) {
                    byteArrayOutputStream.write(payload, 2, length - 2);
                    return;
                } else {
                    byteArrayOutputStream.write(payload, 2, length - 2);
                    return;
                }
            }
            if (packetType2 == 24) {
                Iterator<byte[]> it = H264StreamParser.sTAPSplit(payload).iterator();
                while (it.hasNext()) {
                    byteArrayOutputStream.write(it.next());
                }
                return;
            } else if (packetType2 == 1) {
                byteArrayOutputStream.write(SPS_NAL);
                byteArrayOutputStream.write(payload, 0, length);
                return;
            } else {
                Log.i("johnson", "packetType: " + packetType2);
                printRtpPacket(payload, "type begin: " + packetType2, false);
                byteArrayOutputStream.write(SPS_NAL);
                byteArrayOutputStream.write(payload, 0, length);
                return;
            }
        }
        if (i != 0) {
            final byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.decodeExecutorService.submit(new Runnable() { // from class: com.mohen.edu.main.bc.qiang.StreamReceiver$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    StreamReceiver.lambda$dealWithRtpPacket$1(byteArray);
                }
            });
            byteArrayOutputStream.reset();
            if (packetType2 == 28) {
                if (startBit == 1) {
                    byte nalHeader2 = rtpPacketHandler.getNalHeader();
                    byteArrayOutputStream.write(SPS_NAL);
                    byteArrayOutputStream.write(nalHeader2);
                    byteArrayOutputStream.write(payload, 2, length - 2);
                } else if (endBit == 1) {
                    byteArrayOutputStream.write(payload, 2, length - 2);
                } else {
                    byteArrayOutputStream.write(payload, 2, length - 2);
                }
            } else if (packetType2 == 24) {
                Iterator<byte[]> it2 = H264StreamParser.sTAPSplit(payload).iterator();
                while (it2.hasNext()) {
                    try {
                        byteArrayOutputStream.write(it2.next());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            } else if (packetType2 == 1) {
                byteArrayOutputStream.write(SPS_NAL);
                byteArrayOutputStream.write(payload, 0, length);
            } else {
                Log.i("johnson", "packetType...: " + packetType2);
                byteArrayOutputStream.write(SPS_NAL);
                byteArrayOutputStream.write(payload, 0, length);
                printRtpPacket(payload, "type begin: " + packetType2, false);
            }
            currentFrameTimestamp = timestamp;
        }
    }

    static /* synthetic */ void lambda$dealWithRtpPacket$1(byte[] bArr) {
        try {
            decodeStream(bArr, currentFrameTimestamp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.decodeExecutorService.shutdown();
        this.getPacketExecutorService.shutdown();
        this.dealWithExecutorService.shutdown();
        MediaCodec mediaCodec = mMediaCodec;
        if (mediaCodec != null) {
            mediaCodec.release();
            mMediaCodec = null;
        }
        DatagramSocket datagramSocket = this.remoteReceiveSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.remoteReceiveSocket = null;
        }
        DatagramSocket datagramSocket2 = this.lostDataSendSocket;
        if (datagramSocket2 != null) {
            datagramSocket2.close();
            this.lostDataSendSocket = null;
        }
        Surface surface = mSurface;
        if (surface != null) {
            surface.release();
            mSurface = null;
        }
        ConcurrentSkipListMap<Integer, DatagramPacket> concurrentSkipListMap = frameMapList;
        if (concurrentSkipListMap != null) {
            concurrentSkipListMap.clear();
        }
    }

    public static void printRtpPacket(byte[] bArr, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int length = z ? bArr.length - 3 : 0; length < bArr.length; length++) {
            String hexString = Integer.toHexString(bArr[length] & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                hexString = LatexConstant.Num_0 + hexString;
            }
            arrayList.add(hexString);
        }
        Log.i("johnson", str + " : " + H264StreamParser$$ExternalSyntheticBackport0.m(" ", arrayList));
    }

    private static void initMediaPlayer() {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, 1920, 1080);
        mediaFormatCreateVideoFormat.setInteger("bitrate", DurationKt.NANOS_IN_MILLIS);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(SPS));
        mediaFormatCreateVideoFormat.setByteBuffer("csd-1", java.nio.ByteBuffer.wrap(PPS));
        Log.i("johnson", "begin initMediaCodec");
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MimeTypes.VIDEO_H264);
            mMediaCodec = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, mSurface, (MediaCrypto) null, 0);
            mMediaCodec.start();
            Log.i("johnson", "end initMediaCodec");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void decodeStream(byte[] bArr, int i) throws Exception {
        try {
            int iDequeueInputBuffer = mMediaCodec.dequeueInputBuffer(10000L);
            if (iDequeueInputBuffer >= 0) {
                java.nio.ByteBuffer inputBuffer = mMediaCodec.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer != null) {
                    inputBuffer.clear();
                    inputBuffer.put(bArr);
                    mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, i, 0);
                } else {
                    Log.i("johnson", "inputBuffer is null");
                }
            } else {
                failedCount++;
                Log.i("johnson", "inputBufferIndex < 0, failedCount: " + failedCount);
                if (failedCount > 3) {
                    Log.i("johnson", "inputBufferIndex < 0, flush buffer");
                    mMediaCodec.flush();
                }
                mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            }
            int iDequeueOutputBuffer = mMediaCodec.dequeueOutputBuffer(bufferInfo, 50000L);
            if (iDequeueOutputBuffer >= 0) {
                mMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
            }
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
}
