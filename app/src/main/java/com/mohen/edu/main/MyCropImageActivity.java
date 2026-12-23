package com.mohen.edu.main;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.practice.crop.CropImageView;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.view.CommonProgressDialog;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public class MyCropImageActivity extends BaseActivity {
    public static final String KEY_TYPE = "screen";
    public static final int TYPE_LANDSCAPE = 0;
    public static final int TYPE_PORTRAIT = 1;
    private CropImageView cropImage;
    private CommonProgressDialog mDilaog;
    private Bitmap source;
    private boolean isSaving = false;
    private int type = 0;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
        this.cropImage.setOnCropImageCompleteListener(new CropImageView.OnCropImageCompleteListener() { // from class: com.mohen.edu.main.MyCropImageActivity.1
            @Override // com.mohen.practice.crop.CropImageView.OnCropImageCompleteListener
            public void onCropImageComplete(CropImageView cropImageView2, CropImageView.CropResult cropResult) {
                Bitmap bitmap;
                try {
                    if (cropResult.getError() == null) {
                        Uri uri = cropResult.getUri();
                        if (uri != null) {
                            bitmap = BitmapFactory.decodeStream(MyCropImageActivity.this.getContentResolver().openInputStream(uri));
                        } else {
                            bitmap = cropResult.getBitmap();
                        }
                        int i = intExtra;
                        if (i == 0 && intExtra2 == 0) {
                            if (bitmap != null) {
                                BitmapUtil.saveBitmap(stringExtra2, bitmap);
                            }
                        } else if (bitmap != null) {
                            BitmapUtil.saveBitmap(stringExtra2, bitmap, i, intExtra2);
                        }
                        Log.d("johnson", "crop bitmap width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight());
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        MyCropImageActivity.this.setSaving(false);
                        MyCropImageActivity.this.dismissDialog();
                        MyCropImageActivity.this.setResult(-1);
                        MyCropImageActivity.this.finish();
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        });
        this.cropImage.findViewById(R.id.btn_done).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MyCropImageActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MyCropImageActivity.this.isSaving()) {
                    return;
                }
                MyCropImageActivity.this.setSaving(true);
                MyCropImageActivity.this.cropImage.getCroppedImageAsync();
                MyCropImageActivity.this.showDialog();
            }
        });
        this.cropImage.findViewById(R.id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MyCropImageActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyCropImageActivity.this.setResult(0);
                MyCropImageActivity.this.finish();
            }
        });
        this.cropImage.findViewById(R.id.btn_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MyCropImageActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyCropImageActivity.this.cropImage.rotateImage(90);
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

    @Override // com.mohen.edu.main.BaseActivity
    public void dismissDialog() {
        CommonProgressDialog commonProgressDialog = this.mDilaog;
        if (commonProgressDialog != null) {
            commonProgressDialog.dismiss();
        }
    }

    public boolean isSaving() {
        return this.isSaving;
    }

    public void setSaving(boolean z) {
        this.isSaving = z;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.source;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.source.recycle();
    }
}
