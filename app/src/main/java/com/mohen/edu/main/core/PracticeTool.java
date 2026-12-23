package com.mohen.edu.main.core;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;

/* JADX INFO: loaded from: classes.dex */
public class PracticeTool {
    public static void startSingleSuitang(Context context, UserInfo userInfo, String str) {
        MoHenApplication.hookWebView();
        MoHenPractice moHenPracticeInit = MoHenPractice.init(context, "", ImportantUrl.getActualAddressPreURL(), userInfo.getUserKey(), userInfo.getUserId(), userInfo.getUserName(), userInfo.getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(context, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
        moHenPracticeInit.startSuiTangSingle(str);
        moHenPracticeInit.setPracticeShowPenSettingsCallback(new MoHenPractice.PracticeShowPenSettingsCallback() { // from class: com.mohen.edu.main.core.PracticeTool.1
            @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
            public void callShowPenSettings(View view, InkView inkView) {
                Log.d("johnson", "openNewNote callShowSettings");
                MoHenApplication.moHenSelf.setView(view);
                MoHenApplication.moHenSelf.setInkView(inkView);
                if (Configure.nowLauncherType == 1) {
                    if (MoHenApplication.moHenSelf.getNewLauncherActivity() != null) {
                        MoHenApplication.moHenSelf.getNewLauncherActivity().showPenSettingsWindow();
                    }
                } else if (Configure.nowLauncherType == 2) {
                    if (MoHenApplication.moHenSelf.getViewPageActivity() != null) {
                        MoHenApplication.moHenSelf.getViewPageActivity().showPenSettingsWindow();
                    }
                } else {
                    if (Configure.nowLauncherType != 3 || MoHenApplication.moHenSelf.getDynamicLauncherActivity() == null) {
                        return;
                    }
                    MoHenApplication.moHenSelf.getDynamicLauncherActivity().showPenSettingsWindow();
                }
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
            public void onPause() {
                if (Configure.nowLauncherType == 1) {
                    MoHenApplication.moHenSelf.getNewLauncherActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.core.PracticeTool.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MoHenApplication.moHenSelf.getPenSettingsWindow() == null || !MoHenApplication.moHenSelf.getPenSettingsWindow().isShowing()) {
                                return;
                            }
                            MoHenApplication.moHenSelf.getPenSettingsWindow().dismiss();
                        }
                    });
                } else if (Configure.nowLauncherType == 2) {
                    MoHenApplication.moHenSelf.getViewPageActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.core.PracticeTool.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MoHenApplication.moHenSelf.getPenSettingsWindow() == null || !MoHenApplication.moHenSelf.getPenSettingsWindow().isShowing()) {
                                return;
                            }
                            MoHenApplication.moHenSelf.getPenSettingsWindow().dismiss();
                        }
                    });
                } else if (Configure.nowLauncherType == 3) {
                    MoHenApplication.moHenSelf.getDynamicLauncherActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.core.PracticeTool.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MoHenApplication.moHenSelf.getPenSettingsWindow() == null || !MoHenApplication.moHenSelf.getPenSettingsWindow().isShowing()) {
                                return;
                            }
                            MoHenApplication.moHenSelf.getPenSettingsWindow().dismiss();
                        }
                    });
                }
            }
        });
    }
}
