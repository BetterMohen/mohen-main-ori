package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzjm {
    private final zzjl zza;

    private zzjm(zzjl zzjlVar) {
        this.zza = zzjlVar;
        zzjlVar.zza = this;
    }

    public static zzjm zza(zzjl zzjlVar) {
        Object obj = zzjlVar.zza;
        return obj != null ? (zzjm) obj : new zzjm(zzjlVar);
    }

    public final void zzG(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzi(i, (zzjf) list.get(i2));
        }
    }

    public final void zzb(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    public final void zzc(int i, long j) throws IOException {
        this.zza.zze(i, j);
    }

    public final void zzd(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    public final void zze(int i, float f) throws IOException {
        this.zza.zzd(i, Float.floatToRawIntBits(f));
    }

    public final void zzf(int i, double d) throws IOException {
        this.zza.zzf(i, Double.doubleToRawLongBits(d));
    }

    public final void zzg(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    public final void zzh(int i, long j) throws IOException {
        this.zza.zze(i, j);
    }

    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    public final void zzj(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    public final void zzl(int i, boolean z) throws IOException {
        this.zza.zzg(i, z);
    }

    public final void zzm(int i, String str) throws IOException {
        this.zza.zzh(i, str);
    }

    public final void zzn(int i, zzjf zzjfVar) throws IOException {
        this.zza.zzi(i, zzjfVar);
    }

    public final void zzo(int i, int i2) throws IOException {
        this.zza.zzc(i, i2);
    }

    public final void zzp(int i, int i2) throws IOException {
        this.zza.zzc(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void zzq(int i, long j) throws IOException {
        this.zza.zze(i, (j >> 63) ^ (j + j));
    }

    public final void zzr(int i, Object obj, zzlr zzlrVar) throws IOException {
        zzjl zzjlVar = this.zza;
        zzir zzirVar = (zzir) obj;
        zzjlVar.zza(i, 2);
        zzjlVar.zzn(zzirVar.zzq(zzlrVar));
        zzlrVar.zzf(zzirVar, this);
    }

    public final void zzs(int i, Object obj, zzlr zzlrVar) throws IOException {
        zzjl zzjlVar = this.zza;
        zzjlVar.zza(i, 3);
        zzlrVar.zzf((zzir) obj, this);
        zzjlVar.zza(i, 4);
    }

    @Deprecated
    public final void zzt(int i) throws IOException {
        this.zza.zza(i, 3);
    }

    @Deprecated
    public final void zzu(int i) throws IOException {
        this.zza.zza(i, 4);
    }

    public final void zzv(int i, Object obj) throws IOException {
        if (obj instanceof zzjf) {
            this.zza.zzk(i, (zzjf) obj);
        } else {
            this.zza.zzj(i, (zzlh) obj);
        }
    }

    public final void zzF(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkx)) {
            while (i2 < list.size()) {
                this.zza.zzh(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzkx zzkxVar = (zzkx) list;
        while (i2 < list.size()) {
            Object objZza = zzkxVar.zza();
            if (objZza instanceof String) {
                this.zza.zzh(i, (String) objZza);
            } else {
                this.zza.zzi(i, (zzjf) objZza);
            }
            i2++;
        }
    }

    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzla)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzq(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzla zzlaVar = (zzla) list;
        if (!z) {
            while (i2 < zzlaVar.size()) {
                this.zza.zzf(i, zzlaVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzlaVar.size(); i6++) {
            zzlaVar.zzd(i6);
            i5 += 8;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzlaVar.size()) {
            zzjlVar2.zzq(zzlaVar.zzd(i2));
            i2++;
        }
    }

    public final void zzx(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzo(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                this.zza.zzd(i, zzkhVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzkhVar.size(); i6++) {
            zzkhVar.zzf(i6);
            i5 += 4;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzkhVar.size()) {
            zzjlVar2.zzo(zzkhVar.zzf(i2));
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzix)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzl(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzix zzixVar = (zzix) list;
        if (!z) {
            while (i2 < zzixVar.size()) {
                this.zza.zzg(i, zzixVar.zze(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzixVar.size(); i6++) {
            zzixVar.zze(i6);
            i5++;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzixVar.size()) {
            zzjlVar2.zzl(zzixVar.zze(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void zzH(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzc(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzjlVar.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzjlVar.zzn(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                this.zza.zzc(i, zzkhVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzkhVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(zzkhVar.zzf(i4)) * 9)) >>> 6;
        }
        zzjlVar2.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzkhVar.size()) {
            zzjlVar2.zzn(zzkhVar.zzf(i2));
            i2++;
        }
    }

    public final void zzw(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzjlVar.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzjlVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                this.zza.zzb(i, zzkhVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzkhVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzkhVar.zzf(i4)) * 9)) >>> 6;
        }
        zzjlVar2.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzkhVar.size()) {
            zzjlVar2.zzm(zzkhVar.zzf(i2));
            i2++;
        }
    }

    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzla)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            zzjlVar.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzjlVar.zzp(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzla zzlaVar = (zzla) list;
        if (!z) {
            while (i2 < zzlaVar.size()) {
                this.zza.zze(i, zzlaVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzlaVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzlaVar.zzd(i4)) * 9)) >>> 6;
        }
        zzjlVar2.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzlaVar.size()) {
            zzjlVar2.zzp(zzlaVar.zzd(i2));
            i2++;
        }
    }

    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjz)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzo(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzjz zzjzVar = (zzjz) list;
        if (!z) {
            while (i2 < zzjzVar.size()) {
                this.zza.zzd(i, Float.floatToRawIntBits(zzjzVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjzVar.size(); i6++) {
            zzjzVar.zze(i6);
            i5 += 4;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzjzVar.size()) {
            zzjlVar2.zzo(Float.floatToRawIntBits(zzjzVar.zze(i2)));
            i2++;
        }
    }

    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzq(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (!z) {
            while (i2 < zzjnVar.size()) {
                this.zza.zzf(i, Double.doubleToRawLongBits(zzjnVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
            zzjnVar.zze(i6);
            i5 += 8;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzjnVar.size()) {
            zzjlVar2.zzq(Double.doubleToRawLongBits(zzjnVar.zze(i2)));
            i2++;
        }
    }

    public final void zzI(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzo(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                this.zza.zzd(i, zzkhVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzkhVar.size(); i6++) {
            zzkhVar.zzf(i6);
            i5 += 4;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzkhVar.size()) {
            zzjlVar2.zzo(zzkhVar.zzf(i2));
            i2++;
        }
    }

    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzla)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzjlVar.zzn(i3);
            while (i2 < list.size()) {
                zzjlVar.zzq(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzla zzlaVar = (zzla) list;
        if (!z) {
            while (i2 < zzlaVar.size()) {
                this.zza.zzf(i, zzlaVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzlaVar.size(); i6++) {
            zzlaVar.zzd(i6);
            i5 += 8;
        }
        zzjlVar2.zzn(i5);
        while (i2 < zzlaVar.size()) {
            zzjlVar2.zzq(zzlaVar.zzd(i2));
            i2++;
        }
    }

    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzjlVar.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzjlVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                this.zza.zzb(i, zzkhVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzkhVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzkhVar.zzf(i4)) * 9)) >>> 6;
        }
        zzjlVar2.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzkhVar.size()) {
            zzjlVar2.zzm(zzkhVar.zzf(i2));
            i2++;
        }
    }

    public final void zzK(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzkh)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzjl zzjlVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzjlVar.zzc(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzjl zzjlVar2 = this.zza;
            zzjlVar2.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2)) * 9)) >>> 6;
            }
            zzjlVar2.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzjlVar2.zzn((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        if (!z) {
            while (i2 < zzkhVar.size()) {
                zzjl zzjlVar3 = this.zza;
                int iZzf = zzkhVar.zzf(i2);
                zzjlVar3.zzc(i, (iZzf >> 31) ^ (iZzf + iZzf));
                i2++;
            }
            return;
        }
        zzjl zzjlVar4 = this.zza;
        zzjlVar4.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzkhVar.size(); i4++) {
            int iZzf2 = zzkhVar.zzf(i4);
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros((iZzf2 >> 31) ^ (iZzf2 + iZzf2)) * 9)) >>> 6;
        }
        zzjlVar4.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzkhVar.size()) {
            int iZzf3 = zzkhVar.zzf(i2);
            zzjlVar4.zzn((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i2++;
        }
    }

    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzla)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzjl zzjlVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzjlVar.zze(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzjl zzjlVar2 = this.zza;
            zzjlVar2.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
            }
            zzjlVar2.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzjlVar2.zzp((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzla zzlaVar = (zzla) list;
        if (!z) {
            while (i2 < zzlaVar.size()) {
                zzjl zzjlVar3 = this.zza;
                long jZzd = zzlaVar.zzd(i2);
                zzjlVar3.zze(i, (jZzd >> 63) ^ (jZzd + jZzd));
                i2++;
            }
            return;
        }
        zzjl zzjlVar4 = this.zza;
        zzjlVar4.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzlaVar.size(); i4++) {
            long jZzd2 = zzlaVar.zzd(i4);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jZzd2 >> 63) ^ (jZzd2 + jZzd2)) * 9)) >>> 6;
        }
        zzjlVar4.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzlaVar.size()) {
            long jZzd3 = zzlaVar.zzd(i2);
            zzjlVar4.zzp((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
            i2++;
        }
    }

    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzla)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjl zzjlVar = this.zza;
            zzjlVar.zza(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            zzjlVar.zzn(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzjlVar.zzp(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzla zzlaVar = (zzla) list;
        if (!z) {
            while (i2 < zzlaVar.size()) {
                this.zza.zze(i, zzlaVar.zzd(i2));
                i2++;
            }
            return;
        }
        zzjl zzjlVar2 = this.zza;
        zzjlVar2.zza(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzlaVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzlaVar.zzd(i4)) * 9)) >>> 6;
        }
        zzjlVar2.zzn(iNumberOfLeadingZeros2);
        while (i2 < zzlaVar.size()) {
            zzjlVar2.zzp(zzlaVar.zzd(i2));
            i2++;
        }
    }
}
