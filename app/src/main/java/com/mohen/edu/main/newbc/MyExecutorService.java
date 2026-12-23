package com.mohen.edu.main.newbc;

import android.util.Log;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class MyExecutorService {
    private InetAddress address;
    Runnable asyncTask = new Runnable() { // from class: com.mohen.edu.main.newbc.MyExecutorService.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (MyExecutorService.this.mBean != null) {
                    Log.d("johnson", "service will send data to vlc " + MyExecutorService.this.mBean.getSequence());
                    MyExecutorService.this.datagramPacket = new DatagramPacket(MyExecutorService.this.mBean.getData(), MyExecutorService.this.mBean.getData().length, MyExecutorService.this.address, MyExecutorService.this.port);
                    MyExecutorService.this.datagramSocket.send(MyExecutorService.this.datagramPacket);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    };
    private DatagramPacket datagramPacket;
    private DatagramSocket datagramSocket;
    private ExecutorService executorService;
    private ReceiveDataBean mBean;
    private int port;

    public MyExecutorService(DatagramSocket datagramSocket, InetAddress inetAddress, int i) {
        this.datagramSocket = datagramSocket;
        this.address = inetAddress;
        this.port = i;
    }

    public void setData(ReceiveDataBean receiveDataBean) {
        this.mBean = receiveDataBean;
    }

    public void init() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        Log.d("johnson", "cpu number is " + iAvailableProcessors);
        this.executorService = Executors.newFixedThreadPool(iAvailableProcessors);
    }

    public void submit() {
        this.executorService.submit(this.asyncTask);
    }

    public void shutdown() {
        this.executorService.shutdown();
    }
}
