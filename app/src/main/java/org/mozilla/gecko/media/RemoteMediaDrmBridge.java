package org.mozilla.gecko.media;

import android.media.MediaCrypto;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class RemoteMediaDrmBridge implements GeckoMediaDrm {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "RemoteMediaDrmBridge";
    private CallbacksForwarder mCallbacksFwd;
    private IMediaDrmBridge mRemote;

    static void assertTrue(boolean z) {
    }

    private static class CallbacksForwarder extends IMediaDrmBridgeCallbacks.Stub {
        private final GeckoMediaDrm.Callbacks mProxyCallbacks;

        CallbacksForwarder(GeckoMediaDrm.Callbacks callbacks) {
            RemoteMediaDrmBridge.assertTrue(callbacks != null);
            this.mProxyCallbacks = callbacks;
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2) {
            this.mProxyCallbacks.onSessionCreated(i, i2, bArr, bArr2);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionUpdated(int i, byte[] bArr) {
            this.mProxyCallbacks.onSessionUpdated(i, bArr);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionClosed(int i, byte[] bArr) {
            this.mProxyCallbacks.onSessionClosed(i, bArr);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionMessage(byte[] bArr, int i, byte[] bArr2) {
            this.mProxyCallbacks.onSessionMessage(bArr, i, bArr2);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionError(byte[] bArr, String str) {
            this.mProxyCallbacks.onSessionError(bArr, str);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr) {
            this.mProxyCallbacks.onSessionBatchedKeyChanged(bArr, sessionKeyInfoArr);
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onRejectPromise(int i, String str) {
            this.mProxyCallbacks.onRejectPromise(i, str);
        }
    }

    public RemoteMediaDrmBridge(IMediaDrmBridge iMediaDrmBridge) {
        assertTrue(iMediaDrmBridge != null);
        this.mRemote = iMediaDrmBridge;
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void setCallbacks(GeckoMediaDrm.Callbacks callbacks) {
        boolean z = true;
        assertTrue(callbacks != null);
        if (this.mRemote == null) {
            z = false;
        }
        assertTrue(z);
        CallbacksForwarder callbacksForwarder = new CallbacksForwarder(callbacks);
        this.mCallbacksFwd = callbacksForwarder;
        try {
            this.mRemote.setCallbacks(callbacksForwarder);
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception during setCallbacks", e);
        }
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void createSession(int i, int i2, String str, byte[] bArr) {
        try {
            this.mRemote.createSession(i, i2, str, bArr);
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception while creating remote session.", e);
            this.mCallbacksFwd.onRejectPromise(i2, "Failed to create session.");
        }
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void updateSession(int i, String str, byte[] bArr) {
        try {
            this.mRemote.updateSession(i, str, bArr);
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception while updating remote session.", e);
            this.mCallbacksFwd.onRejectPromise(i, "Failed to update session.");
        }
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void closeSession(int i, String str) {
        try {
            this.mRemote.closeSession(i, str);
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception while closing remote session.", e);
            this.mCallbacksFwd.onRejectPromise(i, "Failed to close session.");
        }
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void release() {
        try {
            this.mRemote.release();
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception while releasing RemoteDrmBridge.", e);
        }
        RemoteManager.getInstance().onRemoteMediaDrmBridgeReleased(this.mRemote);
        this.mRemote = null;
        this.mCallbacksFwd = null;
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized MediaCrypto getMediaCrypto() {
        assertTrue(false);
        return null;
    }

    @Override // org.mozilla.gecko.media.GeckoMediaDrm
    public synchronized void setServerCertificate(byte[] bArr) {
        try {
            this.mRemote.setServerCertificate(bArr);
        } catch (Exception e) {
            Log.e(LOGTAG, "Got exception while setting server certificate.", e);
            throw new RuntimeException(e);
        }
    }
}
