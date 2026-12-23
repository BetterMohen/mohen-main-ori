package org.mozilla.gecko.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaFormat;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.TelemetryUtils;
import org.mozilla.gecko.gfx.GeckoSurface;

/* JADX INFO: loaded from: classes3.dex */
public final class RemoteManager implements IBinder.DeathRecipient {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "GeckoRemoteManager";
    private static RemoteManager sRemoteManager;
    private volatile IMediaManager mRemote;
    private List<CodecProxy> mCodecs = new LinkedList();
    private List<IMediaDrmBridge> mDrmBridges = new LinkedList();
    RemoteConnection mConnection = new RemoteConnection();

    public static synchronized RemoteManager getInstance() {
        if (sRemoteManager == null) {
            sRemoteManager = new RemoteManager();
        }
        sRemoteManager.init();
        return sRemoteManager;
    }

    private final class RemoteConnection implements ServiceConnection {
        private RemoteConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                iBinder.linkToDeath(RemoteManager.this, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            synchronized (this) {
                RemoteManager.this.mRemote = IMediaManager.Stub.asInterface(iBinder);
                notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            unlink();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean connect() {
            Context applicationContext = GeckoAppShell.getApplicationContext();
            applicationContext.bindService(new Intent(applicationContext, (Class<?>) MediaManager.class), RemoteManager.this.mConnection, 65);
            waitConnect();
            return RemoteManager.this.mRemote != null;
        }

        private synchronized void waitConnect() {
            int i = 0;
            while (RemoteManager.this.mRemote == null && i < 5) {
                try {
                    wait(1000L);
                    i++;
                } catch (InterruptedException unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void waitDisconnect() {
            while (RemoteManager.this.mRemote != null) {
                try {
                    wait(1000L);
                } catch (InterruptedException unused) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void unlink() {
            if (RemoteManager.this.mRemote == null) {
                return;
            }
            try {
                RemoteManager.this.mRemote.asBinder().unlinkToDeath(RemoteManager.this, 0);
            } catch (NoSuchElementException unused) {
                Log.w(RemoteManager.LOGTAG, "death recipient already released");
            }
            RemoteManager.this.mRemote = null;
            notify();
        }
    }

    private synchronized boolean init() {
        if (this.mRemote != null) {
            return true;
        }
        return this.mConnection.connect();
    }

    public synchronized CodecProxy createCodec(boolean z, MediaFormat mediaFormat, GeckoSurface geckoSurface, CodecProxy.Callbacks callbacks, String str) {
        if (this.mRemote == null) {
            return null;
        }
        try {
            ICodec iCodecCreateCodec = this.mRemote.createCodec();
            CodecProxy codecProxyCreateCodecProxy = CodecProxy.createCodecProxy(z, mediaFormat, geckoSurface, callbacks, str);
            if (!codecProxyCreateCodecProxy.init(iCodecCreateCodec)) {
                return null;
            }
            this.mCodecs.add(codecProxyCreateCodecProxy);
            return codecProxyCreateCodecProxy;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
        throw th;
    }

    public synchronized IMediaDrmBridge createRemoteMediaDrmBridge(String str, String str2) {
        if (this.mRemote == null) {
            return null;
        }
        try {
            IMediaDrmBridge iMediaDrmBridgeCreateRemoteMediaDrmBridge = this.mRemote.createRemoteMediaDrmBridge(str, str2);
            this.mDrmBridges.add(iMediaDrmBridgeCreateRemoteMediaDrmBridge);
            return iMediaDrmBridgeCreateRemoteMediaDrmBridge;
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Got exception during createRemoteMediaDrmBridge().", e);
            return null;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        Log.e(LOGTAG, "remote codec is dead");
        TelemetryUtils.addToHistogram("MEDIA_DECODING_PROCESS_CRASH", 1);
        handleRemoteDeath();
    }

    private synchronized void handleRemoteDeath() {
        this.mConnection.waitDisconnect();
        if (init() && recoverRemoteCodec()) {
            notifyError(false);
        } else {
            notifyError(true);
        }
    }

    private synchronized void notifyError(boolean z) {
        Iterator<CodecProxy> it = this.mCodecs.iterator();
        while (it.hasNext()) {
            it.next().reportError(z);
        }
    }

    private synchronized boolean recoverRemoteCodec() {
        boolean zInit;
        try {
            Iterator<CodecProxy> it = this.mCodecs.iterator();
            zInit = true;
            while (it.hasNext()) {
                zInit &= it.next().init(this.mRemote.createCodec());
            }
        } catch (RemoteException unused) {
            return false;
        }
        return zInit;
    }

    public void releaseCodec(CodecProxy codecProxy) throws RemoteException {
        if (this.mRemote == null) {
            return;
        }
        codecProxy.deinit();
        synchronized (this) {
            if (this.mCodecs.remove(codecProxy)) {
                try {
                    this.mRemote.endRequest();
                    releaseIfNeeded();
                } catch (RemoteException | NullPointerException unused) {
                    Log.e(LOGTAG, "fail to report remote codec disconnection");
                }
            }
        }
    }

    private void releaseIfNeeded() {
        if (this.mCodecs.isEmpty() && this.mDrmBridges.isEmpty()) {
            this.mConnection.unlink();
            GeckoAppShell.getApplicationContext().unbindService(this.mConnection);
        }
    }

    public void onRemoteMediaDrmBridgeReleased(IMediaDrmBridge iMediaDrmBridge) {
        if (!this.mDrmBridges.contains(iMediaDrmBridge)) {
            Log.e(LOGTAG, "Try to release unknown remote MediaDrm bridge: " + iMediaDrmBridge);
            return;
        }
        synchronized (this) {
            if (this.mDrmBridges.remove(iMediaDrmBridge)) {
                try {
                    this.mRemote.endRequest();
                    releaseIfNeeded();
                } catch (RemoteException | NullPointerException unused) {
                    Log.e(LOGTAG, "Fail to report remote DRM bridge disconnection");
                }
            }
        }
    }
}
