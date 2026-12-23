package com.mohen.edu.main;

import android.os.Bundle;
import android.util.Log;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.mohen.edu.main.adapter.ShowSetAdapter;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.ShowSetEntity;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShowSetActivity extends BaseActivity {
    private GridView gridview;
    private ShowSetAdapter mAdapter;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_show_set);
        this.gridview = (GridView) findViewById(R.id.gridview);
        ShowSetAdapter showSetAdapter = new ShowSetAdapter(this, initDynamicData());
        this.mAdapter = showSetAdapter;
        this.gridview.setAdapter((ListAdapter) showSetAdapter);
    }

    private List<ShowSetEntity> initDynamicData() {
        ArrayList arrayList = new ArrayList();
        ShowSetEntity showSetEntity = new ShowSetEntity();
        showSetEntity.setLocal(true);
        showSetEntity.setControlUse(false);
        showSetEntity.setModuleName(getString(R.string.new_person_note_title));
        showSetEntity.setPkgName("com.mohen.edu.main");
        showSetEntity.setClsName("com.mohen.edu.main.person.note.PersonNoteActivity");
        arrayList.add(showSetEntity);
        ShowSetEntity showSetEntity2 = new ShowSetEntity();
        showSetEntity2.setLocal(true);
        showSetEntity2.setControlUse(false);
        showSetEntity2.setModuleName(getString(R.string.new_capture_note_title));
        showSetEntity2.setPkgName("com.mohen.edu.main");
        showSetEntity2.setClsName("com.mohen.edu.main.error.note.CaptureNoteActivity");
        arrayList.add(showSetEntity2);
        ShowSetEntity showSetEntity3 = new ShowSetEntity();
        showSetEntity3.setLocal(true);
        showSetEntity3.setControlUse(false);
        showSetEntity3.setModuleName(getString(R.string.composition_title));
        showSetEntity3.setPkgName("com.mohen.edu.main");
        showSetEntity3.setClsName("com.mohen.edu.main.composition.CompositionEnterActivity");
        arrayList.add(showSetEntity3);
        ShowSetEntity showSetEntity4 = new ShowSetEntity();
        showSetEntity4.setLocal(false);
        showSetEntity4.setControlUse(false);
        showSetEntity4.setModuleName(getString(R.string.mind_title));
        showSetEntity4.setPkgName(Configure.NEW_MIND_MANAGER[0]);
        showSetEntity4.setClsName(Configure.NEW_MIND_MANAGER[1]);
        arrayList.add(showSetEntity4);
        if (MoHenApplication.moHenSelf.getSettingsLogo() == 14) {
            ShowSetEntity showSetEntity5 = new ShowSetEntity();
            showSetEntity5.setLocal(false);
            showSetEntity5.setControlUse(false);
            showSetEntity5.setModuleName(getString(R.string.player_title));
            showSetEntity5.setPkgName(Configure.NEW_MEDIA_PLAYER[0]);
            showSetEntity5.setClsName(Configure.NEW_MEDIA_PLAYER[1]);
            arrayList.add(showSetEntity5);
        }
        Log.d("johnson", "circleLearn is " + MoHenApplication.moHenSelf.getFunctionCircleLearn());
        if (MoHenApplication.moHenSelf.getFunctionCircleLearn()) {
            ShowSetEntity showSetEntity6 = new ShowSetEntity();
            showSetEntity6.setLocal(true);
            showSetEntity6.setControlUse(true);
            showSetEntity6.setModuleName(getString(R.string.country_title));
            showSetEntity6.setPkgName("com.mohen.edu.main");
            showSetEntity6.setClsName("com.mohen.edu.main.EduYunActivity");
            arrayList.add(showSetEntity6);
        }
        if (!MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase("")) {
            ShowSetEntity showSetEntity7 = new ShowSetEntity();
            showSetEntity7.setLocal(true);
            showSetEntity7.setControlUse(true);
            showSetEntity7.setModuleName(getString(R.string.internet_title));
            showSetEntity7.setPkgName("com.mohen.edu.main");
            showSetEntity7.setClsName("com.mohen.edu.main.MoHenBrowserActivity");
            arrayList.add(showSetEntity7);
        }
        if (MoHenApplication.moHenSelf.getFunctionVacationShow() == 1) {
            ShowSetEntity showSetEntity8 = new ShowSetEntity();
            showSetEntity8.setLocal(false);
            showSetEntity8.setControlUse(false);
            showSetEntity8.setModuleName(getString(R.string.vacation_title));
            showSetEntity8.setPkgName(Configure.VACATION_HOMEWORK[0]);
            showSetEntity8.setClsName(Configure.VACATION_HOMEWORK[1]);
            arrayList.add(showSetEntity8);
        }
        if (MoHenApplication.moHenSelf.getFunctionHandCorrect() == 1) {
            ShowSetEntity showSetEntity9 = new ShowSetEntity();
            showSetEntity9.setLocal(false);
            showSetEntity9.setControlUse(false);
            showSetEntity9.setModuleName(getString(R.string.hand_correct_title));
            showSetEntity9.setPkgName(Configure.HAND_CORRECT_SYSTEM[0]);
            showSetEntity9.setClsName(Configure.HAND_CORRECT_SYSTEM[1]);
            arrayList.add(showSetEntity9);
        }
        ShowSetEntity showSetEntity10 = new ShowSetEntity();
        showSetEntity10.setLocal(false);
        showSetEntity10.setControlUse(false);
        showSetEntity10.setModuleName(getString(R.string.camera_title));
        showSetEntity10.setPkgName(Configure.PHOTO_SYSTEM[0]);
        showSetEntity10.setClsName(Configure.PHOTO_SYSTEM[1]);
        arrayList.add(showSetEntity10);
        if (MoHenApplication.moHenSelf.getFunctionShowDirectCar() == 1) {
            ShowSetEntity showSetEntity11 = new ShowSetEntity();
            showSetEntity11.setLocal(false);
            showSetEntity11.setControlUse(false);
            showSetEntity11.setModuleName(getString(R.string.xiaozhang_title));
            showSetEntity11.setPkgName(Configure.MANAGER_DIRECT[0]);
            showSetEntity11.setClsName(Configure.MANAGER_DIRECT[1]);
            arrayList.add(showSetEntity11);
            ShowSetEntity showSetEntity12 = new ShowSetEntity();
            showSetEntity12.setLocal(false);
            showSetEntity12.setControlUse(false);
            showSetEntity12.setModuleName(getString(R.string.common_error_title));
            showSetEntity12.setPkgName(Configure.COMMON_WRONG[0]);
            showSetEntity12.setClsName(Configure.COMMON_WRONG[1]);
            arrayList.add(showSetEntity12);
        }
        if (MoHenApplication.moHenSelf.getSettingsLogo() == 14) {
            ShowSetEntity showSetEntity13 = new ShowSetEntity();
            showSetEntity13.setLocal(false);
            showSetEntity13.setControlUse(false);
            showSetEntity13.setModuleName(getString(R.string.achievement_title));
            showSetEntity13.setPkgName(Configure.ACHIEVEMENT_QUERY[0]);
            showSetEntity13.setClsName(Configure.ACHIEVEMENT_QUERY[1]);
            arrayList.add(showSetEntity13);
            ShowSetEntity showSetEntity14 = new ShowSetEntity();
            showSetEntity14.setLocal(false);
            showSetEntity14.setControlUse(false);
            showSetEntity14.setModuleName("书记校长有约");
            showSetEntity14.setPkgName(Configure.Manager_DATE[0]);
            showSetEntity14.setClsName(Configure.Manager_DATE[1]);
            arrayList.add(showSetEntity14);
            ShowSetEntity showSetEntity15 = new ShowSetEntity();
            showSetEntity15.setLocal(false);
            showSetEntity15.setControlUse(false);
            showSetEntity15.setModuleName("图书馆");
            showSetEntity15.setPkgName(Configure.LIBRARY_ENTER[0]);
            showSetEntity15.setClsName(Configure.LIBRARY_ENTER[1]);
            arrayList.add(showSetEntity15);
        }
        if (getVideoSwitchType() == BaseActivity.VideoSwitchType.ALLOW_LOW_LEVEL) {
            ShowSetEntity showSetEntity16 = new ShowSetEntity();
            showSetEntity16.setLocal(true);
            showSetEntity16.setControlUse(false);
            showSetEntity16.setModuleName(getString(R.string.review_title));
            showSetEntity16.setPkgName(Configure.REVISION_BOOK[0]);
            showSetEntity16.setClsName(Configure.REVISION_BOOK[1]);
            arrayList.add(showSetEntity16);
        }
        if (!DevicesModel.isOurControlSystem() && MoHenApplication.moHenSelf.isControlHand()) {
            ShowSetEntity showSetEntity17 = new ShowSetEntity();
            showSetEntity17.setLocal(false);
            showSetEntity17.setControlUse(false);
            showSetEntity17.setModuleName("应用商城");
            showSetEntity17.setPkgName(Configure.HANG_SELF_APPS[0]);
            showSetEntity17.setClsName(Configure.HANG_SELF_APPS[1]);
            arrayList.add(showSetEntity17);
        }
        if (MoHenApplication.moHenSelf.getFunctionRestrantDate() == 1) {
            ShowSetEntity showSetEntity18 = new ShowSetEntity();
            showSetEntity18.setLocal(false);
            showSetEntity18.setControlUse(false);
            showSetEntity18.setModuleName("场馆预约");
            showSetEntity18.setPkgName(Configure.RESTRANT_DATE[0]);
            showSetEntity18.setClsName(Configure.RESTRANT_DATE[1]);
            arrayList.add(showSetEntity18);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            Log.d("johnson", "will load " + ((ShowSetEntity) arrayList.get(i)).getModuleName());
        }
        return arrayList;
    }
}
