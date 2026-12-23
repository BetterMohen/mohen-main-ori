package com.mohen.edu.main.sync.write;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

/* JADX INFO: loaded from: classes2.dex */
public class MulticastRecvService extends Service {
    public static final String PARAM_HOST = "com.mohen.conley.multicast.HOST";
    public static final String PARAM_PORT = "com.mohen.conley.multicast.PORT";
    private String host;
    private OnHandViewChangeListener onHandViewChangeListener;
    private int port;
    private MyBinder myBinder = new MyBinder();
    private Thread multicastRecvThread = new Thread(new Runnable() { // from class: com.mohen.edu.main.sync.write.MulticastRecvService.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                InetAddress byName = InetAddress.getByName(MulticastRecvService.this.host);
                MulticastSocket multicastSocket = new MulticastSocket(MulticastRecvService.this.port);
                multicastSocket.joinGroup(byName);
                byte[] bArr = new byte[65536];
                while (true) {
                    multicastSocket.receive(new DatagramPacket(bArr, 65536));
                    MulticastRecvService.this.onHandViewChangeListener.update(bArr);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    });

    public interface OnHandViewChangeListener {
        void update(byte[] bArr);
    }

    public class MyBinder extends Binder {
        public MyBinder() {
        }

        public MulticastRecvService getService() {
            return MulticastRecvService.this;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Bundle extras = intent.getExtras();
        this.host = extras.getString("com.mohen.conley.multicast.HOST");
        this.port = extras.getInt("com.mohen.conley.multicast.PORT");
        this.multicastRecvThread.start();
        return this.myBinder;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    public void setOnHandViewChangeListener(OnHandViewChangeListener onHandViewChangeListener) {
        this.onHandViewChangeListener = onHandViewChangeListener;
    }
}
