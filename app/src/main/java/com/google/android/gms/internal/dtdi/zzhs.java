package com.google.android.gms.internal.dtdi;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhs> CREATOR = new zzht();
    private ComponentName zza;
    private IStatusCallback zzb;
    private String zzc;

    private zzhs() {
        throw null;
    }

    zzhs(ComponentName componentName, IBinder iBinder, String str) {
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder);
        this.zza = componentName;
        this.zzb = iStatusCallbackAsInterface;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzhs) {
            zzhs zzhsVar = (zzhs) obj;
            if (Objects.equals(this.zza, zzhsVar.zza) && Objects.equals(this.zzb, zzhsVar.zzb) && Objects.equals(this.zzc, zzhsVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeIBinder(parcel, 2, this.zzb.asBinder(), false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(ComponentName componentName) {
        this.zza = componentName;
    }

    final /* synthetic */ void zzb(IStatusCallback iStatusCallback) {
        this.zzb = iStatusCallback;
    }

    final /* synthetic */ void zzc(String str) {
        this.zzc = null;
    }

    /* synthetic */ zzhs(byte[] bArr) {
    }
}
