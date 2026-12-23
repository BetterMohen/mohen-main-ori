package com.mohen.edu.main.sync.write;

import android.util.Log;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes2.dex */
public class MulticastRecvThread extends Thread {
    public static final String PARAM_HOST = "com.mohen.conley.multicast.HOST";
    public static final String PARAM_PORT = "com.mohen.conley.multicast.PORT";
    private String host;
    private Object lockObject = new Object();
    private OnHandViewChangeListener onHandViewChangeListener;
    private int port;

    public interface OnHandViewChangeListener {
        void update(byte[] bArr);
    }

    public void setOnHandViewChangeListener(OnHandViewChangeListener onHandViewChangeListener) {
        this.onHandViewChangeListener = onHandViewChangeListener;
    }

    public MulticastRecvThread(String str, int i) {
        this.host = str;
        this.port = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        try {
            InetAddress byName = InetAddress.getByName(this.host);
            MulticastSocket multicastSocket = new MulticastSocket(this.port);
            multicastSocket.joinGroup(byName);
            byte[] bArr = new byte[65536];
            while (true) {
                multicastSocket.receive(new DatagramPacket(bArr, 65536));
                Log.d("johnson", "receive data");
                this.onHandViewChangeListener.update(bArr);
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void pause() {
        synchronized (this.lockObject) {
            try {
                this.lockObject.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void wake() {
        synchronized (this.lockObject) {
            this.lockObject.notify();
        }
    }
}
