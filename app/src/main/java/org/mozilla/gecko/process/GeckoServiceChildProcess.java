package org.mozilla.gecko.process;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.IGeckoEditableChild;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoServiceChildProcess extends Service {
    private static final String LOGTAG = "ServiceChildProcess";
    private static final long LOW_MEMORY_ONGOING_RESET_TIME_MS = 10000;
    private static boolean sCreateCalled;
    private static String sOwnerProcessId;
    private static IProcessManager sProcessManager;
    private long mLastLowMemoryNotificationTime = 0;
    private final Binder mBinder = new IChildProcess.Stub() { // from class: org.mozilla.gecko.process.GeckoServiceChildProcess.1
        @Override // org.mozilla.gecko.process.IChildProcess
        public int getPid() {
            return Process.myPid();
        }

        @Override // org.mozilla.gecko.process.IChildProcess
        public int start(IProcessManager iProcessManager, String str, final String[] strArr, final Bundle bundle, final int i, final String str2, final String str3, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, ParcelFileDescriptor parcelFileDescriptor3, ParcelFileDescriptor parcelFileDescriptor4, ParcelFileDescriptor parcelFileDescriptor5) {
            synchronized (GeckoServiceChildProcess.class) {
                if (GeckoServiceChildProcess.sOwnerProcessId == null || GeckoServiceChildProcess.sOwnerProcessId.equals(str)) {
                    if (GeckoServiceChildProcess.sProcessManager == null) {
                        IProcessManager unused = GeckoServiceChildProcess.sProcessManager = iProcessManager;
                        String unused2 = GeckoServiceChildProcess.sOwnerProcessId = str;
                        final int iDetachFd = parcelFileDescriptor != null ? parcelFileDescriptor.detachFd() : -1;
                        final int iDetachFd2 = parcelFileDescriptor2 != null ? parcelFileDescriptor2.detachFd() : -1;
                        final int iDetachFd3 = parcelFileDescriptor3.detachFd();
                        final int iDetachFd4 = parcelFileDescriptor4 != null ? parcelFileDescriptor4.detachFd() : -1;
                        final int iDetachFd5 = parcelFileDescriptor5 != null ? parcelFileDescriptor5.detachFd() : -1;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoServiceChildProcess.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                String str4 = str3;
                                if (str4 != null) {
                                    try {
                                        Class<?> cls = Class.forName(str4);
                                        GeckoAppShell.setCrashHandlerService(cls);
                                        GeckoAppShell.ensureCrashHandling(cls);
                                    } catch (ClassNotFoundException unused3) {
                                        Log.w(GeckoServiceChildProcess.LOGTAG, "Couldn't find crash handler service " + str3);
                                    }
                                }
                                GeckoThread.InitInfo initInfo = new GeckoThread.InitInfo();
                                initInfo.args = strArr;
                                initInfo.extras = bundle;
                                initInfo.flags = i;
                                initInfo.prefsFd = iDetachFd;
                                initInfo.prefMapFd = iDetachFd2;
                                initInfo.ipcFd = iDetachFd3;
                                initInfo.crashFd = iDetachFd4;
                                initInfo.crashAnnotationFd = iDetachFd5;
                                initInfo.userSerialNumber = str2;
                                if (GeckoThread.init(initInfo)) {
                                    GeckoThread.launch();
                                }
                            }
                        });
                        return 0;
                    }
                    Log.e(GeckoServiceChildProcess.LOGTAG, "Child process already started");
                    return 1;
                }
                Log.w(GeckoServiceChildProcess.LOGTAG, "This process belongs to a different GeckoRuntime owner: " + GeckoServiceChildProcess.sOwnerProcessId + " process: " + str);
                return 2;
            }
        }

        @Override // org.mozilla.gecko.process.IChildProcess
        public void crash() {
            GeckoThread.crash();
        }
    };

    @WrapForJNI(calledFrom = "gecko")
    private static void getEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2) {
        try {
            sProcessManager.getEditableParent(iGeckoEditableChild, j, j2);
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Cannot get editable", e);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.i(LOGTAG, "onCreate");
        if (sCreateCalled) {
            throw new RuntimeException("Cannot reuse process.");
        }
        sCreateCalled = true;
        GeckoAppShell.setApplicationContext(getApplicationContext());
        GeckoThread.launch();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.i(LOGTAG, "Destroying GeckoServiceChildProcess");
        System.exit(0);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        stopSelf();
        return this.mBinder;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        String str;
        Log.i(LOGTAG, "onTrimMemory(" + i + LatexConstant.Parenthesis_Right);
        super.onTrimMemory(i);
        if (i < 40) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i >= 80 || jCurrentTimeMillis - this.mLastLowMemoryNotificationTime >= LOW_MEMORY_ONGOING_RESET_TIME_MS) {
            this.mLastLowMemoryNotificationTime = jCurrentTimeMillis;
            str = "low-memory";
        } else {
            str = "low-memory-ongoing";
        }
        GeckoAppShell.notifyObservers("memory-pressure", str);
    }
}
