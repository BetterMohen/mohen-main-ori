package org.mozilla.gecko;

import android.graphics.SurfaceTexture;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;

/* JADX INFO: loaded from: classes3.dex */
final class SurfaceTextureListener extends JNIObject implements SurfaceTexture.OnFrameAvailableListener {
    @WrapForJNI(stubName = "OnFrameAvailable")
    private native void nativeOnFrameAvailable();

    @Override // org.mozilla.gecko.mozglue.JNIObject
    @WrapForJNI(dispatchTo = "gecko")
    protected native void disposeNative();

    @WrapForJNI(calledFrom = "gecko")
    private SurfaceTextureListener() {
    }

    protected void finalize() {
        disposeNative();
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        try {
            nativeOnFrameAvailable();
        } catch (NullPointerException unused) {
        }
    }
}
