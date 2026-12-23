package com.google.android.gms.internal.dtdi;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzkr implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzkt zzktVar = (zzkt) this.zza.getValue();
        if (zzktVar == null) {
            return null;
        }
        return zzktVar.zza();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzlh)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.zza;
        zzlh zzlhVar = ((zzkt) entry.getValue()).zza;
        entry.setValue(new zzkt((zzlh) obj));
        return zzlhVar;
    }

    public final zzkt zza() {
        return (zzkt) this.zza.getValue();
    }
}
