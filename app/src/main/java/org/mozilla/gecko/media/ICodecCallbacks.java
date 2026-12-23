package org.mozilla.gecko.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface ICodecCallbacks extends IInterface {

    public static class Default implements ICodecCallbacks {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.media.ICodecCallbacks
        public void onError(boolean z) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodecCallbacks
        public void onInputPending(long j) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodecCallbacks
        public void onInputQueued(long j) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodecCallbacks
        public void onOutput(Sample sample) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodecCallbacks
        public void onOutputFormatChanged(FormatParam formatParam) throws RemoteException {
        }
    }

    void onError(boolean z) throws RemoteException;

    void onInputPending(long j) throws RemoteException;

    void onInputQueued(long j) throws RemoteException;

    void onOutput(Sample sample) throws RemoteException;

    void onOutputFormatChanged(FormatParam formatParam) throws RemoteException;

    public static abstract class Stub extends Binder implements ICodecCallbacks {
        private static final String DESCRIPTOR = "org.mozilla.gecko.media.ICodecCallbacks";
        static final int TRANSACTION_onError = 5;
        static final int TRANSACTION_onInputPending = 2;
        static final int TRANSACTION_onInputQueued = 1;
        static final int TRANSACTION_onOutput = 4;
        static final int TRANSACTION_onOutputFormatChanged = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICodecCallbacks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICodecCallbacks)) {
                return (ICodecCallbacks) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                onInputQueued(parcel.readLong());
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                onInputPending(parcel.readLong());
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                onOutputFormatChanged(parcel.readInt() != 0 ? FormatParam.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                onOutput(parcel.readInt() != 0 ? Sample.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i == 5) {
                parcel.enforceInterface(DESCRIPTOR);
                onError(parcel.readInt() != 0);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements ICodecCallbacks {
            public static ICodecCallbacks sDefaultImpl;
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

            @Override // org.mozilla.gecko.media.ICodecCallbacks
            public void onInputQueued(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(1, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onInputQueued(j);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodecCallbacks
            public void onInputPending(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(2, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onInputPending(j);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodecCallbacks
            public void onOutputFormatChanged(FormatParam formatParam) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (formatParam != null) {
                        parcelObtain.writeInt(1);
                        formatParam.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(3, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onOutputFormatChanged(formatParam);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodecCallbacks
            public void onOutput(Sample sample) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (sample != null) {
                        parcelObtain.writeInt(1);
                        sample.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(4, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onOutput(sample);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodecCallbacks
            public void onError(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.mRemote.transact(5, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().onError(z);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ICodecCallbacks iCodecCallbacks) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iCodecCallbacks == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCodecCallbacks;
            return true;
        }

        public static ICodecCallbacks getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
