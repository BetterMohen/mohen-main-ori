package com.google.android.gms.internal.dtdi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzlo {
    private static final zzlo zza = new zzlo();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    private zzlo() {
        zzka.zza();
    }

    static zzlo zza() {
        return zza;
    }

    private <T extends zzkg> zzlr<T> zzc(Class<T> cls) {
        zzlr<T> zzlrVarZzl;
        int i = zziu.zza;
        if (!zzkg.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            String.valueOf(name);
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(name)));
        }
        try {
            zzlf zzlfVar = (zzlf) zzkg.zzE(cls.asSubclass(zzkg.class)).zze(3, null, null);
            if (zzlfVar.zza()) {
                zzlrVarZzl = zzll.zzg(zzls.zzy(), zzjv.zza(), zzlfVar.zzb());
            } else {
                zzlrVarZzl = zzlk.zzl(cls, zzlfVar, zzln.zza(), zzkz.zza(), zzls.zzy(), zzlfVar.zzc() + (-1) != 1 ? zzjv.zza() : null, zzle.zza());
            }
            zzlr<T> zzlrVar = (zzlr) this.zzb.putIfAbsent(cls, zzlrVarZzl);
            return zzlrVar != null ? zzlrVar : zzlrVarZzl;
        } catch (Exception e) {
            String name2 = cls.getName();
            String.valueOf(name2);
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(name2)), e);
        }
    }

    final zzlr zzb(Class cls) {
        Object obj = this.zzb.get(cls);
        return obj == null ? zzc(cls) : (zzlr) obj;
    }
}
