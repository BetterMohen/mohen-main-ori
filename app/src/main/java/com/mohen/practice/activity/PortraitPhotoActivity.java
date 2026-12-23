package com.mohen.practice.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.OpencvUtils;
import com.mohen.practice.utils.StringUtils;
import com.mohen.practice.utils.ViewUtil;
import com.mohen.practice.view.MyCorrectView;
import com.mohen.practice.view.MyCropView;
import java.io.File;
import org.opencv.core.Point;

/* JADX INFO: loaded from: classes2.dex */
public class PortraitPhotoActivity extends BaseAppcompatActivity implements View.OnClickListener, MyCropView.CropImageCallback {
    private RectF bitmapRect;
    private MyCorrectView correctView;
    private ImageView ivRotate;
    private ImageView ivSureCrop;
    private OpencvUtils mOpencvUtils;
    private String tempUUID;
    protected String[] cameraPermission = {"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"};
    private int angle = 0;
    private Bitmap correctBitmap = null;
    private int type = 0;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portrait_photo_layout);
        initView();
        this.type = getIntent().getIntExtra("type", 0);
        this.mOpencvUtils = new OpencvUtils();
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, this.cameraPermission[0]) != 0) {
                ActivityCompat.requestPermissions(this, this.cameraPermission, 100);
                return;
            } else {
                capturePicture();
                return;
            }
        }
        capturePicture();
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        showAllScreen();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        this.bitmapRect = ViewUtil.getViewRectOnScreen(this.correctView);
        Log.d("johnson", "bitmapRect width is " + this.bitmapRect.width() + ",height is " + this.bitmapRect.height());
        this.correctView.setSize((int) this.bitmapRect.width(), (int) this.bitmapRect.height());
    }

    private void initView() {
        this.correctView = (MyCorrectView) findViewById(R.id.correctView);
        ImageView imageView = (ImageView) findViewById(R.id.ivSureCrop);
        this.ivSureCrop = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivRotate);
        this.ivRotate = imageView2;
        imageView2.setOnClickListener(this);
        if (MyApplication.getUiMode() == 0) {
            this.ivSureCrop.setImageResource(R.drawable.sure_crop_image);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivSureCrop.setImageResource(R.drawable.sure_crop_image_eyes);
        }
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
        Log.d("johnson", "onActivityResult resuleCode = " + resultCode);
        if (resultCode == -1) {
            if (requestCode == 0) {
                if (MyApplication.isIsOld()) {
                    int i = this.type;
                    if (i == 1) {
                        final Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
                        this.correctView.setBitmap(bitmapDecodeFile);
                        Toast.makeText(this, "请稍等，准备矫正图片...", 1).show();
                        this.mOpencvUtils.setOpencvCallback(new OpencvUtils.OpencvCallback() { // from class: com.mohen.practice.activity.PortraitPhotoActivity.1
                            @Override // com.mohen.practice.utils.OpencvUtils.OpencvCallback
                            public void getEdge(Point[] points) {
                                PortraitPhotoActivity.this.correctView.setEdgePoints(points);
                                Toast.makeText(PortraitPhotoActivity.this, "正在矫正...", 0).show();
                                new Thread(new Runnable() { // from class: com.mohen.practice.activity.PortraitPhotoActivity.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        PortraitPhotoActivity.this.mOpencvUtils.transfer(PracticeHelper.getLocalTempPhotoPath(PortraitPhotoActivity.this.tempUUID), PortraitPhotoActivity.this.correctView.getEdgePoints());
                                    }
                                }).start();
                            }
                        });
                        this.mOpencvUtils.setTransferCallback(new OpencvUtils.TransferCallback() { // from class: com.mohen.practice.activity.PortraitPhotoActivity.2
                            @Override // com.mohen.practice.utils.OpencvUtils.TransferCallback
                            public void transferOver(String path) {
                                if (!bitmapDecodeFile.isRecycled()) {
                                    bitmapDecodeFile.recycle();
                                }
                                Intent intent = new Intent(PortraitPhotoActivity.this, (Class<?>) NewPhotoActivity.class);
                                intent.putExtra("path", path);
                                intent.putExtra("type", 1);
                                PortraitPhotoActivity.this.startActivity(intent);
                                PortraitPhotoActivity.this.finish();
                            }
                        });
                        new Thread(new Runnable() { // from class: com.mohen.practice.activity.PortraitPhotoActivity.3
                            @Override // java.lang.Runnable
                            public void run() {
                                OpencvUtils opencvUtils = PortraitPhotoActivity.this.mOpencvUtils;
                                PortraitPhotoActivity portraitPhotoActivity = PortraitPhotoActivity.this;
                                opencvUtils.findCorners(portraitPhotoActivity, PracticeHelper.getLocalTempPhotoPath(portraitPhotoActivity.tempUUID));
                            }
                        }).start();
                    } else if (i == 0) {
                        Intent intent = new Intent(this, (Class<?>) NewPhotoActivity.class);
                        intent.putExtra("path", PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
                        intent.putExtra("type", 0);
                        startActivity(intent);
                        finish();
                    }
                } else {
                    Intent intent2 = new Intent(this, (Class<?>) TerminatePhotoActivity.class);
                    intent2.putExtra("path", PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
                    startActivity(intent2);
                    finish();
                }
            } else if (requestCode == 100) {
                capturePicture();
            }
        } else if (resultCode == 0) {
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == R.id.ivSureCrop) {
            Log.d("johnson", "click sure crop");
            this.mOpencvUtils.setTransferCallback(new OpencvUtils.TransferCallback() { // from class: com.mohen.practice.activity.PortraitPhotoActivity.4
                @Override // com.mohen.practice.utils.OpencvUtils.TransferCallback
                public void transferOver(String path) {
                    Intent intent = new Intent(PortraitPhotoActivity.this, (Class<?>) NewPhotoActivity.class);
                    intent.putExtra("path", path);
                    intent.putExtra("type", 1);
                    PortraitPhotoActivity.this.startActivity(intent);
                    PortraitPhotoActivity.this.finish();
                }
            });
            this.mOpencvUtils.transfer(PracticeHelper.getLocalTempPhotoPath(this.tempUUID), this.correctView.getEdgePoints());
        } else if (v.getId() == R.id.ivRotate) {
            int i = this.angle + 90;
            this.angle = i;
            Bitmap bitmapRotaingImageView = BitmapUtil.rotaingImageView(i, BitmapFactory.decodeFile(PracticeHelper.getLocalTempPhotoPath(this.tempUUID)));
            this.correctBitmap = bitmapRotaingImageView;
            this.correctView.setBitmap(bitmapRotaingImageView);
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
        Bitmap bitmap = this.correctBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.correctBitmap.recycle();
    }
}
