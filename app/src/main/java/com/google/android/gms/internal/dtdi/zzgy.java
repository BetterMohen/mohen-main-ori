package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dtdi.core.ScanResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgy extends zzdn implements zzha {
    zzgy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dtdi.core.internal.IOnScanResultListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzha
    public final void zzb(ScanResult scanResult) throws RemoteException {
        throw null;
    }
}
