package com.google.android.gms.internal.dtdi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zziv {
    public int zza;
    public long zzb;
    public Object zzc;
    public final zzjs zzd;
    public int zze;

    zziv() {
        int i = zzjs.zzb;
        int i2 = zziu.zza;
        this.zzd = zzjs.zza;
    }

    static /* synthetic */ String zza(int i, int i2, byte b, String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + b + String.valueOf(i).length());
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i);
        return sb.toString();
    }

    zziv(zzjs zzjsVar) {
        Objects.requireNonNull(zzjsVar);
        this.zzd = zzjsVar;
    }
}
