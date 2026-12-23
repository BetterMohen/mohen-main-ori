package com.mohen.edu.main;

import android.app.ScreencapManager;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class TestCapScreenActivity extends BaseActivity implements View.OnClickListener {
    public static final int MSG_CAPTURE_SCREEN = 0;
    private Button btnCapSingle;
    private Button btnStartCapMore;
    private Button btnStopCapMore;
    private ScreencapManager mCapManager;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.TestCapScreenActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                TestCapScreenActivity.this.captureScreen();
                sendEmptyMessageDelayed(0, 300L);
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test_cap_screen);
        initView();
        init();
    }

    private void initView() {
        this.btnCapSingle = (Button) findViewById(R.id.btnCapSingle);
        this.btnStartCapMore = (Button) findViewById(R.id.btnStartCapMore);
        this.btnStopCapMore = (Button) findViewById(R.id.btnStopCapMore);
        this.btnCapSingle.setOnClickListener(this);
        this.btnStartCapMore.setOnClickListener(this);
        this.btnStopCapMore.setOnClickListener(this);
    }

    private void init() {
        if (DevicesModel.getDeviceStyle() == 7) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap_service");
        } else if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == R.id.btnCapSingle) {
            byte[] screencap = this.mCapManager.getScreencap();
            BitmapFactory.decodeByteArray(screencap, 0, screencap.length);
        } else if (id == R.id.btnStartCapMore) {
            this.mHandler.sendEmptyMessage(0);
        } else {
            if (id != R.id.btnStopCapMore) {
                return;
            }
            this.mHandler.removeMessages(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void captureScreen() {
        byte[] screencap = this.mCapManager.getScreencap();
        Log.d("johnson", "capture screen result is " + screencap);
        if (screencap != null) {
            FileUtil.saveCapLog(DateUtil.getCurrentDetailTime() + ":capture screen result is " + screencap + StringUtils.LF);
        } else {
            FileUtil.saveCapLog(DateUtil.getCurrentDetailTime() + ":capture screen result is null\n");
            this.mHandler.removeMessages(0);
        }
    }
}
