package com.mohen.edu.main.broadcast;

import android.content.Context;
import com.mohen.edu.main.application.MoHenApplication;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class RemoteDeskTop {
    private Context mContext;
    private RemoteDeskTopView remoteDeskTopView;
    private BroadcastUdpSocket udpSocket;

    public void open(Context context) {
        this.mContext = context;
        addView();
        try {
            this.udpSocket = new BroadcastUdpSocket(null, 21317, this.remoteDeskTopView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        removeView();
        this.udpSocket.onDestory();
    }

    private void addView() {
        if (this.remoteDeskTopView == null) {
            this.remoteDeskTopView = new RemoteDeskTopView(this.mContext);
        }
        MoHenApplication.addViewToScreen(this.remoteDeskTopView);
    }

    private void removeView() {
        MoHenApplication.removeViewFromScreen(this.remoteDeskTopView);
    }
}
