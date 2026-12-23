package org.mozilla.gecko;

import android.graphics.RectF;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes3.dex */
public interface IGeckoEditableParent extends IInterface {

    public static class Default implements IGeckoEditableParent {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void notifyIME(IGeckoEditableChild iGeckoEditableChild, int i) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void notifyIMEContext(IBinder iBinder, int i, String str, String str2, String str3, String str4, int i2) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void onDefaultKeyEvent(IBinder iBinder, KeyEvent keyEvent) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void onSelectionChange(IBinder iBinder, int i, int i2, boolean z) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void onTextChange(IBinder iBinder, CharSequence charSequence, int i, int i2) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void setDefaultChild(IGeckoEditableChild iGeckoEditableChild) throws RemoteException {
        }

        @Override // org.mozilla.gecko.IGeckoEditableParent
        public void updateCompositionRects(IBinder iBinder, RectF[] rectFArr) throws RemoteException {
        }
    }

    void notifyIME(IGeckoEditableChild iGeckoEditableChild, int i) throws RemoteException;

    void notifyIMEContext(IBinder iBinder, int i, String str, String str2, String str3, String str4, int i2) throws RemoteException;

    void onDefaultKeyEvent(IBinder iBinder, KeyEvent keyEvent) throws RemoteException;

    void onSelectionChange(IBinder iBinder, int i, int i2, boolean z) throws RemoteException;

    void onTextChange(IBinder iBinder, CharSequence charSequence, int i, int i2) throws RemoteException;

    void setDefaultChild(IGeckoEditableChild iGeckoEditableChild) throws RemoteException;

    void updateCompositionRects(IBinder iBinder, RectF[] rectFArr) throws RemoteException;

    public static abstract class Stub extends Binder implements IGeckoEditableParent {
        private static final String DESCRIPTOR = "org.mozilla.gecko.IGeckoEditableParent";
        static final int TRANSACTION_notifyIME = 2;
        static final int TRANSACTION_notifyIMEContext = 3;
        static final int TRANSACTION_onDefaultKeyEvent = 6;
        static final int TRANSACTION_onSelectionChange = 4;
        static final int TRANSACTION_onTextChange = 5;
        static final int TRANSACTION_setDefaultChild = 1;
        static final int TRANSACTION_updateCompositionRects = 7;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGeckoEditableParent asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGeckoEditableParent)) {
                return (IGeckoEditableParent) iInterfaceQueryLocalInterface;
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
                    setDefaultChild(IGeckoEditableChild.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    notifyIME(IGeckoEditableChild.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    notifyIMEContext(parcel.readStrongBinder(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    onSelectionChange(parcel.readStrongBinder(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    onTextChange(parcel.readStrongBinder(), parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    onDefaultKeyEvent(parcel.readStrongBinder(), parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    updateCompositionRects(parcel.readStrongBinder(), (RectF[]) parcel.createTypedArray(RectF.CREATOR));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IGeckoEditableParent {
            public static IGeckoEditableParent sDefaultImpl;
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

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void setDefaultChild(IGeckoEditableChild iGeckoEditableChild) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGeckoEditableChild != null ? iGeckoEditableChild.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setDefaultChild(iGeckoEditableChild);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void notifyIME(IGeckoEditableChild iGeckoEditableChild, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iGeckoEditableChild != null ? iGeckoEditableChild.asBinder() : null);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().notifyIME(iGeckoEditableChild, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void notifyIMEContext(IBinder iBinder, int i, String str, String str2, String str3, String str4, int i2) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeInt(i2);
                    try {
                        if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            Stub.getDefaultImpl().notifyIMEContext(iBinder, i, str, str2, str3, str4, i2);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void onSelectionChange(IBinder iBinder, int i, int i2, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onSelectionChange(iBinder, i, i2, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void onTextChange(IBinder iBinder, CharSequence charSequence, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onTextChange(iBinder, charSequence, i, i2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void onDefaultKeyEvent(IBinder iBinder, KeyEvent keyEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    if (keyEvent != null) {
                        parcelObtain.writeInt(1);
                        keyEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onDefaultKeyEvent(iBinder, keyEvent);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.IGeckoEditableParent
            public void updateCompositionRects(IBinder iBinder, RectF[] rectFArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeTypedArray(rectFArr, 0);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().updateCompositionRects(iBinder, rectFArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IGeckoEditableParent iGeckoEditableParent) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iGeckoEditableParent == null) {
                return false;
            }
            Proxy.sDefaultImpl = iGeckoEditableParent;
            return true;
        }

        public static IGeckoEditableParent getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
