package org.mozilla.gecko.gfx;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
public final class SurfaceAllocatorService extends Service {
    private static final String LOGTAG = "SurfaceAllocatorService";
    private Binder mBinder = new ISurfaceAllocator.Stub() { // from class: org.mozilla.gecko.gfx.SurfaceAllocatorService.1
        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public GeckoSurface acquireSurface(int i, int i2, boolean z) {
            GeckoSurfaceTexture geckoSurfaceTextureAcquire = GeckoSurfaceTexture.acquire(z, 0);
            if (geckoSurfaceTextureAcquire == null) {
                return null;
            }
            if (i > 0 && i2 > 0) {
                geckoSurfaceTextureAcquire.setDefaultBufferSize(i, i2);
            }
            return new GeckoSurface(geckoSurfaceTextureAcquire);
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void releaseSurface(int i) {
            GeckoSurfaceTexture geckoSurfaceTextureLookup = GeckoSurfaceTexture.lookup(i);
            if (geckoSurfaceTextureLookup != null) {
                geckoSurfaceTextureLookup.decrementUse();
            }
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void configureSync(SyncConfig syncConfig) {
            GeckoSurfaceTexture geckoSurfaceTextureLookup = GeckoSurfaceTexture.lookup(syncConfig.sourceTextureHandle);
            if (geckoSurfaceTextureLookup != null) {
                geckoSurfaceTextureLookup.configureSnapshot(syncConfig.targetSurface, syncConfig.width, syncConfig.height);
            }
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void sync(int i) {
            GeckoSurfaceTexture geckoSurfaceTextureLookup = GeckoSurfaceTexture.lookup(i);
            if (geckoSurfaceTextureLookup != null) {
                geckoSurfaceTextureLookup.takeSnapshot();
            }
        }
    };

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }
}
