package com.mohen.practice.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.StringUtils;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoCaptureActivity extends BaseAppcompatActivity {
    private ImageView ivImage;
    private String tempUUID;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_capture);
        capturePicture();
        initView();
    }

    private void initView() {
        this.ivImage = (ImageView) findViewById(R.id.ivImage);
    }

    private void capturePicture() {
        Uri uriFromFile;
        if (MyApplication.getDeviceStyle() == 43) {
            this.tempUUID = Config.getRandomString();
            File file = new File(PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
            if (!file.exists()) {
                file.delete();
            }
            Intent intent = new Intent(this, (Class<?>) M10PhotoActivity.class);
            intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, file.getPath());
            intent.putExtra("requestCode", 0);
            startActivityForResult(intent, 0);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.media.action.IMAGE_CAPTURE");
        intent2.addCategory("android.intent.category.DEFAULT");
        this.tempUUID = Config.getRandomString();
        File file2 = new File(PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
        if (!file2.exists()) {
            file2.delete();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(this, StringUtils.getPorviderString(), file2);
        } else {
            uriFromFile = Uri.fromFile(file2);
        }
        intent2.putExtra("output", uriFromFile);
        intent2.putExtra("return-data", false);
        startActivityForResult(intent2, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0 && resultCode == -1) {
            this.ivImage.setImageURI(Uri.parse("file://" + PracticeHelper.getLocalTempPhotoPath(this.tempUUID)));
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
