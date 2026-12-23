package com.mohen.edu.main;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import com.mohen.edu.main.util.BitmapUtil;

/* JADX INFO: loaded from: classes.dex */
public class ViewPictureActivity extends BaseActivity implements View.OnClickListener {
    private Button btnBack;
    private Button btnLarge;
    private Button btnRestore;
    private Button btnSmall;
    private ImageView ivBackground;
    private float scale = 1.0f;
    private Bitmap bitmap = null;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_view_picture);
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
        this.ivBackground = (ImageView) findViewById(R.id.ivBackground);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(getIntent().getStringExtra("path"));
        this.bitmap = bitmapDecodeFile;
        this.ivBackground.setImageBitmap(bitmapDecodeFile);
        this.btnBack = (Button) findViewById(R.id.btnBack);
        this.btnLarge = (Button) findViewById(R.id.btnLarge);
        this.btnSmall = (Button) findViewById(R.id.btnSmall);
        this.btnRestore = (Button) findViewById(R.id.btnRestore);
        this.btnBack.setOnClickListener(this);
        this.btnLarge.setOnClickListener(this);
        this.btnSmall.setOnClickListener(this);
        this.btnRestore.setOnClickListener(this);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.btnLarge) {
            float f = this.scale;
            if (f < 4.0f) {
                float f2 = f + 0.1f;
                this.scale = f2;
                this.ivBackground.setImageBitmap(BitmapUtil.getScaleBitmap(this.bitmap, f2));
                return;
            }
            Toast.makeText(this, "不能继续放大了", 0).show();
            return;
        }
        if (view.getId() == R.id.btnSmall) {
            float f3 = this.scale;
            if (f3 > 0.1d) {
                float f4 = f3 - 0.1f;
                this.scale = f4;
                this.ivBackground.setImageBitmap(BitmapUtil.getScaleBitmap(this.bitmap, f4));
                return;
            }
            Toast.makeText(this, "不能继续缩小了", 0).show();
            return;
        }
        if (view.getId() == R.id.btnRestore) {
            this.scale = 1.0f;
            this.ivBackground.setImageBitmap(this.bitmap);
        } else if (view.getId() == R.id.btnBack) {
            finish();
        }
    }
}
