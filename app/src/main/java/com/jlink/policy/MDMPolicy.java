package com.jlink.policy;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MDMPolicy {
    private static final String TAG = "MDMPolicy";
    private static MDMPolicy instance;
    private Context mContext;

    private MDMPolicy(Context context) {
        this.mContext = context;
    }

    public static MDMPolicy getInstance(Context context) {
        if (instance == null) {
            instance = new MDMPolicy(context);
        }
        return instance;
    }

    public void setInstallWhitelist(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public List<String> getInstallWhitelist() {
        throw new RuntimeException("Not implement!");
    }

    public void removeInstallWhitelist(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public void cleanInstallWhitelist() {
        throw new RuntimeException("Not implement!");
    }

    public void setDisallowedUninstallPackages(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public List<String> getDisallowedUninstallPackages() {
        throw new RuntimeException("Not implement!");
    }

    public void removeDisallowedUninstallPackages(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public void cleanDisallowedUninstallPackages() {
        throw new RuntimeException("Not implement!");
    }

    public void silentInstall(String str, boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void silentUninstall(String str) {
        throw new RuntimeException("Not implement!");
    }

    public void enableNotificationPackages(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public void disableNotificationPackages(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public void setNotificationEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void enableLockScreenNotification(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setApkState(String str, boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setEnableGlobalNetwork(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setPackagesAccessNetwork(List<String> list, boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public boolean setNetworkWhiteList(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public boolean setNetworkBlackList(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    public void setBluetoothEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setADBEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setUSBEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setSDOTGEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setWifiP2PEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setHomeEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setBackEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setRecentEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setPowerKeyEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setVolumeKeyEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setScreenShotEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public boolean captureScreen(String str) {
        throw new RuntimeException("Not implement!");
    }

    public void setStatusBarDropEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void factoryResetDevice() {
        throw new RuntimeException("Not implement!");
    }

    public void rebootDevice() {
        throw new RuntimeException("Not implement!");
    }

    public void shutdownDevice() {
        throw new RuntimeException("Not implement!");
    }

    public void setProtectEyeEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setGPSEnabled(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void clearLockScreenKey() {
        throw new RuntimeException("Not implement!");
    }

    public void setVoiceEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public void setSMSEnable(boolean z) {
        throw new RuntimeException("Not implement!");
    }

    public String getAppUsageStatistic() {
        throw new RuntimeException("Not implement!");
    }

    public String getWebSiteUsageStatistic() {
        throw new RuntimeException("Not implement!");
    }

    private void disableJlinkFirewall() {
        throw new RuntimeException("Not implement!");
    }

    private void blockAllNetwork() {
        throw new RuntimeException("Not implement!");
    }

    private void setDomainWhiteList(List<String> list) {
        throw new RuntimeException("Not implement!");
    }

    private void setDomainBlackList(List<String> list) {
        throw new RuntimeException("Not implement!");
    }
}
