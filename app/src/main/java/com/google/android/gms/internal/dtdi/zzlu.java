package com.google.android.gms.internal.dtdi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzlu implements Iterator {
    final /* synthetic */ zzlw zza;
    private int zzb;

    /* synthetic */ zzlu(zzlw zzlwVar, byte[] bArr) {
        Objects.requireNonNull(zzlwVar);
        this.zza = zzlwVar;
        this.zzb = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzlw zzlwVar = this.zza;
        zzlwVar.zzd();
        return this.zzb + 1 < zzlwVar.zzg();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzlw zzlwVar = this.zza;
        zzlwVar.zzd();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.zzb + 1;
        this.zzb = i;
        return (zzlt) zzlwVar.zzf()[i];
    }
}
