package com.mohen.edu.main.newbc;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class StartActivity extends AppCompatActivity {
    private BroadcastUdpSocket udpSocket;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_start_layout);
        init();
    }

    private void init() {
        try {
            this.udpSocket = new BroadcastUdpSocket(getIntent().getStringExtra(MoHenApplication.USER_BROADCAST_KEY_IP), Integer.parseInt(getIntent().getStringExtra("port")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
