package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "PackageConfigurationParamsCreator")
public final class zzhg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhg> CREATOR = new zzhh();

    @SafeParcelable.Field(getter = "getApiSurfaces", m41id = 1)
    private final ArrayList zza;

    @SafeParcelable.Field(getter = "getCallback", m41id = 2)
    private final IBinder zzb;

    @SafeParcelable.Constructor
    public zzhg(@SafeParcelable.Param(m42id = 1) ArrayList apiSurfaces, @SafeParcelable.Param(m42id = 2) IBinder callback) {
        Intrinsics.checkNotNullParameter(apiSurfaces, "apiSurfaces");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.zza = apiSurfaces;
        this.zzb = callback;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ArrayList arrayList = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeIntegerList(dest, 1, arrayList, false);
        SafeParcelWriter.writeIBinder(dest, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
