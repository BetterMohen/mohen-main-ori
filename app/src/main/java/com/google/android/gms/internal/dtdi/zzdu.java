package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdu> CREATOR = new zzdv();
    private com.google.android.gms.dtdi.core.zzu zza;
    private IStatusCallback zzb;

    private zzdu() {
        throw null;
    }

    zzdu(com.google.android.gms.dtdi.core.zzu zzuVar, IBinder iBinder) {
        IStatusCallback iStatusCallbackAsInterface = IStatusCallback.Stub.asInterface(iBinder);
        this.zza = zzuVar;
        this.zzb = iStatusCallbackAsInterface;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdu) {
            zzdu zzduVar = (zzdu) obj;
            if (Objects.equals(this.zza, zzduVar.zza) && Objects.equals(this.zzb, zzduVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeIBinder(parcel, 2, this.zzb.asBinder(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    final /* synthetic */ void zza(com.google.android.gms.dtdi.core.zzu zzuVar) {
        this.zza = zzuVar;
    }

    final /* synthetic */ void zzb(IStatusCallback iStatusCallback) {
        this.zzb = iStatusCallback;
    }

    /* synthetic */ zzdu(byte[] bArr) {
    }
}
