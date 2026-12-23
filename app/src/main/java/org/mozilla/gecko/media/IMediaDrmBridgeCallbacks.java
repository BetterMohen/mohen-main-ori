package org.mozilla.gecko.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface IMediaDrmBridgeCallbacks extends IInterface {

    public static class Default implements IMediaDrmBridgeCallbacks {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onRejectPromise(int i, String str) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionClosed(int i, byte[] bArr) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionError(byte[] bArr, String str) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionMessage(byte[] bArr, int i, byte[] bArr2) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
        public void onSessionUpdated(int i, byte[] bArr) throws RemoteException {
        }
    }

    void onRejectPromise(int i, String str) throws RemoteException;

    void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr) throws RemoteException;

    void onSessionClosed(int i, byte[] bArr) throws RemoteException;

    void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2) throws RemoteException;

    void onSessionError(byte[] bArr, String str) throws RemoteException;

    void onSessionMessage(byte[] bArr, int i, byte[] bArr2) throws RemoteException;

    void onSessionUpdated(int i, byte[] bArr) throws RemoteException;

    public static abstract class Stub extends Binder implements IMediaDrmBridgeCallbacks {
        private static final String DESCRIPTOR = "org.mozilla.gecko.media.IMediaDrmBridgeCallbacks";
        static final int TRANSACTION_onRejectPromise = 7;
        static final int TRANSACTION_onSessionBatchedKeyChanged = 6;
        static final int TRANSACTION_onSessionClosed = 3;
        static final int TRANSACTION_onSessionCreated = 1;
        static final int TRANSACTION_onSessionError = 5;
        static final int TRANSACTION_onSessionMessage = 4;
        static final int TRANSACTION_onSessionUpdated = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IMediaDrmBridgeCallbacks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMediaDrmBridgeCallbacks)) {
                return (IMediaDrmBridgeCallbacks) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionCreated(parcel.readInt(), parcel.readInt(), parcel.createByteArray(), parcel.createByteArray());
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionUpdated(parcel.readInt(), parcel.createByteArray());
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionClosed(parcel.readInt(), parcel.createByteArray());
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionMessage(parcel.createByteArray(), parcel.readInt(), parcel.createByteArray());
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionError(parcel.createByteArray(), parcel.readString());
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSessionBatchedKeyChanged(parcel.createByteArray(), (SessionKeyInfo[]) parcel.createTypedArray(SessionKeyInfo.CREATOR));
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    onRejectPromise(parcel.readInt(), parcel.readString());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IMediaDrmBridgeCallbacks {
            public static IMediaDrmBridgeCallbacks sDefaultImpl;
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

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionCreated(int i, int i2, byte[] bArr, byte[] bArr2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByteArray(bArr2);
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionCreated(i, i2, bArr, bArr2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionUpdated(int i, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionUpdated(i, bArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionClosed(int i, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(3, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionClosed(i, bArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionMessage(byte[] bArr, int i, byte[] bArr2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr2);
                    if (this.mRemote.transact(4, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionMessage(bArr, i, bArr2);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionError(byte[] bArr, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(5, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionError(bArr, str);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onSessionBatchedKeyChanged(byte[] bArr, SessionKeyInfo[] sessionKeyInfoArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeTypedArray(sessionKeyInfoArr, 0);
                    if (this.mRemote.transact(6, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onSessionBatchedKeyChanged(bArr, sessionKeyInfoArr);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.IMediaDrmBridgeCallbacks
            public void onRejectPromise(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(7, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onRejectPromise(i, str);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IMediaDrmBridgeCallbacks iMediaDrmBridgeCallbacks) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iMediaDrmBridgeCallbacks == null) {
                return false;
            }
            Proxy.sDefaultImpl = iMediaDrmBridgeCallbacks;
            return true;
        }

        public static IMediaDrmBridgeCallbacks getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
