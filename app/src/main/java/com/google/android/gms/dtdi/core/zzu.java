package com.google.android.gms.dtdi.core;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "TokenWrapperCreator")
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();

    @SafeParcelable.Field(getter = "getToken", m41id = 1)
    private final IBinder zza;

    @SafeParcelable.Constructor
    public zzu(@SafeParcelable.Param(m42id = 1) IBinder token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.zza = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzu) && Intrinsics.areEqual(this.zza, ((zzu) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        IBinder iBinder = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(iBinder).length() + 20);
        sb.append("TokenWrapper(token=");
        sb.append(iBinder);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        IBinder iBinder = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeIBinder(dest, 1, iBinder, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
