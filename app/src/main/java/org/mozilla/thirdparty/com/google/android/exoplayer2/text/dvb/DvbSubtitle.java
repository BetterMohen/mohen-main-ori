package org.mozilla.thirdparty.com.google.android.exoplayer2.text.dvb;

import java.util.List;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.Cue;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.Subtitle;

/* JADX INFO: loaded from: classes3.dex */
final class DvbSubtitle implements Subtitle {
    private final List<Cue> cues;

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.text.Subtitle
    public long getEventTime(int i) {
        return 0L;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        return -1;
    }

    public DvbSubtitle(List<Cue> list) {
        this.cues = list;
    }

    @Override // org.mozilla.thirdparty.com.google.android.exoplayer2.text.Subtitle
    public List<Cue> getCues(long j) {
        return this.cues;
    }
}
