package com.mohen.practice.activity;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenCapActivity extends BaseAppcompatActivity {
    private ImageView ivImage;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen_cap_layout);
        this.ivImage = (ImageView) findViewById(R.id.ivImage);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("bitmap");
        this.ivImage.setImageBitmap(BitmapFactory.decodeByteArray(byteArrayExtra, 0, byteArrayExtra.length));
    }
}
