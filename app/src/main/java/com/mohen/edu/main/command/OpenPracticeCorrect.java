package com.mohen.edu.main.command;

import android.content.Context;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.practice.MoHenPractice;

/* JADX INFO: loaded from: classes.dex */
public class OpenPracticeCorrect extends MoHenCommand {
    private String id;
    private Context mContext;
    private int practiceOrNote;
    private UserInfo userInfo;

    public void setWorkId(String str, int i) {
        Log.d("johnson", "this practice id is " + str);
        this.id = str;
        this.practiceOrNote = i;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        Log.d("johnson", "OpenPracticeCorrect open~");
        this.mContext = context;
        UserInfo myInfo = ((BaseActivity) context).getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            MoHenApplication.hookWebView();
            MoHenPractice.init(this.mContext, "", ImportantUrl.getActualAddressPreURL(), this.userInfo.getUserKey(), this.userInfo.getUserId(), this.userInfo.getUserName(), this.userInfo.getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand()).startSuiTangHuGai(this.id);
        }
        return super.open(context);
    }
}
