package com.mohen.edu.main;

import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.error.note.CaptureNoteActivity;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.mohen.practice.crop.CropImage;
import com.mohen.practice.crop.CropImageView;
import java.io.File;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PhotoActivity extends BaseActivity {
    private static final int _MAX_HEIGHT = 670;
    private static final int _MAX_WIDTH = 1280;
    private Bitmap sourceBitmap;
    private UserInfo userInfo;
    private String STORE_PATH = Configure.SHOTSCREEN_PATH + "/temp";
    private String basicUUID = "";
    private String newUUID = "";
    private String finalSavePath = "";

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.photo_activity);
        Log.d("johnson", "PhotoActivity onCreate");
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            Configure.setPhotoCapture(true);
            PermissionManager.checkPhotoPermission(this, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.PhotoActivity.1
                @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
                public void goOnDirect() {
                    PhotoActivity.this.executeCapture();
                }
            });
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Configure.setPhotoCapture(false);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            contentValues.put("name", ActionCFG.PhotoType._NAME);
            contentValues.put("type", (Integer) 308);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void storeCaptureBitmap(String str) {
        this.sourceBitmap = BitmapUtil.getScaleSizeBitmap(str, 1280, _MAX_HEIGHT);
        switchToCaptureNote();
    }

    private void callHuaWeiTakePicture() {
        CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).setCropShape(CropImageView.CropShape.RECTANGLE).setCropMenuCropButtonTitle("Done").setRequestedSize(400, 400).setImageCallback(new CropImage.ImageCallback() { // from class: com.mohen.edu.main.PhotoActivity.2
            @Override // com.mohen.practice.crop.CropImage.ImageCallback
            public void setImage(Bitmap bitmap) {
                PhotoActivity.this.switchToCaptureNoteHuaWei(bitmap);
            }
        }).start(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeCapture() {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        File file = new File(this.STORE_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        makeBasicUUID();
        File file3 = new File(this.STORE_PATH + "/" + this.basicUUID + ContentParser._FORMAT_PHOTO_TEMP);
        Log.d("johnson", "capture picture is " + file3.getAbsolutePath());
        intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file3));
        intent.addFlags(2);
        intent.addFlags(1);
        startActivityForResult(intent, 0);
    }

    private void makeBasicUUID() {
        this.basicUUID = UUID.randomUUID().toString();
    }

    private void makeNewUUID() {
        this.newUUID = UUID.randomUUID().toString();
    }

    private void cropImageUri() {
        Intent intent = new Intent("com.android.camera.action.CROP");
        Uri uri = UriUtils.getUri(this.mContext, intent, new File(this.STORE_PATH + "/" + this.basicUUID + ContentParser._FORMAT_PHOTO_TEMP));
        makeNewUUID();
        Uri uri2 = UriUtils.getUri(this.mContext, intent, new File(this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP));
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("scale", true);
        intent.putExtra("output", uri2);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        intent.putExtra("maxX", 1280);
        intent.putExtra("maxY", _MAX_HEIGHT);
        startActivityForResult(intent, 1);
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
            executeCapture();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Log.d("johnson", "onActivityResult requestCode = " + i + ", resultCode = " + i2);
        if (i2 != -1) {
            if (i2 == 0) {
                Log.d("johnson", "cancel requestCode is " + i);
                if (i2 == 0) {
                    finish();
                    return;
                } else {
                    if (i2 == 1) {
                        finish();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i != 0) {
            if (i == 1) {
                if (intent != null) {
                    BitmapUtil.addBitmapToCache(this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP);
                    storeCaptureBitmap(this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP);
                    return;
                }
                return;
            }
            if (i == 101) {
                BitmapUtil.addBitmapToCache(this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP);
                storeCaptureBitmap(this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP);
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == -1 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
            makeNewUUID();
            Intent intent2 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
            intent2.putExtra("path", this.STORE_PATH + "/" + this.basicUUID + ContentParser._FORMAT_PHOTO_TEMP);
            intent2.putExtra("savePath", this.STORE_PATH + "/" + this.newUUID + ContentParser._FORMAT_PHOTO_TEMP);
            startActivityForResult(intent2, 101);
            return;
        }
        cropImageUri();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }

    public String getFinalSavePath() {
        return this.finalSavePath;
    }

    public void setFinalSavePath(String str) {
        this.finalSavePath = str;
    }

    private void switchToCaptureNote() {
        String randomUUID = Configure.getRandomUUID();
        FileUtil.saveByteToFile(BitmapUtil.bitmapToBytes(this.sourceBitmap), ContentParser.getCaptureNoteBackground(randomUUID));
        Intent intent = new Intent(this.mContext, (Class<?>) CaptureNoteActivity.class);
        intent.putExtra("position", "-1");
        intent.putExtra("type", 1);
        intent.putExtra("uuid", randomUUID);
        this.mContext.startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchToCaptureNoteHuaWei(Bitmap bitmap) {
        String randomUUID = Configure.getRandomUUID();
        FileUtil.saveByteToFile(BitmapUtil.bitmapToBytes(bitmap), ContentParser.getCaptureNoteBackground(randomUUID));
        Intent intent = new Intent(this.mContext, (Class<?>) CaptureNoteActivity.class);
        intent.putExtra("position", "-1");
        intent.putExtra("type", 1);
        intent.putExtra("uuid", randomUUID);
        this.mContext.startActivity(intent);
        finish();
    }
}
