package com.mohen.edu.main;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.UriUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PhotoHomeworkActivity extends BaseActivity {
    public static final String PICTURE_NAME = Environment.getExternalStorageDirectory() + "/mohen/homework_pic.png";
    public static final int REQUEST_CAMERA = 0;
    private Button btnTakePhoto;
    private ImageView ivImage;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_photo_homework_layout);
        this.ivImage = (ImageView) findViewById(R.id.ivImage);
        Button button = (Button) findViewById(R.id.btnTakePhoto);
        this.btnTakePhoto = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.PhotoHomeworkActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhotoHomeworkActivity.this.callTakePicture();
            }
        });
    }

    public void callTakePicture() {
        if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
            Intent intent = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
            intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, PICTURE_NAME);
            intent.putExtra("requestCode", 0);
            startActivityForResult(intent, 0);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.media.action.IMAGE_CAPTURE");
        intent2.addCategory("android.intent.category.DEFAULT");
        File file = new File(PICTURE_NAME);
        if (!file.exists()) {
            file.delete();
        }
        Uri uri = UriUtils.getUri(this.mContext, intent2, file);
        intent2.putExtra("output", uri);
        intent2.putExtra("return-data", false);
        if (Build.VERSION.SDK_INT >= 29) {
            grantUriPermission(getPackageName(), uri, 1);
            intent2.setFlags(1);
        }
        startActivityForResult(intent2, 0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr == null || iArr.length == 0 || i != 10002) {
            return;
        }
        if (iArr[0] == -1 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授权");
            return;
        }
        if (iArr[0] == 0 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授予读写存在空间权限");
            return;
        }
        if (iArr[0] == -1 && iArr[1] == 0) {
            MoHenApplication.moHenSelf.showToast("用户未授予拍照权限");
        } else if (iArr[0] == 0 && iArr[1] == 0) {
            callTakePicture();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }
}
