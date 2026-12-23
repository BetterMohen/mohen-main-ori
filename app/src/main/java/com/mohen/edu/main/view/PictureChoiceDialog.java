package com.mohen.edu.main.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.mohen.edu.main.R;
import com.mohen.edu.main.SinglePhotoForM10Activity;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.UriUtils;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class PictureChoiceDialog extends Dialog implements View.OnClickListener {
    public static final int CAMERA_REQUEST = 0;
    public static final int CHOOSE_REQUEST = 1;
    private String STORE_PATH;
    private Activity activity;
    private String basicUUID;
    private Button btnCamera;
    private Button btnChoose;
    private CameraCallback mCallback;
    private Context mContext;

    public interface CameraCallback {
        void takePicture(String str);
    }

    public PictureChoiceDialog(Context context, Activity activity, CameraCallback cameraCallback) {
        super(context, R.style.CustomDialog);
        this.STORE_PATH = Configure.SHOTSCREEN_PATH + "/temp";
        this.basicUUID = "";
        this.mContext = context;
        this.activity = activity;
        this.mCallback = cameraCallback;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.picture_choice_dialog_layout);
        setCanceledOnTouchOutside(true);
        initView();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    private void initView() {
        this.btnCamera = (Button) findViewById(R.id.btnCamera);
        this.btnChoose = (Button) findViewById(R.id.btnChoose);
        this.btnCamera.setOnClickListener(this);
        this.btnChoose.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btnCamera) {
            openCamera();
            dismiss();
        } else if (view.getId() == R.id.btnChoose) {
            chooseFile();
            dismiss();
        }
    }

    private void openCamera() {
        PermissionManager.checkPhotoPermission(this.activity, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.view.PictureChoiceDialog.1
            @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
            public void goOnDirect() {
                PictureChoiceDialog.this.executeCapture();
            }
        });
    }

    private void chooseFile() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        this.activity.startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeCapture() {
        if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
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
            Intent intent = new Intent(this.mContext, (Class<?>) SinglePhotoForM10Activity.class);
            intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, file3.getPath());
            intent.putExtra("requestCode", 0);
            this.activity.startActivityForResult(intent, 0);
            CameraCallback cameraCallback = this.mCallback;
            if (cameraCallback != null) {
                cameraCallback.takePicture(file3.getAbsolutePath());
                return;
            }
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.media.action.IMAGE_CAPTURE");
        intent2.addCategory("android.intent.category.DEFAULT");
        File file4 = new File(this.STORE_PATH);
        if (!file4.exists()) {
            file4.mkdirs();
        }
        File[] fileArrListFiles2 = file4.listFiles();
        if (fileArrListFiles2.length != 0) {
            for (File file5 : fileArrListFiles2) {
                file5.delete();
            }
        }
        makeBasicUUID();
        File file6 = new File(this.STORE_PATH + "/" + this.basicUUID + ContentParser._FORMAT_PHOTO_TEMP);
        Log.d("johnson", "capture picture is " + file6.getAbsolutePath());
        intent2.putExtra("output", UriUtils.getUri(this.mContext, intent2, file6));
        this.activity.startActivityForResult(intent2, 0);
        CameraCallback cameraCallback2 = this.mCallback;
        if (cameraCallback2 != null) {
            cameraCallback2.takePicture(file6.getAbsolutePath());
        }
    }

    private void makeBasicUUID() {
        this.basicUUID = UUID.randomUUID().toString();
    }
}
