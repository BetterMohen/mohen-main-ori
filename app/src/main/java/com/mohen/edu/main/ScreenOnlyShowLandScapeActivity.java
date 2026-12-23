package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.Toast;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.error.note.CaptureNoteRootHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.view.CaptrueScreenDialog;
import com.mohen.edu.main.view.ShotView;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScreenOnlyShowLandScapeActivity extends BaseActivity {
    public static final String TAG = "ScreenOnlyShow";
    private CaptrueScreenDialog mDialog;
    private IntentFilter mFilter;
    private DbManager mManager;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.ScreenOnlyShowLandScapeActivity.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "ScreenOnlyShowLand receive broadcast:" + intent.getAction().toString());
            if (intent.getAction().equals("com.mohen.broadcast.CLOSE.CAPTURE")) {
                ScreenOnlyShowLandScapeActivity.this.finish();
            }
        }
    };
    private ShotView shotview;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.screen_only_show_layout);
        init();
    }

    private void init() {
        this.userInfo = getMyInfo();
        ShotView shotView = (ShotView) findViewById(R.id.shot_view);
        this.shotview = shotView;
        shotView.setIsRunning(true);
        this.shotview.setUserKey(this.userInfo.getUserKey());
        this.mManager = DbManager.getInstance(this);
        this.shotview.setBitmap(Configure.getTempCaptureBitmap());
        showDialogToFastSave();
    }

    private void showDialogToFastSave() {
        List<NewCourse> courseList = this.mManager.getCourseList(this);
        CaptrueScreenDialog captrueScreenDialogCreateDialog = CaptrueScreenDialog.createDialog(this, true);
        this.mDialog = captrueScreenDialogCreateDialog;
        captrueScreenDialogCreateDialog.setCourseList(courseList);
        this.mDialog.show();
        this.mDialog.initView();
        this.mDialog.setCaptureScreenDialogCallback(new CaptrueScreenDialog.CaptureScreenDialogCallback() { // from class: com.mohen.edu.main.ScreenOnlyShowLandScapeActivity.1
            @Override // com.mohen.edu.main.view.CaptrueScreenDialog.CaptureScreenDialogCallback
            public void setInCourse(final NewCourse newCourse) {
                Toast.makeText(ScreenOnlyShowLandScapeActivity.this, "正在保存笔记到" + newCourse.getName() + "科目下", 0).show();
                CaptureNoteRootHelper captureNoteRootHelper = new CaptureNoteRootHelper(ScreenOnlyShowLandScapeActivity.this);
                captureNoteRootHelper.setGetRootListener(new CaptureNoteRootHelper.GetRootListener() { // from class: com.mohen.edu.main.ScreenOnlyShowLandScapeActivity.1.1
                    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
                    public void getRootSuccess(String str, int i) {
                        Log.d("ScreenOnlyShow", "will save ntoe page, rootId is " + str);
                        String randomUUID = Configure.getRandomUUID();
                        BitmapUtil.saveBitmap(ContentParser.getCaptureNoteBackground(randomUUID), ScreenOnlyShowLandScapeActivity.this.shotview.getBitmap());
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
                        newNotePage.setUserId(ScreenOnlyShowLandScapeActivity.this.userInfo.getUserId());
                        newNotePage.setUuid(randomUUID);
                        newNotePage.setTime(System.currentTimeMillis());
                        ScreenOnlyShowLandScapeActivity.this.mManager.updateNewNotePage(newNotePage);
                        ScreenOnlyShowLandScapeActivity.this.mDialog.dismiss();
                        Toast.makeText(ScreenOnlyShowLandScapeActivity.this, "保存笔记成功，请稍候进入截屏笔记查看", 0).show();
                        ScreenOnlyShowLandScapeActivity.this.finish();
                    }

                    @Override // com.mohen.edu.main.error.note.CaptureNoteRootHelper.GetRootListener
                    public void getRootFail(String str, int i) {
                        Toast.makeText(ScreenOnlyShowLandScapeActivity.this, "缺少科目根目录，无法保存笔记，请检查网络设置或重新选择科目尝试一下", 0).show();
                    }
                });
                captureNoteRootHelper.checkNoteRoot(newCourse.getName(), newCourse.getId(), ScreenOnlyShowLandScapeActivity.this.userInfo.getUserKey(), ScreenOnlyShowLandScapeActivity.this.userInfo.getUserId(), 0);
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("com.mohen.broadcast.CLOSE.CAPTURE");
        registerReceiver(this.receiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        CaptrueScreenDialog captrueScreenDialog = this.mDialog;
        if (captrueScreenDialog != null) {
            captrueScreenDialog.dismiss();
        }
        unregisterReceiver(this.receiver);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 3) {
            return false;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
