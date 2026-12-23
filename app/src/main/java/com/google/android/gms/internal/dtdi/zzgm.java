package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.ApiAvailability;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgm extends zzdn implements zzgo {
    zzgm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dtdi.core.internal.IGetApiAvailabilityCallback");
    }

    @Override // com.google.android.gms.internal.dtdi.zzgo
    public final void zzb(Status status, ApiAvailability apiAvailability) throws RemoteException {
        throw null;
    }
}
