package com.mohen.edu.main;

import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.util.ProjectUpgradeUnit;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UpgradeHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeActivity extends BaseActivity implements UpgradeHelper.UpgradeCallback {
    private ImageView ivOneKeyCheck;
    private ImageView ivOneKeyUpgrade;
    private LinearLayout llUpgradeAll;
    private ListView lvProjectList;
    private IntentFilter mFilter;
    private UpgradeHelper mHelper;
    private LayoutInflater mInflater;
    private UpgradePageActivity.ProjectAdapter mProjectAdapter;
    private RelativeLayout rlUpgradeTitle;
    private TextView tvNumUninstallDesc;
    private TextView tvNumUpgradeDesc;
    private String curInstallAction = UpgradeConfig._SELF_INSTALL_ACTION;
    private String curInstallType = UpgradeConfig._SELF_INSTALL_TYPE;
    private List<ProjectUpgradeUnit> upgrades = new ArrayList();
    private int upgradePosition = 0;
    private boolean upgradeAll = false;
    private boolean allowSingle = true;
    private boolean startOneKeyUpgrade = false;

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkAchieve() {
    }

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkApplicationInfo(ProjectUpgradeUnit projectUpgradeUnit) {
    }

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkFail() {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.upgrade_activity);
    }
}
