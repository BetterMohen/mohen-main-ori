package org.mozilla.gecko.util;

import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;
import org.mozilla.geckoview.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
@WrapForJNI
public final class XPCOMEventTarget extends JNIObject implements IXPCOMEventTarget {
    private static IXPCOMEventTarget mLauncherThread;
    private static IXPCOMEventTarget mMainThread;

    private native void dispatchNative(JNIRunnable jNIRunnable);

    private static native void resolveAndDispatchNative(String str, Runnable runnable);

    @Override // org.mozilla.gecko.mozglue.JNIObject
    protected native void disposeNative();

    @Override // org.mozilla.gecko.util.IXPCOMEventTarget
    public native boolean isOnCurrentThread();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        dispatchNative(new JNIRunnable(runnable));
    }

    public static synchronized IXPCOMEventTarget mainThread() {
        if (mMainThread == null) {
            mMainThread = new AsyncProxy("main");
        }
        return mMainThread;
    }

    public static synchronized IXPCOMEventTarget launcherThread() {
        if (mLauncherThread == null) {
            mLauncherThread = new AsyncProxy("launcher");
        }
        return mLauncherThread;
    }

    public static void runOnLauncherThread(Runnable runnable) {
        IXPCOMEventTarget iXPCOMEventTargetLauncherThread = launcherThread();
        if (iXPCOMEventTargetLauncherThread.isOnCurrentThread()) {
            runnable.run();
        } else {
            iXPCOMEventTargetLauncherThread.execute(runnable);
        }
    }

    public static void assertOnLauncherThread() {
        if (BuildConfig.DEBUG && !launcherThread().isOnCurrentThread()) {
            throw new AssertionError("Expected to be running on XPCOM launcher thread");
        }
    }

    public static void assertNotOnLauncherThread() {
        if (BuildConfig.DEBUG && launcherThread().isOnCurrentThread()) {
            throw new AssertionError("Expected to not be running on XPCOM launcher thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized IXPCOMEventTarget getTarget(String str) {
        if (str.equals("launcher")) {
            return mLauncherThread;
        }
        if (str.equals("main")) {
            return mMainThread;
        }
        throw new RuntimeException("Attempt to assign to unknown thread named " + str);
    }

    @WrapForJNI
    private static synchronized void setTarget(final String str, XPCOMEventTarget xPCOMEventTarget) {
        if (str.equals("main")) {
            mMainThread = xPCOMEventTarget;
        } else if (str.equals("launcher")) {
            mLauncherThread = xPCOMEventTarget;
        } else {
            throw new RuntimeException("Attempt to assign to unknown thread named " + str);
        }
        if (mMainThread != xPCOMEventTarget) {
            xPCOMEventTarget.execute(new Runnable() { // from class: org.mozilla.gecko.util.XPCOMEventTarget$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Thread.currentThread().setName(str);
                }
            });
        }
    }

    @WrapForJNI
    private static synchronized void resolveAndDispatch(String str, Runnable runnable) {
        getTarget(str).execute(runnable);
    }

    @WrapForJNI
    private static final class JNIRunnable {
        private Runnable mInner;

        JNIRunnable(Runnable runnable) {
            this.mInner = runnable;
        }

        @WrapForJNI
        void run() {
            this.mInner.run();
        }
    }

    private static final class AsyncProxy implements IXPCOMEventTarget {
        private String mTargetName;

        public AsyncProxy(String str) {
            this.mTargetName = str;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            IXPCOMEventTarget target = XPCOMEventTarget.getTarget(this.mTargetName);
            if (target != null && (target instanceof XPCOMEventTarget)) {
                target.execute(runnable);
            } else {
                GeckoThread.queueNativeCallUntil(GeckoThread.State.JNI_READY, (Class<?>) XPCOMEventTarget.class, "resolveAndDispatchNative", String.class, this.mTargetName, Runnable.class, runnable);
            }
        }

        @Override // org.mozilla.gecko.util.IXPCOMEventTarget
        public boolean isOnCurrentThread() {
            IXPCOMEventTarget target = XPCOMEventTarget.getTarget(this.mTargetName);
            if (target == null || !(target instanceof XPCOMEventTarget)) {
                return false;
            }
            return target.isOnCurrentThread();
        }
    }
}
