package com.mohen.edu.main.broadcast;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.StringUtil;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastUdpSocket {
    private static List<BroadcastUdpSocket> instanceList = new ArrayList();
    private int CURDATALENGHT_POS;
    private int DATAGRAMNUM_POS;
    private int DATALGRAMCOUNT_POS;
    private int FRAME_POS;
    private int TYPE_POS;
    private int X_POS;
    private int Y_POS;
    byte[] buf;
    private int bufferHead;
    private int curFrame;
    DatagramPacket dp;
    private int imageBufferLength;
    private InetAddress inetAddress;
    private boolean isStart;
    private Handler mHandler;
    private MulticastSocket multicastSocket;
    private MutilImage[] mutilImage;
    private ExecutorService pool;
    private int port;
    private int queueSize;
    private boolean receiveKeyFrame;
    private DatagramSocket receiveSocket;
    private RemoteDeskTopView remoteDeskTopView;
    private boolean start;
    private BroadcastUdpReceiver udpReceiver;

    public BroadcastUdpSocket(String str, int i) throws IOException {
        this.imageBufferLength = 3;
        this.bufferHead = 0;
        this.curFrame = 0;
        this.multicastSocket = null;
        this.inetAddress = null;
        this.port = 0;
        this.queueSize = 100;
        this.buf = new byte[Configure.UDP_RECEIVE_BUFFER];
        this.isStart = false;
        this.FRAME_POS = 1;
        this.TYPE_POS = 5;
        this.X_POS = 6;
        this.Y_POS = 8;
        this.DATALGRAMCOUNT_POS = 14;
        this.DATAGRAMNUM_POS = 15;
        this.CURDATALENGHT_POS = 16;
        this.receiveKeyFrame = false;
        byte[] bArr = this.buf;
        this.dp = new DatagramPacket(bArr, 0, bArr.length);
        this.udpReceiver = null;
        this.udpReceiver = new BroadcastUdpReceiver(this.queueSize);
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.broadcast.BroadcastUdpSocket.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    DataBean dataBean = (DataBean) message.obj;
                    if (BroadcastUdpSocket.this.remoteDeskTopView != null) {
                        BroadcastUdpSocket.this.remoteDeskTopView.setImageDataBytes(dataBean.getType(), dataBean.getX(), dataBean.getY(), dataBean.getB(), dataBean.getFrame());
                    }
                }
            }
        };
        this.start = true;
        this.mutilImage = new MutilImage[this.imageBufferLength];
        for (int i2 = 0; i2 < this.imageBufferLength; i2++) {
            this.mutilImage[i2] = new MutilImage();
            this.mutilImage[i2].init();
        }
        this.port = i;
        Log.d("johnson", "broadcast ip is " + Configure.BROADCAST_ADDRESS + ", port is 21317");
        this.multicastSocket = new MulticastSocket(21317);
        this.inetAddress = InetAddress.getByName("239.0.0.111");
        Log.d("johnson", "BroadcastUdpSocket broadcast ip is 239.0.0.111, port is 21317");
        this.multicastSocket.setBroadcast(true);
        this.multicastSocket.setReceiveBufferSize(Configure.UDP_RECEIVE_LENGTH);
        this.multicastSocket.setSendBufferSize(Configure.UDP_RECEIVE_LENGTH);
        this.multicastSocket.setTimeToLive(1);
        this.multicastSocket.joinGroup(this.inetAddress);
        start();
    }

    public BroadcastUdpSocket(String str, int i, RemoteDeskTopView remoteDeskTopView) throws IOException {
        this(str, i);
        this.remoteDeskTopView = remoteDeskTopView;
        this.pool = Executors.newFixedThreadPool(10);
    }

    private void start() {
        Thread thread = new Thread(new Runnable() { // from class: com.mohen.edu.main.broadcast.BroadcastUdpSocket.2
            @Override // java.lang.Runnable
            public void run() {
                while (BroadcastUdpSocket.this.start) {
                    try {
                        BroadcastUdpSocket.this.readData();
                    } catch (SocketException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        thread.setPriority(10);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readData() throws SocketException {
        DatagramPacket receiveObject;
        BroadcastSocketReceiver broadcastSocketReceiverPopReceiveable = this.udpReceiver.popReceiveable();
        if (broadcastSocketReceiverPopReceiveable == null) {
            receiveObject = this.dp;
        } else {
            receiveObject = broadcastSocketReceiverPopReceiveable.getReceiveObject();
        }
        try {
            this.multicastSocket.receive(receiveObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (broadcastSocketReceiverPopReceiveable == null) {
            return;
        }
        byte[] data = receiveObject.getData();
        Log.d("johnson", "receive data~" + data);
        new DecodeDFI(data, broadcastSocketReceiverPopReceiveable).start();
    }

    class DecodeDFI extends Thread {
        private byte[] data;
        private BroadcastSocketReceiver receiver;

        public DecodeDFI(byte[] bArr, BroadcastSocketReceiver broadcastSocketReceiver) {
            this.data = bArr;
            this.receiver = broadcastSocketReceiver;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            int iBytesToInt = ByteUtil.bytesToInt(this.data, BroadcastUdpSocket.this.FRAME_POS);
            Log.d("johnson", "run frame = " + iBytesToInt);
            if (this.data[14] != 1) {
                Log.d("johnson", "data14 != 1, buffer length is " + BroadcastUdpSocket.this.imageBufferLength);
                boolean z = true;
                for (int i = 0; i < BroadcastUdpSocket.this.imageBufferLength; i++) {
                    Log.d("johnson", "frame is " + iBytesToInt + ", multi frame is " + BroadcastUdpSocket.this.mutilImage[i].frame);
                    if (iBytesToInt == BroadcastUdpSocket.this.mutilImage[i].frame) {
                        byte b = this.data[BroadcastUdpSocket.this.DATAGRAMNUM_POS];
                        Log.d("johnson", "mutil is " + BroadcastUdpSocket.this.mutilImage[i].receviers[b]);
                        if (BroadcastUdpSocket.this.mutilImage[i].receviers[b] == null) {
                            this.receiver.isReceiveable = false;
                            BroadcastUdpSocket.this.mutilImage[i].receviers[b] = this.receiver;
                            BroadcastUdpSocket.this.mutilImage[i].receivedPacket++;
                            this.receiver.setDataLength(ByteUtil.bytesToShort(this.data, BroadcastUdpSocket.this.CURDATALENGHT_POS));
                            Log.d("johnson", "multi packet is " + BroadcastUdpSocket.this.mutilImage[i].receivedPacket + ", multi package is " + BroadcastUdpSocket.this.mutilImage[i].dataPackageNum);
                            if (BroadcastUdpSocket.this.mutilImage[i].receivedPacket >= BroadcastUdpSocket.this.mutilImage[i].dataPackageNum) {
                                BroadcastUdpSocket broadcastUdpSocket = BroadcastUdpSocket.this;
                                broadcastUdpSocket.curFrame = broadcastUdpSocket.mutilImage[i].frame;
                                if (BroadcastUdpSocket.this.mutilImage[i].type == 0) {
                                    BroadcastUdpSocket.this.receiveKeyFrame = true;
                                    BroadcastUdpSocket.this.isStart = true;
                                }
                                Log.d("johnson", "isStart = " + BroadcastUdpSocket.this.isStart + ", receiveKeyFrame is " + BroadcastUdpSocket.this.receiveKeyFrame);
                                if (BroadcastUdpSocket.this.isStart && BroadcastUdpSocket.this.receiveKeyFrame) {
                                    BroadcastUdpSocket.this.mutilImage[i].showImage();
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(BroadcastUdpSocket.this.mutilImage[i].data, 0, BroadcastUdpSocket.this.mutilImage[i].data.length);
                                    Log.d("johnson", "will setImageDataBytes~");
                                    if (bitmapDecodeByteArray != null && BroadcastUdpSocket.this.remoteDeskTopView != null) {
                                        BroadcastUdpSocket.this.remoteDeskTopView.setImageDataBytes(BroadcastUdpSocket.this.mutilImage[i].type, BroadcastUdpSocket.this.mutilImage[i].X, BroadcastUdpSocket.this.mutilImage[i].Y, bitmapDecodeByteArray, BroadcastUdpSocket.this.mutilImage[i].frame);
                                    }
                                    try {
                                        BroadcastUdpSocket.this.mutilImage[i].releaseBuf();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                }
                if (BroadcastUdpSocket.this.curFrame - iBytesToInt > 10) {
                    BroadcastUdpSocket.this.curFrame = iBytesToInt - 1;
                    BroadcastUdpSocket.this.isStart = false;
                }
                if (!z || iBytesToInt <= BroadcastUdpSocket.this.curFrame) {
                    return;
                }
                if (BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].frame != -1) {
                    if (BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].type == 0) {
                        BroadcastUdpSocket.this.receiveKeyFrame = false;
                    }
                    try {
                        BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].releaseBuf();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].frame = iBytesToInt;
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].dataPackageNum = this.data[BroadcastUdpSocket.this.DATALGRAMCOUNT_POS] & UByte.MAX_VALUE;
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].type = this.data[BroadcastUdpSocket.this.TYPE_POS];
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].X = ByteUtil.bytesToShort(this.data, BroadcastUdpSocket.this.X_POS);
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].Y = ByteUtil.bytesToShort(this.data, BroadcastUdpSocket.this.Y_POS);
                int i2 = this.data[BroadcastUdpSocket.this.DATAGRAMNUM_POS] & UByte.MAX_VALUE;
                this.receiver.isReceiveable = false;
                this.receiver.setDataLength(ByteUtil.bytesToShort(this.data, BroadcastUdpSocket.this.CURDATALENGHT_POS));
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].receviers[i2] = this.receiver;
                BroadcastUdpSocket.this.mutilImage[BroadcastUdpSocket.this.bufferHead].receivedPacket++;
                BroadcastUdpSocket broadcastUdpSocket2 = BroadcastUdpSocket.this;
                broadcastUdpSocket2.bufferHead = (broadcastUdpSocket2.bufferHead + 1) % BroadcastUdpSocket.this.imageBufferLength;
                return;
            }
            Log.d("johnson", "data14 == 1");
            byte[] bArr = this.data;
            Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr, 18, ByteUtil.bytesToShort(bArr, BroadcastUdpSocket.this.CURDATALENGHT_POS));
            if (bitmapDecodeByteArray2 == null || BroadcastUdpSocket.this.remoteDeskTopView == null) {
                return;
            }
            BroadcastUdpSocket.this.remoteDeskTopView.setImageDataBytes(0, 0, 0, bitmapDecodeByteArray2, 0);
        }
    }

    public void onDestory() {
        this.start = false;
        instanceList.remove(this);
        DatagramSocket datagramSocket = this.receiveSocket;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.receiveSocket = null;
        }
    }

    private void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i(getClass().getSimpleName(), str);
    }
}
