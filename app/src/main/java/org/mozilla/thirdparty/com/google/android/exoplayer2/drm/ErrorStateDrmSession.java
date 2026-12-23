package org.mozilla.thirdparty.com.google.android.exoplayer2.drm;

import java.util.Map;
import org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaCrypto;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorStateDrmSession<T extends ExoMediaCrypto> implements DrmSession<T> {
    private final DrmSession.DrmSessionException error;

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public void acquire() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public T getMediaCrypto() {
        return null;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public Map<String, String> queryKeyStatus() {
        return null;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public void release() {
    }

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.error = (DrmSession.DrmSessionException) Assertions.checkNotNull(drmSessionException);
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.DrmSession
    public DrmSession.DrmSessionException getError() {
        return this.error;
    }
}
