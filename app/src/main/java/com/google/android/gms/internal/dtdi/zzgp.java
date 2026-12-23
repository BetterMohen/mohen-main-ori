package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgp extends zzdo implements zzgq {
    public zzgp() {
        super("com.google.android.gms.dtdi.core.internal.IGetPackageConfigurationCallback");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        Status status = (Status) zzdp.zza(parcel, Status.CREATOR);
        com.google.android.gms.dtdi.core.zzm zzmVar = (com.google.android.gms.dtdi.core.zzm) zzdp.zza(parcel, com.google.android.gms.dtdi.core.zzm.CREATOR);
        zzdp.zzc(parcel);
        zzb(status, zzmVar);
        return true;
    }
}
