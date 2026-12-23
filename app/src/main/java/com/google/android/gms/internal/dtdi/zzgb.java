package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.ChannelInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgb extends zzdn implements zzgd {
    zzgb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dtdi.core.internal.IChannelInfoStatusCallback");
    }

    @Override // com.google.android.gms.internal.dtdi.zzgd
    public final void zzb(Status status, ChannelInfo channelInfo) throws RemoteException {
        throw null;
    }
}
