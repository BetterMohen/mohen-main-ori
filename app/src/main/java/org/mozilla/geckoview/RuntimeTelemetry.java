package org.mozilla.geckoview;

import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;

/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeTelemetry {

    public interface Delegate {
        default void onBooleanScalar(Metric<Boolean> metric) {
        }

        default void onHistogram(Histogram histogram) {
        }

        default void onLongScalar(Metric<Long> metric) {
        }

        default void onStringScalar(Metric<String> metric) {
        }
    }

    protected RuntimeTelemetry() {
    }

    public static class Metric<T> {
        public final String name;
        public final T value;

        Metric(String str, T t) {
            this.name = str;
            this.value = t;
        }

        public String toString() {
            return "name: " + this.name + ", value: " + this.value;
        }

        protected Metric() {
            this.name = null;
            this.value = null;
        }
    }

    public static class Histogram extends Metric<long[]> {
        public final boolean isCategorical;

        Histogram(boolean z, String str, long[] jArr) {
            super(str, jArr);
            this.isCategorical = z;
        }

        protected Histogram() {
            super(null, null);
            this.isCategorical = false;
        }
    }

    static final class Proxy extends JNIObject {
        private final Delegate mDelegate;

        @WrapForJNI(dispatchTo = "gecko")
        private static native void registerDelegateProxy(Proxy proxy);

        public Proxy(Delegate delegate) {
            this.mDelegate = delegate;
        }

        public void attach() {
            if (GeckoThread.isRunning()) {
                registerDelegateProxy(this);
            } else {
                GeckoThread.queueNativeCall((Class<?>) Proxy.class, "registerDelegateProxy", Proxy.class, this);
            }
        }

        public Delegate getDelegate() {
            return this.mDelegate;
        }

        @WrapForJNI(calledFrom = "gecko")
        void dispatchHistogram(boolean z, String str, long[] jArr) {
            Delegate delegate = this.mDelegate;
            if (delegate == null) {
                return;
            }
            delegate.onHistogram(new Histogram(z, str, jArr));
        }

        @WrapForJNI(calledFrom = "gecko")
        void dispatchStringScalar(String str, String str2) {
            Delegate delegate = this.mDelegate;
            if (delegate == null) {
                return;
            }
            delegate.onStringScalar(new Metric<>(str, str2));
        }

        @WrapForJNI(calledFrom = "gecko")
        void dispatchBooleanScalar(String str, boolean z) {
            Delegate delegate = this.mDelegate;
            if (delegate == null) {
                return;
            }
            delegate.onBooleanScalar(new Metric<>(str, Boolean.valueOf(z)));
        }

        @WrapForJNI(calledFrom = "gecko")
        void dispatchLongScalar(String str, long j) {
            Delegate delegate = this.mDelegate;
            if (delegate == null) {
                return;
            }
            delegate.onLongScalar(new Metric<>(str, Long.valueOf(j)));
        }

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected void disposeNative() {
            throw new UnsupportedOperationException();
        }
    }
}
