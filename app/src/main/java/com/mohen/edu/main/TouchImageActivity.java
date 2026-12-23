package com.mohen.edu.main;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import com.mohen.edu.main.listener.MyOnTouchListener;

/* JADX INFO: loaded from: classes.dex */
public class TouchImageActivity extends BaseActivity {
    private Button btnRotateLeft;
    private Button btnRotateRight;
    private ImageView ivImage;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_touch_layout);
        initView();
        init();
    }

    private void initView() {
        this.btnRotateLeft = (Button) findViewById(R.id.btnRotateLeft);
        this.btnRotateRight = (Button) findViewById(R.id.btnRotateRight);
        ImageView imageView = (ImageView) findViewById(R.id.ivImage);
        this.ivImage = imageView;
        imageView.setImageBitmap(BitmapFactory.decodeFile("/sdcard/mohen/photo/local/364911999.pho"));
    }

    private void init() {
        MyOnTouchListener myOnTouchListener = new MyOnTouchListener();
        myOnTouchListener.setResource(this.ivImage);
        this.ivImage.setOnTouchListener(myOnTouchListener);
    }
}
