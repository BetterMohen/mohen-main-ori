package org.mozilla.geckoview;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.collection.SimpleArrayMap;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;
import org.mozilla.gecko.util.IXPCOMEventTarget;
import org.mozilla.gecko.util.ThreadUtils;
import org.mozilla.gecko.util.XPCOMEventTarget;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoResult<T> {
    private static final String LOGTAG = "GeckoResult";
    private CancellationDelegate mCancellationDelegate;
    private boolean mComplete;
    private final Dispatcher mDispatcher;
    private Throwable mError;
    private boolean mIsUncaughtError;
    private SimpleArrayMap<Dispatcher, ArrayList<Runnable>> mListeners;
    private GeckoResult<?> mParent;
    private T mValue;

    public interface Consumer<T> {
        void accept(T t);
    }

    private interface Dispatcher {
        void dispatch(Runnable runnable);
    }

    public interface OnExceptionListener<V> {
        GeckoResult<V> onException(Throwable th) throws Throwable;
    }

    public interface OnExceptionMapper {
        Throwable onException(Throwable th) throws Throwable;
    }

    public interface OnValueListener<T, U> {
        GeckoResult<U> onValue(T t) throws Throwable;
    }

    public interface OnValueMapper<T, U> {
        U onValue(T t) throws Throwable;
    }

    private static class HandlerDispatcher implements Dispatcher {
        Handler mHandler;

        HandlerDispatcher(Handler handler) {
            this.mHandler = handler;
        }

        @Override // org.mozilla.geckoview.GeckoResult.Dispatcher
        public void dispatch(Runnable runnable) {
            this.mHandler.post(runnable);
        }

        public boolean equals(Object obj) {
            if (obj instanceof HandlerDispatcher) {
                return this.mHandler.equals(((HandlerDispatcher) obj).mHandler);
            }
            return false;
        }

        public int hashCode() {
            return this.mHandler.hashCode();
        }
    }

    private static class XPCOMEventTargetDispatcher implements Dispatcher {
        private IXPCOMEventTarget mEventTarget;

        public XPCOMEventTargetDispatcher(IXPCOMEventTarget iXPCOMEventTarget) {
            this.mEventTarget = iXPCOMEventTarget;
        }

        @Override // org.mozilla.geckoview.GeckoResult.Dispatcher
        public void dispatch(Runnable runnable) {
            this.mEventTarget.execute(runnable);
        }
    }

    private static class DirectDispatcher implements Dispatcher {
        static DirectDispatcher sInstance = new DirectDispatcher();

        @Override // org.mozilla.geckoview.GeckoResult.Dispatcher
        public void dispatch(Runnable runnable) {
            runnable.run();
        }

        private DirectDispatcher() {
        }
    }

    public static final class UncaughtException extends RuntimeException {
        public UncaughtException(Throwable th) {
            super(th);
        }
    }

    public interface CancellationDelegate {
        default GeckoResult<Boolean> cancel() {
            return GeckoResult.fromValue(false);
        }
    }

    public static GeckoResult<AllowOrDeny> deny() {
        return fromValue(AllowOrDeny.DENY);
    }

    public static GeckoResult<AllowOrDeny> allow() {
        return fromValue(AllowOrDeny.ALLOW);
    }

    @WrapForJNI
    public GeckoResult() {
        this.mListeners = new SimpleArrayMap<>();
        if (ThreadUtils.isOnUiThread()) {
            this.mDispatcher = new HandlerDispatcher(ThreadUtils.getUiHandler());
            return;
        }
        if (Looper.myLooper() != null) {
            this.mDispatcher = new HandlerDispatcher(new Handler());
        } else if (XPCOMEventTarget.launcherThread().isOnCurrentThread()) {
            this.mDispatcher = new XPCOMEventTargetDispatcher(XPCOMEventTarget.launcherThread());
        } else {
            this.mDispatcher = null;
        }
    }

    public GeckoResult(Handler handler) {
        this.mListeners = new SimpleArrayMap<>();
        this.mDispatcher = new HandlerDispatcher(handler);
    }

    public GeckoResult(GeckoResult<T> geckoResult) {
        this();
        completeFrom(geckoResult);
    }

    @WrapForJNI
    public static <U> GeckoResult<U> fromValue(U u) {
        GeckoResult<U> geckoResult = new GeckoResult<>();
        geckoResult.complete(u);
        return geckoResult;
    }

    @WrapForJNI
    public static <T> GeckoResult<T> fromException(Throwable th) {
        GeckoResult<T> geckoResult = new GeckoResult<>();
        geckoResult.completeExceptionally(th);
        return geckoResult;
    }

    public synchronized int hashCode() {
        int iHashCode;
        Throwable th;
        int i = (MetaDo.META_OFFSETWINDOWORG + (this.mComplete ? 1 : 0)) * 31;
        T t = this.mValue;
        iHashCode = (i + (t != null ? t.hashCode() : 0)) * 31;
        th = this.mError;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    private static boolean objectEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public synchronized boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof GeckoResult)) {
            return false;
        }
        GeckoResult geckoResult = (GeckoResult) obj;
        if (geckoResult.mComplete == this.mComplete && objectEquals(geckoResult.mError, this.mError) && objectEquals(geckoResult.mValue, this.mValue)) {
            z = true;
        }
        return z;
    }

    public <U> GeckoResult<U> then(OnValueListener<T, U> onValueListener) {
        return then(onValueListener, null);
    }

    public <U> GeckoResult<U> map(OnValueMapper<T, U> onValueMapper) {
        return map(onValueMapper, null);
    }

    public <U> GeckoResult<U> map(final OnValueMapper<T, U> onValueMapper, final OnExceptionMapper onExceptionMapper) {
        return then(onValueMapper != null ? new OnValueListener() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda6
            @Override // org.mozilla.geckoview.GeckoResult.OnValueListener
            public final GeckoResult onValue(Object obj) {
                return GeckoResult.fromValue(onValueMapper.onValue(obj));
            }
        } : null, onExceptionMapper != null ? new OnExceptionListener() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda4
            @Override // org.mozilla.geckoview.GeckoResult.OnExceptionListener
            public final GeckoResult onException(Throwable th) {
                return GeckoResult.fromException(onExceptionMapper.onException(th));
            }
        } : null);
    }

    public <U> GeckoResult<U> exceptionally(OnExceptionListener<U> onExceptionListener) {
        return then(null, onExceptionListener);
    }

    public GeckoResult<Void> accept(Consumer<T> consumer) {
        return accept(consumer, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeckoResult<Void> accept(final Consumer<T> consumer, final Consumer<Throwable> consumer2) {
        return then(consumer == null ? null : new OnValueListener() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda5
            @Override // org.mozilla.geckoview.GeckoResult.OnValueListener
            public final GeckoResult onValue(Object obj) {
                return GeckoResult.lambda$accept$2(consumer, obj);
            }
        }, consumer2 != null ? new OnExceptionListener() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda3
            @Override // org.mozilla.geckoview.GeckoResult.OnExceptionListener
            public final GeckoResult onException(Throwable th) {
                return GeckoResult.lambda$accept$3(consumer2, th);
            }
        } : 0);
    }

    static /* synthetic */ GeckoResult lambda$accept$2(Consumer consumer, Object obj) throws Throwable {
        consumer.accept(obj);
        return null;
    }

    static /* synthetic */ GeckoResult lambda$accept$3(Consumer consumer, Throwable th) throws Throwable {
        consumer.accept(th);
        return null;
    }

    GeckoResult<Void> getOrAccept(Consumer<T> consumer) {
        return getOrAccept(consumer, null);
    }

    GeckoResult<Void> getOrAccept(Consumer<T> consumer, Consumer<Throwable> consumer2) {
        if (haveValue() && consumer != null) {
            consumer.accept(this.mValue);
            return fromValue(null);
        }
        if (haveError() && consumer2 != null) {
            consumer2.accept(this.mError);
            return fromValue(null);
        }
        return accept(consumer, consumer2);
    }

    public <U> GeckoResult<U> then(OnValueListener<T, U> onValueListener, OnExceptionListener<U> onExceptionListener) {
        Dispatcher dispatcher = this.mDispatcher;
        if (dispatcher == null) {
            throw new IllegalThreadStateException("Must have a Handler");
        }
        return thenInternal(dispatcher, onValueListener, onExceptionListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <U> GeckoResult<U> thenInternal(Dispatcher dispatcher, final OnValueListener<T, U> onValueListener, final OnExceptionListener<U> onExceptionListener) {
        if (onValueListener == null && onExceptionListener == null) {
            throw new IllegalArgumentException("At least one listener should be non-null");
        }
        final GeckoResult<U> geckoResult = new GeckoResult<>();
        geckoResult.mParent = this;
        thenInternal(dispatcher, new Runnable() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2222lambda$thenInternal$4$orgmozillageckoviewGeckoResult(geckoResult, onValueListener, onExceptionListener);
            }
        });
        return geckoResult;
    }

    /* JADX INFO: renamed from: lambda$thenInternal$4$org-mozilla-geckoview-GeckoResult, reason: not valid java name */
    /* synthetic */ void m2222lambda$thenInternal$4$orgmozillageckoviewGeckoResult(GeckoResult geckoResult, OnValueListener onValueListener, OnExceptionListener onExceptionListener) {
        try {
            if (haveValue()) {
                geckoResult.completeFrom(onValueListener != null ? onValueListener.onValue(this.mValue) : null);
                return;
            }
            if (!haveError()) {
                throw new AssertionError();
            }
            if (onExceptionListener != null) {
                geckoResult.completeFrom(onExceptionListener.onException(this.mError));
            } else {
                geckoResult.mIsUncaughtError = this.mIsUncaughtError;
                geckoResult.completeExceptionally(this.mError);
            }
        } catch (Throwable th) {
            if (!geckoResult.mComplete) {
                geckoResult.mIsUncaughtError = true;
                geckoResult.completeExceptionally(th);
            } else if (th instanceof RuntimeException) {
                throw th;
            }
        }
    }

    private synchronized void thenInternal(Dispatcher dispatcher, Runnable runnable) {
        if (this.mComplete) {
            dispatcher.dispatch(runnable);
        } else {
            if (!this.mListeners.containsKey(dispatcher)) {
                this.mListeners.put(dispatcher, new ArrayList<>(1));
            }
            this.mListeners.get(dispatcher).add(runnable);
        }
    }

    @WrapForJNI
    private void nativeThen(final GeckoCallback geckoCallback, final GeckoCallback geckoCallback2) {
        thenInternal(DirectDispatcher.sInstance, new OnValueListener<T, Void>() { // from class: org.mozilla.geckoview.GeckoResult.1
            @Override // org.mozilla.geckoview.GeckoResult.OnValueListener
            public GeckoResult<Void> onValue(T t) {
                geckoCallback.call(t);
                return null;
            }
        }, new OnExceptionListener<Void>() { // from class: org.mozilla.geckoview.GeckoResult.2
            @Override // org.mozilla.geckoview.GeckoResult.OnExceptionListener
            public GeckoResult<Void> onException(Throwable th) {
                geckoCallback2.call(th);
                return null;
            }
        });
    }

    public Looper getLooper() {
        Dispatcher dispatcher = this.mDispatcher;
        if (dispatcher == null || !(dispatcher instanceof HandlerDispatcher)) {
            return null;
        }
        return ((HandlerDispatcher) dispatcher).mHandler.getLooper();
    }

    public GeckoResult<T> withHandler(Handler handler) {
        GeckoResult<T> geckoResult = new GeckoResult<>(handler);
        geckoResult.completeFrom(this);
        return geckoResult;
    }

    @SafeVarargs
    public static <V> GeckoResult<List<V>> allOf(GeckoResult<V>... geckoResultArr) {
        return allOf(Arrays.asList(geckoResultArr));
    }

    public static <V> GeckoResult<List<V>> allOf(List<GeckoResult<V>> list) {
        if (list == null) {
            return fromValue(null);
        }
        return new AllOfResult(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class AllOfResult<V> extends GeckoResult<List<V>> {
        private final List<V> mAccumulator;
        private final List<GeckoResult<V>> mPending;
        private boolean mFailed = false;
        private int mResultCount = 0;

        public AllOfResult(List<GeckoResult<V>> list) {
            ArrayList arrayList = new ArrayList(Collections.nCopies(list.size(), null));
            this.mAccumulator = arrayList;
            this.mPending = list;
            if (list.size() == 0) {
                complete(arrayList);
                return;
            }
            ListIterator<GeckoResult<V>> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                final int iNextIndex = listIterator.nextIndex();
                listIterator.next().accept(new Consumer() { // from class: org.mozilla.geckoview.GeckoResult$AllOfResult$$ExternalSyntheticLambda1
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        this.f$0.m2224lambda$new$0$orgmozillageckoviewGeckoResult$AllOfResult(iNextIndex, obj);
                    }
                }, new Consumer() { // from class: org.mozilla.geckoview.GeckoResult$AllOfResult$$ExternalSyntheticLambda0
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        this.f$0.onError((Throwable) obj);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
        public void m2224lambda$new$0$orgmozillageckoviewGeckoResult$AllOfResult(V v, int i) {
            if (this.mFailed) {
                return;
            }
            this.mResultCount++;
            this.mAccumulator.set(i, v);
            if (this.mResultCount == this.mPending.size()) {
                complete(this.mAccumulator);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onError(Throwable th) {
            this.mFailed = true;
            completeExceptionally(th);
        }
    }

    private void dispatchLocked() {
        if (!this.mComplete) {
            throw new IllegalStateException("Cannot dispatch unless result is complete");
        }
        if (this.mListeners.isEmpty()) {
            if (this.mIsUncaughtError) {
                throw new UncaughtException(this.mError);
            }
        } else {
            if (this.mDispatcher == null) {
                throw new AssertionError("Shouldn't have listeners with null dispatcher");
            }
            for (int i = 0; i < this.mListeners.size(); i++) {
                Dispatcher dispatcherKeyAt = this.mListeners.keyAt(i);
                final ArrayList<Runnable> arrayListValueAt = this.mListeners.valueAt(i);
                dispatcherKeyAt.dispatch(new Runnable() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        GeckoResult.lambda$dispatchLocked$5(arrayListValueAt);
                    }
                });
            }
            this.mListeners.clear();
        }
    }

    static /* synthetic */ void lambda$dispatchLocked$5(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    private void completeFrom(final GeckoResult<T> geckoResult) {
        if (geckoResult == null) {
            complete(null);
        } else {
            this.mCancellationDelegate = geckoResult.mCancellationDelegate;
            geckoResult.thenInternal(DirectDispatcher.sInstance, new Runnable() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m2221lambda$completeFrom$6$orgmozillageckoviewGeckoResult(geckoResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$completeFrom$6$org-mozilla-geckoview-GeckoResult, reason: not valid java name */
    /* synthetic */ void m2221lambda$completeFrom$6$orgmozillageckoviewGeckoResult(GeckoResult geckoResult) {
        if (geckoResult.haveValue()) {
            complete(geckoResult.mValue);
        } else {
            this.mIsUncaughtError = geckoResult.mIsUncaughtError;
            completeExceptionally(geckoResult.mError);
        }
    }

    public synchronized T poll() throws Throwable {
        if (Looper.myLooper() != null) {
            throw new IllegalThreadStateException("Cannot poll indefinitely from thread with Looper");
        }
        return poll(Long.MAX_VALUE);
    }

    public synchronized T poll(long j) throws Throwable {
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jUptimeMillis2 = j;
        while (true) {
            z = this.mComplete;
            if (z || jUptimeMillis2 <= 0) {
                break;
            }
            try {
                wait(jUptimeMillis2);
            } catch (InterruptedException unused) {
            }
            jUptimeMillis2 = j - (SystemClock.uptimeMillis() - jUptimeMillis);
        }
        if (!z) {
            throw new TimeoutException();
        }
        if (haveError()) {
            throw this.mError;
        }
        return this.mValue;
    }

    @WrapForJNI
    public synchronized void complete(T t) {
        if (this.mComplete) {
            throw new IllegalStateException("result is already complete");
        }
        this.mValue = t;
        this.mComplete = true;
        dispatchLocked();
        notifyAll();
    }

    @WrapForJNI
    public synchronized void completeExceptionally(Throwable th) {
        if (this.mComplete) {
            throw new IllegalStateException("result is already complete");
        }
        if (th == null) {
            throw new IllegalArgumentException("Throwable must not be null");
        }
        this.mError = th;
        this.mComplete = true;
        dispatchLocked();
        notifyAll();
    }

    @WrapForJNI
    private static class GeckoCallback extends JNIObject {
        /* JADX INFO: Access modifiers changed from: private */
        public native void call(Object obj);

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected native void disposeNative();

        private GeckoCallback() {
        }
    }

    private boolean haveValue() {
        return this.mComplete && this.mError == null;
    }

    private boolean haveError() {
        return this.mComplete && this.mError != null;
    }

    public synchronized GeckoResult<Boolean> cancel() {
        if (!haveValue() && !haveError()) {
            CancellationDelegate cancellationDelegate = this.mCancellationDelegate;
            if (cancellationDelegate != null) {
                return cancellationDelegate.cancel().then(new OnValueListener() { // from class: org.mozilla.geckoview.GeckoResult$$ExternalSyntheticLambda7
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueListener
                    public final GeckoResult onValue(Object obj) {
                        return this.f$0.m2220lambda$cancel$7$orgmozillageckoviewGeckoResult((Boolean) obj);
                    }
                });
            }
            GeckoResult<?> geckoResult = this.mParent;
            if (geckoResult != null) {
                return geckoResult.cancel();
            }
            return fromValue(false);
        }
        return fromValue(false);
    }

    /* JADX INFO: renamed from: lambda$cancel$7$org-mozilla-geckoview-GeckoResult, reason: not valid java name */
    /* synthetic */ GeckoResult m2220lambda$cancel$7$orgmozillageckoviewGeckoResult(Boolean bool) throws Throwable {
        if (bool.booleanValue()) {
            try {
                completeExceptionally(new CancellationException());
            } catch (IllegalStateException unused) {
            }
        }
        return fromValue(bool);
    }

    public void setCancellationDelegate(CancellationDelegate cancellationDelegate) {
        this.mCancellationDelegate = cancellationDelegate;
    }
}
