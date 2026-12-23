package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dtdi.core.ConnectionCapabilities;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgs extends zzdo implements zzgt {
    public zzgs() {
        super("com.google.android.gms.dtdi.core.internal.IOnConnectionCapabilitiesChangedListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        ConnectionCapabilities connectionCapabilities = (ConnectionCapabilities) zzdp.zza(parcel, ConnectionCapabilities.CREATOR);
        zzdp.zzc(parcel);
        zzb(connectionCapabilities);
        return true;
    }
}
