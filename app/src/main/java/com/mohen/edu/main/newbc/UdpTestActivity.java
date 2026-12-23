package com.mohen.edu.main.newbc;

import android.app.Activity;
import android.os.Bundle;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class UdpTestActivity extends Activity {
    private UdpReceiver mUdpReceiver;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.udp_test_layout);
        UdpReceiver udpReceiver = new UdpReceiver(Integer.parseInt(getIntent().getStringExtra(NewInitActivity.KEY_UDP_PORT)));
        this.mUdpReceiver = udpReceiver;
        udpReceiver.init();
        this.mUdpReceiver.setReceiverCallback(new UdpReceiver.ReceiverCallback() { // from class: com.mohen.edu.main.newbc.UdpTestActivity.1
            @Override // com.mohen.edu.main.newbc.UdpReceiver.ReceiverCallback
            public void receive(byte[] bArr, String str) {
            }
        });
    }
}
