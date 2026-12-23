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
import com.cherry.cropper.view.MoreCropImageView;
import com.itextpdf.text.html.HtmlTags;
import com.loopj.android.http.RequestParams;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.OpencvAutoUtils;
import com.mohen.practice.utils.OpencvTools;
import com.mohen.practice.utils.ViewUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.protocol.HTTP;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TerminatePhotoActivity extends BaseAppcompatActivity implements View.OnClickListener, MoreCropImageView.CropImageCallback {
    public static final int REQUEST_CODE = 11;
    public static final int TYPE_SELF_CAPTURE = 0;
    public static final int TYPE_TRANSFER_SEND = 1;
    private Bitmap bitmap;
    private MoreCropImageView cropView;
    private ImageView ivAutoCrop;
    private ImageView ivCropRotate;
    private ImageView ivCropStatus;
    private ImageView ivSureCrop;
    private String path;
    private String tempUUID;
    private int type = 0;
    private boolean begin = false;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terminate_photo_layout);
        initView();
    }

    private void init() {
        String stringExtra = getIntent().getStringExtra("path");
        this.path = stringExtra;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(stringExtra);
        this.bitmap = bitmapDecodeFile;
        this.cropView.setImageBitmap(bitmapDecodeFile, true);
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        showAllScreen();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        ViewUtil.getViewRectOnScreen(this.cropView);
        if (this.begin) {
            return;
        }
        init();
        this.begin = true;
    }

    private void initView() {
        MoreCropImageView moreCropImageViewFindViewById = findViewById(R.id.cropView);
        this.cropView = moreCropImageViewFindViewById;
        moreCropImageViewFindViewById.setCropEnabled(true);
        this.cropView.setCropImageCallback(this);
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
        ImageView imageView3 = (ImageView) findViewById(R.id.ivAutoCrop);
        this.ivAutoCrop = imageView3;
        imageView3.setOnClickListener(this);
        if (MyApplication.getUiMode() == 0) {
            this.ivAutoCrop.setImageResource(R.drawable.auto_crop_image);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivAutoCrop.setImageResource(R.drawable.auto_crop_image_eyes);
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.ivCropRotate);
        this.ivCropRotate = imageView4;
        imageView4.setOnClickListener(this);
        if (MyApplication.getUiMode() == 0) {
            this.ivCropRotate.setImageResource(R.drawable.crop_rotate_image);
        } else {
            this.ivCropRotate.setImageResource(R.drawable.crop_rotate_image_eyes);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.d("johnson", "onActivityResult resuleCode = " + resultCode);
        if (resultCode == -1) {
            if (requestCode == 0) {
                Log.d("johnson", "will set cropview bitmap");
                this.cropView.setImageBitmap(BitmapFactory.decodeFile(PracticeHelper.getLocalTempPhotoPath(this.tempUUID)), true);
            }
        } else if (resultCode == 0) {
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        MoreCropImageView moreCropImageView;
        if (v.getId() == R.id.ivSureCrop) {
            Toast.makeText(MyApplication.getUseContext(), "正在保存图片，请稍候...", 1).show();
            this.cropView.cropImage();
        } else {
            if (v.getId() == R.id.ivCaptureStatus) {
                return;
            }
            if (v.getId() == R.id.ivAutoCrop) {
                Toast.makeText(this, "请稍候，正在截取答案区域", 1).show();
                capture(this.path);
            } else {
                if (v.getId() != R.id.ivCropRotate || (moreCropImageView = this.cropView) == null) {
                    return;
                }
                moreCropImageView.rotateImage(90);
            }
        }
    }

    public void cropEnd() {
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

    private void postBitmap(Bitmap bitmap) {
        try {
            RequestParams requestParams = new RequestParams();
            requestParams.add("cmd", Config.openAPI.cmd_value);
            requestParams.add("mode", Config.openAPI.mode_value);
            MyApplication myApplication = MyApplication.self;
            requestParams.add("key", MyApplication.getUserKey());
            requestParams.add("rid", Config.getRandomString());
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(MyApplication.getUrlHeader() + "?" + requestParams.toString()).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            byte[] bArrBitmapToBytes = BitmapUtil.bitmapToBytes(bitmap);
            httpURLConnection.setRequestProperty("Content-length", "" + bArrBitmapToBytes.length);
            httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
            httpURLConnection.setRequestProperty("Connection", HTTP.CONN_KEEP_ALIVE);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArrBitmapToBytes);
            outputStream.close();
            if (200 != httpURLConnection.getResponseCode()) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    stringBuffer.append(line).append(StringUtils.LF);
                } else {
                    bufferedReader.close();
                    Log.d("johnson", "submit bitmap result is " + stringBuffer.toString());
                    JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                    int i = jSONObject.getJSONObject("data").getInt("left");
                    int i2 = jSONObject.getJSONObject("data").getInt("top");
                    int i3 = jSONObject.getJSONObject("data").getInt(HtmlTags.WIDTH);
                    int i4 = jSONObject.getJSONObject("data").getInt(HtmlTags.HEIGHT);
                    Log.d("johnson", "left is " + i);
                    transferBitmap(i, i2, i3, i4);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void transferBitmap(int left, int top, int width, int height) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(BitmapFactory.decodeFile(this.path), left * 4, top * 4, width * 4, height * 4);
        this.cropView.setImageBitmap(bitmapCreateBitmap, true);
        OpencvTools opencvTools = new OpencvTools();
        opencvTools.setOpencvToolsCallback(new OpencvTools.OpencvToolsCallback() { // from class: com.mohen.practice.activity.TerminatePhotoActivity.1
            @Override // com.mohen.practice.utils.OpencvTools.OpencvToolsCallback
            public void findAllEdges(List<RectF> rects, int width2, int height2) {
                RectF showWindowRect = TerminatePhotoActivity.this.cropView.getShowWindowRect();
                float fWidth = showWindowRect.width() / width2;
                float fHeight = showWindowRect.height() / height2;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < rects.size(); i++) {
                    arrayList.add(new RectF((int) ((rects.get(i).left * fWidth) + showWindowRect.left), (int) ((rects.get(i).top * fHeight) + showWindowRect.top), (int) ((rects.get(i).right * fWidth) + showWindowRect.left), (int) ((rects.get(i).bottom * fHeight) + showWindowRect.top)));
                }
                TerminatePhotoActivity.this.cropView.setCropList(arrayList);
            }
        });
        opencvTools.init(this, bitmapCreateBitmap);
    }

    private void capture(final String file) {
        final OpencvAutoUtils opencvAutoUtils = new OpencvAutoUtils();
        opencvAutoUtils.setAutoCallback(new OpencvAutoUtils.OpencvAutoCallback() { // from class: com.mohen.practice.activity.TerminatePhotoActivity.2
            @Override // com.mohen.practice.utils.OpencvAutoUtils.OpencvAutoCallback
            public void findAllEdges(List<RectF> rects, int width, int height, int offsetX, int offsetY) {
                RectF showWindowRect = TerminatePhotoActivity.this.cropView.getShowWindowRect();
                float fWidth = showWindowRect.width() / width;
                float fHeight = showWindowRect.height() / height;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < rects.size(); i++) {
                    float f = offsetX;
                    float f2 = offsetY;
                    arrayList.add(new RectF((int) (((rects.get(i).left + f) * fWidth) + showWindowRect.left), (int) (((rects.get(i).top + f2) * fHeight) + showWindowRect.top), (int) (((rects.get(i).right + f) * fWidth) + showWindowRect.left), (int) (((rects.get(i).bottom + f2) * fHeight) + showWindowRect.top)));
                }
                TerminatePhotoActivity.this.cropView.setCropList(arrayList);
            }
        });
        new Thread(new Runnable() { // from class: com.mohen.practice.activity.TerminatePhotoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                opencvAutoUtils.init(TerminatePhotoActivity.this, file);
            }
        }).start();
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.bitmap.isRecycled()) {
            return;
        }
        this.bitmap.recycle();
    }
}
