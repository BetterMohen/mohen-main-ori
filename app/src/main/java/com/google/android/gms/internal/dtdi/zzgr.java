package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dtdi.core.ConnectionCapabilities;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgr extends zzdn implements zzgt {
    zzgr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dtdi.core.internal.IOnConnectionCapabilitiesChangedListener");
    }

    @Override // com.google.android.gms.internal.dtdi.zzgt
    public final void zzb(ConnectionCapabilities connectionCapabilities) throws RemoteException {
        throw null;
    }
}
