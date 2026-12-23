package com.mohen.edu.main.wifi;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.wifi.utils.VersionUtils;
import com.mohen.edu.main.wifi.wifiConnect.ConnectionErrorCode;
import com.mohen.edu.main.wifi.wifiConnect.ConnectionScanResultsListener;
import com.mohen.edu.main.wifi.wifiConnect.ConnectionSuccessListener;
import com.mohen.edu.main.wifi.wifiConnect.DisconnectCallbackHolder;
import com.mohen.edu.main.wifi.wifiConnect.TimeoutHandler;
import com.mohen.edu.main.wifi.wifiConnect.WifiConnectionCallback;
import com.mohen.edu.main.wifi.wifiConnect.WifiConnectionReceiver;
import com.mohen.edu.main.wifi.wifiDisconnect.DisconnectionErrorCode;
import com.mohen.edu.main.wifi.wifiDisconnect.DisconnectionSuccessListener;
import com.mohen.edu.main.wifi.wifiRemove.RemoveErrorCode;
import com.mohen.edu.main.wifi.wifiRemove.RemoveSuccessListener;
import com.mohen.edu.main.wifi.wifiScan.ScanResultsListener;
import com.mohen.edu.main.wifi.wifiScan.WifiScanCallback;
import com.mohen.edu.main.wifi.wifiScan.WifiScanReceiver;
import com.mohen.edu.main.wifi.wifiState.WifiStateCallback;
import com.mohen.edu.main.wifi.wifiState.WifiStateListener;
import com.mohen.edu.main.wifi.wifiState.WifiStateReceiver;
import com.mohen.edu.main.wifi.wifiWps.ConnectionWpsListener;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.geckoview.WebResponse;

/* JADX INFO: loaded from: classes2.dex */
public final class WifiUtils implements WifiConnectorBuilder, WifiConnectorBuilder.WifiUtilsBuilder, WifiConnectorBuilder.WifiSuccessListener, WifiConnectorBuilder.WifiWpsSuccessListener {
    private static final String TAG = "WifiUtils";
    private static Logger customLogger = null;
    private static boolean mEnableLog = true;
    private String mBssid;
    private ConnectionScanResultsListener mConnectionScanResultsListener;
    private ConnectionSuccessListener mConnectionSuccessListener;
    private ConnectionWpsListener mConnectionWpsListener;
    private final ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private WeakHandler mHandler;
    private String mPassword;
    private boolean mPatternMatch;
    private ScanResultsListener mScanResultsListener;
    private ScanResult mSingleScanResult;
    private String mSsid;
    private final TimeoutHandler mTimeoutHandler;
    private final WifiConnectionCallback mWifiConnectionCallback;
    private final WifiConnectionReceiver mWifiConnectionReceiver;
    private final WifiManager mWifiManager;
    private final WifiScanReceiver mWifiScanReceiver;
    private final WifiScanCallback mWifiScanResultsCallback;
    private final WifiStateCallback mWifiStateCallback;
    private WifiStateListener mWifiStateListener;
    private final WifiStateReceiver mWifiStateReceiver;
    private String type;
    private long mWpsTimeoutMillis = WebResponse.DEFAULT_READ_TIMEOUT_MS;
    private long mTimeoutMillis = WebResponse.DEFAULT_READ_TIMEOUT_MS;

