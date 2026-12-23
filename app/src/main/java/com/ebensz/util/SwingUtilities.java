package com.ebensz.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class SwingUtilities {
    private static final ThreadLocal<UiHandler> sThreadLocal = new ThreadLocal<>();

    public static boolean isEventDispatchThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void invokeLater(Runnable runnable) {
        getUiHandler().post(runnable);
    }

    public static void invokeAndWait(Runnable runnable) throws InterruptedException {
        if (isEventDispatchThread()) {
            runnable.run();
            return;
        }
        UiHandler uiHandler = getUiHandler();
        synchronized (uiHandler.lockObject) {
            uiHandler.postAtTime(runnable, uiHandler.lockObject, SystemClock.uptimeMillis());
            uiHandler.lockObject.wait();
        }
    }

    private static UiHandler getUiHandler() {
        ThreadLocal<UiHandler> threadLocal = sThreadLocal;
        UiHandler uiHandler = threadLocal.get();
        if (uiHandler != null) {
            return uiHandler;
        }
        UiHandler uiHandler2 = new UiHandler(Looper.getMainLooper());
        threadLocal.set(uiHandler2);
        return uiHandler2;
    }

    private static class UiHandler extends Handler {
        Object lockObject;

        public UiHandler(Looper looper) {
            super(looper);
            this.lockObject = new Object();
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            Object obj = message.obj;
            Object obj2 = this.lockObject;
            if (obj == obj2) {
                synchronized (obj2) {
                    super.dispatchMessage(message);
                    this.lockObject.notify();
                }
                return;
            }
            super.dispatchMessage(message);
        }
    }
}
