package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.ConnectionCapabilities;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhm> CREATOR = new zzhn();
    private com.google.android.gms.dtdi.core.zzu zza;
    private ConnectionCapabilities zzb;
    private zzgt zzc;
    private IStatusCallback zzd;
    private zzgu zze;

    private zzhm() {
        throw null;
    }

    zzhm(com.google.android.gms.dtdi.core.zzu zzuVar, ConnectionCapabilities connectionCapabilities, IBinder iBinder, IBinder iBinder2, IBinder iBinder3) {
        zzgt zzgrVar;
        zzgu zzguVar = null;
        if (iBinder == null) {
            zzgrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnConnectionCapabilitiesChangedListener");
            zzgrVar = iInterfaceQueryLocalInterface instanceof zzgt ? (zzgt) iInterfaceQueryLocalInterface : new zzgr(iBinder);
        }
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder3.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnConnectionCapabilitiesZeroPartyChangedListener");
            zzguVar = iInterfaceQueryLocalInterface2 instanceof zzgu ? (zzgu) iInterfaceQueryLocalInterface2 : new zzgu(iBinder3);
        }
        this.zza = zzuVar;
        this.zzb = connectionCapabilities;
        this.zzc = zzgrVar;
        this.zzd = iStatusCallbackAsInterface;
        this.zze = zzguVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhm) {
            zzhm zzhmVar = (zzhm) obj;
            if (Objects.equals(this.zza, zzhmVar.zza) && Objects.equals(this.zzb, zzhmVar.zzb) && Objects.equals(this.zzc, zzhmVar.zzc) && Objects.equals(this.zzd, zzhmVar.zzd) && Objects.equals(this.zze, zzhmVar.zze)) {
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
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i, false);
        zzgt zzgtVar = this.zzc;
        SafeParcelWriter.writeIBinder(parcel, 3, zzgtVar == null ? null : zzgtVar.asBinder(), false);
        IStatusCallback iStatusCallback = this.zzd;
        SafeParcelWriter.writeIBinder(parcel, 4, iStatusCallback == null ? null : iStatusCallback.asBinder(), false);
        zzgu zzguVar = this.zze;
        SafeParcelWriter.writeIBinder(parcel, 5, zzguVar != null ? zzguVar.asBinder() : null, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(ConnectionCapabilities connectionCapabilities) {
        this.zzb = connectionCapabilities;
    }

    final /* synthetic */ void zzc(zzgt zzgtVar) {
        this.zzc = zzgtVar;
    }

    final /* synthetic */ void zzd(IStatusCallback iStatusCallback) {
        this.zzd = iStatusCallback;
    }

    /* synthetic */ zzhm(byte[] bArr) {
    }
}
