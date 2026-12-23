package com.mohen.edu.main.wifi.wifiConnect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiManager;
import com.mohen.edu.main.wifi.ConnectorUtils;
import com.mohen.edu.main.wifi.WifiUtils;
import com.mohen.edu.main.wifi.utils.VersionUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class WifiConnectionReceiver extends BroadcastReceiver {
    private ScanResult mScanResult;
    private final WifiConnectionCallback mWifiConnectionCallback;
    private final WifiManager mWifiManager;
    private String ssid;

    public WifiConnectionReceiver(WifiConnectionCallback wifiConnectionCallback, WifiManager wifiManager) {
        this.mWifiConnectionCallback = wifiConnectionCallback;
        this.mWifiManager = wifiManager;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        WifiUtils.wifiLog("Connection Broadcast action: " + action);
        if (VersionUtils.isAndroidQOrLater()) {
            if (Objects.equals("android.net.wifi.supplicant.STATE_CHANGE", action)) {
                SupplicantState supplicantState = (SupplicantState) intent.getParcelableExtra("newState");
                int intExtra = intent.getIntExtra("supplicantError", -1);
                WifiUtils.wifiLog("Connection Broadcast state: " + supplicantState);
                WifiUtils.wifiLog("suppl_error: " + intExtra);
                if (this.mScanResult == null && isAlreadyConnected2(this.mWifiManager, this.ssid)) {
                    this.mWifiConnectionCallback.successfulConnect();
                }
                if (supplicantState == SupplicantState.DISCONNECTED && intExtra == 1) {
                    this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.AUTHENTICATION_ERROR_OCCURRED);
                    return;
                }
                return;
            }
            return;
        }
        if (Objects.equals("android.net.wifi.STATE_CHANGE", action)) {
            ScanResult scanResult = this.mScanResult;
            if (scanResult == null || !ConnectorUtils.isAlreadyConnected(this.mWifiManager, scanResult.BSSID)) {
                return;
            }
            this.mWifiConnectionCallback.successfulConnect();
            return;
        }
        if (Objects.equals("android.net.wifi.supplicant.STATE_CHANGE", action)) {
            SupplicantState supplicantState2 = (SupplicantState) intent.getParcelableExtra("newState");
            int intExtra2 = intent.getIntExtra("supplicantError", -1);
            if (supplicantState2 == null) {
                this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.COULD_NOT_CONNECT);
                return;
            }
            WifiUtils.wifiLog("Connection Broadcast state: " + supplicantState2);
            int i = AnonymousClass1.$SwitchMap$android$net$wifi$SupplicantState[supplicantState2.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                if (intExtra2 == 1) {
                    WifiUtils.wifiLog("Authentication error...");
                    this.mWifiConnectionCallback.errorConnect(ConnectionErrorCode.AUTHENTICATION_ERROR_OCCURRED);
                    return;
                } else {
                    WifiUtils.wifiLog("Disconnected. Re-attempting to connect...");
                    ConnectorUtils.reEnableNetworkIfPossible(this.mWifiManager, this.mScanResult);
                    return;
                }
            }
            if (this.mScanResult == null && isAlreadyConnected2(this.mWifiManager, this.ssid)) {
                this.mWifiConnectionCallback.successfulConnect();
                return;
            }
            ScanResult scanResult2 = this.mScanResult;
            if (scanResult2 == null || !ConnectorUtils.isAlreadyConnected(this.mWifiManager, scanResult2.BSSID)) {
                return;
            }
            this.mWifiConnectionCallback.successfulConnect();
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.wifi.wifiConnect.WifiConnectionReceiver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$net$wifi$SupplicantState;

        static {
            int[] iArr = new int[SupplicantState.values().length];
            $SwitchMap$android$net$wifi$SupplicantState = iArr;
            try {
                iArr[SupplicantState.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.FOUR_WAY_HANDSHAKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static boolean isAlreadyConnected2(WifiManager wifiManager, String str) {
        if (str == null || wifiManager == null || wifiManager.getConnectionInfo() == null || wifiManager.getConnectionInfo().getSSID() == null || wifiManager.getConnectionInfo().getIpAddress() == 0 || !Objects.equals(str, wifiManager.getConnectionInfo().getSSID())) {
            return false;
        }
        WifiUtils.wifiLog("Already connected to: " + wifiManager.getConnectionInfo().getSSID() + "  BSSID: " + wifiManager.getConnectionInfo().getBSSID());
        return true;
    }

    public WifiConnectionReceiver connectWith(ScanResult scanResult, String str, ConnectivityManager connectivityManager) {
        this.mScanResult = scanResult;
        return this;
    }

    public WifiConnectionReceiver connectWith(String str, String str2, ConnectivityManager connectivityManager) {
        this.ssid = str;
        return this;
    }
}
