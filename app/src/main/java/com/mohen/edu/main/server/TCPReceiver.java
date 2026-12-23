package com.mohen.edu.main.server;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TCPReceiver {
    private static TCPReceiver instance;
    private List<ReceiveListener> listeners = new ArrayList();
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.TCPReceiver.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            byte[] byteArrayExtra;
            if (!intent.getAction().equals(CommandService.BROADCASTRECEIVER) || (byteArrayExtra = intent.getByteArrayExtra("command")) == null) {
                return;
            }
            TCPReceiver.this.dealData(byteArrayExtra);
        }
    };

    public interface ReceiveListener {
        byte[] getCommands();

        void onReceive(byte[] bArr);
    }

    private TCPReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CommandService.BROADCASTRECEIVER);
        context.registerReceiver(this.receiver, intentFilter);
    }

    public static TCPReceiver getInstance(Context context) {
        if (instance == null) {
            instance = new TCPReceiver(context);
        }
        return instance;
    }

    public void registerReveiverListener(ReceiveListener receiveListener) {
        this.listeners.add(receiveListener);
    }

    public void unRegisterTcpReciver(ReceiveListener receiveListener) {
        this.listeners.remove(receiveListener);
    }

    public void dealData(byte[] bArr) {
        byte b = bArr[0];
        if (this.listeners.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.listeners.size(); i++) {
            byte[] commands = this.listeners.get(i).getCommands();
            if (commands != null) {
                for (byte b2 : commands) {
                    if (b == b2) {
                        this.listeners.get(i).onReceive(bArr);
                    }
                }
            }
        }
    }
}
