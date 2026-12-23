package com.knc.superhramanager;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HraManager;
import android.os.Looper;
import com.mohen.edu.main.action.SysInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SuperHRAManager {
    private static Context mContext;
    public static SuperHRAManager mSuperHRAManager;
    private BluetoothAdapter bluetoothAdapter;
    private ConnectivityManager connectivityManager;
    private WifiManager mWifiManager;
    private HraManager mhraManager;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private String TAG = "SuperHRAManager";

    public SuperHRAManager() {
    }

    public SuperHRAManager(Context context) {
        this.mhraManager = (HraManager) context.getSystemService(HraManager.class);
        mContext = context;
        this.mWifiManager = (WifiManager) context.getApplicationContext().getSystemService(SysInfo._NAME_WIFI);
        this.connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    public static SuperHRAManager getSuperHRAManager(Context context) {
        if (mSuperHRAManager == null) {
            mSuperHRAManager = new SuperHRAManager(context);
        }
        return mSuperHRAManager;
    }

    public void setNetFirwall(boolean z) {
        this.mhraManager.setNetFirwall(z);
    }

    public void setWhiteNetApp(List<String> list) {
        this.mhraManager.setWhiteNetApp(list);
    }

    public List<String> getWhiteNetApp() {
        return this.mhraManager.getWhiteNetApp();
    }

    public void delWhiteNetApp(List<String> list) {
        this.mhraManager.delWhiteNetApp(list);
    }

    public void clearWhiteNetApp() {
        this.mhraManager.clearWhiteNetApp();
    }

    public void setWhiteUrlList(List<String> list) {
        this.mhraManager.setWhiteUrlList(list);
    }

    public List<String> getWhiteUrlList() {
        return this.mhraManager.getWhiteUrlList();
    }

    public void delWhiteUrlList(List<String> list) {
        this.mhraManager.delWhiteUrlList(list);
    }

    public void clearWhiteUrlList() {
        this.mhraManager.clearWhiteUrlList();
    }

    public void setCameraDisabled(boolean z) {
        this.mhraManager.setCameraDisabled(z);
    }

    public boolean isCameraDisabled() {
        return this.mhraManager.isCameraDisabled();
    }

    public void setBluetoothDisable(boolean z) {
        this.mhraManager.setBluetoothDisable(z);
    }

    public boolean isBluetoothDisable() {
        return this.mhraManager.isBluetoothDisable();
    }

    public void setExternalStorageDisabled(boolean z) {
        this.mhraManager.setExternalStorageDisabled(z);
    }

    public boolean isExternalStorageDisabled() {
        return this.mhraManager.isExternalStorageDisabled();
    }

    public void setGPSDisable(boolean z) {
        this.mhraManager.setGPSDisable(z);
    }

    public boolean isGpsDisable() {
        return this.mhraManager.isGpsDisable();
    }

    public void turnOnGPS(boolean z) {
        this.mhraManager.turnOnGPS(z);
    }

    public boolean isGPSTurnOn() {
        return this.mhraManager.isGPSTurnOn();
    }

    public void turnOnAdb(boolean z) {
        this.mhraManager.turnOnAdb(z);
    }

    public boolean isAdbTurnOn() {
        return this.mhraManager.isAdbTurnOn();
    }

    public void setUSBDataDisabled(boolean z) {
        this.mhraManager.setUSBDataDisabled(z);
    }

    public boolean isUSBDataDisabled() {
        return this.mhraManager.isUSBDataDisabled();
    }

    public void setUSBOtgDisabled(boolean z) {
        this.mhraManager.setUSBOtgDisabled(z);
    }

    public boolean isUSBOtgDisabled() {
        return this.mhraManager.isUSBOtgDisabled();
    }

    public void setInstallPackageWhiteList(List<String> list) {
        this.mhraManager.setInstallPackageWhiteList(list);
    }

    public List<String> getInstallPackageWhiteList() {
        return this.mhraManager.getInstallPackageWhiteList();
    }

    public void delInstallPackageWhiteList(List<String> list) {
        this.mhraManager.delInstallPackageWhiteList(list);
    }

    public void clearInstallPackageWhiteList() {
        this.mhraManager.clearInstallPackageWhiteList();
    }

    public void setSourceInstallerWhiteList(List<String> list) {
        this.mhraManager.setSourceInstallerWhiteList(list);
    }

    public void delSourceInstallerWhiteList(List<String> list) {
        this.mhraManager.delSourceInstallerWhiteList(list);
    }

    public List<String> getSourceInstallerList() {
        return this.mhraManager.getSourceInstallerList();
    }

    public void clearSourceInstallerWhiteList() {
        this.mhraManager.clearSourceInstallerWhiteList();
    }

    public boolean isSourceInstallerWhiteList(String str) {
        return this.mhraManager.isSourceInstallerWhiteList(str);
    }

    public void setDisallowedRunningApp(List<String> list) {
        this.mhraManager.setDisallowedRunningApp(list);
    }

    public List<String> getDisallowedRunningApp() {
        return this.mhraManager.getDisallowedRunningApp();
    }

    public void delDisallowedRunningApp(List<String> list) {
        this.mhraManager.delDisallowedRunningApp(list);
    }

    public void clearDisallowedRunningApp() {
        this.mhraManager.clearDisallowedRunningApp();
    }

    public void setDisUninstallAppList(List<String> list) {
        this.mhraManager.setDisUninstallAppList(list);
    }

    public void delDisUninstallAppList(List<String> list) {
        this.mhraManager.delDisUninstallAppList(list);
    }

    public List<String> getDisUninstallAppList() {
        return this.mhraManager.getDisUninstallAppList();
    }

    public void clearDisUninstallAppList() {
        this.mhraManager.clearDisUninstallAppList();
    }

    public void setKeepAliveList(List<String> list) {
        this.mhraManager.setKeepAliveList(list);
    }

    public List<String> getKeepAliveList() {
        return this.mhraManager.getKeepAliveList();
    }

    public void delKeepAliveList(List<String> list) {
        this.mhraManager.delKeepAliveList(list);
    }

    public void clearKeepAliveList() {
        this.mhraManager.clearKeepAliveList();
    }

    public void killApplicationProcess(String str) {
        this.mhraManager.killApplicationProcess(str);
    }

    public int silentInstall(String str) {
        try {
            this.mhraManager.silentInstall(str);
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    public int silentUninstall(String str) {
        return this.mhraManager.silentUninstall(str);
    }

    public int clearRecentBackgroundApplication() {
        return this.mhraManager.clearRecentBackgroundApplication();
    }

    public void mockRecentButtonClick() {
        this.mhraManager.mockRecentButtonClick();
    }

    public void mockBackButtonClick() {
        mContext.sendBroadcast(new Intent("com.hra.mockBackButtonClick"));
    }

    public void mockHomeButtonClick() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        mContext.startActivity(intent);
    }

    public void setStatusBarExpandPanelDisabled(boolean z) {
        this.mhraManager.setStatusBarExpandPanelDisabled(z);
    }

    public void recoveryNotification(boolean z) {
        this.mhraManager.recoveryNotification(z);
    }

    public void allowNotificationPackageName(List<String> list) {
        this.mhraManager.allowNotificationPackageName(list);
    }

    public List<String> getAllowNotificationPackageName() {
        return this.mhraManager.getAllowNotificationPackageName();
    }

    public void delNotificationPackageNameList(List<String> list) {
        this.mhraManager.delNotificationPackageNameList(list);
    }

    public void clearNotificationPackageNameList() {
        this.mhraManager.clearNotificationPackageNameList();
    }

    public void allowAppPermission(String str) {
        this.mhraManager.allowAppPermission(str);
    }

    public void allowAppInstallPermission(String str) {
        this.mhraManager.allowAppInstallPermission(str);
    }

    public void allowAppModifySystemSettingsPermission(String str) {
        this.mhraManager.allowAppModifySystemSettingsPermission(str);
    }

    public void allowAppDisplayOverOtherAppsPermission(String str) {
        this.mhraManager.allowAppDisplayOverOtherAppsPermission(str);
    }

    public void allowAccessUsageDetails(String str) {
        this.mhraManager.allowAccessUsageDetails(str);
    }

    public void setDevicePolicyManagerEnable(boolean z) {
        this.mhraManager.setDevicePolicyManagerEnable(z);
    }

    public void setBlackActivityList(List<String> list) {
        this.mhraManager.setBlackActivityList(list);
    }

    public List<String> getBlackActivityList() {
        return this.mhraManager.getBlackActivityList();
    }

    public void delBlackActivityList(List<String> list) {
        this.mhraManager.delBlackActivityList(list);
    }

    public void clearBlackActivityList() {
        this.mhraManager.clearBlackActivityList();
    }

    public void setBlackIntentActionList(List<String> list) {
        this.mhraManager.setBlackIntentActionList(list);
    }

    public List<String> getBlackIntentActionList() {
        return this.mhraManager.getBlackIntentActionList();
    }

    public void delBlackIntentActionList(List<String> list) {
        this.mhraManager.delBlackIntentActionList(list);
    }

    public void clearBlackIntentActionList() {
        this.mhraManager.clearBlackIntentActionList();
    }

    public void setDefaultLauncher(String str, String str2) {
        this.mhraManager.setDefaultLauncher(str, str2);
    }

    public void clearLauncher() {
        this.mhraManager.clearLauncher();
    }

    public String getDefaultLauncher() {
        return this.mhraManager.getDefaultLauncher();
    }

    public void hideBackButton(boolean z) {
        this.mhraManager.hideBackButton(z);
    }

    public void setBackButtonEnable(boolean z) {
        this.mhraManager.setBackButtonEnable(z);
    }

    public void hideHomeButton(boolean z) {
        this.mhraManager.hideHomeButton(z);
    }

    public void setHomeButtonEnable(boolean z) {
        this.mhraManager.setHomeButtonEnable(z);
    }

    public void hideTaskButton(boolean z) {
        this.mhraManager.hideTaskButton(z);
    }

    public void setTaskButtonEnable(boolean z) {
        this.mhraManager.setTaskButtonEnable(z);
    }

    public void setEnableGestural(boolean z) {
        this.mhraManager.setEnableGestural(z);
    }

    public void setToastBlackList(List<String> list) {
        this.mhraManager.setToastBlackList(list);
    }

    public List<String> getToastBlackList() {
        return this.mhraManager.getToastBlackList();
    }

    public void delToastBlackList(List<String> list) {
        this.mhraManager.delToastBlackList(list);
    }

    public void clearToastBlackList() {
        this.mhraManager.clearToastBlackList();
    }

    public Bitmap captureScreen() {
        return this.mhraManager.captureScreen();
    }

    public void setScreenShotDisabled(boolean z) {
        this.mhraManager.setScreenShotDisabled(z);
    }

    public boolean isScreenShotDisabled() {
        return this.mhraManager.isScreenShotDisabled();
    }

    public void turnOffScreen() {
        this.mhraManager.turnOffScreen();
    }

    public void turnOnScreen() {
        this.mhraManager.turnOnScreen();
    }

    public void shutdown() {
        this.mhraManager.shutdown();
    }

    public void reboot() {
        this.mhraManager.reboot();
    }

    public void resetFactory() {
        this.mhraManager.resetFactory();
    }

    public void disFactory(boolean z) {
        this.mhraManager.disFactory(z);
    }

    public void disAppInfo(boolean z) {
        this.mhraManager.disAppInfo(z);
    }

    public void disBlueData(boolean z) {
        this.mhraManager.disBlueData(z);
    }

    public void disBluName(boolean z) {
        this.mhraManager.disBluName(z);
    }

    public void setScreenOffTimeout(int i) {
        this.mhraManager.setScreenOffTimeout(i);
    }

    public void setDefaultBrowser(String str) {
        this.mhraManager.setDefaultBrowser(str);
    }

    public void setDefaultInputMethod(String str) {
        this.mhraManager.setDefaultInputMethod(str);
    }

    public void setSysTime(long j) {
        this.mhraManager.setSysTime(j);
    }

    public void setPowerButtonDisabled(boolean z) {
        this.mhraManager.setPowerButtonDisabled(z);
    }

    public boolean isPowerButtonDisabled() {
        return this.mhraManager.isPowerButtonDisabled();
    }

    public void setVolumeButtonDisabled(boolean z) {
        this.mhraManager.setVolumeButtonDisabled(z);
    }

    public boolean isVolumeButtonDisabled() {
        return this.mhraManager.isVolumeButtonDisabled();
    }

    public void turnOnEyeComfort(boolean z) {
        this.mhraManager.turnOnEyeComfort(z);
    }

    public boolean isEyeComfortTurnedOn() {
        return this.mhraManager.isEyeComfortTurnedOn();
    }

    public String getMAC() {
        return this.mhraManager.getMAC();
    }

    public String getSN() {
        return this.mhraManager.getSN();
    }

    public void turnOnThreeFingerScreenshot(boolean z) {
        this.mhraManager.turnOnThreeFingerScreenshot(z);
    }

    public void turnOnAutoBrightness(boolean z) {
        this.mhraManager.turnOnAutoBrightness(z);
    }

    public void customSystemSettings(boolean z) {
        this.mhraManager.customSystemSettings(z);
    }

    public void setCustomSettingsMenu(List<String> list) {
        this.mhraManager.setCustomSettingsMenu(list);
    }

    public List<String> getCustomSettingsMenu() {
        return this.mhraManager.getCustomSettingsMenu();
    }

    public void delCustomSettingsMenu(List<String> list) {
        this.mhraManager.delCustomSettingsMenu(list);
    }

    public void clearCustomSettingsMenu() {
        this.mhraManager.clearCustomSettingsMenu();
    }
}
