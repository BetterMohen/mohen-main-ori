package org.videolan.libvlc;

import android.os.Handler;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public class MediaList extends VLCObject<Event> {
    private static final String TAG = "LibVLC/MediaList";
    private int mCount;
    private boolean mLocked;
    private final SparseArray<Media> mMediaArray;

    public interface EventListener extends VLCEvent.Listener<Event> {
    }

    private native int nativeGetCount();

    private native void nativeLock();

    private native void nativeNewFromLibVlc(LibVLC libVLC);

    private native void nativeNewFromMedia(Media media);

    private native void nativeNewFromMediaDiscoverer(MediaDiscoverer mediaDiscoverer);

    private native void nativeRelease();

    private native void nativeUnlock();

    @Override // org.videolan.libvlc.VLCObject
    public /* bridge */ /* synthetic */ boolean isReleased() {
        return super.isReleased();
    }

    public static class Event extends VLCEvent {
        public static final int EndReached = 516;
        public static final int ItemAdded = 512;
        public static final int ItemDeleted = 514;
        public final int index;
        public final Media media;

        protected Event(int i, Media media, int i2) {
            super(i);
            this.media = media;
            this.index = i2;
        }
    }

    private void init() {
        lock();
        this.mCount = nativeGetCount();
        for (int i = 0; i < this.mCount; i++) {
            this.mMediaArray.put(i, new Media(this, i));
        }
        unlock();
    }

    public MediaList(LibVLC libVLC) {
        super(libVLC);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromLibVlc(libVLC);
        init();
    }

    protected MediaList(MediaDiscoverer mediaDiscoverer) {
        super(mediaDiscoverer);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromMediaDiscoverer(mediaDiscoverer);
        init();
    }

    protected MediaList(Media media) {
        super(media);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromMedia(media);
        init();
    }

    private synchronized Media insertMediaFromEvent(int i) {
        Media media;
        int i2 = this.mCount + 1;
        this.mCount = i2;
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            SparseArray<Media> sparseArray = this.mMediaArray;
            sparseArray.put(i3 + 1, sparseArray.valueAt(i3));
        }
        media = new Media(this, i);
        this.mMediaArray.put(i, media);
        return media;
    }

    private synchronized Media removeMediaFromEvent(int i) {
        Media media;
        this.mCount--;
        media = this.mMediaArray.get(i);
        if (media != null) {
            media.release();
        }
        while (i < this.mCount) {
            SparseArray<Media> sparseArray = this.mMediaArray;
            int i2 = i + 1;
            sparseArray.put(i, sparseArray.valueAt(i2));
            i = i2;
        }
        return media;
    }

    public void setEventListener(EventListener eventListener, Handler handler) {
        super.setEventListener((VLCEvent.Listener) eventListener, handler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.videolan.libvlc.VLCObject
    public synchronized Event onEventNative(int i, long j, long j2, float f) {
        Event event;
        if (this.mLocked) {
            throw new IllegalStateException("already locked from event callback");
        }
        this.mLocked = true;
        event = null;
        if (i == 512) {
            int i2 = (int) j;
            if (i2 != -1) {
                event = new Event(i, insertMediaFromEvent(i2), i2);
            }
        } else if (i == 514) {
            int i3 = (int) j;
            if (i3 != -1) {
                event = new Event(i, removeMediaFromEvent(i3), i3);
            }
        } else if (i == 516) {
            event = new Event(i, null, -1);
        }
        this.mLocked = false;
        return event;
    }

    public synchronized int getCount() {
        return this.mCount;
    }

    public synchronized Media getMediaAt(int i) {
        Media media;
        if (i >= 0) {
            if (i < getCount()) {
                media = this.mMediaArray.get(i);
                media.retain();
            }
        }
        throw new IndexOutOfBoundsException();
        return media;
    }

    @Override // org.videolan.libvlc.VLCObject
    public void onReleaseNative() {
        for (int i = 0; i < this.mMediaArray.size(); i++) {
            Media media = this.mMediaArray.get(i);
            if (media != null) {
                media.release();
            }
        }
        nativeRelease();
    }

    private synchronized void lock() {
        if (this.mLocked) {
            throw new IllegalStateException("already locked");
        }
        this.mLocked = true;
        nativeLock();
    }

    private synchronized void unlock() {
        if (!this.mLocked) {
            throw new IllegalStateException("not locked");
        }
        this.mLocked = false;
        nativeUnlock();
    }

    protected synchronized boolean isLocked() {
        return this.mLocked;
    }
}
