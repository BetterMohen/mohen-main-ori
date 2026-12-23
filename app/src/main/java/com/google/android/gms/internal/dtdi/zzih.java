package com.google.android.gms.internal.dtdi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dtdi.core.DeviceFilter;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "DiscoveryParamsCreator")
public final class zzih extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzih> CREATOR = new zzii();

    @SafeParcelable.Field(getter = "getFilters", m41id = 1)
    private final DeviceFilter[] zza;

    @SafeParcelable.Field(getter = "getAllowMultipleSelection", m41id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(defaultValue = LatexConstant.Num_0, getter = "getFeature", m41id = 3)
    private final int zzc;

    @SafeParcelable.Constructor
    public zzih(@SafeParcelable.Param(m42id = 1) DeviceFilter[] filters, @SafeParcelable.Param(m42id = 2) boolean z, @SafeParcelable.Param(m42id = 3) int i) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.zza = filters;
        this.zzb = z;
        this.zzc = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        DeviceFilter[] deviceFilterArr = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeTypedArray(dest, 1, deviceFilterArr, i, false);
        SafeParcelWriter.writeBoolean(dest, 2, this.zzb);
        SafeParcelWriter.writeInt(dest, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
