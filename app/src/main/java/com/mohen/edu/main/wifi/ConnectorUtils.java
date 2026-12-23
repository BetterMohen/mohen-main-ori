package com.mohen.edu.main.wifi;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.net.wifi.WpsInfo;
import android.provider.Settings;
import android.util.Log;
import com.mohen.edu.main.wifi.utils.SSIDUtils;
import com.mohen.edu.main.wifi.utils.VersionUtils;
import com.mohen.edu.main.wifi.wifiConnect.WifiConnectionCallback;
import com.mohen.edu.main.wifi.wifiWps.ConnectionWpsListener;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ConnectorUtils {
    private static final int MAX_PRIORITY = 99999;

    public static int getPowerPercentage(int i) {
        if (i <= -93) {
            return 0;
        }
        if (-25 > i || i > 0) {
            return i + 125;
        }
        return 100;
    }

    public static boolean isAlreadyConnected(WifiManager wifiManager, String str) {
        if (str == null || wifiManager == null || wifiManager.getConnectionInfo() == null || wifiManager.getConnectionInfo().getBSSID() == null || wifiManager.getConnectionInfo().getIpAddress() == 0 || !Objects.equals(str, wifiManager.getConnectionInfo().getBSSID())) {
            return false;
        }
        WifiUtils.wifiLog("Already connected to: " + wifiManager.getConnectionInfo().getSSID() + "  BSSID: " + wifiManager.getConnectionInfo().getBSSID());
        return true;
    }

    public static boolean isAlreadyConnected2(WifiManager wifiManager, String str) {
        if (str == null || wifiManager == null || wifiManager.getConnectionInfo() == null || wifiManager.getConnectionInfo().getSSID() == null || wifiManager.getConnectionInfo().getIpAddress() == 0 || !Objects.equals(str, wifiManager.getConnectionInfo().getSSID())) {
            return false;
        }
        WifiUtils.wifiLog("Already connected to: " + wifiManager.getConnectionInfo().getSSID() + "  BSSID: " + wifiManager.getConnectionInfo().getBSSID());
        return true;
    }

    private static boolean isConnectedToNetworkLollipop(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return false;
        }
        boolean zIsConnected = false;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
            if (networkInfo != null && 1 == networkInfo.getType()) {
                zIsConnected |= networkInfo.isConnected();
            }
        }
        return zIsConnected;
    }

    public static boolean isAlreadyConnected(ConnectivityManager connectivityManager) {
        if (VersionUtils.isLollipopOrLater()) {
            return isConnectedToNetworkLollipop(connectivityManager);
        }
        return connectivityManager.getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED;
    }

    public static boolean isAlreadyConnected(WifiManager wifiManager, ConnectivityManager connectivityManager, String str) {
        boolean zIsAlreadyConnected = isAlreadyConnected(connectivityManager);
        if (!zIsAlreadyConnected || str == null || wifiManager == null) {
            return zIsAlreadyConnected;
        }
        if (VersionUtils.isJellyBeanOrLater()) {
            str = SSIDUtils.convertToQuotedString(str);
        }
        String ssid = wifiManager.getConnectionInfo().getSSID();
        return ssid != null && ssid.equals(str);
    }

    private static boolean checkForExcessOpenNetworkAndSave(ContentResolver contentResolver, WifiManager wifiManager) {
        int i;
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        sortByPriority(configuredNetworks);
        if (VersionUtils.isJellyBeanOrLater()) {
            i = Settings.Secure.getInt(contentResolver, "wifi_num_open_networks_kept", 10);
        } else {
            i = Settings.Secure.getInt(contentResolver, "wifi_num_open_networks_kept", 10);
        }
        boolean z = false;
        int i2 = 0;
        for (int size = configuredNetworks.size() - 1; size >= 0; size--) {
            WifiConfiguration wifiConfiguration = configuredNetworks.get(size);
            if (Objects.equals("OPEN", ConfigSecurities.getSecurity(wifiConfiguration)) && (i2 = i2 + 1) >= i) {
                wifiManager.removeNetwork(wifiConfiguration.networkId);
                z = true;
            }
        }
        return !z || wifiManager.saveConfiguration();
    }

    private static int getMaxPriority(WifiManager wifiManager) {
        int i = 0;
        if (wifiManager == null) {
            return 0;
        }
        for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
            if (wifiConfiguration.priority > i) {
                i = wifiConfiguration.priority;
            }
        }
        return i;
    }

    private static int shiftPriorityAndSave(WifiManager wifiManager) {
        if (wifiManager == null) {
            return 0;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        sortByPriority(configuredNetworks);
        int size = configuredNetworks.size();
        for (int i = 0; i < size; i++) {
            WifiConfiguration wifiConfiguration = configuredNetworks.get(i);
            wifiConfiguration.priority = i;
            wifiManager.updateNetwork(wifiConfiguration);
        }
        wifiManager.saveConfiguration();
        return size;
    }

    private static String trimQuotes(String str) {
        return (str == null || str.isEmpty()) ? str : str.replaceAll("^\"*", "").replaceAll("\"*$", "");
    }

    public static boolean isHexWepKey(String str) {
        int length = str == null ? 0 : str.length();
        return (length == 10 || length == 26 || length == 58) && str.matches("[0-9A-Fa-f]*");
    }

    static /* synthetic */ int lambda$sortByPriority$0(WifiConfiguration wifiConfiguration, WifiConfiguration wifiConfiguration2) {
        return wifiConfiguration.priority - wifiConfiguration2.priority;
    }

    private static void sortByPriority(List<WifiConfiguration> list) {
        Collections.sort(list, new Comparator() { // from class: com.mohen.edu.main.wifi.ConnectorUtils$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ConnectorUtils.lambda$sortByPriority$0((WifiConfiguration) obj, (WifiConfiguration) obj2);
            }
        });
    }

    public static int frequencyToChannel(int i) {
        if (2412 <= i && i <= 2484) {
            return ((i - 2412) / 5) + 1;
        }
        if (5170 > i || i > 5825) {
            return -1;
        }
        return ((i - 5170) / 5) + 34;
    }

    static void registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (broadcastReceiver != null) {
            try {
                context.registerReceiver(broadcastReceiver, intentFilter);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                context.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    static boolean connectToWifi(Context context, WifiManager wifiManager, ConnectivityManager connectivityManager, WeakHandler weakHandler, ScanResult scanResult, String str, WifiConnectionCallback wifiConnectionCallback, boolean z, String str2) {
        Log.d("johnson", "connectToWifi~");
        if (wifiManager == null || connectivityManager == null) {
            return false;
        }
        return connectPreAndroidQ(context, wifiManager, scanResult, str);
    }

    static boolean connectToWifiHidden(Context context, WifiManager wifiManager, ConnectivityManager connectivityManager, WeakHandler weakHandler, String str, String str2, String str3, WifiConnectionCallback wifiConnectionCallback) {
        if (wifiManager == null || connectivityManager == null || str2 == null) {
            return false;
        }
        return connectPreAndroidQHidden(context, wifiManager, str, str2, str3);
    }

    private static boolean connectPreAndroidQ(Context context, WifiManager wifiManager, ScanResult scanResult, String str) {
        if (wifiManager == null) {
            return false;
        }
        WifiConfiguration wifiConfiguration = ConfigSecurities.getWifiConfiguration(wifiManager, scanResult);
        if (wifiConfiguration != null && str.isEmpty()) {
            WifiUtils.wifiLog("PASSWORD WAS EMPTY. TRYING TO CONNECT TO EXISTING NETWORK CONFIGURATION");
            return connectToConfiguredNetwork(wifiManager, wifiConfiguration, true);
        }
        if (!cleanPreviousConfiguration(wifiManager, wifiConfiguration)) {
            WifiUtils.wifiLog("COULDN'T REMOVE PREVIOUS CONFIG, CONNECTING TO EXISTING ONE");
            return connectToConfiguredNetwork(wifiManager, wifiConfiguration, true);
        }
        String security = ConfigSecurities.getSecurity(scanResult);
        if (Objects.equals("OPEN", security)) {
            checkForExcessOpenNetworkAndSave(context.getContentResolver(), wifiManager);
        }
        WifiConfiguration wifiConfiguration2 = new WifiConfiguration();
        wifiConfiguration2.SSID = SSIDUtils.convertToQuotedString(scanResult.SSID);
        wifiConfiguration2.BSSID = scanResult.BSSID;
        ConfigSecurities.setupSecurity(wifiConfiguration2, security, str);
        int iAddNetwork = wifiManager.addNetwork(wifiConfiguration2);
        WifiUtils.wifiLog("Network ID: " + iAddNetwork);
        if (iAddNetwork == -1) {
            return false;
        }
        if (!wifiManager.saveConfiguration()) {
            WifiUtils.wifiLog("Couldn't save wifi config");
            return false;
        }
        WifiConfiguration wifiConfiguration3 = ConfigSecurities.getWifiConfiguration(wifiManager, wifiConfiguration2);
        if (wifiConfiguration3 == null) {
            WifiUtils.wifiLog("Error getting wifi config after save. (config == null)");
            return false;
        }
        return connectToConfiguredNetwork(wifiManager, wifiConfiguration3, true);
    }

    private static boolean connectPreAndroidQHidden(Context context, WifiManager wifiManager, String str, String str2, String str3) {
        if (wifiManager == null) {
            return false;
        }
        String security = ConfigSecurities.getSecurity(str2);
        if (Objects.equals("OPEN", security)) {
            checkForExcessOpenNetworkAndSave(context.getContentResolver(), wifiManager);
        }
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.SSID = SSIDUtils.convertToQuotedString(str);
        ConfigSecurities.setupSecurityHidden(wifiConfiguration, security, str3);
        int iAddNetwork = wifiManager.addNetwork(wifiConfiguration);
        WifiUtils.wifiLog("Hidden-Network ID: " + iAddNetwork);
        if (iAddNetwork == -1) {
            return false;
        }
        if (!wifiManager.saveConfiguration()) {
            WifiUtils.wifiLog("Couldn't save wifi config");
            return false;
        }
        WifiConfiguration wifiConfiguration2 = ConfigSecurities.getWifiConfiguration(wifiManager, wifiConfiguration);
        if (wifiConfiguration2 == null) {
            WifiUtils.wifiLog("Error getting wifi config after save. (config == null)");
            return false;
        }
        return connectToConfiguredNetwork(wifiManager, wifiConfiguration2, true);
    }

    private static boolean connectToConfiguredNetwork(WifiManager wifiManager, WifiConfiguration wifiConfiguration, boolean z) {
        WifiConfiguration wifiConfiguration2;
        if (wifiConfiguration == null || wifiManager == null) {
            return false;
        }
        if (VersionUtils.isMarshmallowOrLater()) {
            if (!disableAllButOne(wifiManager, wifiConfiguration)) {
                return false;
            }
            if (z) {
                if (!wifiManager.reassociate()) {
                    return false;
                }
            } else if (!wifiManager.reconnect()) {
                return false;
            }
            return true;
        }
        int maxPriority = getMaxPriority(wifiManager) + 1;
        if (maxPriority > MAX_PRIORITY) {
            maxPriority = shiftPriorityAndSave(wifiManager);
            wifiConfiguration = ConfigSecurities.getWifiConfiguration(wifiManager, wifiConfiguration);
            if (wifiConfiguration == null) {
                return false;
            }
        }
        wifiConfiguration.priority = maxPriority;
        int iUpdateNetwork = wifiManager.updateNetwork(wifiConfiguration);
        if (iUpdateNetwork == -1 || !wifiManager.enableNetwork(iUpdateNetwork, false) || !wifiManager.saveConfiguration() || (wifiConfiguration2 = ConfigSecurities.getWifiConfiguration(wifiManager, wifiConfiguration)) == null || !disableAllButOne(wifiManager, wifiConfiguration2)) {
            return false;
        }
        if (z) {
            if (!wifiManager.reassociate()) {
                return false;
            }
        } else if (!wifiManager.reconnect()) {
            return false;
        }
        return true;
    }

    private static boolean disableAllButOne(WifiManager wifiManager, WifiConfiguration wifiConfiguration) {
        boolean zEnableNetwork = false;
        if (wifiManager == null) {
            return false;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null && wifiConfiguration != null && !configuredNetworks.isEmpty()) {
            for (WifiConfiguration wifiConfiguration2 : configuredNetworks) {
                if (wifiConfiguration2 != null) {
                    if (wifiConfiguration2.networkId == wifiConfiguration.networkId) {
                        zEnableNetwork = wifiManager.enableNetwork(wifiConfiguration2.networkId, true);
                    } else {
                        wifiManager.disableNetwork(wifiConfiguration2.networkId);
                    }
                }
            }
            WifiUtils.wifiLog("disableAllButOne " + zEnableNetwork);
        }
        return zEnableNetwork;
    }

    private static boolean disableAllButOne(WifiManager wifiManager, ScanResult scanResult) {
        boolean zEnableNetwork = false;
        if (wifiManager == null) {
            return false;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null && scanResult != null && !configuredNetworks.isEmpty()) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (wifiConfiguration != null) {
                    if (Objects.equals(scanResult.BSSID, wifiConfiguration.BSSID) && Objects.equals(scanResult.SSID, trimQuotes(wifiConfiguration.SSID))) {
                        zEnableNetwork = wifiManager.enableNetwork(wifiConfiguration.networkId, true);
                    } else {
                        wifiManager.disableNetwork(wifiConfiguration.networkId);
                    }
                }
            }
        }
        return zEnableNetwork;
    }

    public static boolean reEnableNetworkIfPossible(WifiManager wifiManager, ScanResult scanResult) {
        boolean zEnableNetwork = false;
        if (wifiManager == null) {
            return false;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null && scanResult != null && !configuredNetworks.isEmpty()) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (Objects.equals(scanResult.BSSID, wifiConfiguration.BSSID) && Objects.equals(scanResult.SSID, trimQuotes(wifiConfiguration.SSID))) {
                    zEnableNetwork = wifiManager.enableNetwork(wifiConfiguration.networkId, true);
                    break;
                }
            }
            WifiUtils.wifiLog("reEnableNetworkIfPossible " + zEnableNetwork);
        }
        return zEnableNetwork;
    }

    static void connectWps(final WifiManager wifiManager, final WeakHandler weakHandler, final ScanResult scanResult, String str, long j, final ConnectionWpsListener connectionWpsListener) {
        Log.d("johnson", "connectWps");
        if (wifiManager == null) {
            connectionWpsListener.isSuccessful(false);
            return;
        }
        WpsInfo wpsInfo = new WpsInfo();
        final Runnable runnable = new Runnable() { // from class: com.mohen.edu.main.wifi.ConnectorUtils.1
            @Override // java.lang.Runnable
            public void run() {
                wifiManager.cancelWps(null);
                WifiUtils.wifiLog("Connection with WPS has timed out");
                ConnectorUtils.cleanPreviousConfiguration(wifiManager, scanResult);
                connectionWpsListener.isSuccessful(false);
                weakHandler.removeCallbacks(this);
            }
        };
        WifiManager.WpsCallback wpsCallback = new WifiManager.WpsCallback() { // from class: com.mohen.edu.main.wifi.ConnectorUtils.2
            @Override // android.net.wifi.WifiManager.WpsCallback
            public void onStarted(String str2) {
            }

            @Override // android.net.wifi.WifiManager.WpsCallback
            public void onSucceeded() {
                weakHandler.removeCallbacks(runnable);
                WifiUtils.wifiLog("CONNECTED With WPS successfully");
                connectionWpsListener.isSuccessful(true);
            }

            @Override // android.net.wifi.WifiManager.WpsCallback
            public void onFailed(int i) {
                String strValueOf;
                weakHandler.removeCallbacks(runnable);
                if (i == 3) {
                    strValueOf = "WPS_OVERLAP_ERROR";
                } else if (i == 4) {
                    strValueOf = "WPS_WEP_PROHIBITED";
                } else if (i == 5) {
                    strValueOf = "WPS_TKIP_ONLY_PROHIBITED";
                } else if (i != 6) {
                    strValueOf = i != 7 ? String.valueOf(i) : "WPS_TIMED_OUT";
                } else {
                    strValueOf = "WPS_AUTH_FAILURE";
                }
                WifiUtils.wifiLog("FAILED to connect with WPS. Reason: " + strValueOf);
                ConnectorUtils.cleanPreviousConfiguration(wifiManager, scanResult);
                ConnectorUtils.reenableAllHotspots(wifiManager);
                connectionWpsListener.isSuccessful(false);
            }
        };
        WifiUtils.wifiLog("Connecting with WPS...");
        wpsInfo.setup = 2;
        wpsInfo.BSSID = scanResult.BSSID;
        wpsInfo.pin = str;
        wifiManager.cancelWps(null);
        if (!cleanPreviousConfiguration(wifiManager, scanResult)) {
            disableAllButOne(wifiManager, scanResult);
        }
        weakHandler.postDelayed(runnable, j);
        wifiManager.startWps(wpsInfo, wpsCallback);
    }

    static boolean disconnectFromWifi(WifiManager wifiManager) {
        return wifiManager.disconnect();
    }

    static boolean removeWifi(WifiManager wifiManager, String str) {
        return cleanPreviousConfiguration(wifiManager, ConfigSecurities.getWifiConfiguration(wifiManager, str));
    }

    static boolean cleanPreviousConfiguration(WifiManager wifiManager, ScanResult scanResult) {
        if (wifiManager == null) {
            return false;
        }
        WifiConfiguration wifiConfiguration = ConfigSecurities.getWifiConfiguration(wifiManager, scanResult);
        WifiUtils.wifiLog("Attempting to remove previous network config...");
        if (wifiConfiguration == null) {
            return true;
        }
        if (!wifiManager.removeNetwork(wifiConfiguration.networkId)) {
            return false;
        }
        wifiManager.saveConfiguration();
        return true;
    }

    static boolean cleanPreviousConfiguration(WifiManager wifiManager, WifiConfiguration wifiConfiguration) {
        if (wifiManager == null) {
            return false;
        }
        WifiUtils.wifiLog("Attempting to remove previous network config..." + wifiConfiguration);
        if (wifiConfiguration == null) {
            return true;
        }
        if (!wifiManager.removeNetwork(wifiConfiguration.networkId)) {
            return false;
        }
        wifiManager.saveConfiguration();
        return true;
    }

    static void reenableAllHotspots(WifiManager wifiManager) {
        List<WifiConfiguration> configuredNetworks;
        if (wifiManager == null || (configuredNetworks = wifiManager.getConfiguredNetworks()) == null || configuredNetworks.isEmpty()) {
            return;
        }
        Iterator<WifiConfiguration> it = configuredNetworks.iterator();
        while (it.hasNext()) {
            wifiManager.enableNetwork(it.next().networkId, false);
        }
    }

    static ScanResult matchScanResultSsid(String str, Iterable<ScanResult> iterable, boolean z) {
        for (ScanResult scanResult : iterable) {
            String str2 = scanResult.SSID;
            if (z) {
                if (str2.startsWith(str)) {
                    return scanResult;
                }
            } else if (Objects.equals(str2, str)) {
                return scanResult;
            }
        }
        return null;
    }

    static ScanResult matchScanResult(String str, String str2, Iterable<ScanResult> iterable) {
        for (ScanResult scanResult : iterable) {
            if (Objects.equals(scanResult.SSID, str) && Objects.equals(scanResult.BSSID, str2)) {
                return scanResult;
            }
        }
        return null;
    }

    static ScanResult matchScanResultBssid(String str, Iterable<ScanResult> iterable) {
        for (ScanResult scanResult : iterable) {
            if (Objects.equals(scanResult.BSSID, str)) {
                return scanResult;
            }
        }
        return null;
    }
}
