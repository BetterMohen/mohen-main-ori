package com.mohen.edu.main.composition;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.itextpdf.text.pdf.PdfBoolean;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.crop.CropImage;
import com.mohen.edu.main.crop.CropImageView;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.practice.activity.SingleCropImageActivity;
import java.io.File;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class CompositionViewActivity extends BaseActivity {
    private String compositionName;
    private boolean hasOpenComposition = false;
    private String localId;
    private DbManager mManager;
    private CompositionFrameLayout myCompositionFrameLayout;
    private CompositionOperation myCompositionOperation;
    private int noteType;
    private String syncId;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.composition_view);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.noteType = getIntent().getIntExtra("type", 16);
        init();
        NoteContentParser.setNoteStartTime(System.currentTimeMillis());
    }

    private void init() {
        int i;
        int i2;
        this.mManager = DbManager.getInstance(this);
        this.myCompositionFrameLayout = (CompositionFrameLayout) findViewById(R.id.myCompositionFrameLayout);
        this.myCompositionOperation = (CompositionOperation) findViewById(R.id.myCompositionOperation);
        int i3 = MoHenApplication.getWindowScreenSize()[0];
        if (i3 <= 1280) {
            i = 150;
            i2 = 300;
        } else if (i3 <= 1920) {
            i = 225;
            i2 = 450;
        } else {
            i = TIFFConstants.TIFFTAG_STRIPBYTECOUNTS;
            i2 = Videoio.CV_CAP_PROP_XI_SENSOR_MODE;
        }
        int i4 = i;
        int i5 = i2;
        int i6 = this.noteType;
        if (i6 == 16 || i6 == 18) {
            this.localId = getIntent().getStringExtra("localId");
            this.syncId = getIntent().getStringExtra("syncId");
            if (this.mManager.isCompositionDataExist(this.localId, this.userInfo.getUserId())) {
                this.syncId = this.mManager.getCompositionDataId(this.localId, MoHenApplication.moHenSelf.getMyInfo().getUserId());
            }
            this.compositionName = getIntent().getStringExtra("name");
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.myCompositionOperation.init(new int[]{R.drawable.composer_add, R.drawable.composer_reduce, R.drawable.composer_pen, R.drawable.composer_wiser, R.drawable.composer_photo, R.drawable.composer_photo_reback, R.drawable.composer_pen_adjust, R.drawable.composer_exit}, R.drawable.composer_button, R.drawable.main_operation_pen, CompositionOperation.LEFTCENTER, i4, i5);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.myCompositionOperation.init(new int[]{R.drawable.composer_add_eyes, R.drawable.composer_reduce_eyes, R.drawable.composer_pen_eyes, R.drawable.composer_wiser_eyes, R.drawable.composer_photo_eyes, R.drawable.composer_photo_reback_eyes, R.drawable.composer_pen_adjust_eyes, R.drawable.composer_exit_eyes}, R.drawable.composer_button_eyes, R.drawable.main_operation_pen_eyes, CompositionOperation.LEFTCENTER, i4, i5);
            }
        }
        setListener();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.hasOpenComposition) {
                int i = this.noteType;
                if (i == 16 || i == 18) {
                    this.myCompositionFrameLayout.setCompositionInfo(this, i, this.localId, this.syncId, this.compositionName, this.userInfo.getUserKey(), this.userInfo.getUserId());
                }
                this.hasOpenComposition = true;
            }
            hideAllBar();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        hideAllBar();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CompositionFrameLayout compositionFrameLayout;
        if (i == 4 && (compositionFrameLayout = this.myCompositionFrameLayout) != null) {
            compositionFrameLayout.exit();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        CompositionFrameLayout compositionFrameLayout;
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
        } else if (iArr[0] == 0 && iArr[1] == 0 && (compositionFrameLayout = this.myCompositionFrameLayout) != null) {
            compositionFrameLayout.addBackground();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Log.d("johnson", "CompositionViewActivity onActivityResult");
        if (i2 != -1) {
            if (i2 == 0) {
                Log.d("johnson", "onActivityResult RESULT_CANCELED");
                String str = Build.MODEL;
                if (Build.VERSION.RELEASE.equals("4.4.2") && str.equals("GSP57-101-H1200-B005") && i == 1 && intent.getExtras() != null) {
                    this.myCompositionFrameLayout.setCapturePhoto(CompositionFrameLayout.FILE_ROOT, this.localId, ".pho");
                    removeTemp();
                    return;
                }
                return;
            }
            return;
        }
        Log.d("johnson", "onActivityResult RESULT_OK");
        if (i != 0) {
            if (i == 1) {
                if (intent != null) {
                    this.myCompositionFrameLayout.setCapturePhoto(CompositionFrameLayout.FILE_ROOT, this.localId, ".pho");
                    removeTemp();
                    return;
                }
                return;
            }
            if (i == 101) {
                this.myCompositionFrameLayout.setCapturePhoto(CompositionFrameLayout.FILE_ROOT, this.localId, ".pho");
                removeTemp();
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
            Intent intent2 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
            intent2.putExtra("path", ContentParser.getCompositionTempPhotoPath(CompositionFrameLayout.FILE_ROOT, this.localId));
            intent2.putExtra("savePath", ContentParser.getCompositionLocalPhotoPath(CompositionFrameLayout.FILE_ROOT, this.localId));
            startActivityForResult(intent2, 101);
            return;
        }
        cropImageUri();
    }

    private void cropImageUri() {
        Intent intent = new Intent("com.android.camera.action.CROP");
        Uri uri = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getCompositionTempPhotoPath(CompositionFrameLayout.FILE_ROOT, this.localId)));
        Uri uri2 = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getCompositionLocalPhotoPath(CompositionFrameLayout.FILE_ROOT, this.localId)));
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("scale", true);
        intent.putExtra("output", uri2);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTemp() {
        File file = new File(ContentParser.getCompositionTempPhotoPath(CompositionFrameLayout.FILE_ROOT, this.localId));
        if (file.exists()) {
            file.delete();
        }
    }

    private void setListener() {
        this.myCompositionOperation.setButtonsOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CompositionViewActivity.this.noteType == 16 || CompositionViewActivity.this.noteType == 18) {
                    if (view.getId() == 100) {
                        CompositionViewActivity.this.myCompositionFrameLayout.addCompositionItem(false);
                        return;
                    }
                    if (view.getId() == 101) {
                        CompositionViewActivity.this.myCompositionFrameLayout.reduceCompositionItem();
                        return;
                    }
                    if (view.getId() == 102) {
                        CompositionViewActivity.this.myCompositionFrameLayout.choosePen();
                        if (ProtectedEyesUtils.getUIMode() == 0) {
                            CompositionViewActivity.this.myCompositionOperation.switchCrossImage(R.drawable.main_operation_pen);
                            return;
                        } else {
                            if (ProtectedEyesUtils.getUIMode() == 1) {
                                CompositionViewActivity.this.myCompositionOperation.switchCrossImage(R.drawable.main_operation_pen_eyes);
                                return;
                            }
                            return;
                        }
                    }
                    if (view.getId() == 103) {
                        CompositionViewActivity.this.myCompositionFrameLayout.chooseWiser();
                        if (ProtectedEyesUtils.getUIMode() == 0) {
                            CompositionViewActivity.this.myCompositionOperation.switchCrossImage(R.drawable.main_operation_wiser);
                            return;
                        } else {
                            if (ProtectedEyesUtils.getUIMode() == 1) {
                                CompositionViewActivity.this.myCompositionOperation.switchCrossImage(R.drawable.main_operation_wiser_eyes);
                                return;
                            }
                            return;
                        }
                    }
                    if (view.getId() == 104) {
                        CompositionViewActivity.this.myCompositionFrameLayout.addBackground();
                        return;
                    }
                    if (view.getId() == 105) {
                        CompositionViewActivity.this.myCompositionFrameLayout.rebackBackground();
                    } else if (view.getId() == 106) {
                        CompositionViewActivity.this.myCompositionFrameLayout.adjustPen(view);
                    } else if (view.getId() == 107) {
                        CompositionViewActivity.this.myCompositionFrameLayout.exit();
                    }
                }
            }
        });
    }

    private void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        }
    }

    private void callHuaWeiTakePicture() {
        CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).setCropShape(CropImageView.CropShape.RECTANGLE).setCropMenuCropButtonTitle("Done").setRequestedSize(400, 400).setImageCallback(new CropImage.ImageCallback() { // from class: com.mohen.edu.main.composition.CompositionViewActivity.2
            @Override // com.mohen.edu.main.crop.CropImage.ImageCallback
            public void setImage(Bitmap bitmap) {
                BitmapUtil.saveBitmap(ContentParser.getCompositionLocalPhotoPath(CompositionFrameLayout.FILE_ROOT, CompositionViewActivity.this.localId), bitmap);
                CompositionViewActivity.this.myCompositionFrameLayout.setCapturePhoto(CompositionFrameLayout.FILE_ROOT, CompositionViewActivity.this.localId, ".pho");
                CompositionViewActivity.this.removeTemp();
            }
        }).start(this, 0);
    }
}
