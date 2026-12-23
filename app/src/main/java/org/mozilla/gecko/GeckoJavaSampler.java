package org.mozilla.gecko;

import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Queue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoJavaSampler {
    private static final String LOGTAG = "GeckoJavaSampler";
    private static final MarkerStorage sMarkerStorage = new MarkerStorage();
    private static ScheduledFuture<?> sSamplingFuture;
    private static SamplingRunnable sSamplingRunnable;
    private static ScheduledExecutorService sSamplingScheduler;

    /* JADX INFO: Access modifiers changed from: private */
    @WrapForJNI
    public static native double getProfilerTime();

    public static boolean isProfilerActive() {
        return (sSamplingRunnable == null || sSamplingFuture == null) ? false : true;
    }

    public static Double tryToGetProfilerTime() {
        if (isProfilerActive() && GeckoThread.isStateAtLeast(GeckoThread.State.JNI_READY)) {
            return Double.valueOf(getProfilerTime());
        }
        return null;
    }

    private static class Sample {
        public Frame[] mFrames;
        public long mJavaTime;
        public double mTime;

        public Sample(StackTraceElement[] stackTraceElementArr) {
            this.mFrames = new Frame[stackTraceElementArr.length];
            if (GeckoThread.isStateAtLeast(GeckoThread.State.JNI_READY)) {
                this.mTime = GeckoJavaSampler.getProfilerTime();
            }
            if (this.mTime == 0.0d) {
                this.mJavaTime = SystemClock.elapsedRealtime();
            }
            for (int i = 0; i < stackTraceElementArr.length; i++) {
                this.mFrames[(stackTraceElementArr.length - 1) - i] = new Frame();
                this.mFrames[(stackTraceElementArr.length - 1) - i].methodName = stackTraceElementArr[i].getMethodName();
                this.mFrames[(stackTraceElementArr.length - 1) - i].className = stackTraceElementArr[i].getClassName();
            }
        }
    }

    private static class Frame {
        public String className;
        public String methodName;

        private Frame() {
        }
    }

    private static class Marker extends JNIObject {
        private long mEndJavaTime;
        private double mEndTime;
        private long mJavaTime;
        private String mMarkerName;
        private String mText;
        private double mTime;

        @Override // org.mozilla.gecko.mozglue.JNIObject
        @WrapForJNI
        protected native void disposeNative();

        public Marker(String str, Double d, Double d2, String str2) {
            this.mMarkerName = str;
            this.mText = str2;
            if (d == null) {
                if (d2 != null) {
                    this.mTime = d2.doubleValue();
                    return;
                }
                if (GeckoThread.isStateAtLeast(GeckoThread.State.JNI_READY)) {
                    this.mTime = GeckoJavaSampler.getProfilerTime();
                }
                if (this.mTime == 0.0d) {
                    this.mJavaTime = SystemClock.elapsedRealtime();
                    return;
                }
                return;
            }
            this.mTime = d.doubleValue();
            if (d2 != null) {
                this.mEndTime = d2.doubleValue();
                return;
            }
            if (GeckoThread.isStateAtLeast(GeckoThread.State.JNI_READY)) {
                this.mEndTime = GeckoJavaSampler.getProfilerTime();
            }
            if (this.mEndTime == 0.0d) {
                this.mEndJavaTime = SystemClock.elapsedRealtime();
            }
        }

        @WrapForJNI
        public double getStartTime() {
            long j = this.mJavaTime;
            if (j != 0) {
                return (j - SystemClock.elapsedRealtime()) + GeckoJavaSampler.getProfilerTime();
            }
            return this.mTime;
        }

        @WrapForJNI
        public double getEndTime() {
            long j = this.mEndJavaTime;
            if (j != 0) {
                return (j - SystemClock.elapsedRealtime()) + GeckoJavaSampler.getProfilerTime();
            }
            return this.mEndTime;
        }

        @WrapForJNI
        public String getMarkerName() {
            return this.mMarkerName;
        }

        @WrapForJNI
        public String getMarkerText() {
            return this.mText;
        }
    }

    public static void addMarker(String str, Double d, Double d2, String str2) {
        sMarkerStorage.addMarker(str, d, d2, str2);
    }

    private static class SamplingRunnable implements Runnable {
        public final int mInterval;
        private Thread mMainThread;
        private final int mSampleCount;
        private Sample[] mSamples;
        private boolean mBufferOverflowed = false;
        private int mSamplePos = 0;

        public SamplingRunnable(int i, int i2) {
            this.mInterval = Math.max(1, i);
            this.mSampleCount = i2;
            this.mSamples = new Sample[i2];
            Thread thread = Looper.getMainLooper().getThread();
            this.mMainThread = thread;
            if (thread == null) {
                Log.e(GeckoJavaSampler.LOGTAG, "Main thread not found");
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (GeckoJavaSampler.class) {
                Thread thread = this.mMainThread;
                if (thread == null) {
                    return;
                }
                this.mSamples[this.mSamplePos] = new Sample(thread.getStackTrace());
                int i = this.mSamplePos + 1;
                this.mSamplePos = i;
                if (i == this.mSampleCount) {
                    this.mSamplePos = 0;
                    this.mBufferOverflowed = true;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Sample getSample(int i) {
            int i2 = this.mSampleCount;
            if (i >= i2) {
                return null;
            }
            if (this.mBufferOverflowed) {
                i = (i + this.mSamplePos) % i2;
            }
            return this.mSamples[i];
        }
    }

    private static synchronized Sample getSample(int i) {
        return sSamplingRunnable.getSample(i);
    }

    @WrapForJNI
    public static Marker pollNextMarker() {
        return sMarkerStorage.pollNextMarker();
    }

    @WrapForJNI
    public static synchronized double getSampleTime(int i) {
        Sample sample = getSample(i);
        if (sample == null) {
            return 0.0d;
        }
        if (sample.mJavaTime != 0) {
            return (sample.mJavaTime - SystemClock.elapsedRealtime()) + getProfilerTime();
        }
        return sample.mTime;
    }

    @WrapForJNI
    public static synchronized String getFrameName(int i, int i2) {
        Sample sample = getSample(i);
        if (sample == null || i2 >= sample.mFrames.length) {
            return null;
        }
        Frame frame = sample.mFrames[i2];
        if (frame == null) {
            return null;
        }
        return frame.className + LatexConstant.DECIMAL_POINT + frame.methodName + "()";
    }

    private static class MarkerStorage {
        private volatile Queue<Marker> mMarkers;

        MarkerStorage() {
        }

        public synchronized void start(int i) {
            if (this.mMarkers != null) {
                return;
            }
            this.mMarkers = new LinkedBlockingQueue(i);
        }

        public synchronized void stop() {
            if (this.mMarkers == null) {
                return;
            }
            this.mMarkers = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addMarker(String str, Double d, Double d2, String str2) {
            Queue<Marker> queue = this.mMarkers;
            if (queue == null) {
                return;
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AssertionError("Currently only main thread is supported for markers.");
            }
            Marker marker = new Marker(str, d, d2, str2);
            for (boolean zOffer = queue.offer(marker); !zOffer; zOffer = queue.offer(marker)) {
                queue.poll();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Marker pollNextMarker() {
            Queue<Marker> queue = this.mMarkers;
            if (queue == null) {
                return null;
            }
            return queue.poll();
        }
    }

    @WrapForJNI
    public static void start(int i, int i2) {
        synchronized (GeckoJavaSampler.class) {
            if (sSamplingRunnable != null) {
                return;
            }
            ScheduledFuture<?> scheduledFuture = sSamplingFuture;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                int iMin = Math.min(i2, 120000);
                sSamplingRunnable = new SamplingRunnable(i, iMin);
                sMarkerStorage.start(iMin);
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                sSamplingScheduler = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                SamplingRunnable samplingRunnable = sSamplingRunnable;
                sSamplingFuture = scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(samplingRunnable, 0L, samplingRunnable.mInterval, TimeUnit.MILLISECONDS);
            }
        }
    }

    @WrapForJNI
    public static void pauseSampling() {
        synchronized (GeckoJavaSampler.class) {
            sSamplingFuture.cancel(false);
            sSamplingFuture = null;
        }
    }

    @WrapForJNI
    public static void unpauseSampling() {
        synchronized (GeckoJavaSampler.class) {
            if (sSamplingFuture != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorService = sSamplingScheduler;
            SamplingRunnable samplingRunnable = sSamplingRunnable;
            sSamplingFuture = scheduledExecutorService.scheduleAtFixedRate(samplingRunnable, 0L, samplingRunnable.mInterval, TimeUnit.MILLISECONDS);
        }
    }

    @WrapForJNI
    public static void stop() {
        synchronized (GeckoJavaSampler.class) {
            if (sSamplingRunnable == null) {
                return;
            }
            try {
                sSamplingScheduler.shutdown();
                sSamplingScheduler.awaitTermination(1000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Log.e(LOGTAG, "Sampling scheduler isn't terminated. Last sampling data might be broken.");
                sSamplingScheduler.shutdownNow();
            }
            sSamplingScheduler = null;
            sSamplingRunnable = null;
            sSamplingFuture = null;
            sMarkerStorage.stop();
        }
    }

    @WrapForJNI
    public static String getDeviceInformation() {
        return Build.BRAND + " " + Build.MODEL;
    }
}
