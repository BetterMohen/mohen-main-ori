package com.mohen.edu.main;

import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.downloader.utils.Utils;
import com.itextpdf.text.pdf.PdfBoolean;
import com.knc.superhramanager.SuperHRAManager;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.receiver.PackageListenReceiver;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.M10Utils;
import com.mohen.edu.main.util.ProjectUpgradeUnit;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UpgradeHelper;
import com.mohen.edu.main.util.UriUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes.dex */
public class UpgradePageActivity extends BaseActivity implements UpgradeHelper.UpgradeCallback {
    private CSDKManager csdkManager;
    private ImageView ivOneKeyCheck;
    private ImageView ivOneKeyUpgrade;
    private LinearLayout llUpgradeAll;
    private ListView lvProjectList;
    private IntentFilter mFilter;
    private UpgradeHelper mHelper;
    private LayoutInflater mInflater;
    private ProjectAdapter mProjectAdapter;
    private SuperHRAManager mSuperHRAManager;
    private RelativeLayout rlUpgradeTitle;
    private TextView tvNumUninstallDesc;
    private TextView tvNumUpgradeDesc;
    private List<ProjectUpgradeUnit> upgrades = new ArrayList();
    private int upgradePosition = 0;
    private boolean upgradeAll = false;
    private boolean allowSingle = true;
    private boolean startOneKeyUpgrade = false;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.UpgradePageActivity.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "UpgradeActivity recevie action " + intent.getAction().toString());
            if (intent.getAction().toString().equals(PackageListenReceiver.ACTION_PACKAGE_CHANGED)) {
                String stringExtra = intent.getStringExtra("package");
                if (UpgradePageActivity.this.isContainPackage(stringExtra)) {
                    UpgradePageActivity.this.allowSingle = true;
                    Log.d("johnson", "install broadcast package is " + stringExtra);
                    for (int i = 0; i < UpgradePageActivity.this.upgrades.size(); i++) {
                        if (((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).getPackageName().equals(stringExtra)) {
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setNeedUpdate(false);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setCheck(true);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setInstall(true);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setVersionCode(UpgradePageActivity.this.getVersionCode(stringExtra));
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setVersionName(UpgradePageActivity.this.getVersionName(stringExtra));
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setStatus(6);
                            UpgradePageActivity.this.mProjectAdapter.refreshProjectList(UpgradePageActivity.this.upgrades);
                            if (UpgradePageActivity.this.startOneKeyUpgrade) {
                                Log.d("johnson", "upgrade " + stringExtra + " success, will upgrade next one");
                                UpgradePageActivity.access$008(UpgradePageActivity.this);
                                UpgradePageActivity.this.executeNextUpgrade();
                            }
                        }
                    }
                    if (stringExtra.equals("com.mohen.edu.main")) {
                        MoHenApplication.moHenSelf.executeLogout();
                        return;
                    }
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals("android.intent.action.PACKAGE_ADDED")) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(intent.getExtras().getInt("android.intent.extra.UID"));
                String str = packagesForUid.length > 0 ? packagesForUid[0] : "";
                Log.d("johnson", "install package " + str + " success");
                if (UpgradePageActivity.this.isContainPackage(str)) {
                    UpgradePageActivity.this.allowSingle = true;
                    Log.d("johnson", "install broadcast package is " + str);
                    for (int i2 = 0; i2 < UpgradePageActivity.this.upgrades.size(); i2++) {
                        if (((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).getPackageName().equals(str)) {
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setNeedUpdate(false);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setCheck(true);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setInstall(true);
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setVersionCode(UpgradePageActivity.this.getVersionCode(str));
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setVersionName(UpgradePageActivity.this.getVersionName(str));
                            ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i2)).setStatus(6);
                            UpgradePageActivity.this.mProjectAdapter.refreshProjectList(UpgradePageActivity.this.upgrades);
                            if (UpgradePageActivity.this.startOneKeyUpgrade) {
                                Log.d("johnson", "upgrade " + str + " success, will upgrade next one");
                                UpgradePageActivity.access$008(UpgradePageActivity.this);
                                UpgradePageActivity.this.executeNextUpgrade();
                            }
                        }
                    }
                    if (str.equals("com.mohen.edu.main")) {
                        MoHenApplication.moHenSelf.executeLogout();
                    }
                }
            }
        }
    };

    static /* synthetic */ int access$008(UpgradePageActivity upgradePageActivity) {
        int i = upgradePageActivity.upgradePosition;
        upgradePageActivity.upgradePosition = i + 1;
        return i;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.upgrade_activity);
        initView();
        init();
    }

    private void init() {
        Log.d("johnson", "UpgradePageActivity init, will register");
        UpgradeHelper upgradeHelper = new UpgradeHelper(this);
        this.mHelper = upgradeHelper;
        upgradeHelper.setCallback(this);
        this.upgrades.clear();
        this.mHelper.checkAllUpgrade();
        ProjectAdapter projectAdapter = new ProjectAdapter();
        this.mProjectAdapter = projectAdapter;
        projectAdapter.refreshProjectList(this.upgrades);
        this.lvProjectList.setAdapter((ListAdapter) this.mProjectAdapter);
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperHRAManager = new SuperHRAManager(this);
        }
        this.mFilter = new IntentFilter();
        if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
            this.mFilter.addAction("android.intent.action.PACKAGE_ADDED");
            this.mFilter.addDataScheme("package");
        } else {
            this.mFilter.addAction(PackageListenReceiver.ACTION_PACKAGE_CHANGED);
        }
        registerReceiver(this.mReceiver, this.mFilter);
        Log.d("johnson", "UpgradeActivity register ACTION_PACKAGE_ADDED");
    }

    private void initView() {
        this.llUpgradeAll = (LinearLayout) findViewById(R.id.llUpgradeAll);
        this.rlUpgradeTitle = (RelativeLayout) findViewById(R.id.rlUpgradeTitle);
        this.tvNumUninstallDesc = (TextView) findViewById(R.id.tvNumUninstallDesc);
        this.tvNumUpgradeDesc = (TextView) findViewById(R.id.tvNumUpgradeDesc);
        this.tvNumUninstallDesc.setVisibility(8);
        this.tvNumUpgradeDesc.setVisibility(8);
        ImageView imageView = (ImageView) findViewById(R.id.ivOneKeyCheck);
        this.ivOneKeyCheck = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivOneKeyUpgrade);
        this.ivOneKeyUpgrade = imageView2;
        imageView2.setOnClickListener(this);
        this.ivOneKeyUpgrade.setVisibility(4);
        this.lvProjectList = (ListView) findViewById(R.id.lvProjectList);
        this.ivOneKeyCheck.setVisibility(8);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llUpgradeAll.setBackgroundColor(Color.parseColor("#ffffff"));
            this.rlUpgradeTitle.setBackgroundColor(Color.parseColor("#4cc389"));
            this.lvProjectList.setBackgroundColor(Color.parseColor("#ffffff"));
            this.ivOneKeyCheck.setImageResource(R.drawable.one_key_check);
            this.ivOneKeyUpgrade.setImageResource(R.drawable.one_key_upgrade);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llUpgradeAll.setBackgroundColor(Color.parseColor("#d4d2ce"));
            this.rlUpgradeTitle.setBackgroundColor(Color.parseColor("#6f6f6f"));
            this.lvProjectList.setBackgroundColor(Color.parseColor("#d4d2ce"));
            this.ivOneKeyCheck.setImageResource(R.drawable.one_key_check_eyes);
            this.ivOneKeyUpgrade.setImageResource(R.drawable.one_key_upgrade_eyes);
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        MoHenApplication.setStayUpgradeAactivity(true);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MoHenApplication.setStayUpgradeAactivity(false);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        UpgradeHelper upgradeHelper;
        super.onClick(view);
        if (view.getId() == R.id.ivOneKeyUpgrade) {
            if (this.startOneKeyUpgrade) {
                MoHenApplication.moHenSelf.showToast(getString(R.string.already_one_key_upgrade));
                return;
            }
            this.startOneKeyUpgrade = true;
            this.upgradePosition = 0;
            executeNextUpgrade();
            return;
        }
        if (view.getId() != R.id.ivOneKeyCheck || (upgradeHelper = this.mHelper) == null) {
            return;
        }
        upgradeHelper.checkAllUpgrade();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeNextUpgrade() {
        if (this.upgradePosition < this.upgrades.size()) {
            if (!this.upgrades.get(this.upgradePosition).isInstall() || this.upgrades.get(this.upgradePosition).isNeedUpdate()) {
                if (UpgradeHelper.getWholeUrl(this.upgrades.get(this.upgradePosition).getUrlPre(), this.upgrades.get(this.upgradePosition).getUrlParams()).equals("") || !UpgradeHelper.getWholeUrl(this.upgrades.get(this.upgradePosition).getUrlPre(), this.upgrades.get(this.upgradePosition).getUrlParams()).contains(HttpHost.DEFAULT_SCHEME_NAME)) {
                    this.upgradePosition++;
                    executeNextUpgrade();
                    return;
                } else {
                    int i = this.upgradePosition;
                    executeDownloadUpgrade(i, false, UpgradeHelper.getWholeUrl(this.upgrades.get(i).getUrlPre(), this.upgrades.get(this.upgradePosition).getUrlParams()), Configure.NEW_DOWNLOAD_PATH, this.upgrades.get(this.upgradePosition).getPackageName() + ".apk", this.upgrades.get(this.upgradePosition).getSize());
                    return;
                }
            }
            Log.d("johnson", this.upgrades.get(this.upgradePosition).getPackageName() + " not need upgrade, next one");
            this.upgradePosition++;
            executeNextUpgrade();
            return;
        }
        MoHenApplication.moHenSelf.showToast(getString(R.string.all_app_upgrade_achieve));
        this.ivOneKeyUpgrade.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDownloadUpgrade(final int i, boolean z, String str, final String str2, final String str3, final long j) {
        if (z && this.startOneKeyUpgrade) {
            MoHenApplication.moHenSelf.showToast(getString(R.string.doing_one_key_upgrade));
            return;
        }
        if (this.allowSingle) {
            this.allowSingle = false;
            Log.d("johnson", "will download " + str3 + ", url is " + str);
            this.upgrades.get(i).setStatus(2);
            this.mProjectAdapter.refreshProjectList(this.upgrades);
            PRDownloader.download(str, str2, str3).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.UpgradePageActivity.2
                @Override // com.downloader.OnProgressListener
                public void onProgress(Progress progress) {
                    double d;
                    long j2;
                    if (j == 0) {
                        d = progress.currentBytes;
                        j2 = progress.totalBytes;
                    } else {
                        d = progress.currentBytes;
                        j2 = j;
                    }
                    int i2 = (int) ((d / j2) * 100.0d);
                    Log.d("johnson", "progress currentBytes = " + progress.currentBytes + ", totalBytes = " + progress.totalBytes + ", size = " + j);
                    Log.d("johnson", "download progress is " + i2);
                    ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setProgressOrInstallDesc(i2 + "%");
                    UpgradePageActivity.this.mProjectAdapter.refreshProjectList(UpgradePageActivity.this.upgrades);
                }
            }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.UpgradePageActivity.1
                @Override // com.downloader.OnDownloadListener
                public void onError(Error error) {
                    MoHenApplication.moHenSelf.showToast(UpgradePageActivity.this.getString(R.string.download_app_error) + error.getServerErrorMessage());
                    UpgradePageActivity.this.upgradePosition = 0;
                    UpgradePageActivity.this.startOneKeyUpgrade = false;
                    UpgradePageActivity.this.allowSingle = true;
                    ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setStatus(4);
                    UpgradePageActivity.this.mProjectAdapter.refreshProjectList(UpgradePageActivity.this.upgrades);
                }

                @Override // com.downloader.OnDownloadListener
                public void onDownloadComplete() {
                    Log.d("johnson", "download complete");
                    ((ProjectUpgradeUnit) UpgradePageActivity.this.upgrades.get(i)).setStatus(3);
                    UpgradePageActivity.this.mProjectAdapter.refreshProjectList(UpgradePageActivity.this.upgrades);
                    UpgradePageActivity.this.install(Utils.getPath(str2, str3), i);
                }
            });
            return;
        }
        MoHenApplication.moHenSelf.showToast(getString(R.string.pls_wait_before_achieve));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void install(String str, int i) {
        this.upgrades.get(i).setStatus(5);
        this.upgrades.get(i).setProgressOrInstallDesc("正在安装...");
        this.mProjectAdapter.refreshProjectList(this.upgrades);
        try {
            if (DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 38) {
                if (DevicesModel.getDeviceStyle() != 39 && DevicesModel.getDeviceStyle() != 41) {
                    if (DevicesModel.getDeviceStyle() == 42) {
                        this.csdkManager.disableInstallation(false);
                        this.csdkManager.setPersistValue("persist.sys.csdk.installpackage.verification", PdfBoolean.TRUE);
                        this.csdkManager.installPackage(str);
                        return;
                    }
                    if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                        if (DevicesModel.getDeviceStyle() == 46) {
                            this.mSuperHRAManager.silentInstall(str);
                            return;
                        }
                        Intent intent = new Intent(UpgradeConfig.getInstallAction());
                        intent.addFlags(268435456);
                        intent.setDataAndType(UriUtils.getUri(this.mContext, intent, new File(str)), UpgradeConfig.getInstallType());
                        this.mContext.startActivity(intent);
                        return;
                    }
                    M10Utils.m9InstallAppSilently(this, str);
                    return;
                }
                if (DevicesModel.getDeviceStyle() == 41) {
                    boolean z = Configure.isS8HasPermission;
                }
                Intent intent2 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent2.putExtra("packagePath", str);
                this.mContext.sendBroadcast(intent2);
                Log.d("johnson", "will send broadcast com.mohen.edu.setting.broadcast.Install_Third_App_Control, file is " + str);
                return;
            }
            String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
            Log.d("johnson", "install one model is " + systemPropString);
            if (!systemPropString.equals(DevicesModel._MOHEN_M9_SIGN) && !systemPropString.equals(DevicesModel._US828_SIGN1)) {
                Intent intent3 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent3.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                intent3.putExtra("packagePath", str);
                this.mContext.sendBroadcast(intent3);
                return;
            }
            Log.d("johnson", "will m9 silence install");
            M10Utils.m9InstallAppSilently(this, str);
        } catch (Exception e) {
            e.printStackTrace();
            MoHenApplication.moHenSelf.showToast(getString(R.string.install_error));
            this.upgrades.get(i).setStatus(7);
            this.mProjectAdapter.refreshProjectList(this.upgrades);
        }
    }

    class ProjectAdapter extends BaseAdapter {
        private List<ProjectUpgradeUnit> upgrades;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        ProjectAdapter() {
        }

        public void refreshProjectList(List<ProjectUpgradeUnit> list) {
            this.upgrades = list;
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.upgrades.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.upgrades.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            UpgradePageActivity upgradePageActivity = UpgradePageActivity.this;
            upgradePageActivity.mInflater = LayoutInflater.from(upgradePageActivity.mContext);
            if (view == null) {
                view = UpgradePageActivity.this.mInflater.inflate(R.layout.upgrade_adapter_item, (ViewGroup) null);
                viewHolder = new ViewHolder();
                viewHolder.rlUpgradeListAll = (RelativeLayout) view.findViewById(R.id.rlUpgradeListAll);
                viewHolder.ivProjectIcon = (ImageView) view.findViewById(R.id.ivProjectIcon);
                viewHolder.projectName = (TextView) view.findViewById(R.id.tvProjectName);
                viewHolder.installStatus = (TextView) view.findViewById(R.id.tvInstallStatus);
                viewHolder.versionCode = (TextView) view.findViewById(R.id.tvVersionCode);
                viewHolder.versionName = (TextView) view.findViewById(R.id.tvVersionName);
                viewHolder.newStatus = (ImageView) view.findViewById(R.id.ivNewStatus);
                viewHolder.btnUpgrade = (ImageView) view.findViewById(R.id.btnUpgrade);
                viewHolder.btnInstall = (ImageView) view.findViewById(R.id.btnInstall);
                viewHolder.ivUpgradeOrInstallStatus = (ImageView) view.findViewById(R.id.ivUpgradeOrInstallStatus);
                viewHolder.llProgressView = (RelativeLayout) view.findViewById(R.id.llProgressView);
                viewHolder.pbProgress = (ProgressBar) view.findViewById(R.id.pbProgress);
                viewHolder.tvProgress = (TextView) view.findViewById(R.id.tvProgress);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            if (ProtectedEyesUtils.getUIMode() != 0) {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    viewHolder.rlUpgradeListAll.setBackgroundResource(R.drawable.practice_list_background_eyes);
                    viewHolder.newStatus.setImageResource(R.drawable.newest_icon_eyes);
                    viewHolder.btnUpgrade.setImageResource(R.drawable.update_eyes);
                    viewHolder.btnInstall.setImageResource(R.drawable.install_eyes);
                    BitmapUtil.setImageLayer(viewHolder.ivProjectIcon);
                }
            } else {
                viewHolder.rlUpgradeListAll.setBackgroundResource(R.drawable.practice_list_background);
                viewHolder.newStatus.setImageResource(R.drawable.newest_icon);
                viewHolder.btnUpgrade.setImageResource(R.drawable.update);
                viewHolder.btnInstall.setImageResource(R.drawable.install);
                BitmapUtil.rebackImageLayer(viewHolder.ivProjectIcon);
            }
            if (UpgradePageActivity.this.getApplicationIcon(this.upgrades.get(i).getPackageName()) != null) {
                viewHolder.ivProjectIcon.setImageDrawable(UpgradePageActivity.this.getApplicationIcon(this.upgrades.get(i).getPackageName()));
            } else {
                viewHolder.ivProjectIcon.setImageResource(R.drawable.ic_launcher);
            }
            viewHolder.projectName.setText(this.upgrades.get(i).getProjectName());
            viewHolder.versionCode.setText(UpgradePageActivity.this.mContext.getString(R.string.upgrade_version_infomation, this.upgrades.get(i).getVersionCode()));
            viewHolder.versionName.setText(this.upgrades.get(i).getVersionName().replace("Foxconn", "Sign"));
            if (this.upgrades.get(i).isInstall()) {
                viewHolder.installStatus.setText("已安装");
                viewHolder.installStatus.setTextColor(Color.parseColor("#333333"));
                viewHolder.versionCode.setVisibility(0);
                viewHolder.versionName.setVisibility(0);
                viewHolder.btnUpgrade.setVisibility(0);
                viewHolder.btnInstall.setVisibility(8);
                viewHolder.newStatus.setVisibility(0);
                if (this.upgrades.get(i).isNeedUpdate()) {
                    if (UpgradePageActivity.this.upgradeAll) {
                        viewHolder.btnUpgrade.setVisibility(8);
                    } else {
                        viewHolder.btnUpgrade.setVisibility(0);
                    }
                    viewHolder.newStatus.setVisibility(8);
                } else {
                    viewHolder.newStatus.setVisibility(0);
                    viewHolder.btnUpgrade.setVisibility(8);
                }
            } else {
                viewHolder.installStatus.setText("未安装");
                if (ProtectedEyesUtils.getUIMode() != 0) {
                    if (ProtectedEyesUtils.getUIMode() == 1) {
                        viewHolder.installStatus.setTextColor(Color.parseColor("#333333"));
                    }
                } else {
                    viewHolder.installStatus.setTextColor(Color.parseColor("#fdac1a"));
                }
                viewHolder.versionCode.setVisibility(8);
                viewHolder.versionName.setVisibility(8);
                viewHolder.btnUpgrade.setVisibility(8);
                if (UpgradePageActivity.this.upgradeAll) {
                    viewHolder.btnInstall.setVisibility(8);
                } else {
                    viewHolder.btnInstall.setVisibility(0);
                }
                viewHolder.newStatus.setVisibility(8);
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                if (this.upgrades.get(i).getStatus() != 0 && this.upgrades.get(i).getStatus() != 1) {
                    if (this.upgrades.get(i).getStatus() != 2) {
                        if (this.upgrades.get(i).getStatus() != 3) {
                            if (this.upgrades.get(i).getStatus() != 4) {
                                if (this.upgrades.get(i).getStatus() != 5) {
                                    if (this.upgrades.get(i).getStatus() != 6) {
                                        if (this.upgrades.get(i).getStatus() == 7) {
                                            viewHolder.llProgressView.setVisibility(8);
                                            viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                                            if (this.upgrades.get(i).isInstall()) {
                                                viewHolder.btnUpgrade.setVisibility(0);
                                                viewHolder.btnInstall.setVisibility(8);
                                            } else {
                                                viewHolder.btnInstall.setVisibility(0);
                                                viewHolder.btnUpgrade.setVisibility(8);
                                            }
                                        }
                                    } else {
                                        viewHolder.llProgressView.setVisibility(8);
                                        viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                                        viewHolder.btnUpgrade.setVisibility(8);
                                        viewHolder.btnInstall.setVisibility(8);
                                    }
                                } else {
                                    viewHolder.llProgressView.setVisibility(0);
                                    viewHolder.tvProgress.setText(this.upgrades.get(i).getProgressOrInstallDesc());
                                    viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                                    viewHolder.btnUpgrade.setVisibility(8);
                                    viewHolder.btnInstall.setVisibility(8);
                                }
                            } else {
                                viewHolder.llProgressView.setVisibility(8);
                                viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                                if (this.upgrades.get(i).isInstall()) {
                                    viewHolder.btnUpgrade.setVisibility(0);
                                    viewHolder.btnInstall.setVisibility(8);
                                } else {
                                    viewHolder.btnInstall.setVisibility(0);
                                    viewHolder.btnUpgrade.setVisibility(8);
                                }
                            }
                        }
                    } else {
                        viewHolder.llProgressView.setVisibility(0);
                        viewHolder.tvProgress.setText(this.upgrades.get(i).getProgressOrInstallDesc());
                        viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                        viewHolder.btnInstall.setVisibility(8);
                        viewHolder.btnUpgrade.setVisibility(8);
                    }
                }
            } else if (ProtectedEyesUtils.getUIMode() == 1 && this.upgrades.get(i).getStatus() != 0 && this.upgrades.get(i).getStatus() != 1) {
                if (this.upgrades.get(i).getStatus() != 5) {
                    if (this.upgrades.get(i).getStatus() == 6) {
                        viewHolder.llProgressView.setVisibility(8);
                        viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                        viewHolder.btnUpgrade.setVisibility(8);
                        viewHolder.btnInstall.setVisibility(8);
                    }
                } else {
                    viewHolder.llProgressView.setVisibility(0);
                    viewHolder.tvProgress.setText(this.upgrades.get(i).getProgressOrInstallDesc());
                    viewHolder.ivUpgradeOrInstallStatus.setVisibility(8);
                    viewHolder.btnInstall.setVisibility(8);
                    viewHolder.btnUpgrade.setVisibility(8);
                }
            }
            viewHolder.btnUpgrade.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.UpgradePageActivity.ProjectAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    UpgradePageActivity.this.executeDownloadUpgrade(i, true, UpgradeHelper.getWholeUrl(((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getUrlPre(), ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getUrlParams()), Configure.NEW_DOWNLOAD_PATH, ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getPackageName() + ".apk", ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getSize());
                }
            });
            viewHolder.btnInstall.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.UpgradePageActivity.ProjectAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    UpgradePageActivity.this.executeDownloadUpgrade(i, true, UpgradeHelper.getWholeUrl(((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getUrlPre(), ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getUrlParams()), Configure.NEW_DOWNLOAD_PATH, ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getPackageName() + ".apk", ((ProjectUpgradeUnit) ProjectAdapter.this.upgrades.get(i)).getSize());
                }
            });
            return view;
        }

        class ViewHolder {
            private ImageView btnInstall;
            private ImageView btnUpgrade;
            private TextView installStatus;
            private ImageView ivProjectIcon;
            private ImageView ivUpgradeOrInstallStatus;
            private RelativeLayout llProgressView;
            private ImageView newStatus;
            private ProgressBar pbProgress;
            private TextView projectName;
            private RelativeLayout rlUpgradeListAll;
            private TextView tvProgress;
            private TextView versionCode;
            private TextView versionName;

            ViewHolder() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    public Drawable getApplicationIcon(String str) {
        for (PackageInfo packageInfo : getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(str)) {
                if (packageInfo == null) {
                    return null;
                }
                return packageInfo.applicationInfo.loadIcon(getPackageManager());
            }
        }
        packageInfo = null;
        if (packageInfo == null) {
            return null;
        }
        return packageInfo.applicationInfo.loadIcon(getPackageManager());
    }

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkApplicationInfo(ProjectUpgradeUnit projectUpgradeUnit) {
        this.upgrades.add(projectUpgradeUnit);
        this.mProjectAdapter.refreshProjectList(this.upgrades);
    }

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkAchieve() {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.upgrades.size()) {
                z = false;
                break;
            } else {
                if (!this.upgrades.get(i).isInstall() || this.upgrades.get(i).isNeedUpdate()) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        if (z) {
            this.ivOneKeyUpgrade.setVisibility(0);
        } else {
            MoHenApplication.moHenSelf.showToast(getString(R.string.all_software_is_newest));
            this.ivOneKeyUpgrade.setVisibility(8);
        }
        this.ivOneKeyCheck.setVisibility(8);
    }

    @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
    public void checkFail() {
        MoHenApplication.moHenSelf.showToast(getString(R.string.check_upgrade_error));
        this.ivOneKeyUpgrade.setVisibility(8);
        this.ivOneKeyCheck.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public String getVersionCode(String str) {
        for (PackageInfo packageInfo : this.mContext.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(str)) {
                if (packageInfo == null) {
                    return LatexConstant.Num_0;
                }
                return packageInfo.versionCode + "";
            }
        }
        packageInfo = null;
        if (packageInfo == null) {
            return LatexConstant.Num_0;
        }
        return packageInfo.versionCode + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public String getVersionName(String str) {
        for (PackageInfo packageInfo : this.mContext.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(str)) {
                if (packageInfo == null) {
                    return "";
                }
                return packageInfo.versionName;
            }
        }
        packageInfo = null;
        if (packageInfo == null) {
            return "";
        }
        return packageInfo.versionName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isContainPackage(String str) {
        if (this.upgrades == null) {
            return false;
        }
        for (int i = 0; i < this.upgrades.size(); i++) {
            if (this.upgrades.get(i).getPackageName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
            this.mReceiver = null;
        }
        super.onDestroy();
    }
}
