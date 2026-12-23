package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.WakeUpRequest;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdx> CREATOR = new zzdy();
    private com.google.android.gms.dtdi.core.zzu zza;
    private zzgx zzb;
    private zzgd zzc;
    private WakeUpRequest zzd;
    private zzhd zze;
    private IStatusCallback zzf;

    private zzdx() {
        throw null;
    }

    zzdx(com.google.android.gms.dtdi.core.zzu zzuVar, IBinder iBinder, IBinder iBinder2, WakeUpRequest wakeUpRequest, IBinder iBinder3, IBinder iBinder4) {
        zzgx zzgvVar;
        zzgd zzgbVar;
        zzhd zzhbVar = null;
        if (iBinder == null) {
            zzgvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnPayloadReceivedCallback");
            zzgvVar = iInterfaceQueryLocalInterface instanceof zzgx ? (zzgx) iInterfaceQueryLocalInterface : new zzgv(iBinder);
        }
        if (iBinder2 == null) {
            zzgbVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IChannelInfoStatusCallback");
            zzgbVar = iInterfaceQueryLocalInterface2 instanceof zzgd ? (zzgd) iInterfaceQueryLocalInterface2 : new zzgb(iBinder2);
        }
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnWakeupCompletedListener");
            zzhbVar = iInterfaceQueryLocalInterface3 instanceof zzhd ? (zzhd) iInterfaceQueryLocalInterface3 : new zzhb(iBinder3);
        }
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder4);
        this.zza = zzuVar;
        this.zzb = zzgvVar;
        this.zzc = zzgbVar;
        this.zzd = wakeUpRequest;
        this.zze = zzhbVar;
        this.zzf = iStatusCallbackAsInterface;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdx) {
            zzdx zzdxVar = (zzdx) obj;
            if (Objects.equals(this.zza, zzdxVar.zza) && Objects.equals(this.zzb, zzdxVar.zzb) && Objects.equals(this.zzc, zzdxVar.zzc) && Objects.equals(this.zzd, zzdxVar.zzd) && Objects.equals(this.zze, zzdxVar.zze) && Objects.equals(this.zzf, zzdxVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        zzgx zzgxVar = this.zzb;
        SafeParcelWriter.writeIBinder(parcel, 2, zzgxVar == null ? null : zzgxVar.asBinder(), false);
        zzgd zzgdVar = this.zzc;
        SafeParcelWriter.writeIBinder(parcel, 3, zzgdVar == null ? null : zzgdVar.asBinder(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzd, i, false);
        zzhd zzhdVar = this.zze;
        SafeParcelWriter.writeIBinder(parcel, 5, zzhdVar == null ? null : zzhdVar.asBinder(), false);
        IStatusCallback iStatusCallback = this.zzf;
        SafeParcelWriter.writeIBinder(parcel, 6, iStatusCallback != null ? iStatusCallback.asBinder() : null, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(zzgx zzgxVar) {
        this.zzb = zzgxVar;
    }

    final /* synthetic */ void zzc(zzgd zzgdVar) {
        this.zzc = zzgdVar;
    }

    final /* synthetic */ void zzd(WakeUpRequest wakeUpRequest) {
        this.zzd = wakeUpRequest;
    }

    final /* synthetic */ void zze(zzhd zzhdVar) {
        this.zze = zzhdVar;
    }

    final /* synthetic */ void zzf(IStatusCallback iStatusCallback) {
        this.zzf = iStatusCallback;
    }

    /* synthetic */ zzdx(byte[] bArr) {
    }
}
