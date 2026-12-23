package org.mozilla.gecko.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.net.NetConfig;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkUtils {

    public enum ConnectionSubType {
        CELL_2G("2g"),
        CELL_3G("3g"),
        CELL_4G("4g"),
        ETHERNET("ethernet"),
        WIFI(SysInfo._NAME_WIFI),
        WIMAX("wimax"),
        UNKNOWN("unknown");

        public final String value;

        ConnectionSubType(String str) {
            this.value = str;
        }
    }

    public enum NetworkStatus {
        UP("up"),
        DOWN(NetConfig.DOWNLOAD_MODE_VALUE),
        UNKNOWN("unknown");

        public final String value;

        NetworkStatus(String str) {
            this.value = str;
        }
    }

    public enum ConnectionType {
        CELLULAR(0),
        BLUETOOTH(1),
        ETHERNET(2),
        WIFI(3),
        OTHER(4),
        NONE(5);

        public final int value;

        ConnectionType(int i) {
            this.value = i;
        }
    }

    public static boolean isConnected(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo;
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static ConnectionSubType getConnectionSubType(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return ConnectionSubType.UNKNOWN;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return ConnectionSubType.UNKNOWN;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return getGenericMobileSubtype(activeNetworkInfo.getSubtype());
        }
        if (type == 1) {
            return ConnectionSubType.WIFI;
        }
        if (type == 6) {
            return ConnectionSubType.WIMAX;
        }
        if (type == 9) {
            return ConnectionSubType.ETHERNET;
        }
        return ConnectionSubType.UNKNOWN;
    }

    public static ConnectionType getConnectionType(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return ConnectionType.NONE;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return ConnectionType.NONE;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type == 1) {
                return ConnectionType.WIFI;
            }
            if (type != 6) {
                if (type == 7) {
                    return ConnectionType.BLUETOOTH;
                }
                if (type == 9) {
                    return ConnectionType.ETHERNET;
                }
                return ConnectionType.OTHER;
            }
        }
        return ConnectionType.CELLULAR;
    }

    public static NetworkStatus getNetworkStatus(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            return NetworkStatus.UNKNOWN;
        }
        if (isConnected(connectivityManager)) {
            return NetworkStatus.UP;
        }
        return NetworkStatus.DOWN;
    }

    private static ConnectionSubType getGenericMobileSubtype(int i) {
        switch (i) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return ConnectionSubType.CELL_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return ConnectionSubType.CELL_3G;
            case 13:
                return ConnectionSubType.CELL_4G;
            default:
                return ConnectionSubType.UNKNOWN;
        }
    }
}
