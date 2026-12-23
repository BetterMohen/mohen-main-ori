package com.google.android.gms.internal.dtdi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzjl extends zziy {
    Object zza;

    private zzjl() {
        throw null;
    }

    /* synthetic */ zzjl(byte[] bArr) {
    }

    public abstract void zza(int i, int i2) throws IOException;

    public abstract void zzb(int i, int i2) throws IOException;

    public abstract void zzc(int i, int i2) throws IOException;

    public abstract void zzd(int i, int i2) throws IOException;

    public abstract void zze(int i, long j) throws IOException;

    public abstract void zzf(int i, long j) throws IOException;

    public abstract void zzg(int i, boolean z) throws IOException;

    public abstract void zzh(int i, String str) throws IOException;

    public abstract void zzi(int i, zzjf zzjfVar) throws IOException;

    public abstract void zzj(int i, zzlh zzlhVar) throws IOException;

    public abstract void zzk(int i, zzjf zzjfVar) throws IOException;

    public abstract void zzl(byte b) throws IOException;

    public abstract void zzm(int i) throws IOException;

    public abstract void zzn(int i) throws IOException;

    public abstract void zzo(int i) throws IOException;

    public abstract void zzp(long j) throws IOException;

    public abstract void zzq(long j) throws IOException;

    public abstract int zzt();

    public final void zzu() {
        if (zzt() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (zzt() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }
}
