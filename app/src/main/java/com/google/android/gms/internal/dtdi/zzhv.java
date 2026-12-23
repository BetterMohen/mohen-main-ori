package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.AlternateEndpoints;
import com.google.android.gms.dtdi.core.DeviceFilter;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhv> CREATOR = new zzhw();
    private DeviceFilter[] zza;
    private zzha zzb;
    private IStatusCallback zzc;
    private int zzd;
    private AlternateEndpoints zze;

    private zzhv() {
        throw null;
    }

    /* synthetic */ zzhv(byte[] bArr) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhv) {
            zzhv zzhvVar = (zzhv) obj;
            if (Arrays.equals(this.zza, zzhvVar.zza) && Objects.equals(this.zzb, zzhvVar.zzb) && Objects.equals(this.zzc, zzhvVar.zzc) && Objects.equals(Integer.valueOf(this.zzd), Integer.valueOf(zzhvVar.zzd)) && Objects.equals(this.zze, zzhvVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, this.zzc, Integer.valueOf(this.zzd), this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedArray(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeIBinder(parcel, 2, this.zzb.asBinder(), false);
        SafeParcelWriter.writeIBinder(parcel, 3, this.zzc.asBinder(), false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzd);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zze, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(DeviceFilter[] deviceFilterArr) {
        this.zza = deviceFilterArr;
    }

    final /* synthetic */ void zzb(zzha zzhaVar) {
        this.zzb = zzhaVar;
    }

    final /* synthetic */ void zzc(IStatusCallback iStatusCallback) {
        this.zzc = iStatusCallback;
    }

    final /* synthetic */ void zzd(int i) {
        this.zzd = i;
    }

    final /* synthetic */ void zze(AlternateEndpoints alternateEndpoints) {
        this.zze = alternateEndpoints;
    }

    zzhv(DeviceFilter[] deviceFilterArr, IBinder iBinder, IBinder iBinder2, int i, AlternateEndpoints alternateEndpoints) {
        zzha zzgyVar;
        if (iBinder == null) {
            zzgyVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IOnScanResultListener");
            zzgyVar = iInterfaceQueryLocalInterface instanceof zzha ? (zzha) iInterfaceQueryLocalInterface : new zzgy(iBinder);
        }
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder2);
        this.zza = deviceFilterArr;
        this.zzb = zzgyVar;
        this.zzc = iStatusCallbackAsInterface;
        this.zzd = i;
        this.zze = alternateEndpoints;
    }
}
