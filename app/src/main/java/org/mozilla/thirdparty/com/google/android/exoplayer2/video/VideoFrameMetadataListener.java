package org.mozilla.thirdparty.com.google.android.exoplayer2.video;

import android.media.MediaFormat;
import org.mozilla.thirdparty.com.google.android.exoplayer2.Format;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoFrameMetadataListener {
    void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat);
}
