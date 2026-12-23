package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzls {
    public static final /* synthetic */ int zza = 0;
    private static final zzma zzb = new zzmc();

    static void zzA(zzjt zzjtVar, Object obj, Object obj2) {
        if (((zzkd) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    static void zzB(zzma zzmaVar, Object obj, Object obj2) {
        zzkg zzkgVar = (zzkg) obj;
        zzmb zzmbVarZzc = zzkgVar.zzc;
        zzmb zzmbVar = ((zzkg) obj2).zzc;
        if (!zzmb.zza().equals(zzmbVar)) {
            if (zzmb.zza().equals(zzmbVarZzc)) {
                zzmbVarZzc = zzmb.zzc(zzmbVarZzc, zzmbVar);
            } else {
                zzmbVarZzc.zzl(zzmbVar);
            }
        }
        zzkgVar.zzc = zzmbVarZzc;
    }

    static Object zzC(Object obj, int i, int i2, Object obj2, zzma zzmaVar) {
        Object obj3 = obj2;
        if (obj2 == null) {
            zzkg zzkgVar = (zzkg) obj;
            zzmb zzmbVar = zzkgVar.zzc;
            obj3 = zzmbVar;
            if (zzmbVar == zzmb.zza()) {
                zzmb zzmbVarZzb = zzmb.zzb();
                zzkgVar.zzc = zzmbVarZzb;
                obj3 = zzmbVarZzb;
            }
        }
        ((zzmb) obj3).zzk(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void zza(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzC(i, list, z);
    }

    public static void zzb(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzB(i, list, z);
    }

    public static void zzc(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzy(i, list, z);
    }

    public static void zzd(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzz(i, list, z);
    }

    public static void zze(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzL(i, list, z);
    }

    public static void zzf(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzA(i, list, z);
    }

    public static void zzg(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzJ(i, list, z);
    }

    public static void zzh(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzw(i, list, z);
    }

    public static void zzi(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzH(i, list, z);
    }

    public static void zzj(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzK(i, list, z);
    }

    public static void zzk(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzx(i, list, z);
    }

    public static void zzl(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzI(i, list, z);
    }

    public static void zzm(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzD(i, list, z);
    }

    public static void zzn(int i, List list, zzjm zzjmVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjmVar.zzE(i, list, z);
    }

    static int zzo(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(zzlaVar.zzd(i)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzp(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(zzlaVar.zzd(i)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzq(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzla) {
            zzla zzlaVar = (zzla) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                long jZzd = zzlaVar.zzd(i);
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jZzd >> 63) ^ (jZzd + jZzd)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzr(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(zzkhVar.zzf(i)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzs(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(zzkhVar.zzf(i)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzt(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(zzkhVar.zzf(i)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzu(List list) {
        int iNumberOfLeadingZeros;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkh) {
            zzkh zzkhVar = (zzkh) list;
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                int iZzf = zzkhVar.zzf(i);
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iZzf >> 31) ^ (iZzf + iZzf)) * 9)) >>> 6;
                i++;
            }
        } else {
            iNumberOfLeadingZeros = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue >> 31) ^ (iIntValue + iIntValue)) * 9)) >>> 6;
                i++;
            }
        }
        return iNumberOfLeadingZeros;
    }

    static int zzv(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6) + 4);
    }

    static int zzw(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6) + 8);
    }

    @Deprecated
    static int zzx(int i, zzlh zzlhVar, zzlr zzlrVar) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ((zzir) zzlhVar).zzq(zzlrVar);
    }

    public static zzma zzy() {
        return zzb;
    }

    static boolean zzz(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
