package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.ChannelInfo;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdr> CREATOR = new zzds();
    private com.google.android.gms.dtdi.core.zzu zza;
    private IStatusCallback zzb;
    private String zzc;
    private String zzd;
    private ChannelInfo zze;

    private zzdr() {
        throw null;
    }

    zzdr(com.google.android.gms.dtdi.core.zzu zzuVar, IBinder iBinder, String str, String str2, ChannelInfo channelInfo) {
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder);
        this.zza = zzuVar;
        this.zzb = iStatusCallbackAsInterface;
        this.zzc = str;
        this.zzd = str2;
        this.zze = channelInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdr) {
            zzdr zzdrVar = (zzdr) obj;
            if (Objects.equals(this.zza, zzdrVar.zza) && Objects.equals(this.zzb, zzdrVar.zzb) && Objects.equals(this.zzc, zzdrVar.zzc) && Objects.equals(this.zzd, zzdrVar.zzd) && Objects.equals(this.zze, zzdrVar.zze)) {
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
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zze, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(IStatusCallback iStatusCallback) {
        this.zzb = iStatusCallback;
    }

    final /* synthetic */ void zzc(String str) {
        this.zzc = str;
    }

    final /* synthetic */ void zzd(String str) {
        this.zzd = str;
    }

    final /* synthetic */ void zze(ChannelInfo channelInfo) {
        this.zze = channelInfo;
    }

    /* synthetic */ zzdr(byte[] bArr) {
    }
}
