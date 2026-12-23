package com.google.android.gms.internal.dtdi;

import com.itextpdf.text.pdf.BidiOrder;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzlp extends zzit implements RandomAccess, Serializable {
    private static final Object[] zza;
    private static final zzlp zzb;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] objArr = new Object[0];
        zza = objArr;
        zzb = new zzlp(objArr, 0, false);
    }

    zzlp() {
        this(zza, 0, true);
    }

    public static zzlp zzd() {
        return zzb;
    }

    private final void zze(int i) {
        if (i < 0 || i >= this.zzd) {
            throw new IndexOutOfBoundsException(zzf(i));
        }
    }

    private final String zzf(int i) {
        return zziv.zza(this.zzd, i, BidiOrder.NSM, "Index:", ", Size:");
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        zzP();
        if (i < 0 || i > (i2 = this.zzd)) {
            throw new IndexOutOfBoundsException(zzf(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.zzc;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((length * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.zzc, i, objArr2, i3, this.zzd - i);
            this.zzc = objArr2;
        }
        this.zzc[i] = obj;
        this.zzd++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i = this.zzd;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof zzlp)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.zzc[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        zzlp zzlpVar = (zzlp) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.zzc[i3].equals(zzlpVar.zzc[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        zze(i);
        return this.zzc[i];
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.zzd;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.zzc[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        zzP();
        zze(i);
        Object[] objArr = this.zzc;
        Object obj = objArr[i];
        int i2 = this.zzd;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.zzd--;
        this.modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        zzP();
        zze(i);
        Object[] objArr = this.zzc;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        this.modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.dtdi.zzkp, com.google.android.gms.internal.dtdi.zzki
    public final /* bridge */ /* synthetic */ zzkp zzg(int i) {
        if (i >= this.zzd) {
            return new zzlp(i == 0 ? zza : Arrays.copyOf(this.zzc, i), this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    private zzlp(Object[] objArr, int i, boolean z) {
        super(z);
        this.zzc = objArr;
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.dtdi.zzit, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzP();
        int i = this.zzd;
        Object[] objArr = this.zzc;
        int length = objArr.length;
        if (i == length) {
            this.zzc = Arrays.copyOf(objArr, ((length * 3) / 2) + 1);
        }
        Object[] objArr2 = this.zzc;
        int i2 = this.zzd;
        this.zzd = i2 + 1;
        objArr2[i2] = obj;
        this.modCount++;
        return true;
    }
}
