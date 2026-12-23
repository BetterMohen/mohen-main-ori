package com.mohen.edu.main.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.server.HttpService;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UpgradeHelper {
    private IHttpService iHttpService;
    private UpgradeCallback mCallback;
    private Context mContext;
    private List<String> packages;
    private int position;
    private List<String> projects;
    private List<String> versionNames;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.util.UpgradeHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                UpgradeHelper.this.mContext.unbindService(UpgradeHelper.this.conn);
            }
            UpgradeHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                UpgradeHelper.this.iHttpService.registorCallback(UpgradeHelper.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            UpgradeHelper.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new AnonymousClass2();

    public interface UpgradeCallback {
        void checkAchieve();

        void checkApplicationInfo(ProjectUpgradeUnit projectUpgradeUnit);

        void checkFail();
    }

    static /* synthetic */ int access$508(UpgradeHelper upgradeHelper) {
        int i = upgradeHelper.position;
        upgradeHelper.position = i + 1;
        return i;
    }

    public UpgradeHelper(Context context) {
        this.mContext = context;
    }

    public void setCallback(UpgradeCallback upgradeCallback) {
        this.mCallback = upgradeCallback;
    }

    public void checkAllUpgrade() {
        this.position = 0;
        initUpgradeInfo();
        executeNextOne();
    }

    private void initUpgradeInfo() {
        UpgradeConfig.init(this.mContext);
        this.projects = UpgradeConfig.getAppNames();
        this.packages = UpgradeConfig.getPackageNames();
        this.versionNames = UpgradeConfig.getVersionNames();
    }

    private void checkApplicationUpgrade(String str, String str2, String str3) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", "Load");
        serviceIntent.putExtra("mode", "getAPK");
        serviceIntent.putExtra("package", Configure.transferUrl(str));
        serviceIntent.putExtra("vname", Configure.transferUrl(str2));
        serviceIntent.putExtra("self", Configure.transferUrl(str3));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 73);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeNextOne() {
        if (this.position >= this.packages.size() || this.position >= this.versionNames.size()) {
            return;
        }
        checkApplicationUpgrade(this.packages.get(this.position), this.versionNames.get(this.position), getApplicationVersionCode(this.packages.get(this.position)));
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.util.UpgradeHelper$2, reason: invalid class name */
    class AnonymousClass2 extends ICallback.Stub {
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        AnonymousClass2() {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 73) {
                return;
            }
            MoHenApplication.moHenSelf.showToast(UpgradeHelper.this.mContext.getString(R.string.check_upgrade_fail) + LatexConstant.Colon + str);
            if (UpgradeHelper.this.mCallback != null) {
                UpgradeHelper.this.mCallback.checkFail();
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (UpgradeHelper.this.position >= UpgradeHelper.this.projects.size() || UpgradeHelper.this.position >= UpgradeHelper.this.packages.size() || UpgradeHelper.this.position >= UpgradeHelper.this.versionNames.size()) {
                return;
            }
            Log.d("johnson", "~~~result is " + str);
            if (i != 73) {
                return;
            }
            if (str.equals("")) {
                ProjectUpgradeUnit projectUpgradeUnit = new ProjectUpgradeUnit();
                projectUpgradeUnit.setProjectName((String) UpgradeHelper.this.projects.get(UpgradeHelper.this.position));
                projectUpgradeUnit.setPackageName((String) UpgradeHelper.this.packages.get(UpgradeHelper.this.position));
                UpgradeHelper upgradeHelper = UpgradeHelper.this;
                projectUpgradeUnit.setVersionCode(upgradeHelper.getApplicationVersionCode((String) upgradeHelper.packages.get(UpgradeHelper.this.position)));
                projectUpgradeUnit.setNewVersionCode(LatexConstant.Num_0);
                projectUpgradeUnit.setVersionName((String) UpgradeHelper.this.versionNames.get(UpgradeHelper.this.position));
                UpgradeHelper upgradeHelper2 = UpgradeHelper.this;
                projectUpgradeUnit.setInstall(upgradeHelper2.isPackageInstall((String) upgradeHelper2.packages.get(UpgradeHelper.this.position)));
                projectUpgradeUnit.setCheck(true);
                projectUpgradeUnit.setNeedUpdate(false);
                projectUpgradeUnit.setUrlPre("");
                projectUpgradeUnit.setUrlParams("");
                projectUpgradeUnit.setStatus(1);
                projectUpgradeUnit.setSize(0L);
                if (UpgradeHelper.this.mCallback != null) {
                    UpgradeHelper.this.mCallback.checkApplicationInfo(projectUpgradeUnit);
                }
            } else {
                try {
                    final ProjectUpgradeUnit projectUpgradeUnit2 = new ProjectUpgradeUnit();
                    projectUpgradeUnit2.setProjectName((String) UpgradeHelper.this.projects.get(UpgradeHelper.this.position));
                    projectUpgradeUnit2.setPackageName((String) UpgradeHelper.this.packages.get(UpgradeHelper.this.position));
                    UpgradeHelper upgradeHelper3 = UpgradeHelper.this;
                    projectUpgradeUnit2.setVersionCode(upgradeHelper3.getApplicationVersionCode((String) upgradeHelper3.packages.get(UpgradeHelper.this.position)));
                    projectUpgradeUnit2.setVersionName((String) UpgradeHelper.this.versionNames.get(UpgradeHelper.this.position));
                    UpgradeHelper upgradeHelper4 = UpgradeHelper.this;
                    projectUpgradeUnit2.setInstall(upgradeHelper4.isPackageInstall((String) upgradeHelper4.packages.get(UpgradeHelper.this.position)));
                    projectUpgradeUnit2.setCheck(true);
                    final JSONObject jSONObject = new JSONObject(str);
                    int i2 = jSONObject.getInt("ver");
                    int i3 = jSONObject.getInt("self");
                    projectUpgradeUnit2.setNewVersionCode(i2 + "");
                    projectUpgradeUnit2.setStatus(1);
                    if (i2 > i3) {
                        projectUpgradeUnit2.setNeedUpdate(true);
                        if (CdnUtils.isUseOldDownload()) {
                            projectUpgradeUnit2.setUrlPre(ImportantUrl.getActualAddressPreURL());
                            UpgradeHelper upgradeHelper5 = UpgradeHelper.this;
                            projectUpgradeUnit2.setUrlParams(upgradeHelper5.getUrlParams((String) upgradeHelper5.packages.get(UpgradeHelper.this.position), (String) UpgradeHelper.this.versionNames.get(UpgradeHelper.this.position), i2 + "", false));
                            projectUpgradeUnit2.setSize(jSONObject.getInt("size"));
                            if (UpgradeHelper.this.mCallback != null) {
                                UpgradeHelper.this.mCallback.checkApplicationInfo(projectUpgradeUnit2);
                            }
                        } else {
                            projectUpgradeUnit2.setUrlPre(MoHenApplication.moHenSelf.getCDNURLHeader());
                            CdnUtils.getDownloadStuUrl((String) UpgradeHelper.this.packages.get(UpgradeHelper.this.position), (String) UpgradeHelper.this.versionNames.get(UpgradeHelper.this.position), i2 + "", new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.util.UpgradeHelper.2.1
                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlFail(String str2) {
                                }

                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlSuccess(final String str2) {
                                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.util.UpgradeHelper.2.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                projectUpgradeUnit2.setSize(jSONObject.getInt("size"));
                                                projectUpgradeUnit2.setUrlParams(str2);
                                                if (UpgradeHelper.this.mCallback != null) {
                                                    UpgradeHelper.this.mCallback.checkApplicationInfo(projectUpgradeUnit2);
                                                }
                                            } catch (JSONException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    } else {
                        projectUpgradeUnit2.setNeedUpdate(false);
                        projectUpgradeUnit2.setUrlPre("");
                        projectUpgradeUnit2.setUrlParams("");
                        projectUpgradeUnit2.setSize(jSONObject.getInt("size"));
                        if (UpgradeHelper.this.mCallback != null) {
                            UpgradeHelper.this.mCallback.checkApplicationInfo(projectUpgradeUnit2);
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            UpgradeHelper.access$508(UpgradeHelper.this);
            if (UpgradeHelper.this.position >= UpgradeHelper.this.projects.size()) {
                if (UpgradeHelper.this.mCallback != null) {
                    UpgradeHelper.this.mCallback.checkAchieve();
                    return;
                }
                return;
            }
            UpgradeHelper.this.executeNextOne();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0027 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    public boolean isPackageInstall(String str) {
        for (PackageInfo packageInfo : this.mContext.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(str)) {
                if (packageInfo != null) {
                    return true;
                }
                return false;
            }
        }
        packageInfo = null;
        if (packageInfo != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public String getApplicationVersionCode(String str) {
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
    public String getUrlParams(String str, String str2, String str3, boolean z) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("Load"));
        requestParams.put("mode", Configure.transferUrl("downStu"));
        requestParams.put("package", Configure.transferUrl(str));
        requestParams.put("vname", Configure.transferUrl(str2));
        requestParams.put("vcode", Configure.transferUrl(str3));
        if (z) {
            requestParams.put("_getFileToken", "1");
        }
        return requestParams.toString();
    }

    public static String getWholeUrl(String str, String str2) {
        return str + "?" + str2;
    }
}
