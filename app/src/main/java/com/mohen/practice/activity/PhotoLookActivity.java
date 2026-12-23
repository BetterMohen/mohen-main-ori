package com.mohen.practice.activity;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.mohen.practice.R;
import com.mohen.practice.utils.TouchListener;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoLookActivity extends AppCompatActivity {
    private ImageView ivImage;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_look);
        ImageView imageView = (ImageView) findViewById(R.id.ivImage);
        this.ivImage = imageView;
        imageView.setOnTouchListener(new TouchListener(this.ivImage));
        String stringExtra = getIntent().getStringExtra("path");
        if (new File(stringExtra).exists()) {
            this.ivImage.setImageBitmap(BitmapFactory.decodeFile(stringExtra));
        }
    }
}
