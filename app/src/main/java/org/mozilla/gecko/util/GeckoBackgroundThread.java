package org.mozilla.gecko.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
final class GeckoBackgroundThread extends Thread {
    private static final String LOOPER_NAME = "GeckoBackgroundThread";
    private static Handler handler;
    private static Thread thread;
    private Runnable mInitialRunnable;

    private GeckoBackgroundThread(Runnable runnable) {
        this.mInitialRunnable = runnable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName(LOOPER_NAME);
        Looper.prepare();
        synchronized (GeckoBackgroundThread.class) {
            handler = new Handler();
            GeckoBackgroundThread.class.notifyAll();
        }
        Runnable runnable = this.mInitialRunnable;
        if (runnable != null) {
            runnable.run();
            this.mInitialRunnable = null;
        }
        Looper.loop();
    }

    private static void startThread(Runnable runnable) {
        GeckoBackgroundThread geckoBackgroundThread = new GeckoBackgroundThread(runnable);
        thread = geckoBackgroundThread;
        geckoBackgroundThread.setDaemon(true);
        thread.start();
    }

    static synchronized Handler getHandler() {
        Handler handler2;
        if (thread == null) {
            startThread(null);
        }
        while (true) {
            handler2 = handler;
            if (handler2 == null) {
                try {
                    GeckoBackgroundThread.class.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        return handler2;
    }

    static synchronized void post(Runnable runnable) {
        if (thread == null) {
            startThread(runnable);
        } else {
            getHandler().post(runnable);
        }
    }
}
