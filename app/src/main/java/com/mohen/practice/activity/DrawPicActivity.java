package com.mohen.practice.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.MyCaptureHelper;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes2.dex */
public class DrawPicActivity extends BaseAppcompatActivity implements View.OnClickListener {
    private long clearInkTime = 0;
    private ImageView ivImage;
    private LinearLayout llAll;
    private InkView mInkView;
    private String md5;
    private RelativeLayout rlContentLayout;
    private RelativeLayout rlWriteCancel;
    private RelativeLayout rlWriteClear;
    private RelativeLayout rlWriteEraser;
    private RelativeLayout rlWritePen;
    private RelativeLayout rlWriteSave;
    private RelativeLayout rlWriteSettings;
    private TextView tvWriteEraserText;
    private TextView tvWritePenText;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_draw_pic_layout);
        initView();
    }

    private void initView() {
        this.llAll = (LinearLayout) findViewById(R.id.llAll);
        this.rlContentLayout = (RelativeLayout) findViewById(R.id.rlContentLayout);
        this.rlWritePen = (RelativeLayout) findViewById(R.id.rlWritePen);
        this.tvWritePenText = (TextView) findViewById(R.id.tvWritePenText);
        this.rlWriteEraser = (RelativeLayout) findViewById(R.id.rlWriteEraser);
        this.tvWriteEraserText = (TextView) findViewById(R.id.tvWriteEraserText);
        this.rlWriteClear = (RelativeLayout) findViewById(R.id.rlWriteClear);
        this.rlWriteSettings = (RelativeLayout) findViewById(R.id.rlWriteSettings);
        this.rlWriteCancel = (RelativeLayout) findViewById(R.id.rlWriteCancel);
        this.rlWriteSave = (RelativeLayout) findViewById(R.id.rlWriteSave);
        this.rlWritePen.setOnClickListener(this);
        this.rlWriteEraser.setOnClickListener(this);
        this.rlWriteClear.setOnClickListener(this);
        this.rlWriteSettings.setOnClickListener(this);
        this.rlWriteCancel.setOnClickListener(this);
        this.rlWriteSave.setOnClickListener(this);
        this.ivImage = (ImageView) findViewById(R.id.ivImage);
        InkView inkView = (InkView) findViewById(R.id.surface);
        this.mInkView = inkView;
        inkView.setStrokeColor(-16777216);
        this.mInkView.setAllowEdit(true);
        this.mInkView.setStrokeWidth(4.0f);
        if (MyApplication.getDeviceStyle() == 47 || MyApplication.getDeviceStyle() == 32) {
            this.mInkView.setStrokeWidth(20.0f);
        }
        this.mInkView.setUserId(getIntent().getStringExtra(MyCaptureHelper.KEY_USER_ID));
        this.md5 = getIntent().getStringExtra(MyCaptureHelper.KEY_MD5);
        if (InkView.getMode() == InkInputMode.INKING) {
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_select);
            this.tvWritePenText.setTextColor(-1);
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWriteEraserText.setTextColor(getResources().getColor(R.color.green));
        } else {
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWritePenText.setTextColor(getResources().getColor(R.color.green));
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_select);
            this.tvWriteEraserText.setTextColor(-1);
        }
        if (getIntent().getBooleanExtra("isNew", true)) {
            goToCrop();
        } else {
            this.ivImage.setImageBitmap(BitmapFactory.decodeFile(MyCaptureHelper.getCaptureCropFilePath(this.md5)));
            this.mInkView.load(MyCaptureHelper.getInkFilePath(this.md5));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.rlWritePen) {
            InkView.setMode(InkInputMode.INKING);
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_select);
            this.tvWritePenText.setTextColor(-1);
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWriteEraserText.setTextColor(getResources().getColor(R.color.green));
            return;
        }
        if (view.getId() == R.id.rlWriteEraser) {
            InkView.setMode(InkInputMode.ERASING);
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWritePenText.setTextColor(getResources().getColor(R.color.green));
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_select);
            this.tvWriteEraserText.setTextColor(-1);
            return;
        }
        if (view.getId() == R.id.rlWriteClear) {
            if (System.currentTimeMillis() - this.clearInkTime < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                this.mInkView.clear();
                return;
            } else {
                this.clearInkTime = System.currentTimeMillis();
                Toast.makeText(this, "请再次点击'清除'来清除面板上的全部书写笔迹", 0).show();
                return;
            }
        }
        if (view.getId() == R.id.rlWriteSettings) {
            MoHenPractice.me().showPenSettings(this.llAll, this.mInkView);
            return;
        }
        if (view.getId() == R.id.rlWriteCancel) {
            setResult(0);
            finish();
            return;
        }
        if (view.getId() == R.id.rlWriteSave) {
            Log.d("johnson", "save ink data");
            this.mInkView.save(MyCaptureHelper.getInkFilePath(this.md5));
            Bitmap viewBitmap = MyCaptureHelper.getViewBitmap(this.llAll);
            int left = this.ivImage.getLeft();
            int top = this.ivImage.getTop() + this.rlContentLayout.getTop();
            Log.d("johnson", "image x = " + this.ivImage.getLeft() + ", y = " + this.ivImage.getTop() + ", width = " + this.ivImage.getWidth() + ", height = " + this.ivImage.getHeight());
            int width = this.ivImage.getWidth();
            int height = this.ivImage.getHeight();
            if (this.mInkView.isEmpty()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewBitmap, left, top, width, height);
                BitmapUtil.saveBitmap(MyCaptureHelper.getCombineFilePath(this.md5), bitmapCreateBitmap);
                if (!bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
            } else {
                Rect strokeEdge = this.mInkView.getStrokeEdge();
                int iMin = Math.min(left, strokeEdge.left);
                int iMin2 = Math.min(top, strokeEdge.top + this.rlContentLayout.getTop());
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(viewBitmap, iMin, iMin2, Math.max(left + width, strokeEdge.left + strokeEdge.width()) - iMin, Math.max(top + height, (strokeEdge.top + this.rlContentLayout.getTop()) + strokeEdge.height()) - iMin2);
                BitmapUtil.saveBitmap(MyCaptureHelper.getCombineFilePath(this.md5), bitmapCreateBitmap2);
                if (!bitmapCreateBitmap2.isRecycled()) {
                    bitmapCreateBitmap2.recycle();
                }
            }
            if (!viewBitmap.isRecycled()) {
                viewBitmap.recycle();
            }
            setResult(-1);
            finish();
        }
    }

    private void goToCrop() {
        Intent intent = new Intent(this, (Class<?>) SingleCropImageActivity.class);
        intent.putExtra("path", MyCaptureHelper.getCaptureFilePath(this.md5));
        intent.putExtra("savePath", MyCaptureHelper.getCaptureCropFilePath(this.md5));
        startActivityForResult(intent, 108);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("johnson", "onActivityResult requestCode is " + requestCode + ", result code is " + resultCode);
        if (resultCode != -1) {
            if (resultCode == 0) {
                Log.d("johnson", "DrawPic requestCode is " + requestCode + ", resultCode is " + resultCode);
                setResult(resultCode);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 108) {
            try {
                this.ivImage.setImageBitmap(BitmapFactory.decodeFile(MyCaptureHelper.getCaptureCropFilePath(this.md5)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
