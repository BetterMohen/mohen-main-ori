package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzhc extends zzdo implements zzhd {
    public zzhc() {
        super("com.google.android.gms.dtdi.core.internal.IOnWakeupCompletedListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        int i3 = parcel.readInt();
        zzdp.zzc(parcel);
        zzb(i3);
        return true;
    }
}
