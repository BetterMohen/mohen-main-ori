package com.mohen.edu.main.newbc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public class TcpSocket {
    public static final int unit_size = 1328;
    private String host;
    private InputStream is;
    private OutputStream os;
    private int port;
    private Socket socket;
    private SocketInterface socketInterface;
    private int TIME_OUT = 3000;
    private boolean isRunning = false;
    private byte[] buffer = new byte[1048576];
    private byte[] everyBuffer = null;
    private byte[] leftBuffer = null;

    public void setAddress(String str, int i) {
        this.host = str;
        this.port = i;
    }

    public void start() {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.TcpSocket$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.connect();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connect() {
        try {
            this.everyBuffer = null;
            this.leftBuffer = null;
            this.isRunning = true;
            Socket socket = new Socket();
            this.socket = socket;
            socket.setTcpNoDelay(true);
            this.socket.setKeepAlive(true);
            this.socket.setReceiveBufferSize(2465792);
            Log.d("fuck", "will connect ip " + this.host + ", port " + this.port);
            this.socket.connect(new InetSocketAddress(this.host, this.port), this.TIME_OUT);
            this.socketInterface.onConnect();
            this.os = this.socket.getOutputStream();
            this.is = this.socket.getInputStream();
            this.isRunning = true;
            this.socketInterface.onReady();
            while (this.isRunning) {
                try {
                    int i = this.is.read(this.buffer);
                    Log.d("johnson", "receive data length is " + i);
                    if (this.leftBuffer == null) {
                        Log.d("johnson", "leftBuffer is null");
                        byte[] bArr = new byte[i];
                        this.everyBuffer = bArr;
                        System.arraycopy(this.buffer, 0, bArr, 0, i);
                    } else {
                        Log.d("johnson", "leftBuffer is not null, length is " + this.leftBuffer.length);
                        this.everyBuffer = new byte[this.leftBuffer.length + i];
                        Log.d("johnson", "everyBuffer length is " + this.everyBuffer.length);
                        byte[] bArr2 = this.leftBuffer;
                        System.arraycopy(bArr2, 0, this.everyBuffer, 0, bArr2.length);
                        System.arraycopy(this.buffer, 0, this.everyBuffer, this.leftBuffer.length, i);
                        this.leftBuffer = null;
                        Log.d("johnson", "after everyBuffer length is " + this.everyBuffer.length);
                    }
                    int length = this.everyBuffer.length;
                    int i2 = length / unit_size;
                    int i3 = length % unit_size;
                    Log.d("johnson", "number is " + i2 + ", left is " + i3);
                    for (int i4 = 0; i4 < i2; i4++) {
                        byte[] bArr3 = new byte[unit_size];
                        System.arraycopy(this.everyBuffer, i4 * unit_size, bArr3, 0, unit_size);
                        this.socketInterface.onResult(bArr3, this.socket.getInetAddress().getHostAddress());
                    }
                    if (i3 != 0) {
                        byte[] bArr4 = new byte[i3];
                        this.leftBuffer = bArr4;
                        System.arraycopy(this.everyBuffer, i2 * unit_size, bArr4, 0, i3);
                    }
                } catch (Exception e) {
                    this.isRunning = false;
                    this.socketInterface.onDisconnect(e.getMessage());
                    e.printStackTrace();
                }
            }
            this.socketInterface.onClose();
        } catch (Exception e2) {
            e2.printStackTrace();
            this.isRunning = false;
            this.socketInterface.onDisconnect(e2.getMessage());
        }
    }

    public void disconnect() {
        this.isRunning = false;
    }

    public synchronized void send(byte[] bArr) {
        try {
            if (this.isRunning) {
                try {
                    this.os.write(bArr);
                    this.os.flush();
                } catch (IOException unused) {
                    this.isRunning = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void close() {
        if (this.isRunning) {
            try {
                this.socket.close();
                this.isRunning = false;
            } catch (IOException unused) {
            }
        }
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public void setRunning(boolean z) {
        this.isRunning = z;
    }

    public void setSocketInterface(SocketInterface socketInterface) {
        this.socketInterface = socketInterface;
    }
}
