package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dtdi.core.ScanResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgz extends zzdo implements zzha {
    public zzgz() {
        super("com.google.android.gms.dtdi.core.internal.IOnScanResultListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzdo
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        ScanResult scanResult = (ScanResult) zzdp.zza(parcel, ScanResult.CREATOR);
        zzdp.zzc(parcel);
        zzb(scanResult);
        return true;
    }
}
