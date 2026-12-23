package android.app.csdk;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.telephony.data.ApnSetting;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CSDKManager {
    public static final String GESTURAL_BUTTON_MODE = "com.android.internal.systemui.navbar.gestural";
    public static final int LOCKSCREEN_MODE_NONE = 0;
    public static final int LOCKSCREEN_MODE_PASSWORD = 2;
    public static final int LOCKSCREEN_MODE_PIN = 3;
    public static final int LOCKSCREEN_MODE_SWIPE = 1;
    public static final int LOCKSCREEN_MODE_UNLOCK = 4;
    public static final int LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = 64;
    public static final int LOCK_TASK_FEATURE_GLOBAL_ACTIONS = 16;
    public static final int LOCK_TASK_FEATURE_HOME = 4;
    public static final int LOCK_TASK_FEATURE_KEYGUARD = 32;
    public static final int LOCK_TASK_FEATURE_NONE = 0;
    public static final int LOCK_TASK_FEATURE_NOTIFICATIONS = 2;
    public static final int LOCK_TASK_FEATURE_OVERVIEW = 8;
    public static final int LOCK_TASK_FEATURE_SYSTEM_INFO = 1;
    public static final String THREE_BUTTON_MODE = "com.android.internal.systemui.navbar.threebutton";
    public static final String TWO_BUTTON_MODE = "com.android.internal.systemui.navbar.twobutton";

    public CSDKManager(Context context) {
        throw new Error("Unresolved compilation problems: \n\tThe type android.annotation.Nullable is not visible\n\tThe type android.annotation.NonNull is not visible\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNonNull cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n\tNullable cannot be resolved to a type\n");
    }

    public void setCustomSplashPath(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean getCustomSplashPath() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomOtg(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomOtg() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomFastBoot(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomFastBoot() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomRecoveryV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomRecoveryV3() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomSdUpdate(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomSdUpdate() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomHardRst(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomHardRst() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomCharge(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomCharge() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomBootLogo(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean getCustomBootLogo() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean shutdownDevice() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean sleepDevice() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean wakeupDevice() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean rebootDevice() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public Bitmap captureScreen() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void enableCaptureScreenV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setSafeModeDisabled(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean launchFactoryReset() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowFactoryResetV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean unlockScreen() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableDevMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableSystemAutoUpdate(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableOtaDownloadStatus(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableOtaOverNightStatus(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowOtaDownloadEnabled(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowOtaOverNightEnabled(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableOtaDownloadLte(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableOtaCheckStatus(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowMultiUserV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableCamera(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setUserRestriction(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public String getDeviceInfo(int i) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void disableVibrator(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableWifiDisplay(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableOemUnLock(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowOemUnLock(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void changeDeviceName(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void enableStayAwake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowStayAwake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDisplayBlacklistV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getDisplayBlacklistV3() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeDisplayBlacklistV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addAppManageWhiteListV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getAppManageWhiteListV3() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeAppManageWhiteListV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addAppManageBlackListV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getAppManageBlackListV3() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeAppManageBlackListV3(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void disallowDozeSetting(boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addDozeSettingWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getDozeSettingWhiteList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeDozeSettingWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addToPermanentAllowList(String... strArr) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void removeFromPermanentAllowList(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void disallowMultiWindow(boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setRuntimePermissions(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setAppOpsPermissions(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableInstallation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableUnInstallation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableApplicationManageV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disablePowerSaveMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowPowerSaveMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableBatteryProtectMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowBatteryProtectMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void killApplicationProcess(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void installPackage(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void installPackage(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void uninstallPackage(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addInstallPackageWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getInstallPackageWhiteList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeInstallPackageWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addInstallPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getInstallPackageBlackList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeInstallPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addUninstallPackageWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getUninstallPackageWhiteList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeUninstallPackageWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void addUninstallPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getUninstallPackageBlackList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeUninstallPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void disableTabletMasterAutostart(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableAutostart(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addAutostartPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public List<String> getAutostartPackageBlackList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeAutostartPackageBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setComponentEnabled(ComponentName componentName, int i, int i2) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setDeviceOwner(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void removeDeviceOwner(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setPackageEnabled(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean hideUsbMenu(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableUsbDebugging(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCurrentUsbMode(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultUsbMode(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableMassStorage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean addSsid(String str, String str2, int i, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setHttpProxy(String str, int i, List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setDefaultApnV3(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean disallowApnV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiAccessPointV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableWifiScanThrottling(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiScanThrottling(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowSimcardV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowUsbModeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiDirectV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowBluetoothV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableBluetoothV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableWifiV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiAdvanceSettingsV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowDataV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableDataV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowBluetoothShareV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableWifiHotspotV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiHotspotV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableUsbTetheringV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowUsbTetheringV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableBluetoothTetheringV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowBluetoothTetheringV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowAirplaneModeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableWifiCaptiveV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiCaptive(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableLocationV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowLocationV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public Map<String, String> getSimContacts() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean removeSsid(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean activeSsid(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void enableWifiBlackList(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addWifiBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void removeWifiBlackList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public List<String> getWifiBlackList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void enableWifiWhiteList(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addWifiWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void removeWifiWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public List<String> getWifiWhiteList() {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean createApn(ApnSetting apnSetting) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public int deleteApn(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void restoreApn() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<ApnSetting> queryApn(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean setPreferApn(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean createVpn(String str, String str2, String str3, String str4) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean deleteVpn(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean modifyApConfig(String str, String str2, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void disableRandomMac(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setNtpServer(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean setNtpSyncInterval(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowDefaultUsbMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setApplicationRestriction(String str, Bundle bundle) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void setFlashLocked(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isFlashLocked() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setBackupSize(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public int getBackupSize() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean hideBackSoftKey(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setSystemNavigationMode(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowSystemNavigationMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean hideHomeSoftKey(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableGestureMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean hideMenuSoftKey(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void fullScreenForever(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableStatusBarNotification(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableLockScreenNotification(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowStatusBarNotification(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setLockTaskPackages(String[] strArr) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public String[] getLockTaskPackages() {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void setLockTaskFeatures(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public int getLockTaskFeatures() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addPersistentPreferredActivity(IntentFilter intentFilter, ComponentName componentName) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void clearPackagePersistentPreferredActivities(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean setCustomBootAnim(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setCustomShutAnim(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean clearCustomBootAnim() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean clearCustomShutAnim() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setCustomLogo(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void disallowAllDefault(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setLauncher(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setCustomLauncher(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void hideResolverAlwaysButton(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultBrowser(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefaultBrowser() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowBrowserReset(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultAssistant(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefaultAssistant() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultDialer(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefaultDialer() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowDialerReset(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowAssistantReset(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultSms(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefaultSms() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSmsReset(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setDefaultIntent(Intent intent, String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefaultIntent(Intent intent) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void clearDefault(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void setDefaultVideoPlayer(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void activateLicense(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean deactivateLicense(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public boolean aCLK(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean isLicenseKeyEnabled(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setPersistValue(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void putSettingsValue(int i, int i2, String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void setSysTime(long j) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setSysDate(int i, int i2, int i3) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableAutoBrightness(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setBrightness(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setLockPassword(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setLockPassword(boolean z, String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setLockPin(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean setLockPin(boolean z, String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void enableAirplaneMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setBootTime(boolean z, int i, int i2, int i3, long j) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setShutDownTime(boolean z, int i, int i2, int i3, long j) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableHiddenGame(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setLocationMode(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setLockScreenMode(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setDefaultInputMethod(String str) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public void disallowSetSysTimeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetSysDateV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setTimeZoneV3(String str) {
        throw new Error("Unresolved compilation problem: \n\tNonNull cannot be resolved to a type\n");
    }

    public void disallowSetSysTimeZoneV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setMediaVolumeValueV3(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetMediaVolumeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setNotificationVolumeValueV3(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetNotificationVolumV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setAlarmVolumeValueV3(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetAlarmVolumeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetBrightnessV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setSleepTimeoutV3(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetSleepTimeoutV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowTaskBarShowRecent(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowTaskBarShowAllApps(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetSysMonet(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetMinusOne(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetBootTimeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetShutDownTimeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowAutoDateAndTimeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setLanguage(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean disableStatusBarPanel(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean hideStatusBar(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean requestKeyControl(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean requestKeyControl_V3(int i, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean releaseKeyControl() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean enableSim(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowLockScreenNotificationV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSwitchLauncherV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetInputMethodV3(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public static String getLauncherPackageName(Context context, int i) {
        throw new Error("Unresolved compilation problem: \n\tNullable cannot be resolved to a type\n");
    }

    public boolean disallowDevModeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableUnkownsourcesV3(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowUsbDebuggingV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableSearchV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowLockScreenModeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowSwitchLockScreenMode(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableDevModeV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableAllUnkownsourcesV3(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableOverlayWindow(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enablePictureInPicture(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableWriteSettings(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableUsageStats(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableWifiState(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableNotification(String str, String str2, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableNotDisturb(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableDeviceAdmin(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableUsbHostPermission(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableAccessibility(String str, String str2, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowApplicationPermissionsPage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSpecialAccessPermissionsPage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addRuntimePermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getRuntimePermissionWhiteList() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void removeRuntimePermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addAppOpsPermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getAppOpsPermissionWhiteList() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void removeAppOpsPermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableAutoRotation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetAutoRotation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableSmartAutoRotation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetSmartRotation(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean isCustomized(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setFontSize(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetFontSize(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTapToWake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetTapToWake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowSetLiftToWake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableLiftToWake(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableScreenSaver(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTaskBarShowRecent(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTaskBarShowAllApps(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableSetSysMonet(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableSetMinusOne(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableScreenLockSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableChargingSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTouchSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTouchVibration(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableDialToneSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowScreenLockSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowChargingSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowTouchSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowDialToneSound(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowTouchVibration(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableBatteryPercentage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowBatteryPercentage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean makeDirectoryInSdcard(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getSdcardDirList(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean deleteSdcardFile(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean copyFileToSdcard(InputStream inputStream, String str, String str2) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean copyFileToSdcard(File file, File file2) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean copySdcardFile(String str, OutputStream outputStream) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean copySdcardFile(File file, File file2) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public String getRemovabalePath() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableStorage(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void installCa(String str, String str2, String str3) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void installPkcs12Ca(String str, String str2, String str3, String str4) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableNotificationAccess(ComponentName componentName, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean writeFileToBackup(String str, String str2, String str3) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getBackupDirList(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean copyFileFromBackup(String str, String str2) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public long getBackupFreeMb() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public long getBackupTotalMb() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomEnabled(int i, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setCustomDisallow(int i, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disablePowerStartEmergencyCall(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowPowerStartEmergencyCall(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void clearApplicationUserData(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void deleteApplicationCacheFiles(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public String[] setPackageSuspended(boolean z, String[] strArr) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void registerAppUsageLimitObserver(int i, String[] strArr, Duration duration, Duration duration2, PendingIntent pendingIntent) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void unregisterAppUsageLimitObserver(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setNotificationsEnabledForPackage(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void restrictDataBackground(String str, boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void launchTaskbar(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setBootStartActivity(ComponentName componentName) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addCustomReceiverActions(List<String> list, String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getCustomReceiverActions() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void removeCustomReceiverActions(List<String> list, String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableTalkBack(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disableWifiVerboseLogging(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean disallowWifiVerboseLogging(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableAndClearAllNotification(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void addForegroundNotifyPermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public List<String> getForegroundNotifyPermissionWhiteList() {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void removeForegroundNotifyPermissionWhiteList(List<String> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setFixedScreen(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void hideTaskBar(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setWifiBand(int i, List<Integer> list) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public boolean setWifiRoaming(int i) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowBdsOnly(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableBdsOnly(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void updateSideKeyMenuItem(int i, String str, String str2, String str3, String str4) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableBatteryMaxChargeLimit(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowBatteryMaxChargeLimit(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableFullScreenWindow(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowFullScreenWindow(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disableChargingBubble(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void enableFloatingWindow(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowFloatingWindow(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void disallowTaskBar(boolean z) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setRebrandMode(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }

    public void setRebrandMarketing(String str) {
        throw new Error("Unresolved compilation problem: \n");
    }
}
