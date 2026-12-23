package com.google.android.gms.internal.dtdi;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjs {
    static final zzjs zza = new zzjs(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile int zze = 1;
    private final Map zzd;

    zzjs() {
        this.zzd = new HashMap();
    }

    final boolean zza() {
        return false;
    }

    public final zzkf zzb(zzlh zzlhVar, int i) {
        return (zzkf) this.zzd.get(new zzjr(zzlhVar, i));
    }

    zzjs(boolean z) {
        this.zzd = Collections.emptyMap();
    }
}
