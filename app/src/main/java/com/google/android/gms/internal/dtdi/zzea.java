package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.dtdi.core.WakeUpRequest;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzea extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzea> CREATOR = new zzeb();
    private zzih zza;
    private long zzb;
    private zzgg zzc;
    private WakeUpRequest zzd;
    private AnalyticsInfo zze;
    private int zzf;

    private zzea() {
        throw null;
    }

    zzea(zzih zzihVar, long j, IBinder iBinder, WakeUpRequest wakeUpRequest, AnalyticsInfo analyticsInfo, int i) {
        zzgg zzgeVar;
        if (iBinder == null) {
            zzgeVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.ICreateDevicePickerIntentCallback");
            zzgeVar = iInterfaceQueryLocalInterface instanceof zzgg ? (zzgg) iInterfaceQueryLocalInterface : new zzge(iBinder);
        }
        this.zza = zzihVar;
        this.zzb = j;
        this.zzc = zzgeVar;
        this.zzd = wakeUpRequest;
        this.zze = analyticsInfo;
        this.zzf = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzea) {
            zzea zzeaVar = (zzea) obj;
            if (Objects.equals(this.zza, zzeaVar.zza) && Objects.equals(Long.valueOf(this.zzb), Long.valueOf(zzeaVar.zzb)) && Objects.equals(this.zzc, zzeaVar.zzc) && Objects.equals(this.zzd, zzeaVar.zzd) && Objects.equals(this.zze, zzeaVar.zze) && Objects.equals(Integer.valueOf(this.zzf), Integer.valueOf(zzeaVar.zzf))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Long.valueOf(this.zzb), this.zzc, this.zzd, this.zze, Integer.valueOf(this.zzf));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        zzgg zzggVar = this.zzc;
        SafeParcelWriter.writeIBinder(parcel, 3, zzggVar == null ? null : zzggVar.asBinder(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzd, i, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zze, i, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(zzih zzihVar) {
        this.zza = zzihVar;
    }

    final /* synthetic */ void zzb(zzgg zzggVar) {
        this.zzc = zzggVar;
    }

    final /* synthetic */ void zzc(WakeUpRequest wakeUpRequest) {
        this.zzd = wakeUpRequest;
    }

    final /* synthetic */ void zzd(AnalyticsInfo analyticsInfo) {
        this.zze = analyticsInfo;
    }

    final /* synthetic */ void zze(int i) {
        this.zzf = i;
    }

    /* synthetic */ zzea(byte[] bArr) {
    }
}
