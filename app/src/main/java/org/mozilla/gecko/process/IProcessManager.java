package org.mozilla.gecko.process;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import org.mozilla.gecko.IGeckoEditableChild;

/* JADX INFO: loaded from: classes3.dex */
public interface IProcessManager extends IInterface {

    public static class Default implements IProcessManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.process.IProcessManager
        public void getEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2) throws RemoteException {
        }
    }

    void getEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2) throws RemoteException;

    public static abstract class Stub extends Binder implements IProcessManager {
        private static final String DESCRIPTOR = "org.mozilla.gecko.process.IProcessManager";
        static final int TRANSACTION_getEditableParent = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IProcessManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IProcessManager)) {
                return (IProcessManager) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            getEditableParent(IGeckoEditableChild.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong(), parcel.readLong());
            parcel2.writeNoException();
            return true;
        }

        private static class Proxy implements IProcessManager {
            public static IProcessManager sDefaultImpl;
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

            @Override // org.mozilla.gecko.process.IProcessManager
            public void getEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGeckoEditableChild != null ? iGeckoEditableChild.asBinder() : null);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getEditableParent(iGeckoEditableChild, j, j2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IProcessManager iProcessManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iProcessManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iProcessManager;
            return true;
        }

        public static IProcessManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
