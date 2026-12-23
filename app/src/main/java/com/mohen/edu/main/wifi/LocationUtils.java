package com.mohen.edu.main.wifi;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LocationUtils {
    public static final int GOOD_TO_GO = 1000;
    public static final int LOCATION_DISABLED = 1112;
    public static final int NO_LOCATION_AVAILABLE = 1111;
    private static final String TAG = "LocationUtils";

    public static int checkLocationAvailability(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.location")) {
                if (!isLocationEnabled(context)) {
                    Log.d(TAG, "Location DISABLED");
                    return LOCATION_DISABLED;
                }
            } else {
                Log.d(TAG, "NO GPS SENSOR");
                return NO_LOCATION_AVAILABLE;
            }
        }
        Log.d(TAG, "GPS GOOD TO GO");
        return 1000;
    }

    private static boolean isLocationEnabled(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
