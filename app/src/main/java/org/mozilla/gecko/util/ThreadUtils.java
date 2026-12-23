package org.mozilla.gecko.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class ThreadUtils {
    private static final String LOGTAG = "ThreadUtils";
    public static Handler sGeckoHandler;
    public static volatile Thread sGeckoThread;
    private static final Thread sUiThread = Looper.getMainLooper().getThread();
    private static final Handler sUiHandler = new Handler(Looper.getMainLooper());

    public enum AssertBehavior {
        NONE,
        THROW
    }

    public static Thread getUiThread() {
        return sUiThread;
    }

    public static Handler getUiHandler() {
        return sUiHandler;
    }

    public static void runOnUiThread(Runnable runnable) {
        if (isOnUiThread()) {
            runnable.run();
        } else {
            postToUiThread(runnable);
        }
    }

    public static void postToUiThread(Runnable runnable) {
        sUiHandler.post(runnable);
    }

    public static Handler getBackgroundHandler() {
        return GeckoBackgroundThread.getHandler();
    }

    public static void postToBackgroundThread(Runnable runnable) {
        GeckoBackgroundThread.post(runnable);
    }

    public static void assertOnUiThread(AssertBehavior assertBehavior) {
        assertOnThread(getUiThread(), assertBehavior);
    }

    public static void assertOnUiThread() {
        assertOnThread(getUiThread(), AssertBehavior.THROW);
    }

    public static void assertOnGeckoThread() {
        assertOnThread(sGeckoThread, AssertBehavior.THROW);
    }

    public static void assertOnThread(Thread thread, AssertBehavior assertBehavior) {
        assertOnThreadComparison(thread, assertBehavior, true);
    }

    private static void assertOnThreadComparison(Thread thread, AssertBehavior assertBehavior, boolean z) {
        String str;
        Thread threadCurrentThread = Thread.currentThread();
        long id = threadCurrentThread.getId();
        long id2 = thread.getId();
        if ((id == id2) == z) {
            return;
        }
        if (z) {
            str = "Expected thread " + id2 + " (\"" + thread.getName() + "\"), but running on thread " + id + " (\"" + threadCurrentThread.getName() + "\")";
        } else {
            str = "Expected anything but " + id2 + " (\"" + thread.getName() + "\"), but running there.";
        }
        IllegalThreadStateException illegalThreadStateException = new IllegalThreadStateException(str);
        if (C23641.$SwitchMap$org$mozilla$gecko$util$ThreadUtils$AssertBehavior[assertBehavior.ordinal()] == 1) {
            throw illegalThreadStateException;
        }
        Log.e(LOGTAG, "Method called on wrong thread!", illegalThreadStateException);
    }

    /* JADX INFO: renamed from: org.mozilla.gecko.util.ThreadUtils$1 */
    static /* synthetic */ class C23641 {
        static final /* synthetic */ int[] $SwitchMap$org$mozilla$gecko$util$ThreadUtils$AssertBehavior;

        static {
            int[] iArr = new int[AssertBehavior.values().length];
            $SwitchMap$org$mozilla$gecko$util$ThreadUtils$AssertBehavior = iArr;
            try {
                iArr[AssertBehavior.THROW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static boolean isOnUiThread() {
        return isOnThread(getUiThread());
    }

    public static boolean isOnThread(Thread thread) {
        return Thread.currentThread().getId() == thread.getId();
    }
}
