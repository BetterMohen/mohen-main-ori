package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.ChannelInfo;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhp> CREATOR = new zzhq();
    private com.google.android.gms.dtdi.core.zzu zza;
    private byte[] zzb;
    private IStatusCallback zzc;
    private String zzd;
    private ChannelInfo zze;

    private zzhp() {
        throw null;
    }

    zzhp(com.google.android.gms.dtdi.core.zzu zzuVar, byte[] bArr, IBinder iBinder, String str, ChannelInfo channelInfo) {
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder);
        this.zza = zzuVar;
        this.zzb = bArr;
        this.zzc = iStatusCallbackAsInterface;
        this.zzd = str;
        this.zze = channelInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhp) {
            zzhp zzhpVar = (zzhp) obj;
            if (Objects.equals(this.zza, zzhpVar.zza) && Arrays.equals(this.zzb, zzhpVar.zzb) && Objects.equals(this.zzc, zzhpVar.zzc) && Objects.equals(this.zzd, zzhpVar.zzd) && Objects.equals(this.zze, zzhpVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(Arrays.hashCode(this.zzb)), this.zzc, this.zzd, this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeIBinder(parcel, 3, this.zzc.asBinder(), false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zze, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(byte[] bArr) {
        this.zzb = bArr;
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

    /* synthetic */ zzhp(byte[] bArr) {
    }
}
