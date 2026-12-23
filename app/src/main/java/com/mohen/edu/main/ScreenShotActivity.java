package com.mohen.edu.main;

import android.app.ScreencapManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import com.jlink.policy.MDMPolicy;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.error.note.CaptureNoteRootHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.HuaWeiC5ScreenCapUtil;
import com.mohen.edu.main.util.ScreenShotFromBuffer;
import com.mohen.edu.main.util.SeeWoScreenCapUtil;
import com.mohen.edu.main.view.CaptrueScreenDialog;
import com.mohen.edu.main.view.ShotView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScreenShotActivity extends BaseActivity {
    public static final int REQ_CAPTURE_CODE = 10001;
    public static final String TAG = "ScreenShotActivity";
    private ScreencapManager mCapManager;
    private IntentFilter mFilter;
    private DbManager mManager;
    private ShotView shotview;
    private UserInfo userInfo;
    private boolean hasShow = false;
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.ScreenShotActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d(ScreenShotActivity.TAG, "receive broadcast " + intent.getAction().toString());
            if (!ScreenShotActivity.this.hasShow && intent.getAction().toString().equals(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                ScreenShotActivity.this.shotview.setBitmap(BitmapFactory.decodeFile(intent.getStringExtra("path")));
                ScreenShotActivity.this.showDialogToFastSave();
                ScreenShotActivity.this.hasShow = true;
                return;
            }
            if (intent.getAction().toString().equals(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                String stringExtra = intent.getStringExtra(SeeWoScreenCapUtil.CAP_FINISH_KEY);
                Log.d(ScreenShotActivity.TAG, "seewo capture finish path is " + stringExtra);
                ScreenShotActivity.this.shotview.setBitmap(BitmapFactory.decodeFile(stringExtra));
                ScreenShotActivity.this.showDialogToFastSave();
                ScreenShotActivity.this.hasShow = true;
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_shotscreen);
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap_service");
        } else if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
        }
        this.hasShow = false;
        this.userInfo = getMyInfo();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        Log.d(TAG, "filter add seewo capture finish action");
        this.mFilter.addAction(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        registerReceiver(this.mReceiver, this.mFilter);
        if (this.userInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        ShotView shotView = (ShotView) findViewById(R.id.shot_view);
        this.shotview = shotView;
        shotView.setIsRunning(true);
        this.shotview.setUserKey(this.userInfo.getUserKey());
        Bitmap bitmap = this.shotview.getBitmap();
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47) {
            if (MoHenApplication.moHenSelf.isControlHand()) {
                String strCaptureScreen = HangUtils.captureScreen(this, Environment.getExternalStorageDirectory().toString() + "/Android/data");
                Log.d("johnson", "hang capture file is " + strCaptureScreen);
                if (strCaptureScreen == null || strCaptureScreen.equals("")) {
                    Toast.makeText(this, "截屏失败", 0).show();
                    return;
                } else {
                    BitmapFactory.decodeFile(strCaptureScreen);
                    return;
                }
            }
            HuaWeiC5ScreenCapUtil.capScreen(this);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 40) {
            HuaWeiC5ScreenCapUtil.capScreenC5E(this);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 11) {
            Log.d(TAG, "will capture seewo screen");
            SeeWoScreenCapUtil.capScreen(this);
            return;
        }
        try {
            if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
                Log.d(TAG, "US828 will call CapManager getScreenCap, capManager is " + this.mCapManager);
                byte[] screencap = this.mCapManager.getScreencap();
                Log.d(TAG, "getScreenCap result is " + screencap);
                bitmap = BitmapFactory.decodeByteArray(screencap, 0, screencap.length);
            } else if (DevicesModel.getDeviceStyle() == 10) {
                Log.d(TAG, "will capture screen and save into " + Configure.XKP_CAP_PATH);
                boolean zCaptureScreen = MDMPolicy.getInstance(this).captureScreen(Configure.XKP_CAP_PATH);
                Log.d(TAG, "capture screen result is " + zCaptureScreen);
                if (zCaptureScreen) {
                    byte[] bArrBitmapToBytes = BitmapUtil.bitmapToBytes(BitmapFactory.decodeFile(Configure.XKP_CAP_PATH));
                    Log.d(TAG, "capture screen data is " + bArrBitmapToBytes);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrBitmapToBytes, 0, bArrBitmapToBytes.length);
                    Log.d(TAG, "capture screen bitmap is " + bitmapDecodeByteArray);
                    bitmap = bitmapDecodeByteArray;
                }
            } else if (DevicesModel.getDeviceStyle() != 13 && DevicesModel.getDeviceStyle() != 14 && DevicesModel.getDeviceStyle() != 38) {
                bitmap = new ScreenShotFromBuffer(this).getScreenFromHW();
            }
            if (bitmap == null) {
                parentToast(getString(R.string.no_system_limit_can_not_capscreen));
                sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
                finish();
            }
            Log.d(TAG, "will show bitmap");
            if (bitmap.getWidth() > bitmap.getHeight()) {
                Log.d(TAG, "bitmap width big, will landscape");
                setRequestedOrientation(0);
            } else {
                Log.d(TAG, "bitmap height big, will portrait");
                setRequestedOrientation(1);
            }
            this.shotview.setBitmap(bitmap);
            showDialogToFastSave();
        } catch (Exception e) {
            Log.d(TAG, "capture screen exception " + e.getMessage());
            e.printStackTrace();
            parentToast(getString(R.string.no_system_limit_can_not_capscreen));
            sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d(TAG, "onConfigurationChanged");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "send broadcast ready to capture screen");
        sendBroadcast(new Intent(Configure.BroadcastKey.READY_TO_CAPTURE_SCREEN));
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            Log.d(TAG, "register broadcast");
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "send broadcast end to capture screen");
        sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            Log.d(TAG, "unregister broadcast");
            unregisterReceiver(this.mReceiver);
        }
        finish();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == -1 && i2 == 10001) {
            Log.d(TAG, "path is " + intent.getStringExtra("path"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialogToFastSave() {
        DbManager dbManager = DbManager.getInstance(this);
        this.mManager = dbManager;
        List<NewCourse> courseList = dbManager.getCourseList(this);
        final CaptrueScreenDialog captrueScreenDialogCreateDialog = CaptrueScreenDialog.createDialog(this, true);
        captrueScreenDialogCreateDialog.setCourseList(courseList);
        captrueScreenDialogCreateDialog.show();
        captrueScreenDialogCreateDialog.initView();
        captrueScreenDialogCreateDialog.setCaptureScreenDialogCallback(new CaptrueScreenDialog.CaptureScreenDialogCallback() { // from class: com.mohen.edu.main.ScreenShotActivity.2
            @Override // com.mohen.edu.main.view.CaptrueScreenDialog.CaptureScreenDialogCallback
            public void setInCourse(final NewCourse newCourse) {
                Toast.makeText(ScreenShotActivity.this, "正在保存笔记到" + newCourse.getName() + "科目下", 0).show();
                CaptureNoteRootHelper captureNoteRootHelper = new CaptureNoteRootHelper(ScreenShotActivity.this);
                captureNoteRootHelper.setGetRootListener(new CaptureNoteRootHelper.GetRootListener() { // from class: com.mohen.edu.main.ScreenShotActivity.2.1
                    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
                    public void getRootSuccess(String str, int i) {
                        Log.d(ScreenShotActivity.TAG, "will save ntoe page, rootId is " + str);
                        String randomUUID = Configure.getRandomUUID();
                        BitmapUtil.saveBitmap(ContentParser.getCaptureNoteBackground(randomUUID), ScreenShotActivity.this.shotview.getBitmap());
                        NewNotePage newNotePage = new NewNotePage();
                        newNotePage.setBackUpOne("");
                        newNotePage.setBackUpTwo("");
                        newNotePage.setBackUpThree("");
                        newNotePage.setContent("");
                        newNotePage.setCourse(newCourse.getName());
                        newNotePage.setId("");
                        newNotePage.setNote(newCourse.getName());
                        newNotePage.setNoteId(str);
                        newNotePage.setNoteUUID("");
                        newNotePage.setPageNumber(0);
                        newNotePage.setSingleType(2);
                        newNotePage.setSync(0);
                        newNotePage.setType(10);
                        newNotePage.setUserId(ScreenShotActivity.this.userInfo.getUserId());
                        newNotePage.setUuid(randomUUID);
                        newNotePage.setTime(System.currentTimeMillis());
                        ScreenShotActivity.this.mManager.updateNewNotePage(newNotePage);
                        captrueScreenDialogCreateDialog.dismiss();
                        Toast.makeText(ScreenShotActivity.this, "保存笔记成功，请稍候进入截屏笔记查看", 0).show();
                        ScreenShotActivity.this.finish();
                    }

                    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
                    public void getRootFail(String str, int i) {
                        Toast.makeText(ScreenShotActivity.this, "缺少科目根目录，无法保存笔记，请检查网络设置或重新选择科目尝试一下", 0).show();
                    }
                });
                captureNoteRootHelper.checkNoteRoot(newCourse.getName(), newCourse.getId(), ScreenShotActivity.this.userInfo.getUserKey(), ScreenShotActivity.this.userInfo.getUserId(), 0);
            }
        });
    }
}
