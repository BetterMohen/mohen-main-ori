package org.videolan.libvlc;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VLCEvent {
    protected final long arg1;
    protected final long arg2;
    protected final float argf1;
    public final int type;

    public interface Listener<T extends VLCEvent> {
        void onEvent(T t);
    }

    protected VLCEvent(int i) {
        this.type = i;
        this.arg2 = 0L;
        this.arg1 = 0L;
        this.argf1 = 0.0f;
    }

    protected VLCEvent(int i, long j) {
        this.type = i;
        this.arg1 = j;
        this.arg2 = 0L;
        this.argf1 = 0.0f;
    }

    protected VLCEvent(int i, long j, long j2) {
        this.type = i;
        this.arg1 = j;
        this.arg2 = j2;
        this.argf1 = 0.0f;
    }

    protected VLCEvent(int i, float f) {
        this.type = i;
        this.arg2 = 0L;
        this.arg1 = 0L;
        this.argf1 = f;
    }
}
