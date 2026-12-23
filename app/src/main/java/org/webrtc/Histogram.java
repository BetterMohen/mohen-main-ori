package org.webrtc;

/* JADX INFO: loaded from: classes3.dex */
class Histogram {
    private final long handle;

    public void addSample(int i) {
    }

    private Histogram(long j) {
        this.handle = j;
    }

    public static Histogram createCounts(String str, int i, int i2, int i3) {
        return new Histogram(0L);
    }

    public static Histogram createEnumeration(String str, int i) {
        return new Histogram(0L);
    }
}
