package org.mozilla.thirdparty.com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class DummyDataSource implements DataSource {
    public static final DummyDataSource INSTANCE = new DummyDataSource();
    public static final DataSource.Factory FACTORY = new DataSource.Factory() { // from class: org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DummyDataSource$$ExternalSyntheticLambda0
        @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource.Factory
        public final DataSource createDataSource() {
            return DummyDataSource.m2244$r8$lambda$JfUdT1ZYrKBv_5AdWCe5mSqCq8();
        }
    };

    /* JADX INFO: renamed from: $r8$lambda$JfUdT1-ZYrKBv_5AdWCe5mSqCq8, reason: not valid java name */
    public static /* synthetic */ DummyDataSource m2244$r8$lambda$JfUdT1ZYrKBv_5AdWCe5mSqCq8() {
        return new DummyDataSource();
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource
    public void close() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return null;
    }

    private DummyDataSource() {
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
