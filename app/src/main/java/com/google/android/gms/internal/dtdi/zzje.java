package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzje extends zzjd {
    private final byte[] zzb;

    zzje(byte[] bArr) {
        super(null);
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    final byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    public final int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    public final zzjf zzc(int i, int i2) {
        byte[] bArr = this.zzb;
        int iZzl = zzl(0, i2, bArr.length);
        return iZzl == 0 ? zzjf.zza : new zzjb(bArr, 0, iZzl);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final void zzd(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    final void zze(zziy zziyVar) throws IOException {
        byte[] bArr = this.zzb;
        ((zzji) zziyVar).zzr(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final boolean zzf(zzjf zzjfVar) {
        boolean z = zzjfVar instanceof zzje;
        if (z) {
            return Arrays.equals(this.zzb, ((zzje) zzjfVar).zzb);
        }
        boolean z2 = zzjfVar instanceof zzjb;
        if (!z2) {
            return zzjfVar.zzf(this);
        }
        byte[] bArr = this.zzb;
        int iZzb = zzjfVar.zzb();
        int length = bArr.length;
        if (length > iZzb) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= zzjfVar.zzb()) {
            if (z) {
                return zzjf.zzm(bArr, 0, ((zzje) zzjfVar).zzb, 0, length);
            }
            if (!z2) {
                return zzjfVar.zzc(0, length).equals(zzc(0, length));
            }
            zzjb zzjbVar = (zzjb) zzjfVar;
            return zzjf.zzm(bArr, 0, zzjbVar.zzh(), zzjbVar.zzi(), length);
        }
        int iZzb2 = zzjfVar.zzb();
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(iZzb2).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(iZzb2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.dtdi.zzjf
    protected final int zzg(int i, int i2, int i3) {
        return zzkq.zzb(i, this.zzb, 0, i3);
    }

    final /* synthetic */ byte[] zzh() {
        return this.zzb;
    }
}
