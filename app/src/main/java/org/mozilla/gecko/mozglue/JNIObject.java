package org.mozilla.gecko.mozglue;

/* JADX INFO: loaded from: classes3.dex */
public abstract class JNIObject {
    private volatile long mHandle;

    protected abstract void disposeNative();
}
