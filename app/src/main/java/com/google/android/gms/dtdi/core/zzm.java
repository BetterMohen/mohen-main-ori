package com.google.android.gms.dtdi.core;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "PackageConfigurationCreator")
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();

    @SafeParcelable.Field(getter = "getLoggingAvailability", m41id = 1)
    private final Bundle zza;

    @SafeParcelable.Field(getter = "getLogAllClientInfo", m41id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "getCookieBucketId", m41id = 3)
    private final Integer zzc;

    @SafeParcelable.Constructor
    public zzm(@SafeParcelable.Param(m42id = 1) Bundle loggingAvailability, @SafeParcelable.Param(m42id = 2) boolean z, @SafeParcelable.Param(m42id = 3) Integer num) {
        Intrinsics.checkNotNullParameter(loggingAvailability, "loggingAvailability");
        this.zza = loggingAvailability;
        this.zzb = z;
        this.zzc = num;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Bundle bundle = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeBundle(dest, 1, bundle, false);
        SafeParcelWriter.writeBoolean(dest, 2, this.zzb);
        SafeParcelWriter.writeIntegerObject(dest, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }

    public final Integer zza() {
        return this.zzc;
    }

    public final int zzb(int i) {
        return this.zza.getInt(String.valueOf(i), 0);
    }
}
