package com.mohen.practice.activity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.crop.CropImageView;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.view.CommonProgressDialog;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
public class SingleCropImageActivity extends BaseAppcompatActivity {
    private CropImageView cropImage;
    private boolean isSaving = false;
    private CommonProgressDialog mDilaog;
    private Bitmap source;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_crop_layout);
        CommonProgressDialog commonProgressDialog = new CommonProgressDialog(this);
        this.mDilaog = commonProgressDialog;
        commonProgressDialog.setTitle("提示");
        this.mDilaog.setMessage("正在保存截图，请稍候...");
        String stringExtra = getIntent().getStringExtra("path");
        final String stringExtra2 = getIntent().getStringExtra("savePath");
        final int intExtra = getIntent().getIntExtra(HtmlTags.WIDTH, 0);
        final int intExtra2 = getIntent().getIntExtra(HtmlTags.HEIGHT, 0);
        CropImageView cropImageView = (CropImageView) findViewById(R.id.cropView);
        this.cropImage = cropImageView;
        cropImageView.setImageBitmap(BitmapFactory.decodeFile(stringExtra));
        this.cropImage.setOnCropImageCompleteListener(new CropImageView.OnCropImageCompleteListener() { // from class: com.mohen.practice.activity.SingleCropImageActivity.1
            @Override // com.mohen.practice.crop.CropImageView.OnCropImageCompleteListener
            public void onCropImageComplete(CropImageView view, CropImageView.CropResult result) {
                Bitmap bitmap;
                try {
                    if (result.getError() == null) {
                        Uri uri = result.getUri();
                        Bitmap practiceBitmap = null;
                        if (uri != null) {
                            bitmap = BitmapFactory.decodeStream(SingleCropImageActivity.this.getContentResolver().openInputStream(uri));
                        } else {
                            bitmap = result.getBitmap();
                        }
                        int i = intExtra;
                        if (i == 0 && intExtra2 == 0) {
                            if (bitmap != null) {
                                if (MyApplication.getDeviceStyle() == 40) {
                                    practiceBitmap = BitmapUtil.getPracticeBitmapC5E(bitmap);
                                    BitmapUtil.saveBitmap(stringExtra2, practiceBitmap);
                                } else {
                                    practiceBitmap = BitmapUtil.getPracticeBitmap(bitmap);
                                    BitmapUtil.saveBitmap(stringExtra2, practiceBitmap);
                                }
                            }
                        } else if (bitmap != null) {
                            BitmapUtil.saveBitmap(stringExtra2, bitmap, i, intExtra2);
                        }
                        Log.d("johnson", "crop bitmap width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight());
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        if (practiceBitmap != null && !practiceBitmap.isRecycled()) {
                            practiceBitmap.recycle();
                        }
                        SingleCropImageActivity.this.setSaving(false);
                        SingleCropImageActivity.this.dismissDialog();
                        SingleCropImageActivity.this.setResult(-1);
                        SingleCropImageActivity.this.finish();
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        });
        this.cropImage.findViewById(R.id.btn_done).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.SingleCropImageActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SingleCropImageActivity.this.isSaving()) {
                    return;
                }
                SingleCropImageActivity.this.setSaving(true);
                SingleCropImageActivity.this.cropImage.getCroppedImageAsync();
                SingleCropImageActivity.this.showDialog();
            }
        });
        this.cropImage.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.SingleCropImageActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SingleCropImageActivity.this.setResult(0);
                SingleCropImageActivity.this.finish();
            }
        });
        this.cropImage.findViewById(R.id.btn_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.SingleCropImageActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SingleCropImageActivity.this.cropImage.rotateImage(90);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog() {
        CommonProgressDialog commonProgressDialog = this.mDilaog;
        if (commonProgressDialog != null) {
            commonProgressDialog.refreshView();
            this.mDilaog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog() {
        CommonProgressDialog commonProgressDialog = this.mDilaog;
        if (commonProgressDialog != null) {
            commonProgressDialog.dismiss();
        }
    }

    public boolean isSaving() {
        return this.isSaving;
    }

    public void setSaving(boolean saving) {
        this.isSaving = saving;
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.source;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.source.recycle();
    }
}
