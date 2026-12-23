package com.mohen.edu.main.wifi.wifiConnect;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import com.mohen.edu.main.wifi.ConnectorUtils;
import com.mohen.edu.main.wifi.WeakHandler;
import com.mohen.edu.main.wifi.WifiUtils;
import com.mohen.edu.main.wifi.utils.VersionUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TimeoutHandler {
    private final WeakHandler mHandler;
    private ScanResult mScanResult;
    private final WifiConnectionCallback mWifiConnectionCallback;
    private final WifiManager mWifiManager;
    private final Runnable timeoutCallback = new Runnable() { // from class: com.mohen.edu.main.wifi.wifiConnect.TimeoutHandler.1
        @Override // java.lang.Runnable
        public void run() {
            WifiUtils.wifiLog("Connection Timed out...");
            if (!VersionUtils.isAndroidQOrLater()) {
                ConnectorUtils.reEnableNetworkIfPossible(TimeoutHandler.this.mWifiManager, TimeoutHandler.this.mScanResult);
            }
            if (TimeoutHandler.this.mScanResult != null) {
                if (ConnectorUtils.isAlreadyConnected(TimeoutHandler.this.mWifiManager, TimeoutHandler.this.mScanResult.BSSID)) {
                    TimeoutHandler.this.mWifiConnectionCallback.successfulConnect();
                } else {
                    TimeoutHandler.this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.TIMEOUT_OCCURRED);
                }
            }
            TimeoutHandler.this.mHandler.removeCallbacks(this);
        }
    };

    public TimeoutHandler(WifiManager wifiManager, WeakHandler weakHandler, WifiConnectionCallback wifiConnectionCallback) {
        this.mWifiManager = wifiManager;
        this.mHandler = weakHandler;
        this.mWifiConnectionCallback = wifiConnectionCallback;
    }

    public void startTimeout(ScanResult scanResult, long j) {
        this.mHandler.removeCallbacks(this.timeoutCallback);
        this.mScanResult = scanResult;
        this.mHandler.postDelayed(this.timeoutCallback, j);
    }

    public void stopTimeout() {
        this.mHandler.removeCallbacks(this.timeoutCallback);
    }
}
