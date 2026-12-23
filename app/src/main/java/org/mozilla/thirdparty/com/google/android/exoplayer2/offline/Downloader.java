package org.mozilla.thirdparty.com.google.android.exoplayer2.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface Downloader {

    public interface ProgressListener {
        void onProgress(long j, long j2, float f);
    }

    void cancel();

    void download(ProgressListener progressListener) throws InterruptedException, IOException;

    void remove() throws InterruptedException;
}
