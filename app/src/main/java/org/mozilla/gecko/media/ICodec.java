package org.mozilla.gecko.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import org.mozilla.gecko.gfx.GeckoSurface;

/* JADX INFO: loaded from: classes3.dex */
public interface ICodec extends IInterface {

    public static class Default implements ICodec {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public boolean configure(FormatParam formatParam, GeckoSurface geckoSurface, int i, String str) throws RemoteException {
            return false;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public Sample dequeueInput(int i) throws RemoteException {
            return null;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void flush() throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public SampleBuffer getInputBuffer(int i) throws RemoteException {
            return null;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public SampleBuffer getOutputBuffer(int i) throws RemoteException {
            return null;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public boolean isAdaptivePlaybackSupported() throws RemoteException {
            return false;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public boolean isHardwareAccelerated() throws RemoteException {
            return false;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public boolean isTunneledPlaybackSupported() throws RemoteException {
            return false;
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void queueInput(Sample sample) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void release() throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void releaseOutput(Sample sample, boolean z) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void setBitrate(int i) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void setCallbacks(ICodecCallbacks iCodecCallbacks) throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void start() throws RemoteException {
        }

        @Override // org.mozilla.gecko.media.ICodec
        public void stop() throws RemoteException {
        }
    }

    boolean configure(FormatParam formatParam, GeckoSurface geckoSurface, int i, String str) throws RemoteException;

    Sample dequeueInput(int i) throws RemoteException;

    void flush() throws RemoteException;

    SampleBuffer getInputBuffer(int i) throws RemoteException;

    SampleBuffer getOutputBuffer(int i) throws RemoteException;

    boolean isAdaptivePlaybackSupported() throws RemoteException;

    boolean isHardwareAccelerated() throws RemoteException;

    boolean isTunneledPlaybackSupported() throws RemoteException;

    void queueInput(Sample sample) throws RemoteException;

    void release() throws RemoteException;

    void releaseOutput(Sample sample, boolean z) throws RemoteException;

    void setBitrate(int i) throws RemoteException;

    void setCallbacks(ICodecCallbacks iCodecCallbacks) throws RemoteException;

    void start() throws RemoteException;

    void stop() throws RemoteException;

    public static abstract class Stub extends Binder implements ICodec {
        private static final String DESCRIPTOR = "org.mozilla.gecko.media.ICodec";
        static final int TRANSACTION_configure = 2;
        static final int TRANSACTION_dequeueInput = 10;
        static final int TRANSACTION_flush = 8;
        static final int TRANSACTION_getInputBuffer = 12;
        static final int TRANSACTION_getOutputBuffer = 13;
        static final int TRANSACTION_isAdaptivePlaybackSupported = 3;
        static final int TRANSACTION_isHardwareAccelerated = 4;
        static final int TRANSACTION_isTunneledPlaybackSupported = 5;
        static final int TRANSACTION_queueInput = 11;
        static final int TRANSACTION_release = 9;
        static final int TRANSACTION_releaseOutput = 14;
        static final int TRANSACTION_setBitrate = 15;
        static final int TRANSACTION_setCallbacks = 1;
        static final int TRANSACTION_start = 6;
        static final int TRANSACTION_stop = 7;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICodec asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICodec)) {
                return (ICodec) iInterfaceQueryLocalInterface;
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
                    setCallbacks(ICodecCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zConfigure = configure(parcel.readInt() != 0 ? FormatParam.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? GeckoSurface.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zConfigure ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsAdaptivePlaybackSupported = isAdaptivePlaybackSupported();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsAdaptivePlaybackSupported ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsHardwareAccelerated = isHardwareAccelerated();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsHardwareAccelerated ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsTunneledPlaybackSupported = isTunneledPlaybackSupported();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsTunneledPlaybackSupported ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    start();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    stop();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    flush();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    release();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    Sample sampleDequeueInput = dequeueInput(parcel.readInt());
                    parcel2.writeNoException();
                    if (sampleDequeueInput != null) {
                        parcel2.writeInt(1);
                        sampleDequeueInput.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    queueInput(parcel.readInt() != 0 ? Sample.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    SampleBuffer inputBuffer = getInputBuffer(parcel.readInt());
                    parcel2.writeNoException();
                    if (inputBuffer != null) {
                        parcel2.writeInt(1);
                        inputBuffer.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    SampleBuffer outputBuffer = getOutputBuffer(parcel.readInt());
                    parcel2.writeNoException();
                    if (outputBuffer != null) {
                        parcel2.writeInt(1);
                        outputBuffer.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    releaseOutput(parcel.readInt() != 0 ? Sample.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    setBitrate(parcel.readInt());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements ICodec {
            public static ICodec sDefaultImpl;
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

            @Override // org.mozilla.gecko.media.ICodec
            public void setCallbacks(ICodecCallbacks iCodecCallbacks) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCodecCallbacks != null ? iCodecCallbacks.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCallbacks(iCodecCallbacks);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public boolean configure(FormatParam formatParam, GeckoSurface geckoSurface, int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (formatParam != null) {
                        parcelObtain.writeInt(1);
                        formatParam.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (geckoSurface != null) {
                        parcelObtain.writeInt(1);
                        geckoSurface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().configure(formatParam, geckoSurface, i, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public boolean isAdaptivePlaybackSupported() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isAdaptivePlaybackSupported();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public boolean isHardwareAccelerated() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isHardwareAccelerated();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public boolean isTunneledPlaybackSupported() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isTunneledPlaybackSupported();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void start() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().start();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void stop() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().stop();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void flush() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().flush();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void release() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().release();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public Sample dequeueInput(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().dequeueInput(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? Sample.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void queueInput(Sample sample) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (sample != null) {
                        parcelObtain.writeInt(1);
                        sample.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(11, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().queueInput(sample);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public SampleBuffer getInputBuffer(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getInputBuffer(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? SampleBuffer.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public SampleBuffer getOutputBuffer(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getOutputBuffer(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? SampleBuffer.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void releaseOutput(Sample sample, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    if (sample != null) {
                        parcelObtain.writeInt(1);
                        sample.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!z) {
                        i = 0;
                    }
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().releaseOutput(sample, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.mozilla.gecko.media.ICodec
            public void setBitrate(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (this.mRemote.transact(15, parcelObtain, null, 1) || Stub.getDefaultImpl() == null) {
                        return;
                    }
                    Stub.getDefaultImpl().setBitrate(i);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ICodec iCodec) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iCodec == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCodec;
            return true;
        }

        public static ICodec getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
