package org.mozilla.gecko.gfx;

import android.graphics.SurfaceTexture;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.view.Surface;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoSurface extends Surface {
    public static final Parcelable.Creator<GeckoSurface> CREATOR = new Parcelable.Creator<GeckoSurface>() { // from class: org.mozilla.gecko.gfx.GeckoSurface.1
        @Override // android.os.Parcelable.Creator
        public GeckoSurface createFromParcel(Parcel parcel) {
            return new GeckoSurface(parcel, new SurfaceTexture(0));
        }

        @Override // android.os.Parcelable.Creator
        public GeckoSurface[] newArray(int i) {
            return new GeckoSurface[i];
        }
    };
    private static final String LOGTAG = "GeckoSurface";
    private int mHandle;
    private volatile boolean mIsAvailable;
    private boolean mIsSingleBuffer;
    private int mMyPid;
    private boolean mOwned;
    private GeckoSurface mSyncSurface;

    @WrapForJNI(exceptionMode = "nsresult")
    public GeckoSurface(GeckoSurfaceTexture geckoSurfaceTexture) {
        super(geckoSurfaceTexture);
        this.mOwned = true;
        this.mHandle = geckoSurfaceTexture.getHandle();
        this.mIsSingleBuffer = geckoSurfaceTexture.isSingleBuffer();
        this.mIsAvailable = true;
        this.mMyPid = Process.myPid();
    }

    public GeckoSurface(Parcel parcel, SurfaceTexture surfaceTexture) {
        super(surfaceTexture);
        this.mOwned = true;
        readFromParcel(parcel);
        this.mHandle = parcel.readInt();
        this.mIsSingleBuffer = parcel.readByte() == 1;
        this.mIsAvailable = parcel.readByte() == 1;
        this.mMyPid = parcel.readInt();
        surfaceTexture.release();
    }

    @Override // android.view.Surface, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if ((i & 1) == 0) {
            super.release();
        }
        this.mOwned = false;
        parcel.writeInt(this.mHandle);
        parcel.writeByte(this.mIsSingleBuffer ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsAvailable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mMyPid);
    }

    @Override // android.view.Surface
    public void release() {
        GeckoSurface geckoSurface = this.mSyncSurface;
        if (geckoSurface != null) {
            geckoSurface.release();
            GeckoSurfaceTexture geckoSurfaceTextureLookup = GeckoSurfaceTexture.lookup(this.mSyncSurface.getHandle());
            if (geckoSurfaceTextureLookup != null) {
                geckoSurfaceTextureLookup.decrementUse();
            }
            this.mSyncSurface = null;
        }
        if (this.mOwned) {
            super.release();
        }
    }

    @WrapForJNI
    public int getHandle() {
        return this.mHandle;
    }

    @WrapForJNI
    public boolean getAvailable() {
        return this.mIsAvailable;
    }

    @WrapForJNI
    public void setAvailable(boolean z) {
        this.mIsAvailable = z;
    }

    boolean inProcess() {
        return Process.myPid() == this.mMyPid;
    }

    SyncConfig initSyncSurface(int i, int i2) {
        if (GeckoSurfaceTexture.lookup(this.mHandle) != null) {
            throw new AssertionError("texture#" + this.mHandle + " already in use.");
        }
        GeckoSurfaceTexture geckoSurfaceTextureAcquire = GeckoSurfaceTexture.acquire(GeckoSurfaceTexture.isSingleBufferSupported(), this.mHandle);
        geckoSurfaceTextureAcquire.setDefaultBufferSize(i, i2);
        geckoSurfaceTextureAcquire.track(this.mHandle);
        this.mSyncSurface = new GeckoSurface(geckoSurfaceTextureAcquire);
        return new SyncConfig(this.mHandle, this.mSyncSurface, i, i2);
    }
}
