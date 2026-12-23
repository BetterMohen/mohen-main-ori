package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.ChannelInfo;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhj> CREATOR = new zzhk();
    private com.google.android.gms.dtdi.core.zzu zza;
    private zzgx zzb;
    private IStatusCallback zzc;
    private String zzd;
    private ChannelInfo zze;

    private zzhj() {
        throw null;
    }

    zzhj(com.google.android.gms.dtdi.core.zzu zzuVar, IBinder iBinder, IBinder iBinder2, String str, ChannelInfo channelInfo) {
        zzgx zzgvVar;
        if (iBinder == null) {
            zzgvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnPayloadReceivedCallback");
            zzgvVar = iInterfaceQueryLocalInterface instanceof zzgx ? (zzgx) iInterfaceQueryLocalInterface : new zzgv(iBinder);
        }
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder2);
        this.zza = zzuVar;
        this.zzb = zzgvVar;
        this.zzc = iStatusCallbackAsInterface;
        this.zzd = str;
        this.zze = channelInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhj) {
            zzhj zzhjVar = (zzhj) obj;
            if (Objects.equals(this.zza, zzhjVar.zza) && Objects.equals(this.zzb, zzhjVar.zzb) && Objects.equals(this.zzc, zzhjVar.zzc) && Objects.equals(this.zzd, zzhjVar.zzd) && Objects.equals(this.zze, zzhjVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeIBinder(parcel, 2, this.zzb.asBinder(), false);
        SafeParcelWriter.writeIBinder(parcel, 3, this.zzc.asBinder(), false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zze, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(zzgx zzgxVar) {
        this.zzb = zzgxVar;
    }

    final /* synthetic */ void zzc(IStatusCallback iStatusCallback) {
        this.zzc = iStatusCallback;
    }

    final /* synthetic */ void zzd(String str) {
        this.zzd = str;
    }

    final /* synthetic */ void zze(ChannelInfo channelInfo) {
        this.zze = channelInfo;
    }

    /* synthetic */ zzhj(byte[] bArr) {
    }
}
