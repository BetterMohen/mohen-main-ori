package com.mohen.edu.main;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.loopj.android.http.AsyncHttpResponseHandler;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes.dex */
public class NetTestActivity extends BaseActivity {
    private AsyncHttpResponseHandler responseHandler = new AsyncHttpResponseHandler() { // from class: com.mohen.edu.main.NetTestActivity.4
        @Override // com.loopj.android.http.AsyncHttpResponseHandler
        public void onSuccess(int i, Header[] headerArr, byte[] bArr) {
            super.onSuccess(i, headerArr, bArr);
            Log.d("johnson", "AsyncHttp访问成功");
        }

        @Override // com.loopj.android.http.AsyncHttpResponseHandler
        public void onFailure(int i, Header[] headerArr, byte[] bArr, Throwable th) {
            super.onFailure(i, headerArr, bArr, th);
            Log.d("johnson", "AsyncHttp访问失败：" + th.getMessage());
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.net_test_activity_layout);
        ((Button) findViewById(R.id.btnNetTest1)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NetTestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        ((Button) findViewById(R.id.btnNetTest2)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NetTestActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        ((Button) findViewById(R.id.btnNetTest3)).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.NetTestActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    private void executeTest3() {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.NetTestActivity.5
            @Override // java.lang.Runnable
            public void run() {
            }
        }).start();
    }
}
