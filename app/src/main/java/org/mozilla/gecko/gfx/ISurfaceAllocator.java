package org.mozilla.gecko.gfx;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface ISurfaceAllocator extends IInterface {

    public static class Default implements ISurfaceAllocator {
        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public GeckoSurface acquireSurface(int i, int i2, boolean z) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void configureSync(SyncConfig syncConfig) throws RemoteException {
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void releaseSurface(int i) throws RemoteException {
        }

        @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
        public void sync(int i) throws RemoteException {
        }
    }

    GeckoSurface acquireSurface(int i, int i2, boolean z) throws RemoteException;

    void configureSync(SyncConfig syncConfig) throws RemoteException;

    void releaseSurface(int i) throws RemoteException;

    void sync(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements ISurfaceAllocator {
        private static final String DESCRIPTOR = "org.mozilla.gecko.gfx.ISurfaceAllocator";
        static final int TRANSACTION_acquireSurface = 1;
        static final int TRANSACTION_configureSync = 3;
        static final int TRANSACTION_releaseSurface = 2;
        static final int TRANSACTION_sync = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISurfaceAllocator asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISurfaceAllocator)) {
                return (ISurfaceAllocator) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                GeckoSurface geckoSurfaceAcquireSurface = acquireSurface(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
                parcel2.writeNoException();
                if (geckoSurfaceAcquireSurface != null) {
                    parcel2.writeInt(1);
                    geckoSurfaceAcquireSurface.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                releaseSurface(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                configureSync(parcel.readInt() != 0 ? SyncConfig.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i != 4) {
                if (i == 1598968902) {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            sync(parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        private static class Proxy implements ISurfaceAllocator {
            public static ISurfaceAllocator sDefaultImpl;
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
            public GeckoSurface acquireSurface(int i, int i2, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().acquireSurface(i, i2, z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? GeckoSurface.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
            public void releaseSurface(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().releaseSurface(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
            public void configureSync(SyncConfig syncConfig) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (syncConfig != null) {
                        parcelObtain.writeInt(1);
                        syncConfig.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().configureSync(syncConfig);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.gfx.ISurfaceAllocator
            public void sync(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sync(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ISurfaceAllocator iSurfaceAllocator) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSurfaceAllocator == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSurfaceAllocator;
            return true;
        }

        public static ISurfaceAllocator getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
