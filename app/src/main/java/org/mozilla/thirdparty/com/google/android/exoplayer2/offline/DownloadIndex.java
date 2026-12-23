package org.mozilla.thirdparty.com.google.android.exoplayer2.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface DownloadIndex {
    Download getDownload(String str) throws IOException;

    DownloadCursor getDownloads(int... iArr) throws IOException;
}
