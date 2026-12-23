package org.mozilla.gecko.media;

import android.media.MediaCrypto;
import android.media.MediaDrm;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.UUID;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaDrmProxy {

    @WrapForJNI
    private static final String AAC = "audio/mp4a-latm";

    @WrapForJNI
    private static final String AVC = "video/avc";
    private static final boolean DEBUG = false;

    @WrapForJNI
    private static final String FLAC = "audio/flac";
    private static final String LOGTAG = "GeckoMediaDrmProxy";

    @WrapForJNI
    private static final String OPUS = "audio/opus";

    @WrapForJNI
    private static final String VORBIS = "audio/vorbis";

    @WrapForJNI
    private static final String VP8 = "video/x-vnd.on2.vp8";

    @WrapForJNI
    private static final String VP9 = "video/x-vnd.on2.vp9";
    private static final String WIDEVINE_KEY_SYSTEM = "com.widevine.alpha";
    private static final UUID WIDEVINE_SCHEME_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);
    public static final ArrayList<MediaDrmProxy> sProxyList = new ArrayList<>();
    private boolean mDestroyed;
    private String mDrmStubId;
    private GeckoMediaDrm mImpl;

    public interface Callbacks {
        void onRejectPromise(int i, String str);

        void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr);

        void onSessionClosed(int i, byte[] bArr);

        void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2);

        void onSessionError(byte[] bArr, String str);

        void onSessionMessage(byte[] bArr, int i, byte[] bArr2);

        void onSessionUpdated(int i, byte[] bArr);
    }

    private static boolean isSystemSupported() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @WrapForJNI
    public static boolean isSchemeSupported(String str) {
        if (!isSystemSupported() || !str.equals(WIDEVINE_KEY_SYSTEM)) {
            return false;
        }
        UUID uuid = WIDEVINE_SCHEME_UUID;
        return MediaDrm.isCryptoSchemeSupported(uuid) && MediaCrypto.isCryptoSchemeSupported(uuid);
    }

    @WrapForJNI
    public static boolean IsCryptoSchemeSupported(String str, String str2) {
        if (isSystemSupported() && str.equals(WIDEVINE_KEY_SYSTEM)) {
            return MediaDrm.isCryptoSchemeSupported(WIDEVINE_SCHEME_UUID, str2);
        }
        return false;
    }

    public static class NativeMediaDrmProxyCallbacks extends JNIObject implements Callbacks {
        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onRejectPromise(int i, String str);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionClosed(int i, byte[] bArr);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionError(byte[] bArr, String str);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionMessage(byte[] bArr, int i, byte[] bArr2);

        @Override // org.mozilla.gecko.media.MediaDrmProxy.Callbacks
        @WrapForJNI(dispatchTo = "gecko")
        public native void onSessionUpdated(int i, byte[] bArr);

        @WrapForJNI(calledFrom = "gecko")
        NativeMediaDrmProxyCallbacks() {
        }

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected void disposeNative() {
            throw new UnsupportedOperationException();
        }
    }

    public static class MediaDrmProxyCallbacks implements GeckoMediaDrm.Callbacks {
        private final Callbacks mNativeCallbacks;
        private final MediaDrmProxy mProxy;

        public MediaDrmProxyCallbacks(MediaDrmProxy mediaDrmProxy, Callbacks callbacks) {
            this.mNativeCallbacks = callbacks;
            this.mProxy = mediaDrmProxy;
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionCreated(i, i2, bArr, bArr2);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionUpdated(int i, byte[] bArr) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionUpdated(i, bArr);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionClosed(int i, byte[] bArr) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionClosed(i, bArr);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionMessage(byte[] bArr, int i, byte[] bArr2) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionMessage(bArr, i, bArr2);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionError(byte[] bArr, String str) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionError(bArr, str);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onSessionBatchedKeyChanged(bArr, sessionKeyInfoArr);
        }

        @Override // org.mozilla.gecko.media.GeckoMediaDrm.Callbacks
        public void onRejectPromise(int i, String str) {
            if (this.mProxy.isDestroyed()) {
                return;
            }
            this.mNativeCallbacks.onRejectPromise(i, str);
        }
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    @WrapForJNI(calledFrom = "gecko")
    public static MediaDrmProxy create(String str, Callbacks callbacks) {
        return new MediaDrmProxy(str, callbacks);
    }

    MediaDrmProxy(String str, Callbacks callbacks) {
        try {
            this.mDrmStubId = UUID.randomUUID().toString();
            RemoteMediaDrmBridge remoteMediaDrmBridge = new RemoteMediaDrmBridge(RemoteManager.getInstance().createRemoteMediaDrmBridge(str, this.mDrmStubId));
            this.mImpl = remoteMediaDrmBridge;
            remoteMediaDrmBridge.setCallbacks(new MediaDrmProxyCallbacks(this, callbacks));
            sProxyList.add(this);
        } catch (Exception e) {
            Log.e(LOGTAG, "Constructing MediaDrmProxy ... error", e);
        }
    }

    @WrapForJNI
    private void createSession(int i, int i2, String str, byte[] bArr) {
        this.mImpl.createSession(i, i2, str, bArr);
    }

    @WrapForJNI
    private void updateSession(int i, String str, byte[] bArr) {
        this.mImpl.updateSession(i, str, bArr);
    }

    @WrapForJNI
    private void closeSession(int i, String str) {
        this.mImpl.closeSession(i, str);
    }

    @WrapForJNI(calledFrom = "gecko")
    private String getStubId() {
        return this.mDrmStubId;
    }

    @WrapForJNI
    public boolean setServerCertificate(byte[] bArr) {
        try {
            this.mImpl.setServerCertificate(bArr);
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    @WrapForJNI
    public static MediaCrypto getMediaCrypto(String str) {
        for (MediaDrmProxy mediaDrmProxy : sProxyList) {
            if (mediaDrmProxy.getStubId().equals(str)) {
                return mediaDrmProxy.getMediaCryptoFromBridge();
            }
        }
        return null;
    }

    @WrapForJNI
    private void destroy() {
        if (this.mDestroyed) {
            return;
        }
        this.mDestroyed = true;
        release();
    }

    private void release() {
        sProxyList.remove(this);
        this.mImpl.release();
    }

    private MediaCrypto getMediaCryptoFromBridge() {
        GeckoMediaDrm geckoMediaDrm = this.mImpl;
        if (geckoMediaDrm != null) {
            return geckoMediaDrm.getMediaCrypto();
        }
        return null;
    }
}
