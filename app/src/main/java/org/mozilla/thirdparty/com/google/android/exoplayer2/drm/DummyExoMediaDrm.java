package org.mozilla.thirdparty.com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaCrypto;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public final class DummyExoMediaDrm<T extends ExoMediaCrypto> implements ExoMediaDrm<T> {
    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void acquire() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void closeSession(byte[] bArr) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public Class<T> getExoMediaCryptoType() {
        return null;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public String getPropertyString(String str) {
        return "";
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void release() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnEventListener(ExoMediaDrm.OnEventListener<? super T> onEventListener) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener<? super T> onKeyStatusChangeListener) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyString(String str, String str2) {
    }

    public static <T extends ExoMediaCrypto> DummyExoMediaDrm<T> getInstance() {
        return new DummyExoMediaDrm<>();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public ExoMediaDrm.KeyRequest getKeyRequest(byte[] bArr, List<DrmInitData.SchemeData> list, int i, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] getPropertyByteArray(String str) {
        return Util.EMPTY_BYTE_ARRAY;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.drm.ExoMediaDrm
    public T createMediaCrypto(byte[] bArr) {
        throw new IllegalStateException();
    }
}
