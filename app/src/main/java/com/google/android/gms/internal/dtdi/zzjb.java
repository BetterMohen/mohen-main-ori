package com.google.android.gms.internal.dtdi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzjb extends zzjd {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    zzjb(byte[] bArr, int i, int i2) {
        super(null);
        zzl(i, i + i2, bArr.length);
        this.zzb = bArr;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    final byte zza(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    public final zzjf zzc(int i, int i2) {
        int iZzl = zzl(i, i2, this.zzd);
        return iZzl == 0 ? zzjf.zza : new zzjb(this.zzb, this.zzc + i, iZzl);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final void zzd(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, this.zzc, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    final void zze(zziy zziyVar) throws IOException {
        ((zzji) zziyVar).zzr(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final boolean zzf(zzjf zzjfVar) {
        boolean z = zzjfVar instanceof zzje;
        if (!z && !(zzjfVar instanceof zzjb)) {
            return zzjfVar.zzf(this);
        }
        int i = this.zzd;
        if (i > zzjfVar.zzb()) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i <= zzjfVar.zzb()) {
            if (z) {
                return zzjf.zzm(this.zzb, this.zzc, ((zzje) zzjfVar).zzh(), 0, i);
            }
            if (zzjfVar instanceof zzjb) {
                zzjb zzjbVar = (zzjb) zzjfVar;
                return zzjf.zzm(this.zzb, this.zzc, zzjbVar.zzb, zzjbVar.zzc, i);
            }
            zzjf zzjfVarZzc = zzjfVar.zzc(0, i);
            int i2 = this.zzc;
            return zzjfVarZzc.equals(zzc(i2, i + i2));
        }
        int iZzb = zzjfVar.zzb();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iZzb).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(iZzb);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final int zzg(int i, int i2, int i3) {
        return zzkq.zzb(i, this.zzb, this.zzc, i3);
    }

    final /* synthetic */ byte[] zzh() {
        return this.zzb;
    }

    final /* synthetic */ int zzi() {
        return this.zzc;
    }
}
