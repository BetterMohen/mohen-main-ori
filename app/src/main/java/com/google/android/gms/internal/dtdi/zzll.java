package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzll implements zzlr {
    private final zzlh zza;
    private final zzma zzb;
    private final boolean zzc;
    private final zzjt zzd;

    private zzll(zzma zzmaVar, zzjt zzjtVar, zzlh zzlhVar) {
        this.zzb = zzmaVar;
        this.zzc = zzlhVar instanceof zzkd;
        this.zzd = zzjtVar;
        this.zza = zzlhVar;
    }

    static zzll zzg(zzma zzmaVar, zzjt zzjtVar, zzlh zzlhVar) {
        return new zzll(zzmaVar, zzjtVar, zzlhVar);
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final Object zza() {
        zzlh zzlhVar = this.zza;
        return zzlhVar instanceof zzkg ? ((zzkg) zzlhVar).zzw() : zzlhVar.zzL().zzt();
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzkg) obj).zzc.equals(((zzkg) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzkd) obj).zzb.equals(((zzkd) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final int zzc(Object obj) {
        int iHashCode = ((zzkg) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzkd) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzd(Object obj, Object obj2) {
        zzls.zzB(this.zzb, obj, obj2);
        if (this.zzc) {
            zzls.zzA(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final int zze(Object obj) {
        int iZze;
        int iZzh = ((zzkg) obj).zzc.zzh();
        if (!this.zzc) {
            return iZzh;
        }
        zzlw zzlwVar = ((zzkd) obj).zzb.zza;
        int size = zzlwVar.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryZzb = zzlwVar.zzb(i2);
            zzlt zzltVar = (zzlt) entryZzb;
            zzjw zzjwVarZza = zzltVar.zza();
            Object value = entryZzb.getValue();
            if (zzjwVarZza.zzc() != zzmo.MESSAGE || zzjwVarZza.zzd() || zzjwVarZza.zze()) {
                iZze = zzjx.zze(zzjwVarZza, value);
            } else if (value instanceof zzkt) {
                iZze = ((zzkt) value).zzc(zzltVar.zza().zza());
            } else {
                int iZza = zzltVar.zza().zza();
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(iZza) * 9;
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
                int iZzD = ((zzlh) value).zzD();
                int i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                iZze = i3 + i3 + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzD) * 9)) >>> 6) + iZzD;
            }
            i += iZze;
        }
        return iZzh + i;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzf(Object obj, zzjm zzjmVar) throws IOException {
        Iterator itZzc = ((zzkd) obj).zzb.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzjw zzjwVar = (zzjw) entry.getKey();
            if (zzjwVar.zzc() != zzmo.MESSAGE || zzjwVar.zzd() || zzjwVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzkr) {
                zzjmVar.zzv(zzjwVar.zza(), ((zzkr) entry).zza().zzb());
            } else {
                zzjmVar.zzv(zzjwVar.zza(), entry.getValue());
            }
        }
        ((zzkg) obj).zzc.zzf(zzjmVar);
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zziv zzivVar) throws IOException {
        zzkg zzkgVar = (zzkg) obj;
        if (zzkgVar.zzc == zzmb.zza()) {
            zzkgVar.zzc = zzmb.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzj(Object obj) {
        ((zzkg) obj).zzc.zzd();
        ((zzkd) obj).zzb.zzb();
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final boolean zzk(Object obj) {
        return ((zzkd) obj).zzb.zzd();
    }
}
