package org.mozilla.gecko;

import android.R;
import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Vibrator;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.InputDevice;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.InputDeviceCompat;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.practice.utils.FileType;
import java.net.Proxy;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.HardwareCodecCapabilityUtils;
import org.mozilla.gecko.util.HardwareUtils;
import org.mozilla.gecko.util.InputDeviceUtils;
import org.mozilla.gecko.util.ProxySelector;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoAppShell {
    public static final String APP_PREFS_NAME = "GeckoApp";
    private static final int COARSE_POINTER = 1;
    private static final int FINE_POINTER = 2;
    private static final int HIGH_MEMORY_DEVICE_THRESHOLD_MB = 768;
    private static final int HOVER_CAPABLE_POINTER = 4;
    public static final int LINK_TYPE_ETHERNET = 1;
    public static final int LINK_TYPE_MOBILE = 9;
    public static final int LINK_TYPE_UNKNOWN = 0;
    public static final int LINK_TYPE_USB = 2;
    public static final int LINK_TYPE_WIFI = 3;
    public static final int LINK_TYPE_WIMAX = 4;
    private static final String LOGTAG = "GeckoAppShell";
    private static final int NO_POINTER = 0;
    public static final String PREFS_OOM_EXCEPTION = "OOMException";
    public static final int SENSOR_ACCELERATION = 1;
    public static final int SENSOR_GAME_ROTATION_VECTOR = 7;
    public static final int SENSOR_GYROSCOPE = 4;
    public static final int SENSOR_LIGHT = 5;
    public static final int SENSOR_LINEAR_ACCELERATION = 3;
    public static final int SENSOR_ORIENTATION = 0;
    public static final int SENSOR_PROXIMITY = 2;
    public static final int SENSOR_ROTATION_VECTOR = 6;
    static final int WAKE_LOCKS_COUNT = 2;
    static final String WAKE_LOCK_AUDIO_PLAYING = "audio-playing";
    static final String WAKE_LOCK_CPU = "cpu";
    static final String WAKE_LOCK_SCREEN = "screen";
    static final int WAKE_LOCK_STATE_LOCKED_BACKGROUND = 2;
    static final int WAKE_LOCK_STATE_LOCKED_FOREGROUND = 1;
    static final int WAKE_LOCK_STATE_UNLOCKED = 0;
    static final String WAKE_LOCK_VIDEO_PLAYING = "video-playing";
    public static final int WPL_STATE_IS_DOCUMENT = 131072;
    public static final int WPL_STATE_IS_NETWORK = 262144;
    public static final int WPL_STATE_START = 1;
    public static final int WPL_STATE_STOP = 16;
    private static Sensor gAccelerometerSensor;
    private static Sensor gGameRotationVectorSensor;
    private static Sensor gGyroscopeSensor;
    private static Sensor gLightSensor;
    private static Sensor gLinearAccelerometerSensor;
    private static Sensor gOrientationSensor;
    private static Sensor gRotationVectorSensor;
    private static volatile boolean locationHighAccuracyEnabled;
    private static final AndroidListeners sAndroidListeners = new AndroidListeners();
    private static String sAppNotes;
    private static Context sApplicationContext;
    private static ConnectivityManager sConnectivityManager;
    private static CrashHandler sCrashHandler;
    private static Class<? extends Service> sCrashHandlerService;
    private static Float sDensity;
    private static int sDensityDpi;
    private static int sScreenDepth;
    private static Rect sScreenSizeOverride;
    private static int sTotalRam;
    private static boolean sUseMaxScreenDepth;
    private static long sVibrationEndTime;
    private static boolean sVibrationMaybePlaying;
    private static SimpleArrayMap<String, PowerManager.WakeLock> sWakeLocks;

    private static boolean hasInputDeviceSource(int i, int i2) {
        return (i & i2) == i2;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void moveTaskToBack() {
    }

    @WrapForJNI(dispatchTo = "gecko", stubName = "AppendAppNotesToCrashReport")
    public static native void nativeAppendAppNotesToCrashReport(String str);

    @WrapForJNI(dispatchTo = "gecko", stubName = "NotifyObservers")
    private static native void nativeNotifyObservers(String str, String str2);

    @WrapForJNI(dispatchTo = "gecko")
    private static native void notifyAlertListener(String str, String str2, String str3);

    @WrapForJNI(calledFrom = "any", dispatchTo = "gecko")
    static native void onLocationChanged(double d, double d2, double d3, float f, float f2, float f3, float f4, long j);

    @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
    static native void onSensorChanged(int i, float f, float f2, float f3, float f4, long j);

    @WrapForJNI
    static native void reportJavaCrash(Throwable th, String str);

    private GeckoAppShell() {
    }

    private static class GeckoCrashHandler extends CrashHandler {
        public GeckoCrashHandler(Class<? extends Service> cls) {
            super(cls);
        }

        @Override // org.mozilla.gecko.CrashHandler
        protected String getAppPackageName() {
            Context appContext = getAppContext();
            return appContext == null ? FileType.UNKNOWN_STRING : appContext.getPackageName();
        }

        @Override // org.mozilla.gecko.CrashHandler
        protected Context getAppContext() {
            return GeckoAppShell.getApplicationContext();
        }

        @Override // org.mozilla.gecko.CrashHandler
        public boolean reportException(Thread thread, Throwable th) {
            try {
                if (th instanceof OutOfMemoryError) {
                    SharedPreferences.Editor editorEdit = GeckoAppShell.getApplicationContext().getSharedPreferences(GeckoAppShell.APP_PREFS_NAME, 0).edit();
                    editorEdit.putBoolean(GeckoAppShell.PREFS_OOM_EXCEPTION, true);
                    editorEdit.commit();
                }
                GeckoAppShell.reportJavaCrash(th, getExceptionStackTrace(th));
            } catch (Throwable unused) {
            }
            return super.reportException(thread, th);
        }
    }

    public static synchronized CrashHandler ensureCrashHandling(Class<? extends Service> cls) {
        if (sCrashHandler == null) {
            sCrashHandler = new GeckoCrashHandler(cls);
        }
        return sCrashHandler;
    }

    public static synchronized void setCrashHandlerService(Class<? extends Service> cls) {
        sCrashHandlerService = cls;
    }

    public static synchronized Class<? extends Service> getCrashHandlerService() {
        return sCrashHandlerService;
    }

    @WrapForJNI(exceptionMode = "ignore")
    static synchronized String getAppNotes() {
        return sAppNotes;
    }

    public static synchronized void appendAppNotesToCrashReport(String str) {
        if (sAppNotes == null) {
            sAppNotes = str;
        } else {
            sAppNotes += '\n' + str;
        }
    }

    public static void notifyObservers(String str, String str2) {
        notifyObservers(str, str2, GeckoThread.State.RUNNING);
    }

    public static void notifyObservers(String str, String str2, GeckoThread.State state) {
        if (GeckoThread.isStateAtLeast(state)) {
            nativeNotifyObservers(str, str2);
        } else {
            GeckoThread.queueNativeCallUntil(state, (Class<?>) GeckoAppShell.class, "nativeNotifyObservers", String.class, str, String.class, str2);
        }
    }

    @WrapForJNI(exceptionMode = "ignore")
    private static String getExceptionStackTrace(Throwable th) {
        return CrashHandler.getExceptionStackTrace(CrashHandler.getRootException(th));
    }

    @WrapForJNI(exceptionMode = "ignore")
    private static synchronized void handleUncaughtException(Throwable th) {
        CrashHandler crashHandler = sCrashHandler;
        if (crashHandler != null) {
            crashHandler.uncaughtException(null, th);
        }
    }

    private static float getLocationAccuracy(Location location) {
        float accuracy = location.getAccuracy();
        if (!location.hasAccuracy() || accuracy <= 0.0f) {
            return 1001.0f;
        }
        return accuracy;
    }

    private static Location getLastKnownLocation(LocationManager locationManager) {
        Iterator<String> it = locationManager.getAllProviders().iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null) {
                if (location != null) {
                    long time = lastKnownLocation.getTime() - location.getTime();
                    if (time > 0 || (time == 0 && getLocationAccuracy(lastKnownLocation) < getLocationAccuracy(location))) {
                    }
                }
                location = lastKnownLocation;
            }
        }
        return location;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static synchronized boolean enableLocation(boolean z) {
        LocationManager locationManager = getLocationManager(getApplicationContext());
        if (locationManager == null) {
            return false;
        }
        if (!z) {
            locationManager.removeUpdates(sAndroidListeners);
            return true;
        }
        if (!locationManager.isProviderEnabled("gps") && !locationManager.isProviderEnabled("network")) {
            return false;
        }
        Location lastKnownLocation = getLastKnownLocation(locationManager);
        if (lastKnownLocation != null) {
            sAndroidListeners.onLocationChanged(lastKnownLocation);
        }
        Criteria criteria = new Criteria();
        criteria.setSpeedRequired(false);
        criteria.setBearingRequired(false);
        criteria.setAltitudeRequired(false);
        if (locationHighAccuracyEnabled) {
            criteria.setAccuracy(1);
            criteria.setCostAllowed(true);
            criteria.setPowerRequirement(3);
        } else {
            criteria.setAccuracy(2);
            criteria.setCostAllowed(false);
            criteria.setPowerRequirement(1);
        }
        String bestProvider = locationManager.getBestProvider(criteria, true);
        if (bestProvider == null) {
            return false;
        }
        locationManager.requestLocationUpdates(bestProvider, 100L, 0.5f, sAndroidListeners, Looper.getMainLooper());
        return true;
    }

    private static LocationManager getLocationManager(Context context) {
        try {
            return (LocationManager) context.getSystemService("location");
        } catch (NoSuchFieldError e) {
            Log.e(LOGTAG, "LOCATION_SERVICE not found?!", e);
            return null;
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void enableLocationHighAccuracy(boolean z) {
        locationHighAccuracyEnabled = z;
    }

    private static class AndroidListeners implements SensorEventListener, LocationListener {
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        private AndroidListeners() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x005f  */
        /* JADX WARN: Code duplicated, block: B:17:0x0061  */
        /* JADX WARN: Code duplicated, block: B:20:0x0073  */
        /* JADX WARN: Code duplicated, block: B:21:0x007d  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ad A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:26:0x00af  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b1 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float degrees;
            float degrees2;
            float f;
            int i;
            float fSqrt;
            int i2;
            float f2;
            float f3;
            float f4;
            int type = sensorEvent.sensor.getType();
            long j = sensorEvent.timestamp / 1000;
            int i3 = 3;
            float f5 = 0.0f;
            if (type == 1) {
                if (type == 1) {
                    i3 = 1;
                } else if (type != 10) {
                    i3 = 0;
                }
                degrees = sensorEvent.values[0];
                float f6 = sensorEvent.values[1];
                degrees2 = sensorEvent.values[2];
                f = f6;
                i = i3;
                fSqrt = 0.0f;
                f5 = degrees;
            } else if (type == 15) {
                if (type == 11) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                f2 = sensorEvent.values[0];
                f3 = sensorEvent.values[1];
                f4 = sensorEvent.values[2];
                if (sensorEvent.values.length >= 4) {
                    i = i2;
                    f5 = f2;
                    f = f3;
                    degrees2 = f4;
                    fSqrt = sensorEvent.values[3];
                } else {
                    float f7 = ((1.0f - (sensorEvent.values[0] * sensorEvent.values[0])) - (sensorEvent.values[1] * sensorEvent.values[1])) - (sensorEvent.values[2] * sensorEvent.values[2]);
                    i = i2;
                    f = f3;
                    degrees2 = f4;
                    fSqrt = f7 > 0.0f ? (float) Math.sqrt(f7) : 0.0f;
                    f5 = f2;
                }
            } else if (type == 3) {
                if (type == 1) {
                    i3 = 1;
                } else if (type != 10) {
                    i3 = 0;
                }
                degrees = sensorEvent.values[0];
                float f8 = sensorEvent.values[1];
                degrees2 = sensorEvent.values[2];
                f = f8;
                i = i3;
                fSqrt = 0.0f;
                f5 = degrees;
            } else if (type == 4) {
                degrees = (float) Math.toDegrees(sensorEvent.values[0]);
                float degrees3 = (float) Math.toDegrees(sensorEvent.values[1]);
                degrees2 = (float) Math.toDegrees(sensorEvent.values[2]);
                f = degrees3;
                i = 4;
                fSqrt = 0.0f;
                f5 = degrees;
            } else if (type == 5) {
                i = 5;
                f = 0.0f;
                degrees2 = 0.0f;
                fSqrt = 0.0f;
                f5 = sensorEvent.values[0];
            } else if (type == 10) {
                if (type == 1) {
                    i3 = 1;
                } else if (type != 10) {
                    i3 = 0;
                }
                degrees = sensorEvent.values[0];
                float f9 = sensorEvent.values[1];
                degrees2 = sensorEvent.values[2];
                f = f9;
                i = i3;
                fSqrt = 0.0f;
                f5 = degrees;
            } else if (type != 11) {
                f = 0.0f;
                fSqrt = 0.0f;
                i = 0;
                degrees2 = 0.0f;
            } else {
                if (type == 11) {
                    i2 = 6;
                } else {
                    i2 = 7;
                }
                f2 = sensorEvent.values[0];
                f3 = sensorEvent.values[1];
                f4 = sensorEvent.values[2];
                if (sensorEvent.values.length >= 4) {
                    i = i2;
                    f5 = f2;
                    f = f3;
                    degrees2 = f4;
                    fSqrt = sensorEvent.values[3];
                } else {
                    float f10 = ((1.0f - (sensorEvent.values[0] * sensorEvent.values[0])) - (sensorEvent.values[1] * sensorEvent.values[1])) - (sensorEvent.values[2] * sensorEvent.values[2]);
                    i = i2;
                    f = f3;
                    degrees2 = f4;
                    fSqrt = f10 > 0.0f ? (float) Math.sqrt(f10) : 0.0f;
                    f5 = f2;
                }
            }
            GeckoAppShell.onSensorChanged(i, f5, f, degrees2, fSqrt, j);
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            GeckoAppShell.onLocationChanged(location.getLatitude(), location.getLongitude(), location.hasAltitude() ? location.getAltitude() : Double.NaN, location.hasAccuracy() ? location.getAccuracy() : Float.NaN, (Build.VERSION.SDK_INT < 26 || !location.hasVerticalAccuracy()) ? Float.NaN : location.getVerticalAccuracyMeters(), location.hasBearing() ? location.getBearing() : Float.NaN, location.hasSpeed() ? location.getSpeed() : Float.NaN, location.getTime());
        }
    }

    private static void setWakeLockState(String str, int i) {
        PowerManager.WakeLock wakeLockNewWakeLock;
        if (sWakeLocks == null) {
            sWakeLocks = new SimpleArrayMap<>(2);
        }
        PowerManager.WakeLock wakeLock = sWakeLocks.get(str);
        if (WAKE_LOCK_AUDIO_PLAYING.equals(str) && i == 2) {
            return;
        }
        if (i != 1 || wakeLock != null) {
            if (i == 1 || wakeLock == null) {
                return;
            }
            wakeLock.release();
            sWakeLocks.remove(str);
            return;
        }
        PowerManager powerManager = (PowerManager) getApplicationContext().getSystemService("power");
        if (WAKE_LOCK_CPU.equals(str) || WAKE_LOCK_AUDIO_PLAYING.equals(str)) {
            wakeLockNewWakeLock = powerManager.newWakeLock(1, str);
        } else if ("screen".equals(str) || WAKE_LOCK_VIDEO_PLAYING.equals(str)) {
            wakeLockNewWakeLock = powerManager.newWakeLock(536870922, str);
        } else {
            Log.w(LOGTAG, "Unsupported wake-lock: " + str);
            return;
        }
        wakeLockNewWakeLock.acquire();
        sWakeLocks.put(str, wakeLockNewWakeLock);
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void enableSensor(int i) {
        SensorManager sensorManager = (SensorManager) getApplicationContext().getSystemService("sensor");
        if (i != 0) {
            if (i == 1) {
                if (gAccelerometerSensor == null) {
                    gAccelerometerSensor = sensorManager.getDefaultSensor(1);
                }
                Sensor sensor = gAccelerometerSensor;
                if (sensor != null) {
                    sensorManager.registerListener(sAndroidListeners, sensor, 0);
                    return;
                }
                return;
            }
            if (i == 3) {
                if (gLinearAccelerometerSensor == null) {
                    gLinearAccelerometerSensor = sensorManager.getDefaultSensor(10);
                }
                Sensor sensor2 = gLinearAccelerometerSensor;
                if (sensor2 != null) {
                    sensorManager.registerListener(sAndroidListeners, sensor2, 0);
                    return;
                }
                return;
            }
            if (i == 4) {
                if (gGyroscopeSensor == null) {
                    gGyroscopeSensor = sensorManager.getDefaultSensor(4);
                }
                Sensor sensor3 = gGyroscopeSensor;
                if (sensor3 != null) {
                    sensorManager.registerListener(sAndroidListeners, sensor3, 0);
                    return;
                }
                return;
            }
            if (i != 5) {
                if (i != 6) {
                    if (i == 7) {
                        if (gGameRotationVectorSensor == null) {
                            gGameRotationVectorSensor = sensorManager.getDefaultSensor(15);
                        }
                        Sensor sensor4 = gGameRotationVectorSensor;
                        if (sensor4 != null) {
                            sensorManager.registerListener(sAndroidListeners, sensor4, 0);
                        }
                        if (gGameRotationVectorSensor != null) {
                            return;
                        }
                    } else {
                        Log.w(LOGTAG, "Error! Can't enable unknown SENSOR type " + i);
                        return;
                    }
                }
                if (gRotationVectorSensor == null) {
                    gRotationVectorSensor = sensorManager.getDefaultSensor(11);
                }
                Sensor sensor5 = gRotationVectorSensor;
                if (sensor5 != null) {
                    sensorManager.registerListener(sAndroidListeners, sensor5, 0);
                }
                if (gRotationVectorSensor != null) {
                    return;
                }
            } else {
                if (gLightSensor == null) {
                    gLightSensor = sensorManager.getDefaultSensor(5);
                }
                Sensor sensor6 = gLightSensor;
                if (sensor6 != null) {
                    sensorManager.registerListener(sAndroidListeners, sensor6, 3);
                    return;
                }
                return;
            }
        }
        if (gOrientationSensor == null) {
            gOrientationSensor = sensorManager.getDefaultSensor(3);
        }
        Sensor sensor7 = gOrientationSensor;
        if (sensor7 != null) {
            sensorManager.registerListener(sAndroidListeners, sensor7, 0);
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void disableSensor(int i) {
        SensorManager sensorManager = (SensorManager) getApplicationContext().getSystemService("sensor");
        if (i != 0) {
            if (i == 1) {
                Sensor sensor = gAccelerometerSensor;
                if (sensor != null) {
                    sensorManager.unregisterListener(sAndroidListeners, sensor);
                    return;
                }
                return;
            }
            if (i == 3) {
                Sensor sensor2 = gLinearAccelerometerSensor;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(sAndroidListeners, sensor2);
                    return;
                }
                return;
            }
            if (i == 4) {
                Sensor sensor3 = gGyroscopeSensor;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(sAndroidListeners, sensor3);
                    return;
                }
                return;
            }
            if (i != 5) {
                if (i != 6) {
                    if (i == 7) {
                        Sensor sensor4 = gGameRotationVectorSensor;
                        if (sensor4 != null) {
                            sensorManager.unregisterListener(sAndroidListeners, sensor4);
                            return;
                        }
                    } else {
                        Log.w(LOGTAG, "Error! Can't disable unknown SENSOR type " + i);
                        return;
                    }
                }
                Sensor sensor5 = gRotationVectorSensor;
                if (sensor5 != null) {
                    sensorManager.unregisterListener(sAndroidListeners, sensor5);
                    return;
                }
            } else {
                Sensor sensor6 = gLightSensor;
                if (sensor6 != null) {
                    sensorManager.unregisterListener(sAndroidListeners, sensor6);
                    return;
                }
                return;
            }
        }
        Sensor sensor7 = gOrientationSensor;
        if (sensor7 != null) {
            sensorManager.unregisterListener(sAndroidListeners, sensor7);
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static boolean hasHWVP8Encoder() {
        return HardwareCodecCapabilityUtils.hasHWVP8(true);
    }

    @WrapForJNI(calledFrom = "gecko")
    private static boolean hasHWVP8Decoder() {
        return HardwareCodecCapabilityUtils.hasHWVP8(false);
    }

    @WrapForJNI(calledFrom = "gecko")
    public static String getExtensionFromMimeType(String str) {
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
    }

    @WrapForJNI(calledFrom = "gecko")
    public static String getMimeTypeFromExtensions(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ".,; ");
        String str2 = null;
        String str3 = null;
        while (true) {
            if (!stringTokenizer.hasMoreElements()) {
                break;
            }
            String mimeTypeFromExtension = getMimeTypeFromExtension(stringTokenizer.nextToken());
            if (mimeTypeFromExtension != null) {
                int iIndexOf = mimeTypeFromExtension.indexOf(47);
                String strSubstring = mimeTypeFromExtension.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase(str2)) {
                    if (str2 != null) {
                        strSubstring = "*";
                    }
                    str2 = strSubstring;
                }
                String strSubstring2 = mimeTypeFromExtension.substring(iIndexOf + 1);
                if (!strSubstring2.equalsIgnoreCase(str3)) {
                    str3 = str3 == null ? strSubstring2 : "*";
                }
            }
        }
        if (str2 == null) {
            str2 = "*";
        }
        if (str3 == null) {
            str3 = "*";
        }
        return str2 + "/" + str3;
    }

    public static void onNotificationClose(String str, String str2) {
        if (GeckoThread.isRunning()) {
            notifyAlertListener(str, "alertfinished", str2);
        }
    }

    public static void onNotificationClick(String str, String str2) {
        if (GeckoThread.isRunning()) {
            notifyAlertListener(str, "alertclickcallback", str2);
        }
    }

    public static synchronized void setDisplayDpiOverride(Integer num) {
        if (num == null) {
            return;
        }
        if (sDensityDpi != 0) {
            Log.e(LOGTAG, "Tried to override screen DPI after it's already been set");
        } else {
            sDensityDpi = num.intValue();
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    public static synchronized int getDpi() {
        if (sDensityDpi == 0) {
            sDensityDpi = getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        return sDensityDpi;
    }

    public static synchronized void setDisplayDensityOverride(Float f) {
        if (f == null) {
            return;
        }
        if (sDensity != null) {
            Log.e(LOGTAG, "Tried to override screen density after it's already been set");
        } else {
            sDensity = f;
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static synchronized float getDensity() {
        if (sDensity == null) {
            sDensity = new Float(getApplicationContext().getResources().getDisplayMetrics().density);
        }
        return sDensity.floatValue();
    }

    private static int getTotalRam(Context context) {
        if (sTotalRam == 0) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sTotalRam = (int) (memoryInfo.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            Log.d(LOGTAG, "System memory: " + sTotalRam + "MB.");
        }
        return sTotalRam;
    }

    private static boolean isHighMemoryDevice(Context context) {
        return getTotalRam(context) > 768;
    }

    public static synchronized void useMaxScreenDepth(boolean z) {
        sUseMaxScreenDepth = z;
    }

    @WrapForJNI(calledFrom = "gecko")
    public static synchronized int getScreenDepth() {
        if (sScreenDepth == 0) {
            sScreenDepth = 16;
            Context applicationContext = getApplicationContext();
            PixelFormat pixelFormat = new PixelFormat();
            PixelFormat.getPixelFormatInfo(((WindowManager) applicationContext.getSystemService("window")).getDefaultDisplay().getPixelFormat(), pixelFormat);
            if (pixelFormat.bitsPerPixel >= 24 && isHighMemoryDevice(applicationContext)) {
                sScreenDepth = sUseMaxScreenDepth ? pixelFormat.bitsPerPixel : 24;
            }
        }
        return sScreenDepth;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void performHapticFeedback(boolean z) {
        if (!sVibrationMaybePlaying || System.nanoTime() >= sVibrationEndTime) {
            vibrateOnHapticFeedbackEnabled(z ? new int[]{0, 1, 20, 21} : new int[]{0, 10, 20, 30});
            sVibrationMaybePlaying = false;
            sVibrationEndTime = 0L;
        }
    }

    private static Vibrator vibrator() {
        return (Vibrator) getApplicationContext().getSystemService("vibrator");
    }

    private static long[] convertIntToLongArray(int[] iArr) {
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    private static void vibrateOnHapticFeedbackEnabled(int[] iArr) {
        if (Settings.System.getInt(getApplicationContext().getContentResolver(), "haptic_feedback_enabled", 0) > 0) {
            if (iArr.length == 1) {
                vibrate(iArr[0]);
            } else {
                vibrate(convertIntToLongArray(iArr), -1);
            }
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void vibrate(long j) {
        sVibrationEndTime = System.nanoTime() + (1000000 * j);
        sVibrationMaybePlaying = true;
        try {
            vibrator().vibrate(j);
        } catch (SecurityException unused) {
            Log.w(LOGTAG, "No VIBRATE permission");
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void vibrate(long[] jArr, int i) {
        int length = jArr.length & (-2);
        long j = 0;
        for (int i2 = 0; i2 < length; i2++) {
            j += jArr[i2];
        }
        sVibrationEndTime = System.nanoTime() + (j * 1000000);
        sVibrationMaybePlaying = true;
        try {
            vibrator().vibrate(jArr, i);
        } catch (SecurityException unused) {
            Log.w(LOGTAG, "No VIBRATE permission");
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void cancelVibrate() {
        sVibrationMaybePlaying = false;
        sVibrationEndTime = 0L;
        try {
            vibrator().cancel();
        } catch (SecurityException unused) {
            Log.w(LOGTAG, "No VIBRATE permission");
        }
    }

    private static void ensureConnectivityManager() {
        if (sConnectivityManager == null) {
            sConnectivityManager = (ConnectivityManager) getApplicationContext().getSystemService("connectivity");
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static boolean isNetworkLinkUp() {
        ensureConnectivityManager();
        try {
            NetworkInfo activeNetworkInfo = sConnectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (SecurityException unused) {
            return false;
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static boolean isNetworkLinkKnown() {
        ensureConnectivityManager();
        try {
            return sConnectivityManager.getActiveNetworkInfo() != null;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int getNetworkLinkType() {
        ensureConnectivityManager();
        NetworkInfo activeNetworkInfo = sConnectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return 9;
        }
        if (type == 1) {
            return 3;
        }
        if (type == 6) {
            return 4;
        }
        if (type == 9) {
            return 1;
        }
        Log.w(LOGTAG, "Ignoring the current network type.");
        return 0;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static String getDNSDomains() {
        LinkProperties linkProperties;
        if (Build.VERSION.SDK_INT < 23) {
            return "";
        }
        ensureConnectivityManager();
        Network activeNetwork = sConnectivityManager.getActiveNetwork();
        return (activeNetwork == null || (linkProperties = sConnectivityManager.getLinkProperties(activeNetwork)) == null) ? "" : linkProperties.getDomains();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int[] getSystemColors() {
        int[] iArr = new int[12];
        iArr[0] = 16842806;
        iArr[1] = 16842809;
        iArr[2] = 16842808;
        iArr[3] = 16842810;
        iArr[4] = 16843282;
        iArr[5] = 16843283;
        iArr[6] = 16842905;
        iArr[7] = 16842800;
        iArr[8] = 16842801;
        iArr[9] = 16842848;
        iArr[10] = 16842849;
        iArr[11] = Build.VERSION.SDK_INT >= 21 ? R.attr.colorAccent : 0;
        int[] iArr2 = new int[12];
        TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(getApplicationContext(), R.style.TextAppearance).getTheme().obtainStyledAttributes(iArr);
        if (typedArrayObtainStyledAttributes != null) {
            for (int i = 0; i < typedArrayObtainStyledAttributes.getIndexCount(); i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                iArr2[index] = typedArrayObtainStyledAttributes.getColor(index, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static byte[] getIconForExtension(String str, int i) {
        if (i <= 0) {
            i = 16;
        }
        if (str != null) {
            try {
                if (str.length() > 1 && str.charAt(0) == '.') {
                    str = str.substring(1);
                }
            } catch (Exception e) {
                Log.w(LOGTAG, "getIconForExtension failed.", e);
                return null;
            }
        }
        Drawable drawableForExtension = getDrawableForExtension(getApplicationContext().getPackageManager(), str);
        if (drawableForExtension == null) {
            drawableForExtension = ResourcesCompat.getDrawable(getApplicationContext().getResources(), org.mozilla.geckoview.R.drawable.ic_generic_file, getApplicationContext().getTheme());
        }
        Bitmap bitmapFromDrawable = getBitmapFromDrawable(drawableForExtension);
        if (bitmapFromDrawable.getWidth() != i || bitmapFromDrawable.getHeight() != i) {
            bitmapFromDrawable = Bitmap.createScaledBitmap(bitmapFromDrawable, i, i, true);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i * i * 4);
        bitmapFromDrawable.copyPixelsToBuffer(byteBufferAllocate);
        return byteBufferAllocate.array();
    }

    private static Bitmap getBitmapFromDrawable(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static String getMimeTypeFromExtension(String str) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }

    private static Drawable getDrawableForExtension(PackageManager packageManager, String str) {
        ResolveInfo resolveInfo;
        Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
        String mimeTypeFromExtension = getMimeTypeFromExtension(str);
        if (mimeTypeFromExtension == null || mimeTypeFromExtension.length() <= 0) {
            return null;
        }
        intent.setType(mimeTypeFromExtension);
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.size() == 0 || (resolveInfo = listQueryIntentActivities.get(0)) == null) {
            return null;
        }
        return resolveInfo.activityInfo.loadIcon(packageManager);
    }

    @WrapForJNI(calledFrom = "gecko")
    private static boolean getShowPasswordSetting() {
        try {
            return Settings.System.getInt(getApplicationContext().getContentResolver(), "show_password", 1) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    @WrapForJNI
    public static Context getApplicationContext() {
        return sApplicationContext;
    }

    public static void setApplicationContext(Context context) {
        sApplicationContext = context;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void enableBatteryNotifications() {
        GeckoBatteryManager.enableNotifications();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void disableBatteryNotifications() {
        GeckoBatteryManager.disableNotifications();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static double[] getCurrentBatteryInformation() {
        return GeckoBatteryManager.getCurrentInformation();
    }

    @WrapForJNI(calledFrom = "gecko")
    public static boolean isTablet() {
        return HardwareUtils.isTablet();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static double[] getCurrentNetworkInformation() {
        return GeckoNetworkManager.getInstance().getCurrentInformation();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void enableNetworkNotifications() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.GeckoAppShell.1
            @Override // java.lang.Runnable
            public void run() {
                GeckoNetworkManager.getInstance().enableNotifications();
            }
        });
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void disableNetworkNotifications() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.GeckoAppShell.2
            @Override // java.lang.Runnable
            public void run() {
                GeckoNetworkManager.getInstance().disableNotifications();
            }
        });
    }

    @WrapForJNI(calledFrom = "gecko")
    private static short getScreenOrientation() {
        return GeckoScreenOrientation.getInstance().getScreenOrientation().value;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int getScreenAngle() {
        return GeckoScreenOrientation.getInstance().getAngle();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void enableScreenOrientationNotifications() {
        GeckoScreenOrientation.getInstance().enableNotifications();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void disableScreenOrientationNotifications() {
        GeckoScreenOrientation.getInstance().disableNotifications();
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void notifyWakeLockChanged(String str, String str2) {
        int i;
        if ("unlocked".equals(str2)) {
            i = 0;
        } else if ("locked-foreground".equals(str2)) {
            i = 1;
        } else {
            if (!"locked-background".equals(str2)) {
                throw new IllegalArgumentException();
            }
            i = 2;
        }
        setWakeLockState(str, i);
    }

    @WrapForJNI(calledFrom = "gecko")
    private static String getProxyForURI(String str, String str2, String str3, int i) {
        Proxy proxySelect = new ProxySelector().select(str2, str3);
        if (Proxy.NO_PROXY.equals(proxySelect)) {
            return "DIRECT";
        }
        int i2 = C23273.$SwitchMap$java$net$Proxy$Type[proxySelect.type().ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? "DIRECT" : "SOCKS " + proxySelect.address().toString();
        }
        return "PROXY " + proxySelect.address().toString();
    }

    /* JADX INFO: renamed from: org.mozilla.gecko.GeckoAppShell$3 */
    static /* synthetic */ class C23273 {
        static final /* synthetic */ int[] $SwitchMap$java$net$Proxy$Type;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            $SwitchMap$java$net$Proxy$Type = iArr;
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$net$Proxy$Type[Proxy.Type.SOCKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int getMaxTouchPoints() {
        PackageManager packageManager = getApplicationContext().getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.touchscreen.multitouch.jazzhand")) {
            return 5;
        }
        if (packageManager.hasSystemFeature("android.hardware.touchscreen.multitouch.distinct") || packageManager.hasSystemFeature("android.hardware.touchscreen.multitouch")) {
            return 2;
        }
        return packageManager.hasSystemFeature("android.hardware.touchscreen") ? 1 : 0;
    }

    private static int getPointerCapabilities(InputDevice inputDevice) {
        int i;
        int sources = inputDevice.getSources();
        if (hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_TOUCHSCREEN) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_JOYSTICK)) {
            i = 1;
        } else {
            i = (hasInputDeviceSource(sources, 8194) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_STYLUS) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_TOUCHPAD) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_TRACKBALL)) ? 2 : 0;
        }
        return (hasInputDeviceSource(sources, 8194) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_TOUCHPAD) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_TRACKBALL) || hasInputDeviceSource(sources, InputDeviceCompat.SOURCE_JOYSTICK)) ? i | 4 : i;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int getAllPointerCapabilities() {
        int pointerCapabilities = 0;
        for (int i : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i);
            if (device != null && InputDeviceUtils.isPointerTypeDevice(device)) {
                pointerCapabilities |= getPointerCapabilities(device);
            }
        }
        return pointerCapabilities;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static int getPrimaryPointerCapabilities() {
        for (int i : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(i);
            if (device != null && InputDeviceUtils.isPointerTypeDevice(device)) {
                return getPointerCapabilities(device);
            }
        }
        return 0;
    }

    public static synchronized void setScreenSizeOverride(Rect rect) {
        sScreenSizeOverride = rect;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static synchronized Rect getScreenSize() {
        Rect rect = sScreenSizeOverride;
        if (rect != null) {
            return rect;
        }
        Display defaultDisplay = ((WindowManager) getApplicationContext().getSystemService("window")).getDefaultDisplay();
        if (Build.VERSION.SDK_INT < 17) {
            return new Rect(0, 0, defaultDisplay.getWidth(), defaultDisplay.getHeight());
        }
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Rect(0, 0, point.x, point.y);
    }

    @WrapForJNI(calledFrom = "any")
    public static int getAudioOutputFramesPerBuffer() {
        AudioManager audioManager;
        String property;
        if (Build.VERSION.SDK_INT < 17 || (audioManager = (AudioManager) getApplicationContext().getSystemService("audio")) == null || (property = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER")) == null) {
            return 512;
        }
        return Integer.parseInt(property);
    }

    @WrapForJNI(calledFrom = "any")
    public static int getAudioOutputSampleRate() {
        AudioManager audioManager;
        String property;
        if (Build.VERSION.SDK_INT < 17 || (audioManager = (AudioManager) getApplicationContext().getSystemService("audio")) == null || (property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE")) == null) {
            return 44100;
        }
        return Integer.parseInt(property);
    }

    @WrapForJNI(calledFrom = "any")
    public static void setCommunicationAudioModeOn(boolean z) {
        AudioManager audioManager = (AudioManager) getApplicationContext().getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        try {
            if (z) {
                Log.e(LOGTAG, "Setting communication mode ON");
                audioManager.startBluetoothSco();
                audioManager.setBluetoothScoOn(true);
            } else {
                Log.e(LOGTAG, "Setting communication mode OFF");
                audioManager.stopBluetoothSco();
                audioManager.setBluetoothScoOn(false);
            }
        } catch (SecurityException e) {
            Log.e(LOGTAG, "could not set communication mode", e);
        }
    }

    private static String getLanguageTag(Locale locale) {
        StringBuilder sb = new StringBuilder(locale.getLanguage());
        String country = locale.getCountry();
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-').append(country);
        }
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-').append(variant);
        }
        return sb.toString();
    }

    @WrapForJNI
    public static String[] getDefaultLocales() {
        if (Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList = LocaleList.getDefault();
            String[] strArr = new String[localeList.size()];
            for (int i = 0; i < localeList.size(); i++) {
                strArr[i] = localeList.get(i).toLanguageTag();
            }
            return strArr;
        }
        String[] strArr2 = new String[1];
        Locale locale = Locale.getDefault();
        if (Build.VERSION.SDK_INT >= 21) {
            strArr2[0] = locale.toLanguageTag();
            return strArr2;
        }
        strArr2[0] = getLanguageTag(locale);
        return strArr2;
    }

    @WrapForJNI
    public static boolean getIs24HourFormat() {
        return DateFormat.is24HourFormat(getApplicationContext());
    }

    @WrapForJNI
    public static String getAppName() {
        Context applicationContext = getApplicationContext();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        int i = applicationInfo.labelRes;
        return i == 0 ? applicationInfo.nonLocalizedLabel.toString() : applicationContext.getString(i);
    }
}
