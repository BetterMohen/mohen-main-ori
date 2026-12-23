package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzjf implements Iterable, Serializable {
    public static final zzjf zza = new zzje(zzkq.zza);
    private int zzb = 0;

    static {
        int i = zziu.zza;
    }

    zzjf() {
    }

    public static zzjf zzj(byte[] bArr, int i, int i2) {
        zzjf zzjeVar;
        try {
            if (i2 == 0) {
                zzjeVar = zza;
            } else {
                zzl(i, i + i2, bArr.length);
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                zzjeVar = new zzje(bArr2);
            }
            return zzjeVar;
        } catch (zzkv e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    static /* synthetic */ boolean zzm(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        zzl(i, i4, bArr.length);
        zzl(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjf)) {
            return false;
        }
        zzjf zzjfVar = (zzjf) obj;
        int iZzb = zzb();
        if (iZzb != zzjfVar.zzb()) {
            return false;
        }
        if (iZzb == 0) {
            return true;
        }
        int i = this.zzb;
        int i2 = zzjfVar.zzb;
        if (i == 0 || i2 == 0 || i == i2) {
            return zzf(zzjfVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzg = this.zzb;
        if (iZzg == 0) {
            int iZzb = zzb();
            iZzg = zzg(iZzb, 0, iZzb);
            if (iZzg == 0) {
                iZzg = 1;
            }
            this.zzb = iZzg;
        }
        return iZzg;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zziz(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zzb());
        if (zzb() <= 50) {
            int i = zzly.zza;
            strConcat = zzly.zza(zzk());
        } else {
            zzjf zzjfVarZzc = zzc(0, 47);
            int i2 = zzly.zza;
            strConcat = zzly.zza(zzjfVarZzc.zzk()).concat("...");
        }
        objArr[2] = strConcat;
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    abstract byte zza(int i);

    public abstract int zzb();

    public abstract zzjf zzc(int i, int i2);

    protected abstract void zzd(byte[] bArr, int i, int i2, int i3);

    abstract void zze(zziy zziyVar) throws IOException;

    protected abstract boolean zzf(zzjf zzjfVar);

    protected abstract int zzg(int i, int i2, int i3);

    public final byte[] zzk() {
        int iZzb = zzb();
        if (iZzb == 0) {
            return zzkq.zza;
        }
        byte[] bArr = new byte[iZzb];
        zzd(bArr, 0, 0, iZzb);
        return bArr;
    }

    static int zzl(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }
}
