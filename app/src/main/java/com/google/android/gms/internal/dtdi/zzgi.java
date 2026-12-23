package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgi extends zzdo implements zzgj {
    public zzgi() {
        super("com.google.android.gms.dtdi.core.internal.IDeviceAvailabilityListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        int i3 = zzdp.zza;
        boolean z = parcel.readInt() != 0;
        zzdp.zzc(parcel);
        zzb(z);
        return true;
    }
}