    private WifiUtils(Context context) {
        WifiStateCallback wifiStateCallback = new WifiStateCallback() { // from class: com.mohen.edu.main.wifi.WifiUtils.1
            @Override // com.mohen.edu.main.wifi.wifiState.WifiStateCallback
            public void onWifiEnabled() {
                WifiUtils.wifiLog("WIFI ENABLED...");
                ConnectorUtils.unregisterReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiStateReceiver);
                if (WifiUtils.this.mWifiStateListener != null) {
                    WifiUtils.this.mWifiStateListener.isSuccess(true);
                }
                if (WifiUtils.this.mScanResultsListener == null && WifiUtils.this.mPassword == null) {
                    return;
                }
                WifiUtils.wifiLog("START SCANNING....");
                if (WifiUtils.this.mWifiScanResultsCallback != null) {
                    WifiUtils.this.mWifiScanResultsCallback.onScanResultsReady();
                }
            }
        };
        this.mWifiStateCallback = wifiStateCallback;
        WifiScanCallback wifiScanCallback = new WifiScanCallback() { // from class: com.mohen.edu.main.wifi.WifiUtils.2
            @Override // com.mohen.edu.main.wifi.wifiScan.WifiScanCallback
            public void onScanResultsReady() {
                WifiUtils.wifiLog("GOT SCAN RESULTS");
                ConnectorUtils.unregisterReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiScanReceiver);
                List<ScanResult> scanResults = WifiUtils.this.mWifiManager.getScanResults();
                if (WifiUtils.this.mScanResultsListener != null) {
                    WifiUtils.this.mScanResultsListener.onScanResults(scanResults);
                }
                if (WifiUtils.this.mConnectionScanResultsListener != null) {
                    WifiUtils wifiUtils = WifiUtils.this;
                    wifiUtils.mSingleScanResult = wifiUtils.mConnectionScanResultsListener.onConnectWithScanResult(scanResults);
                }
                if (WifiUtils.this.mConnectionWpsListener == null || WifiUtils.this.mBssid == null || WifiUtils.this.mPassword == null) {
                    if (WifiUtils.this.mSsid != null) {
                        if (WifiUtils.this.mBssid != null) {
                            WifiUtils wifiUtils2 = WifiUtils.this;
                            wifiUtils2.mSingleScanResult = ConnectorUtils.matchScanResult(wifiUtils2.mSsid, WifiUtils.this.mBssid, scanResults);
                        } else {
                            WifiUtils wifiUtils3 = WifiUtils.this;
                            wifiUtils3.mSingleScanResult = ConnectorUtils.matchScanResultSsid(wifiUtils3.mSsid, scanResults, WifiUtils.this.mPatternMatch);
                        }
                    }
                    if (WifiUtils.this.mSingleScanResult == null || WifiUtils.this.mPassword == null) {
                        if (ConnectorUtils.connectToWifiHidden(WifiUtils.this.mContext, WifiUtils.this.mWifiManager, WifiUtils.this.mConnectivityManager, WifiUtils.this.mHandler, WifiUtils.this.mSsid, WifiUtils.this.type, WifiUtils.this.mPassword, WifiUtils.this.mWifiConnectionCallback)) {
                            ConnectorUtils.registerReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver.connectWith(WifiUtils.this.mSsid, WifiUtils.this.mPassword, WifiUtils.this.mConnectivityManager), new IntentFilter("android.net.wifi.supplicant.STATE_CHANGE"));
                            ConnectorUtils.registerReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver, new IntentFilter("android.net.wifi.STATE_CHANGE"));
                            WifiUtils.this.mTimeoutHandler.startTimeout(WifiUtils.this.mSingleScanResult, WifiUtils.this.mTimeoutMillis);
                            return;
                        }
                        WifiUtils.this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.COULD_NOT_CONNECT);
                        return;
                    }
                    if (ConnectorUtils.connectToWifi(WifiUtils.this.mContext, WifiUtils.this.mWifiManager, WifiUtils.this.mConnectivityManager, WifiUtils.this.mHandler, WifiUtils.this.mSingleScanResult, WifiUtils.this.mPassword, WifiUtils.this.mWifiConnectionCallback, WifiUtils.this.mPatternMatch, WifiUtils.this.mSsid)) {
                        ConnectorUtils.registerReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver.connectWith(WifiUtils.this.mSingleScanResult, WifiUtils.this.mPassword, WifiUtils.this.mConnectivityManager), new IntentFilter("android.net.wifi.supplicant.STATE_CHANGE"));
                        ConnectorUtils.registerReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver, new IntentFilter("android.net.wifi.STATE_CHANGE"));
                        WifiUtils.this.mTimeoutHandler.startTimeout(WifiUtils.this.mSingleScanResult, WifiUtils.this.mTimeoutMillis);
                        return;
                    }
                    WifiUtils.this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.COULD_NOT_CONNECT);
                    return;
                }
                WifiUtils wifiUtils4 = WifiUtils.this;
                wifiUtils4.mSingleScanResult = ConnectorUtils.matchScanResultBssid(wifiUtils4.mBssid, scanResults);
                if (WifiUtils.this.mSingleScanResult == null || !VersionUtils.isLollipopOrLater()) {
                    if (WifiUtils.this.mSingleScanResult == null) {
                        WifiUtils.wifiLog("Couldn't find network. Possibly out of range");
                    }
                    WifiUtils.this.mConnectionWpsListener.isSuccessful(false);
                    return;
                }
                ConnectorUtils.connectWps(WifiUtils.this.mWifiManager, WifiUtils.this.mHandler, WifiUtils.this.mSingleScanResult, WifiUtils.this.mPassword, WifiUtils.this.mWpsTimeoutMillis, WifiUtils.this.mConnectionWpsListener);
            }
        };
        this.mWifiScanResultsCallback = wifiScanCallback;
        WifiConnectionCallback wifiConnectionCallback = new WifiConnectionCallback() { // from class: com.mohen.edu.main.wifi.WifiUtils.3
            @Override // com.mohen.edu.main.wifi.wifiConnect.WifiConnectionCallback
            public void successfulConnect() {
                WifiUtils.wifiLog("CONNECTED SUCCESSFULLY");
                ConnectorUtils.unregisterReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver);
                WifiUtils.this.mTimeoutHandler.stopTimeout();
                if (WifiUtils.this.mConnectionSuccessListener != null) {
                    WifiUtils.this.mConnectionSuccessListener.success();
                }
            }

            @Override // com.mohen.edu.main.wifi.wifiConnect.WifiConnectionCallback
            public void errorConnect(ConnectionErrorCode connectionErrorCode) {
                ConnectorUtils.unregisterReceiver(WifiUtils.this.mContext, WifiUtils.this.mWifiConnectionReceiver);
                WifiUtils.this.mTimeoutHandler.stopTimeout();
                if (VersionUtils.isAndroidQOrLater()) {
                    DisconnectCallbackHolder.getInstance().disconnect();
                }
                ConnectorUtils.reenableAllHotspots(WifiUtils.this.mWifiManager);
                if (WifiUtils.this.mConnectionSuccessListener != null) {
                    WifiUtils.this.mConnectionSuccessListener.failed(connectionErrorCode);
                    WifiUtils.wifiLog("DIDN'T CONNECT TO WIFI " + connectionErrorCode);
                }
            }
        };
        this.mWifiConnectionCallback = wifiConnectionCallback;
        this.mContext = context;
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(SysInfo._NAME_WIFI);
        this.mWifiManager = wifiManager;
        if (wifiManager == null) {
            throw new RuntimeException("WifiManager is not supposed to be null");
        }
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.mWifiStateReceiver = new WifiStateReceiver(wifiStateCallback);
        this.mWifiScanReceiver = new WifiScanReceiver(wifiScanCallback);
        this.mHandler = new WeakHandler();
        this.mWifiConnectionReceiver = new WifiConnectionReceiver(wifiConnectionCallback, wifiManager);
        this.mTimeoutHandler = new TimeoutHandler(wifiManager, this.mHandler, wifiConnectionCallback);
    }

    public static WifiConnectorBuilder.WifiUtilsBuilder withContext(Context context) {
        return new WifiUtils(context);
    }

    public static void wifiLog(String str) {
        Log.d("johnson", str);
    }

    public static void enableLog(boolean z) {
        mEnableLog = z;
    }

    public static void forwardLog(Logger logger) {
        customLogger = logger;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void enableWifi(WifiStateListener wifiStateListener) {
        this.mWifiStateListener = wifiStateListener;
        if (this.mWifiManager.isWifiEnabled()) {
            this.mWifiStateCallback.onWifiEnabled();
            return;
        }
        if (this.mWifiManager.setWifiEnabled(true)) {
            ConnectorUtils.registerReceiver(this.mContext, this.mWifiStateReceiver, new IntentFilter("android.net.wifi.WIFI_STATE_CHANGED"));
            return;
        }
        if (wifiStateListener != null) {
            wifiStateListener.isSuccess(false);
        }
        ScanResultsListener scanResultsListener = this.mScanResultsListener;
        if (scanResultsListener != null) {
            scanResultsListener.onScanResults(new ArrayList());
        }
        ConnectionWpsListener connectionWpsListener = this.mConnectionWpsListener;
        if (connectionWpsListener != null) {
            connectionWpsListener.isSuccessful(false);
        }
        this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.COULD_NOT_ENABLE_WIFI);
        wifiLog("COULDN'T ENABLE WIFI");
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void enableWifi() {
        enableWifi(null);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder scanWifi(ScanResultsListener scanResultsListener) {
        this.mScanResultsListener = scanResultsListener;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    @Deprecated
    public void disconnectFrom(String str, DisconnectionSuccessListener disconnectionSuccessListener) {
        disconnect(disconnectionSuccessListener);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void disconnect(DisconnectionSuccessListener disconnectionSuccessListener) {
        if (this.mConnectivityManager == null) {
            disconnectionSuccessListener.failed(DisconnectionErrorCode.COULD_NOT_GET_CONNECTIVITY_MANAGER);
            return;
        }
        if (this.mWifiManager == null) {
            disconnectionSuccessListener.failed(DisconnectionErrorCode.COULD_NOT_GET_WIFI_MANAGER);
            return;
        }
        if (VersionUtils.isAndroidQOrLater()) {
            DisconnectCallbackHolder.getInstance().unbindProcessFromNetwork();
            DisconnectCallbackHolder.getInstance().disconnect();
            disconnectionSuccessListener.success();
        } else if (ConnectorUtils.disconnectFromWifi(this.mWifiManager)) {
            disconnectionSuccessListener.success();
        } else {
            disconnectionSuccessListener.failed(DisconnectionErrorCode.COULD_NOT_DISCONNECT);
        }
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void remove(String str, RemoveSuccessListener removeSuccessListener) {
        if (this.mConnectivityManager == null) {
            removeSuccessListener.failed(RemoveErrorCode.COULD_NOT_GET_CONNECTIVITY_MANAGER);
            return;
        }
        if (this.mWifiManager == null) {
            removeSuccessListener.failed(RemoveErrorCode.COULD_NOT_GET_WIFI_MANAGER);
            return;
        }
        if (VersionUtils.isAndroidQOrLater()) {
            DisconnectCallbackHolder.getInstance().disconnect();
            removeSuccessListener.success();
        } else if (ConnectorUtils.removeWifi(this.mWifiManager, str)) {
            removeSuccessListener.success();
        } else {
            removeSuccessListener.failed(RemoveErrorCode.COULD_NOT_REMOVE);
        }
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiUtilsBuilder patternMatch() {
        this.mPatternMatch = true;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiSuccessListener connectWith(String str) {
        this.mSsid = str;
        this.mPassword = "";
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiSuccessListener connectWith(String str, String str2) {
        this.mSsid = str;
        this.mPassword = str2;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiSuccessListener connectWith(String str, String str2, TypeEnum typeEnum) {
        this.mSsid = str;
        this.mPassword = str2;
        this.type = typeEnum.name();
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiSuccessListener connectWith(String str, String str2, String str3) {
        this.mSsid = str;
        this.mBssid = str2;
        this.mPassword = str3;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiSuccessListener connectWithScanResult(String str, ConnectionScanResultsListener connectionScanResultsListener) {
        this.mConnectionScanResultsListener = connectionScanResultsListener;
        this.mPassword = str;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public WifiConnectorBuilder.WifiWpsSuccessListener connectWithWps(String str, String str2) {
        this.mBssid = str;
        this.mPassword = str2;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void cancelAutoConnect() {
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiStateReceiver);
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiScanReceiver);
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiConnectionReceiver);
        ScanResult scanResult = this.mSingleScanResult;
        if (scanResult != null) {
            ConnectorUtils.cleanPreviousConfiguration(this.mWifiManager, scanResult);
        }
        ConnectorUtils.reenableAllHotspots(this.mWifiManager);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public boolean isWifiConnected(String str) {
        return ConnectorUtils.isAlreadyConnected(this.mWifiManager, this.mConnectivityManager, str);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public boolean isWifiConnected() {
        return ConnectorUtils.isAlreadyConnected(this.mConnectivityManager);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiSuccessListener
    public WifiConnectorBuilder.WifiSuccessListener setTimeout(long j) {
        this.mTimeoutMillis = j;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiWpsSuccessListener
    public WifiConnectorBuilder.WifiWpsSuccessListener setWpsTimeout(long j) {
        this.mWpsTimeoutMillis = j;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiWpsSuccessListener
    public WifiConnectorBuilder onConnectionWpsResult(ConnectionWpsListener connectionWpsListener) {
        this.mConnectionWpsListener = connectionWpsListener;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiSuccessListener
    public WifiConnectorBuilder onConnectionResult(ConnectionSuccessListener connectionSuccessListener) {
        this.mConnectionSuccessListener = connectionSuccessListener;
        return this;
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder
    public void start() {
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiStateReceiver);
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiScanReceiver);
        ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiConnectionReceiver);
        enableWifi(null);
    }

    @Override // com.mohen.edu.main.wifi.WifiConnectorBuilder.WifiUtilsBuilder
    public void disableWifi() {
        if (this.mWifiManager.isWifiEnabled()) {
            this.mWifiManager.setWifiEnabled(false);
            ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiStateReceiver);
            ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiScanReceiver);
            ConnectorUtils.unregisterReceiver(this.mContext, this.mWifiConnectionReceiver);
        }
        wifiLog("WiFi Disabled");
    }
}
