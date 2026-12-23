package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgw extends zzdo implements zzgx {
    public zzgw() {
        super("com.google.android.gms.dtdi.core.internal.IOnPayloadReceivedCallback");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            String string = parcel.readString();
            IBinder strongBinder = parcel.readStrongBinder();
            byte[] bArrCreateByteArray = parcel.createByteArray();
            zzdp.zzc(parcel);
            zzb(string, strongBinder, bArrCreateByteArray);
        } else {
            if (i != 2) {
                return false;
            }
            String string2 = parcel.readString();
            zzdp.zzc(parcel);
            zzc(string2);
        }
        return true;
    }
}
