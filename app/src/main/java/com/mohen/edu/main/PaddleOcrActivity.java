package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.util.BitmapUtil;

/* JADX INFO: loaded from: classes.dex */
public class PaddleOcrActivity extends BaseActivity {
    public static final String BROADCST_KEY = "com.mohen.edu.main.ocrResult";
    private Button btnReg;
    private IntentFilter mFilter;
    private PaddleBroadcastReceiver mOcrReceiver;
    private TextView tvResult;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.actvitiy_paddle_ocr_layout);
        this.mOcrReceiver = new PaddleBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("com.mohen.edu.main.ocrResult");
        initView();
    }

    private void initView() {
        this.btnReg = (Button) findViewById(R.id.btnReg);
        this.tvResult = (TextView) findViewById(R.id.tvResult);
        this.btnReg.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PaddleOcrActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("com.mohen.paddle.doOcr");
                intent.setComponent(new ComponentName("com.mohen.paddle", "com.mohen.paddle.PaddleBroadcast"));
                intent.putExtra("data", BitmapUtil.scaleBitmapToSend("/sdcard/mohen/number.png"));
                intent.setPackage("com.mohen.paddle");
                PaddleOcrActivity.this.sendBroadcast(intent);
            }
        });
    }

    class PaddleBroadcastReceiver extends BroadcastReceiver {
        PaddleBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "receive broadcast " + intent.getAction().toString());
            if (intent.getAction().toString().equalsIgnoreCase("com.mohen.edu.main.ocrResult") && intent.getBooleanExtra("success", false)) {
                String string = JSONObject.parseObject(intent.getStringExtra("result")).getString("result");
                Log.d("johnson", "result is " + string + "length is " + string.trim().length());
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.mOcrReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.mOcrReceiver);
    }
}
