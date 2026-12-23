package com.google.android.gms.internal.dtdi;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zziz extends zzja {
    final /* synthetic */ zzjf zza;
    private int zzb;
    private final int zzc;

    zziz(zzjf zzjfVar) {
        Objects.requireNonNull(zzjfVar);
        this.zza = zzjfVar;
        this.zzb = 0;
        this.zzc = zzjfVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjc
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zza(i);
    }
}
