package org.mozilla.gecko.gfx;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
final class SurfaceAllocator {
    private static final String LOGTAG = "SurfaceAllocator";
    private static SurfaceAllocatorConnection sConnection;

    SurfaceAllocator() {
    }

    private static synchronized void ensureConnection() throws Exception {
        if (sConnection != null) {
            return;
        }
        sConnection = new SurfaceAllocatorConnection();
        Intent intent = new Intent();
        intent.setClassName(GeckoAppShell.getApplicationContext(), "org.mozilla.gecko.gfx.SurfaceAllocatorService");
        if (GeckoAppShell.getApplicationContext().bindService(intent, sConnection, 1)) {
        } else {
            throw new Exception("Failed to connect to surface allocator service!");
        }
    }

    @WrapForJNI
    public static GeckoSurface acquireSurface(int i, int i2, boolean z) {
        try {
            ensureConnection();
            if (z && !GeckoSurfaceTexture.isSingleBufferSupported()) {
                return null;
            }
            ISurfaceAllocator allocator = sConnection.getAllocator();
            GeckoSurface geckoSurfaceAcquireSurface = allocator.acquireSurface(i, i2, z);
            if (geckoSurfaceAcquireSurface != null && !geckoSurfaceAcquireSurface.inProcess()) {
                allocator.configureSync(geckoSurfaceAcquireSurface.initSyncSurface(i, i2));
            }
            return geckoSurfaceAcquireSurface;
        } catch (Exception e) {
            Log.w(LOGTAG, "Failed to acquire GeckoSurface", e);
            return null;
        }
    }

    @WrapForJNI
    public static void disposeSurface(GeckoSurface geckoSurface) {
        try {
            ensureConnection();
            try {
                sConnection.getAllocator().releaseSurface(geckoSurface.getHandle());
            } catch (RemoteException e) {
                Log.w(LOGTAG, "Failed to release surface texture", e);
            }
            try {
                geckoSurface.release();
            } catch (Exception e2) {
                Log.w(LOGTAG, "Failed to release surface", e2);
            }
        } catch (Exception unused) {
            Log.w(LOGTAG, "Failed to dispose surface, no connection");
        }
    }

    public static void sync(int i) {
        try {
            ensureConnection();
            try {
                sConnection.getAllocator().sync(i);
            } catch (RemoteException e) {
                Log.w(LOGTAG, "Failed to sync texture", e);
            }
        } catch (Exception unused) {
            Log.w(LOGTAG, "Failed to sync texture, no connection");
        }
    }

    private static final class SurfaceAllocatorConnection implements ServiceConnection {
        private ISurfaceAllocator mAllocator;

        private SurfaceAllocatorConnection() {
        }

        public synchronized ISurfaceAllocator getAllocator() {
            ISurfaceAllocator iSurfaceAllocator;
            while (true) {
                iSurfaceAllocator = this.mAllocator;
                if (iSurfaceAllocator == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            return iSurfaceAllocator;
        }

        @Override // android.content.ServiceConnection
        public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.mAllocator = ISurfaceAllocator.Stub.asInterface(iBinder);
            notifyAll();
        }

        @Override // android.content.ServiceConnection
        public synchronized void onServiceDisconnected(ComponentName componentName) {
            this.mAllocator = null;
        }
    }
}
