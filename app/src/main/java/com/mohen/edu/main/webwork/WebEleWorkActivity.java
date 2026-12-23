package com.mohen.edu.main.webwork;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.ScreenOnlyCaptureActivity;
import com.mohen.edu.main.core.AnswerInputAuth;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.view.PictureChoiceDialog;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class WebEleWorkActivity extends BaseActivity {
    private Button btnAnswer;
    private Button btnCapture;
    private Button btnPhoto;
    private ImageView ivPicShow;
    private PictureChoiceDialog mChoiceDialog;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_ele_work_layout);
        initView();
        init();
    }

    private void initView() {
        this.btnAnswer = (Button) findViewById(R.id.btnAnswer);
        this.btnPhoto = (Button) findViewById(R.id.btnPhoto);
        this.btnCapture = (Button) findViewById(R.id.btnCapture);
        this.btnAnswer.setOnClickListener(this);
        this.btnPhoto.setOnClickListener(this);
        this.btnCapture.setOnClickListener(this);
        this.ivPicShow = (ImageView) findViewById(R.id.ivShowPic);
    }

    private void init() {
        AnswerInputAuth.init(this);
        this.mChoiceDialog = new PictureChoiceDialog(this, this, new PictureChoiceDialog.CameraCallback() { // from class: com.mohen.edu.main.webwork.WebEleWorkActivity.1
            @Override // com.mohen.edu.main.view.PictureChoiceDialog.CameraCallback
            public void takePicture(String str) {
                Log.d("johnson", "picture path is " + str);
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == R.id.btnAnswer) {
            AnswerInputAuth.mInputView.showInputView();
            return;
        }
        if (id != R.id.btnCapture) {
            if (id != R.id.btnPhoto) {
                return;
            }
            this.mChoiceDialog.show();
        } else if (IntentUtil.isActivityTop(this, "ScreenOnlyShowLandScapeActivity")) {
            sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
            Toast.makeText(this, "当前已经处于截屏页面，请退出截屏页面后再重新截屏", 0).show();
        } else {
            Intent intent = new Intent(this, (Class<?>) ScreenOnlyCaptureActivity.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            try {
                this.ivPicShow.setImageBitmap(getBitmap(intent.getData()));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private Bitmap getBitmap(Uri uri) throws IOException {
        Log.d("johnson", "select file is " + FileUtil.getRealPathFromUri(this, uri));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 3;
        return BitmapFactory.decodeFileDescriptor(getContentResolver().openAssetFileDescriptor(uri, "r").getFileDescriptor(), null, options);
    }
}
