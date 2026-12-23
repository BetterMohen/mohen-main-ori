package com.google.android.gms.internal.dtdi;

import com.itextpdf.text.pdf.BidiOrder;
import java.io.IOException;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zziw {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static int zza(byte[] bArr, int i, zziv zzivVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zzivVar);
        }
        zzivVar.zza = b;
        return i2;
    }

    static int zzb(int i, byte[] bArr, int i2, zziv zzivVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzivVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzivVar.zza = i5 | (b2 << BidiOrder.f259BN);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzivVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzivVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzivVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int zzc(byte[] bArr, int i, int i2, zziv zzivVar) throws zzkv {
        int iZza = zza(bArr, i, zzivVar);
        int i3 = zzivVar.zza;
        if (i3 < 0) {
            throw new zzkv("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i3 <= i2 - iZza) {
            return iZza;
        }
        throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzd(byte[] bArr, int i, zziv zzivVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzivVar.zzb = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & ByteCompanionObject.MAX_VALUE)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & ByteCompanionObject.MAX_VALUE)) << i4;
            i3 = i5;
            b = b2;
        }
        zzivVar.zzb = j2;
        return i3;
    }

    static int zze(byte[] bArr, int i) {
        int i2 = bArr[i] & UByte.MAX_VALUE;
        int i3 = bArr[i + 1] & UByte.MAX_VALUE;
        int i4 = bArr[i + 2] & UByte.MAX_VALUE;
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static long zzf(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    static int zzg(byte[] bArr, int i, zziv zzivVar) throws zzkv {
        int iZzc = zzc(bArr, i, bArr.length, zzivVar);
        int i2 = zzivVar.zza;
        if (i2 == 0) {
            zzivVar.zzc = zzjf.zza;
            return iZzc;
        }
        zzivVar.zzc = zzjf.zzj(bArr, iZzc, i2);
        return iZzc + i2;
    }

    static int zzh(zzlr zzlrVar, byte[] bArr, int i, int i2, zziv zzivVar) throws IOException {
        Object objZza = zzlrVar.zza();
        int iZzj = zzj(objZza, zzlrVar, bArr, i, i2, zzivVar);
        zzlrVar.zzj(objZza);
        zzivVar.zzc = objZza;
        return iZzj;
    }

    static int zzi(zzlr zzlrVar, byte[] bArr, int i, int i2, int i3, zziv zzivVar) throws IOException {
        Object objZza = zzlrVar.zza();
        int iZzk = zzk(objZza, zzlrVar, bArr, i, i2, i3, zzivVar);
        zzlrVar.zzj(objZza);
        zzivVar.zzc = objZza;
        return iZzk;
    }

    static int zzj(Object obj, zzlr zzlrVar, byte[] bArr, int i, int i2, zziv zzivVar) throws IOException {
        int iZzc = zzc(bArr, i, i2, zzivVar);
        int i3 = zzivVar.zza;
        int i4 = zzivVar.zze + 1;
        zzivVar.zze = i4;
        zzp(i4);
        int i5 = i3 + iZzc;
        zzlrVar.zzi(obj, bArr, iZzc, i5, zzivVar);
        zzivVar.zze--;
        zzivVar.zzc = obj;
        return i5;
    }

    static int zzk(Object obj, zzlr zzlrVar, byte[] bArr, int i, int i2, int i3, zziv zzivVar) throws IOException {
        zzlk zzlkVar = (zzlk) zzlrVar;
        int i4 = zzivVar.zze + 1;
        zzivVar.zze = i4;
        zzp(i4);
        int iZzh = zzlkVar.zzh(obj, bArr, i, i2, i3, zzivVar);
        zzivVar.zze--;
        zzivVar.zzc = obj;
        return iZzh;
    }

    static int zzl(int i, byte[] bArr, int i2, int i3, zzkp zzkpVar, zziv zzivVar) {
        zzkh zzkhVar = (zzkh) zzkpVar;
        int iZza = zza(bArr, i2, zzivVar);
        zzkhVar.zzh(zzivVar.zza);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzivVar);
            if (i != zzivVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzivVar);
            zzkhVar.zzh(zzivVar.zza);
        }
        return iZza;
    }

    static int zzm(byte[] bArr, int i, zzkp zzkpVar, zziv zzivVar) throws IOException {
        zzkh zzkhVar = (zzkh) zzkpVar;
        int iZzc = zzc(bArr, i, bArr.length, zzivVar);
        int i2 = zzivVar.zza + iZzc;
        while (iZzc < i2) {
            iZzc = zza(bArr, iZzc, zzivVar);
            zzkhVar.zzh(zzivVar.zza);
        }
        if (iZzc == i2) {
            return iZzc;
        }
        throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzn(zzlr zzlrVar, int i, byte[] bArr, int i2, int i3, zzkp zzkpVar, zziv zzivVar) throws IOException {
        int iZzh = zzh(zzlrVar, bArr, i2, i3, zzivVar);
        zzkpVar.add(zzivVar.zzc);
        while (iZzh < i3) {
            int iZza = zza(bArr, iZzh, zzivVar);
            if (i != zzivVar.zza) {
                break;
            }
            iZzh = zzh(zzlrVar, bArr, iZza, i3, zzivVar);
            zzkpVar.add(zzivVar.zzc);
        }
        return iZzh;
    }

    private static void zzp(int i) throws zzkv {
        if (i >= zzb) {
            throw new zzkv("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    static int zzo(int i, byte[] bArr, int i2, int i3, zzmb zzmbVar, zziv zzivVar) throws zzkv {
        if ((i >>> 3) == 0) {
            throw new zzkv("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzd = zzd(bArr, i2, zzivVar);
            zzmbVar.zzk(i, Long.valueOf(zzivVar.zzb));
            return iZzd;
        }
        if (i4 == 1) {
            zzmbVar.zzk(i, Long.valueOf(zzf(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzc = zzc(bArr, i2, bArr.length, zzivVar);
            int i5 = zzivVar.zza;
            if (i5 == 0) {
                zzmbVar.zzk(i, zzjf.zza);
            } else {
                zzmbVar.zzk(i, zzjf.zzj(bArr, iZzc, i5));
            }
            return iZzc + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzkv("Protocol message contained an invalid tag (zero).");
            }
            zzmbVar.zzk(i, Integer.valueOf(zze(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzmb zzmbVarZzb = zzmb.zzb();
        int i7 = zzivVar.zze + 1;
        zzivVar.zze = i7;
        zzp(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iZza = zza(bArr, i2, zzivVar);
            i8 = zzivVar.zza;
            if (i8 == i6) {
                i2 = iZza;
                break;
            }
            i2 = zzo(i8, bArr, iZza, i3, zzmbVarZzb, zzivVar);
        }
        zzivVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzkv("Failed to parse the message.");
        }
        zzmbVar.zzk(i, zzmbVarZzb);
        return i2;
    }
}
