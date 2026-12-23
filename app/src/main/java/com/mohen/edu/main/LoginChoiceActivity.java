package com.mohen.edu.main;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class LoginChoiceActivity extends BaseActivity implements View.OnClickListener {
    public static final int LOGIN_TYPE = 0;
    public static final int RANGE_HOME = 1;
    public static final int RANGE_SCHOOL = 0;
    public static final int REQUEST_CODE_LOGIN = 0;
    public static final int REQUEST_CODE_SWITCH = 1;
    public static final int SWITCH_TYPE = 1;
    private ImageView ivLoginHome;
    private ImageView ivLoginSchool;
    private int loginOrSwitch;
    private DbManager mManager;
    private RelativeLayout rlLoginChoiceBackground;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login_choice);
        this.mManager = DbManager.getInstance(this);
        initView();
    }

    private void initView() {
        this.rlLoginChoiceBackground = (RelativeLayout) findViewById(R.id.rlLoginChoiceBackground);
        this.ivLoginSchool = (ImageView) findViewById(R.id.ivRangeSchool);
        this.ivLoginHome = (ImageView) findViewById(R.id.ivRangeHome);
        this.ivLoginSchool.setOnClickListener(this);
        this.ivLoginHome.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlLoginChoiceBackground.setBackgroundResource(R.drawable.login_choice_background);
            this.ivLoginSchool.setImageResource(R.drawable.login_school);
            this.ivLoginHome.setImageResource(R.drawable.login_home);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlLoginChoiceBackground.setBackgroundResource(R.drawable.login_choice_background_eyes);
            this.ivLoginSchool.setImageResource(R.drawable.login_school_eyes);
            this.ivLoginHome.setImageResource(R.drawable.login_home_eyes);
        }
        int intExtra = getIntent().getIntExtra("loginOrSwitch", 0);
        this.loginOrSwitch = intExtra;
        if (intExtra == 1) {
            UserInfo myInfo = getMyInfo();
            this.userInfo = myInfo;
            if (myInfo == null) {
                MoHenApplication.moHenSelf.executeLogout();
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.ivRangeSchool) {
            MoHenApplication.moHenSelf.setStudentLoginRange(0);
            int i = this.loginOrSwitch;
            if (i == 0) {
                parentToast(getString(R.string.switch_login_range_from_school));
            } else if (i == 1) {
                this.mManager.updateUserBaseUrlInfo(this, this.userInfo.getUserKey(), ImportantUrl.getActualAddressPreURL());
                parentToast(getString(R.string.switch_login_range_from_school));
            }
        } else if (view.getId() == R.id.ivRangeHome) {
            MoHenApplication.moHenSelf.setStudentLoginRange(1);
            int i2 = this.loginOrSwitch;
            if (i2 == 0) {
                parentToast(getString(R.string.switch_login_range_from_home));
            } else if (i2 == 1) {
                this.mManager.updateUserBaseUrlInfo(this, this.userInfo.getUserKey(), ImportantUrl.getActualAddressPreURL());
                parentToast(getString(R.string.switch_login_range_from_home));
            }
        }
        setResult(-1);
        finish();
    }
}
