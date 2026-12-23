package org.mozilla.gecko;

import android.os.SystemClock;
import android.util.Log;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public class TelemetryUtils {
    private static final String LOGTAG = "TelemetryUtils";

    @WrapForJNI(dispatchTo = "gecko", stubName = "AddHistogram")
    private static native void nativeAddHistogram(String str, int i);

    public static long uptime() {
        return SystemClock.uptimeMillis();
    }

    public static long realtime() {
        return SystemClock.elapsedRealtime();
    }

    public static void addToHistogram(String str, int i) {
        if (GeckoThread.isRunning()) {
            nativeAddHistogram(str, i);
        } else {
            GeckoThread.queueNativeCall((Class<?>) TelemetryUtils.class, "nativeAddHistogram", String.class, str, Integer.valueOf(i));
        }
    }

    public static abstract class Timer {
        private volatile boolean mHasFinished;
        private final String mName;
        private volatile long mElapsed = -1;
        private final long mStartTime = now();

        protected abstract long now();

        public Timer(String str) {
            this.mName = str;
        }

        public void cancel() {
            this.mHasFinished = true;
        }

        public long getElapsed() {
            return this.mElapsed;
        }

        public void stop() {
            if (this.mHasFinished) {
                return;
            }
            this.mHasFinished = true;
            long jNow = now() - this.mStartTime;
            if (jNow < 0) {
                Log.e(TelemetryUtils.LOGTAG, "Current time less than start time -- clock shenanigans?");
                return;
            }
            this.mElapsed = jNow;
            if (jNow > 2147483647L) {
                Log.e(TelemetryUtils.LOGTAG, "Duration of " + jNow + "ms is too great to add to histogram.");
            } else {
                TelemetryUtils.addToHistogram(this.mName, (int) jNow);
            }
        }
    }

    public static class UptimeTimer extends Timer {
        public UptimeTimer(String str) {
            super(str);
        }

        @Override // org.mozilla.gecko.TelemetryUtils.Timer
        protected long now() {
            return TelemetryUtils.uptime();
        }
    }
}
