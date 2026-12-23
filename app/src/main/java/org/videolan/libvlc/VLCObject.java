package org.videolan.libvlc;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import org.videolan.libvlc.VLCEvent;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VLCObject<T extends VLCEvent> {
    private VLCEvent.Listener<T> mEventListener;
    private Handler mHandler;
    private long mInstance;
    final LibVLC mLibVLC;
    private int mNativeRefCount;

    private native void nativeDetachEvents();

    protected abstract T onEventNative(int i, long j, long j2, float f);

    protected abstract void onReleaseNative();

    protected VLCObject(LibVLC libVLC) {
        this.mEventListener = null;
        this.mHandler = null;
        this.mNativeRefCount = 1;
        this.mInstance = 0L;
        this.mLibVLC = libVLC;
    }

    protected VLCObject(VLCObject vLCObject) {
        this.mEventListener = null;
        this.mHandler = null;
        this.mNativeRefCount = 1;
        this.mInstance = 0L;
        this.mLibVLC = vLCObject.mLibVLC;
    }

    protected VLCObject() {
        this.mEventListener = null;
        this.mHandler = null;
        this.mNativeRefCount = 1;
        this.mInstance = 0L;
        this.mLibVLC = null;
    }

    public synchronized boolean isReleased() {
        return this.mNativeRefCount == 0;
    }

    public final synchronized boolean retain() {
        int i = this.mNativeRefCount;
        if (i <= 0) {
            return false;
        }
        this.mNativeRefCount = i + 1;
        return true;
    }

    public final void release() {
        int i;
        synchronized (this) {
            int i2 = this.mNativeRefCount;
            if (i2 == 0) {
                return;
            }
            if (i2 > 0) {
                i = i2 - 1;
                this.mNativeRefCount = i;
            } else {
                i = -1;
            }
            if (i == 0) {
                setEventListener(null);
            }
            if (i == 0) {
                nativeDetachEvents();
                synchronized (this) {
                    onReleaseNative();
                }
            }
        }
    }

    protected synchronized void setEventListener(VLCEvent.Listener<T> listener) {
        setEventListener(listener, null);
    }

    protected synchronized void setEventListener(VLCEvent.Listener<T> listener, Handler handler) {
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        this.mEventListener = listener;
        if (listener == null) {
            this.mHandler = null;
        } else if (this.mHandler == null) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            this.mHandler = handler;
        }
    }

    private synchronized void dispatchEventFromNative(int i, long j, long j2, float f) {
        Handler handler;
        if (isReleased()) {
            return;
        }
        VLCEvent vLCEventOnEventNative = onEventNative(i, j, j2, f);
        if (vLCEventOnEventNative != null && this.mEventListener != null && (handler = this.mHandler) != null) {
            handler.post(new Runnable(this.mEventListener, vLCEventOnEventNative) { // from class: org.videolan.libvlc.VLCObject.1EventRunnable
                private final T event;
                private final VLCEvent.Listener<T> listener;

                {
                    this.listener = listener;
                    this.event = vLCEventOnEventNative;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.listener.onEvent(this.event);
                }
            });
        }
    }

    private Object getWeakReference() {
        return new WeakReference(this);
    }

    private static void dispatchEventFromWeakNative(Object obj, int i, long j, long j2, float f) {
        VLCObject vLCObject = (VLCObject) ((WeakReference) obj).get();
        if (vLCObject != null) {
            vLCObject.dispatchEventFromNative(i, j, j2, f);
        }
    }
}
