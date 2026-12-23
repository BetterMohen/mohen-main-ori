package org.mozilla.gecko.media;

import android.media.MediaCrypto;

/* JADX INFO: loaded from: classes3.dex */
public interface GeckoMediaDrm {

    public interface Callbacks {
        void onRejectPromise(int i, String str);

        void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr);

        void onSessionClosed(int i, byte[] bArr);

        void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2);

        void onSessionError(byte[] bArr, String str);

        void onSessionMessage(byte[] bArr, int i, byte[] bArr2);

        void onSessionUpdated(int i, byte[] bArr);
    }

    void closeSession(int i, String str);

    void createSession(int i, int i2, String str, byte[] bArr);

    MediaCrypto getMediaCrypto();

    void release();

    void setCallbacks(Callbacks callbacks);

    void setServerCertificate(byte[] bArr);

    void updateSession(int i, String str, byte[] bArr);
}
