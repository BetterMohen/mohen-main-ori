package com.google.android.gms.internal.dtdi;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.ChannelInfo;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public interface zzgd extends IInterface {
    void zzb(Status status, ChannelInfo channelInfo) throws RemoteException;
}
