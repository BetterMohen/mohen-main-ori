package com.mohen.practice.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.CommonUriUtils;
import com.mohen.practice.utils.OpencvHelper;
import com.mohen.practice.utils.ViewUtil;
import com.mohen.practice.view.MyCropView;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoActivity extends BaseAppcompatActivity implements View.OnClickListener, MyCropView.CropImageCallback {
    public static final int REQUEST_CODE = 11;
    public static final int TYPE_SELF_CAPTURE = 0;
    public static final int TYPE_TRANSFER_SEND = 1;
    private Bitmap bitmap;
    private MyCropView cropView;
    private ImageView ivCropStatus;
    private ImageView ivSureCrop;
    private OpencvHelper mOpencvHelper;
    private String path;
    private String tempUUID;
    private int type = 0;
    private boolean begin = false;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_layout);
        initView();
    }

    private void init() {
        int intExtra = getIntent().getIntExtra("type", 0);
        this.type = intExtra;
        if (intExtra == 0) {
            String stringExtra = getIntent().getStringExtra("path");
            this.path = stringExtra;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(stringExtra);
            this.bitmap = bitmapDecodeFile;
            this.cropView.setBitmap(bitmapDecodeFile);
            return;
        }
        if (intExtra == 1) {
            String stringExtra2 = getIntent().getStringExtra("path");
            this.path = stringExtra2;
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(stringExtra2);
            this.bitmap = bitmapDecodeFile2;
            this.cropView.setBitmap(bitmapDecodeFile2);
            this.mOpencvHelper = new OpencvHelper();
            Toast.makeText(this, "正在检测答题区域...", 0).show();
            this.mOpencvHelper.setCallback(new OpencvHelper.OpencvHelperCallback() { // from class: com.mohen.practice.activity.PhotoActivity.1
                @Override // com.mohen.practice.utils.OpencvHelper.OpencvHelperCallback
                public void findAllEdges(List<RectF> rects, int width, int height) {
                    PhotoActivity.this.cropView.setCropList(rects);
                }
            });
            this.mOpencvHelper.deal(this, this.path);
        }
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        showAllScreen();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        RectF viewRectOnScreen = ViewUtil.getViewRectOnScreen(this.cropView);
        this.cropView.setSize((int) viewRectOnScreen.width(), (int) viewRectOnScreen.height());
        if (this.begin) {
            return;
        }
        init();
        this.begin = true;
    }

    private void initView() {
        MyCropView myCropView = (MyCropView) findViewById(R.id.cropView);
        this.cropView = myCropView;
        myCropView.setCropImageCallback(this);
        ImageView imageView = (ImageView) findViewById(R.id.ivSureCrop);
        this.ivSureCrop = imageView;
        imageView.setOnClickListener(this);
        if (MyApplication.getUiMode() == 0) {
            this.ivSureCrop.setImageResource(R.drawable.sure_crop_image);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivSureCrop.setImageResource(R.drawable.sure_crop_image_eyes);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.ivCaptureStatus);
        this.ivCropStatus = imageView2;
        imageView2.setOnClickListener(this);
    }

    private void capturePicture() {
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
        intent2.putExtra("output", CommonUriUtils.getUri(this, intent2, file2));
        intent2.putExtra("return-data", false);
        startActivityForResult(intent2, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.d("johnson", "onActivityResult resuleCode = " + resultCode);
        if (resultCode == -1) {
            if (requestCode == 0) {
                Log.d("johnson", "will set cropview bitmap");
                this.cropView.setBitmap(BitmapFactory.decodeFile(PracticeHelper.getLocalTempPhotoPath(this.tempUUID)));
            }
        } else if (resultCode == 0) {
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        MyCropView myCropView;
        if (v.getId() == R.id.ivSureCrop) {
            Toast.makeText(MyApplication.getUseContext(), "正在保存图片，请稍候...", 1).show();
            this.cropView.cropBitmap();
            return;
        }
        if (v.getId() != R.id.ivCaptureStatus || (myCropView = this.cropView) == null) {
            return;
        }
        if (myCropView.getCaptureStatus()) {
            this.cropView.setCaptureStatus(false);
            if (MyApplication.getUiMode() == 0) {
                this.ivCropStatus.setImageResource(R.drawable.capture_forbid);
                return;
            } else {
                if (MyApplication.getUiMode() == 1) {
                    this.ivCropStatus.setImageResource(R.drawable.capture_forbid_eyes);
                    return;
                }
                return;
            }
        }
        this.cropView.setCaptureStatus(true);
        if (MyApplication.getUiMode() == 0) {
            this.ivCropStatus.setImageResource(R.drawable.capture_allow);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivCropStatus.setImageResource(R.drawable.capture_allow_eyes);
        }
    }

    @Override // com.mohen.practice.view.MyCropView.CropImageCallback
    public void cropAchieve() {
        setResult(-1);
        finish();
    }

    public void showAllScreen() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.bitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.bitmap.recycle();
    }
}
