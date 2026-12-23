package org.mozilla.geckoview;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.GeckoNetworkManager;
import org.mozilla.gecko.GeckoScreenOrientation;
import org.mozilla.gecko.GeckoSystemStateListener;
import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.DebugConfig;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoRuntime implements Parcelable {
    public static final String ACTION_CRASHED = "org.mozilla.gecko.ACTION_CRASHED";
    private static final String CONFIG_FILE_PATH_TEMPLATE = "/data/local/tmp/%s-geckoview-config.yaml";
    public static final Parcelable.Creator<GeckoRuntime> CREATOR = new Parcelable.Creator<GeckoRuntime>() { // from class: org.mozilla.geckoview.GeckoRuntime.2
        @Override // android.os.Parcelable.Creator
        public GeckoRuntime createFromParcel(Parcel parcel) {
            GeckoRuntime geckoRuntime = new GeckoRuntime();
            geckoRuntime.readFromParcel(parcel);
            return geckoRuntime;
        }

        @Override // android.os.Parcelable.Creator
        public GeckoRuntime[] newArray(int i) {
            return new GeckoRuntime[i];
        }
    };
    private static final boolean DEBUG = false;
    public static final String EXTRA_CRASH_FATAL = "fatal";
    public static final String EXTRA_EXTRAS_PATH = "extrasPath";
    public static final String EXTRA_MINIDUMP_PATH = "minidumpPath";
    private static final String LOGTAG = "GeckoRuntime";
    private static GeckoRuntime sDefaultRuntime;
    private static GeckoRuntime sRuntime;
    private ActivityDelegate mActivityDelegate;
    private final Autocomplete.StorageProxy mAutocompleteStorageProxy;
    private final ContentBlockingController mContentBlockingController;
    private Delegate mDelegate;
    private final BundleEventListener mEventListener;
    private WebNotificationDelegate mNotificationDelegate;
    private final ProfilerController mProfilerController;
    private WebPushController mPushController;
    private ServiceWorkerDelegate mServiceWorkerDelegate;
    private GeckoRuntimeSettings mSettings;
    private StorageController mStorageController;
    private final WebExtensionController mWebExtensionController;

    public interface ActivityDelegate {
        GeckoResult<Intent> onStartActivityForResult(PendingIntent pendingIntent);
    }

    public interface Delegate {
        void onShutdown();
    }

    public interface ServiceWorkerDelegate {
        GeckoResult<GeckoSession> onOpenWindow(String str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @DeprecationSchedule(m318id = "get-profile-dir", version = 93)
    @Deprecated
    public File getProfileDir() {
        return null;
    }

    private final class LifecycleListener implements LifecycleObserver {
        private boolean mPaused = false;

        public LifecycleListener() {
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        void onCreate() {
            Log.d(GeckoRuntime.LOGTAG, "Lifecycle: onCreate");
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        void onStart() {
            Log.d(GeckoRuntime.LOGTAG, "Lifecycle: onStart");
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        void onResume() {
            Log.d(GeckoRuntime.LOGTAG, "Lifecycle: onResume");
            if (this.mPaused) {
                GeckoThread.onResume();
            }
            this.mPaused = false;
            GeckoNetworkManager.getInstance().start(GeckoAppShell.getApplicationContext());
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        void onPause() {
            Log.d(GeckoRuntime.LOGTAG, "Lifecycle: onPause");
            this.mPaused = true;
            GeckoNetworkManager.getInstance().stop();
            GeckoThread.onPause();
        }
    }

    public static synchronized GeckoRuntime getDefault(Context context) {
        ThreadUtils.assertOnUiThread();
        if (sDefaultRuntime == null) {
            GeckoRuntime geckoRuntime = new GeckoRuntime();
            sDefaultRuntime = geckoRuntime;
            geckoRuntime.attachTo(context);
            sDefaultRuntime.init(context, new GeckoRuntimeSettings());
        }
        return sDefaultRuntime;
    }

    private GeckoRuntime() {
        this.mEventListener = new BundleEventListener() { // from class: org.mozilla.geckoview.GeckoRuntime.1
            @Override // org.mozilla.gecko.util.BundleEventListener
            public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                Class<? extends Service> cls = GeckoRuntime.this.getSettings().mCrashHandler;
                if ("Gecko:Exited".equals(str) && GeckoRuntime.this.mDelegate != null) {
                    GeckoRuntime.this.mDelegate.onShutdown();
                    EventDispatcher.getInstance().unregisterUiThreadListener(GeckoRuntime.this.mEventListener, "Gecko:Exited");
                    return;
                }
                if (!"GeckoView:ContentCrashReport".equals(str) || cls == null) {
                    return;
                }
                Context applicationContext = GeckoAppShell.getApplicationContext();
                Intent intent = new Intent(GeckoRuntime.ACTION_CRASHED, null, applicationContext, cls);
                intent.putExtra(GeckoRuntime.EXTRA_MINIDUMP_PATH, geckoBundle.getString(GeckoRuntime.EXTRA_MINIDUMP_PATH));
                intent.putExtra(GeckoRuntime.EXTRA_EXTRAS_PATH, geckoBundle.getString(GeckoRuntime.EXTRA_EXTRAS_PATH));
                intent.putExtra(GeckoRuntime.EXTRA_CRASH_FATAL, geckoBundle.getBoolean(GeckoRuntime.EXTRA_CRASH_FATAL, true));
                if (Build.VERSION.SDK_INT >= 26) {
                    applicationContext.startForegroundService(intent);
                } else {
                    applicationContext.startService(intent);
                }
            }
        };
        this.mWebExtensionController = new WebExtensionController(this);
        this.mContentBlockingController = new ContentBlockingController();
        this.mAutocompleteStorageProxy = new Autocomplete.StorageProxy();
        this.mProfilerController = new ProfilerController();
        if (sRuntime != null) {
            throw new IllegalStateException("Only one GeckoRuntime instance is allowed");
        }
        sRuntime = this;
    }

    @WrapForJNI
    static GeckoRuntime getInstance() {
        return sRuntime;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static GeckoResult<String> serviceWorkerOpenWindow(final String str) {
        GeckoRuntime geckoRuntime = sRuntime;
        if (geckoRuntime != null && geckoRuntime.mServiceWorkerDelegate != null) {
            final GeckoResult<String> geckoResult = new GeckoResult<>();
            ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    GeckoRuntime.sRuntime.mServiceWorkerDelegate.onOpenWindow(str2).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda6
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            GeckoRuntime.lambda$null$0(geckoResult, str2, (GeckoSession) obj);
                        }
                    });
                }
            });
            return geckoResult;
        }
        return GeckoResult.fromException(new RuntimeException("No available Service Worker delegate."));
    }

    static /* synthetic */ void lambda$null$0(GeckoResult geckoResult, String str, GeckoSession geckoSession) {
        if (geckoSession != null) {
            if (!geckoSession.isOpen()) {
                geckoResult.completeExceptionally(new RuntimeException("Returned GeckoSession must be open."));
                return;
            } else {
                geckoSession.loadUri(str);
                geckoResult.complete(geckoSession.getId());
                return;
            }
        }
        geckoResult.complete(null);
    }

    public void attachTo(Context context) {
        ThreadUtils.assertOnUiThread();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.equals(GeckoAppShell.getApplicationContext())) {
            return;
        }
        GeckoAppShell.setApplicationContext(applicationContext);
    }

    private static String getProcessName(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    private void setArguments(Context context, GeckoThread.InitInfo initInfo, String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if ("-xpcshell".equals(str)) {
                if (!BuildConfig.DEBUG || !"org.mozilla.geckoview.test".equals(context.getApplicationContext().getPackageName())) {
                    throw new IllegalArgumentException("Only the test app can run -xpcshell.");
                }
                initInfo.xpcshell = true;
            } else {
                arrayList.add(str);
            }
        }
        initInfo.args = (String[]) arrayList.toArray(new String[0]);
    }

    boolean init(Context context, GeckoRuntimeSettings geckoRuntimeSettings) {
        int i = geckoRuntimeSettings.getPauseForDebuggerEnabled() ? 3 : 2;
        Class<? extends Service> crashHandler = geckoRuntimeSettings.getCrashHandler();
        if (crashHandler != null) {
            try {
                if (context.getPackageManager().getServiceInfo(new ComponentName(context, crashHandler), 0).processName.equals(getProcessName(context))) {
                    throw new IllegalArgumentException("Crash handler service must run in a separate process");
                }
                EventDispatcher.getInstance().registerUiThreadListener(this.mEventListener, "GeckoView:ContentCrashReport");
                i |= 4;
            } catch (PackageManager.NameNotFoundException unused) {
                throw new IllegalArgumentException("Crash handler must be registered as a service");
            }
        }
        GeckoAppShell.useMaxScreenDepth(geckoRuntimeSettings.getUseMaxScreenDepth());
        GeckoAppShell.setDisplayDensityOverride(geckoRuntimeSettings.getDisplayDensityOverride());
        GeckoAppShell.setDisplayDpiOverride(geckoRuntimeSettings.getDisplayDpiOverride());
        GeckoAppShell.setScreenSizeOverride(geckoRuntimeSettings.getScreenSizeOverride());
        GeckoAppShell.setCrashHandlerService(geckoRuntimeSettings.getCrashHandler());
        GeckoFontScaleListener.getInstance().attachToContext(context, geckoRuntimeSettings);
        GeckoThread.InitInfo initInfo = new GeckoThread.InitInfo();
        setArguments(context, initInfo, geckoRuntimeSettings.getArguments());
        if (initInfo.xpcshell) {
            initInfo.outFilePath = geckoRuntimeSettings.getExtras().getString("out_file");
            geckoRuntimeSettings.setProcessCount(40);
        }
        initInfo.extras = geckoRuntimeSettings.getExtras();
        initInfo.flags = i;
        initInfo.prefs = geckoRuntimeSettings.getPrefsMap();
        if (Build.VERSION.SDK_INT >= 21) {
            String configFilePath = geckoRuntimeSettings.getConfigFilePath();
            if (configFilePath == null && (isApplicationDebuggable(context) || isApplicationCurrentDebugApp(context))) {
                configFilePath = String.format(CONFIG_FILE_PATH_TEMPLATE, context.getApplicationInfo().packageName);
            }
            if (configFilePath != null && !configFilePath.isEmpty()) {
                try {
                    DebugConfig debugConfigFromFile = DebugConfig.fromFile(new File(configFilePath));
                    Log.i(LOGTAG, "Adding debug configuration from: " + configFilePath);
                    debugConfigFromFile.mergeIntoInitInfo(initInfo);
                } catch (FileNotFoundException unused2) {
                } catch (DebugConfig.ConfigException e) {
                    Log.w(LOGTAG, "Failed to add debug configuration from: " + configFilePath, e);
                }
            }
        }
        if (!GeckoThread.init(initInfo)) {
            Log.w(LOGTAG, "init failed (could not initiate GeckoThread)");
            return false;
        }
        if (!GeckoThread.launch()) {
            Log.w(LOGTAG, "init failed (GeckoThread already launched)");
            return false;
        }
        this.mSettings = geckoRuntimeSettings;
        EventDispatcher.getInstance().registerUiThreadListener(this.mEventListener, "Gecko:Exited");
        this.mSettings.attachTo(this);
        GeckoAppShell.getApplicationContext().getSystemService("clipboard");
        ProcessLifecycleOwner.get().getLifecycle().addObserver(new LifecycleListener());
        ProfilerController profilerController = this.mProfilerController;
        profilerController.addMarker("GeckoView Initialization START", profilerController.getProfilerTime());
        return true;
    }

    private boolean isApplicationDebuggable(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    private boolean isApplicationCurrentDebugApp(Context context) {
        String string;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 17) {
            string = Settings.Global.getString(context.getContentResolver(), "debug_app");
        } else {
            string = Settings.System.getString(context.getContentResolver(), "debug_app");
        }
        return applicationInfo.packageName.equals(string);
    }

    void setDefaultPrefs(GeckoBundle geckoBundle) {
        EventDispatcher.getInstance().dispatch("GeckoView:SetDefaultPrefs", geckoBundle);
    }

    public static GeckoRuntime create(Context context) {
        ThreadUtils.assertOnUiThread();
        return create(context, new GeckoRuntimeSettings());
    }

    public WebExtensionController getWebExtensionController() {
        return this.mWebExtensionController;
    }

    public ContentBlockingController getContentBlockingController() {
        return this.mContentBlockingController;
    }

    public ProfilerController getProfilerController() {
        return this.mProfilerController;
    }

    public static GeckoRuntime create(Context context, GeckoRuntimeSettings geckoRuntimeSettings) {
        ThreadUtils.assertOnUiThread();
        GeckoRuntime geckoRuntime = new GeckoRuntime();
        geckoRuntime.attachTo(context);
        if (geckoRuntime.init(context, geckoRuntimeSettings)) {
            return geckoRuntime;
        }
        throw new IllegalStateException("Failed to initialize GeckoRuntime");
    }

    public void shutdown() {
        GeckoSystemStateListener.getInstance().shutdown();
        GeckoThread.forceQuit();
    }

    public void setDelegate(Delegate delegate) {
        ThreadUtils.assertOnUiThread();
        this.mDelegate = delegate;
    }

    public Delegate getDelegate() {
        return this.mDelegate;
    }

    public void setAutocompleteStorageDelegate(Autocomplete.StorageDelegate storageDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mAutocompleteStorageProxy.setDelegate(storageDelegate);
    }

    @DeprecationSchedule(m318id = "login-storage", version = 93)
    @Deprecated
    public void setLoginStorageDelegate(Autocomplete.LoginStorageDelegate loginStorageDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mAutocompleteStorageProxy.setDelegate(loginStorageDelegate);
    }

    public Autocomplete.StorageDelegate getAutocompleteStorageDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mAutocompleteStorageProxy.getDelegate();
    }

    @DeprecationSchedule(m318id = "login-storage", version = 93)
    @Deprecated
    public Autocomplete.LoginStorageDelegate getLoginStorageDelegate() {
        ThreadUtils.assertOnUiThread();
        return (Autocomplete.LoginStorageDelegate) this.mAutocompleteStorageProxy.getDelegate();
    }

    public void setServiceWorkerDelegate(ServiceWorkerDelegate serviceWorkerDelegate) {
        this.mServiceWorkerDelegate = serviceWorkerDelegate;
    }

    public void setWebNotificationDelegate(WebNotificationDelegate webNotificationDelegate) {
        this.mNotificationDelegate = webNotificationDelegate;
    }

    @WrapForJNI
    boolean usesDarkTheme() {
        int preferredColorScheme = getSettings().getPreferredColorScheme();
        if (preferredColorScheme != -1) {
            return preferredColorScheme == 1;
        }
        return GeckoSystemStateListener.getInstance().isNightMode();
    }

    @WrapForJNI
    public WebNotificationDelegate getWebNotificationDelegate() {
        return this.mNotificationDelegate;
    }

    @WrapForJNI
    private void notifyOnShow(final WebNotification webNotification) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2226lambda$notifyOnShow$2$orgmozillageckoviewGeckoRuntime(webNotification);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$notifyOnShow$2$org-mozilla-geckoview-GeckoRuntime, reason: not valid java name */
    /* synthetic */ void m2226lambda$notifyOnShow$2$orgmozillageckoviewGeckoRuntime(WebNotification webNotification) {
        WebNotificationDelegate webNotificationDelegate = this.mNotificationDelegate;
        if (webNotificationDelegate != null) {
            webNotificationDelegate.onShowNotification(webNotification);
        }
    }

    @WrapForJNI
    private void notifyOnClose(final WebNotification webNotification) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2225lambda$notifyOnClose$3$orgmozillageckoviewGeckoRuntime(webNotification);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$notifyOnClose$3$org-mozilla-geckoview-GeckoRuntime, reason: not valid java name */
    /* synthetic */ void m2225lambda$notifyOnClose$3$orgmozillageckoviewGeckoRuntime(WebNotification webNotification) {
        WebNotificationDelegate webNotificationDelegate = this.mNotificationDelegate;
        if (webNotificationDelegate != null) {
            webNotificationDelegate.onCloseNotification(webNotification);
        }
    }

    public void setActivityDelegate(ActivityDelegate activityDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mActivityDelegate = activityDelegate;
    }

    public ActivityDelegate getActivityDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mActivityDelegate;
    }

    GeckoResult<Intent> startActivityForResult(final PendingIntent pendingIntent) {
        if (!ThreadUtils.isOnUiThread()) {
            final GeckoResult<Intent> geckoResult = new GeckoResult<>();
            ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m319x5cdc7b14(pendingIntent, geckoResult);
                }
            });
            return geckoResult;
        }
        ActivityDelegate activityDelegate = this.mActivityDelegate;
        if (activityDelegate == null) {
            return GeckoResult.fromException(new IllegalStateException("No delegate attached"));
        }
        GeckoResult<Intent> geckoResultOnStartActivityForResult = activityDelegate.onStartActivityForResult(pendingIntent);
        return geckoResultOnStartActivityForResult == null ? GeckoResult.fromException(new IllegalStateException("No result")) : geckoResultOnStartActivityForResult;
    }

    /* JADX INFO: renamed from: lambda$startActivityForResult$6$org-mozilla-geckoview-GeckoRuntime */
    /* synthetic */ void m319x5cdc7b14(PendingIntent pendingIntent, final GeckoResult geckoResult) {
        GeckoResult<Intent> geckoResultStartActivityForResult = startActivityForResult(pendingIntent);
        if (geckoResultStartActivityForResult != null) {
            geckoResultStartActivityForResult.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda4
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.complete((Intent) obj);
                }
            }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoRuntime$$ExternalSyntheticLambda5
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.completeExceptionally((Throwable) obj);
                }
            });
        } else {
            geckoResult.completeExceptionally(new IllegalStateException("No result"));
        }
    }

    public GeckoRuntimeSettings getSettings() {
        return this.mSettings;
    }

    public void orientationChanged() {
        ThreadUtils.assertOnUiThread();
        GeckoScreenOrientation.getInstance().update();
    }

    public void configurationChanged(Configuration configuration) {
        ThreadUtils.assertOnUiThread();
        GeckoSystemStateListener.getInstance().updateNightMode(configuration.uiMode);
    }

    public void orientationChanged(int i) {
        ThreadUtils.assertOnUiThread();
        GeckoScreenOrientation.getInstance().update(i);
    }

    public StorageController getStorageController() {
        ThreadUtils.assertOnUiThread();
        if (this.mStorageController == null) {
            this.mStorageController = new StorageController();
        }
        return this.mStorageController;
    }

    public WebPushController getWebPushController() {
        ThreadUtils.assertOnUiThread();
        if (this.mPushController == null) {
            this.mPushController = new WebPushController();
        }
        return this.mPushController;
    }

    public void appendAppNotesToCrashReport(String str) {
        String str2 = str + StringUtils.f779LF;
        if (GeckoThread.isStateAtLeast(GeckoThread.State.PROFILE_READY)) {
            GeckoAppShell.nativeAppendAppNotesToCrashReport(str2);
        } else {
            GeckoThread.queueNativeCallUntil(GeckoThread.State.PROFILE_READY, (Class<?>) GeckoAppShell.class, "nativeAppendAppNotesToCrashReport", String.class, str2);
        }
        GeckoAppShell.appendAppNotesToCrashReport(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mSettings, i);
    }

    public void readFromParcel(Parcel parcel) {
        this.mSettings = (GeckoRuntimeSettings) parcel.readParcelable(getClass().getClassLoader());
    }
}
