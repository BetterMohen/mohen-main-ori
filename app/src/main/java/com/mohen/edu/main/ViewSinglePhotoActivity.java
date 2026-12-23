package com.mohen.edu.main;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import com.mohen.edu.main.util.PenUtils;
import com.mohen.edu.main.view.CloseFingerWirte;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;

/* JADX INFO: loaded from: classes.dex */
public class ViewSinglePhotoActivity extends BaseActivity {
    private CloseFingerWirte cfwLayout;
    private int curStatus;
    private boolean isExist;
    private ImageView ivBackground;
    private String path;
    private InkView surface;
    private String url;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "ViewSinglePhotoActivity onCreate");
        setContentView(R.layout.activity_single_photo);
        init();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        }
    }

    private void init() {
        this.cfwLayout = (CloseFingerWirte) findViewById(R.id.cfwLayout);
        this.ivBackground = (ImageView) findViewById(R.id.ivBackground);
        this.surface = (InkView) findViewById(R.id.surface);
        InkView.setMode(InkInputMode.INKING);
        PenUtils.setPenStrokeSize(this.surface);
        this.curStatus = getIntent().getIntExtra("status", 0);
        this.path = getIntent().getStringExtra("path");
        this.url = getIntent().getStringExtra("url");
        boolean booleanExtra = getIntent().getBooleanExtra("isExist", false);
        this.isExist = booleanExtra;
        int i = this.curStatus;
        if (i == 0) {
            this.ivBackground.setImageBitmap(BitmapFactory.decodeFile(this.path));
            return;
        }
        if (i == 1) {
            if (booleanExtra) {
                this.ivBackground.setImageBitmap(BitmapFactory.decodeFile(this.path));
                return;
            }
            try {
                this.ivBackground.setImageURI(Uri.parse(this.url));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
