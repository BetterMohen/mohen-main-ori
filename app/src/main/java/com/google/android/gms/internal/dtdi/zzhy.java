package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.dtdi.core.DeviceFilter;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhy> CREATOR = new zzhz();
    private DeviceFilter[] zza;
    private zzgj zzb;
    private int zzc;
    private IStatusCallback zzd;
    private AnalyticsInfo zze;

    private zzhy() {
        throw null;
    }

    /* synthetic */ zzhy(byte[] bArr) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhy) {
            zzhy zzhyVar = (zzhy) obj;
            if (Arrays.equals(this.zza, zzhyVar.zza) && Objects.equals(this.zzb, zzhyVar.zzb) && Objects.equals(Integer.valueOf(this.zzc), Integer.valueOf(zzhyVar.zzc)) && Objects.equals(this.zzd, zzhyVar.zzd) && Objects.equals(this.zze, zzhyVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, Integer.valueOf(this.zzc), this.zzd, this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedArray(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeIBinder(parcel, 2, this.zzb.asBinder(), false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeIBinder(parcel, 4, this.zzd.asBinder(), false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zze, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(DeviceFilter[] deviceFilterArr) {
        this.zza = deviceFilterArr;
    }

    final /* synthetic */ void zzb(zzgj zzgjVar) {
        this.zzb = zzgjVar;
    }

    final /* synthetic */ void zzc(int i) {
        this.zzc = i;
    }

    final /* synthetic */ void zzd(IStatusCallback iStatusCallback) {
        this.zzd = iStatusCallback;
    }

    final /* synthetic */ void zze(AnalyticsInfo analyticsInfo) {
        this.zze = analyticsInfo;
    }

    zzhy(DeviceFilter[] deviceFilterArr, IBinder iBinder, int i, IBinder iBinder2, AnalyticsInfo analyticsInfo) {
        zzgj zzghVar;
        if (iBinder == null) {
            zzghVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dtdi.core.internal.IDeviceAvailabilityListener");
            zzghVar = iInterfaceQueryLocalInterface instanceof zzgj ? (zzgj) iInterfaceQueryLocalInterface : new zzgh(iBinder);
        }
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder2);
        this.zza = deviceFilterArr;
        this.zzb = zzghVar;
        this.zzc = i;
        this.zzd = iStatusCallbackAsInterface;
        this.zze = analyticsInfo;
    }
}
