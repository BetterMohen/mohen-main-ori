package com.google.android.gms.internal.dtdi;

import com.google.android.gms.internal.dtdi.zzkb;
import com.google.android.gms.internal.dtdi.zzkg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzkg<MessageT extends zzkg<MessageT, BuilderT>, BuilderT extends zzkb<MessageT, BuilderT>> extends zzir<MessageT, BuilderT> {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzmb zzc = zzmb.zza();

    static <T extends zzkg> T zzE(Class<T> cls) {
        ConcurrentMap concurrentMap = zzd;
        Object objZzu = concurrentMap.get(cls);
        if (objZzu == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                objZzu = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (objZzu == null) {
            objZzu = ((zzkg) zzmh.zza(cls)).zzu();
            if (objZzu == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, objZzu);
        }
        if (objZzu instanceof zzkg) {
            return (T) objZzu;
        }
        throw null;
    }

    protected static void zzF(Class cls, zzkg zzkgVar) {
        zzkgVar.zzs();
        zzd.put(cls, zzkgVar);
    }

    protected static Object zzG(zzlh zzlhVar, String str, Object[] objArr) {
        return new zzlq(zzlhVar, str, objArr);
    }

    static Object zzH(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static zzkn zzI() {
        return zzkh.zzd();
    }

    protected static zzkp zzJ() {
        return zzlp.zzd();
    }

    protected static zzkg zzK(zzkg zzkgVar, byte[] bArr) throws zzkv {
        int length = bArr.length;
        int i = zzjs.zzb;
        int i2 = zziu.zza;
        zzkg zzkgVarZzc = zzc(zzkgVar, bArr, 0, length, zzjs.zza);
        if (zzkgVarZzc == null || zzb(zzkgVarZzc, true)) {
            return zzkgVarZzc;
        }
        throw new zzlz(zzkgVarZzc).zza();
    }

    private final int zza(zzlr zzlrVar) {
        if (zzlrVar != null) {
            return zzlrVar.zze(this);
        }
        return zzlo.zza().zzb(getClass()).zze(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzb(zzkg zzkgVar, boolean z) {
        Object objZze = zzkgVar.zze(1, null, null);
        if (objZze == null) {
            return true;
        }
        if (objZze instanceof Byte) {
            byte bByteValue = ((Byte) objZze).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
        }
        boolean zZzk = zzlo.zza().zzb(zzkgVar.getClass()).zzk(zzkgVar);
        if (z) {
            zzkgVar.zze(2, true != zZzk ? null : zzkgVar, null);
        }
        return zZzk;
    }

    private static zzkg zzc(zzkg zzkgVar, byte[] bArr, int i, int i2, zzjs zzjsVar) throws zzkv {
        if (i2 == 0) {
            return zzkgVar;
        }
        zzkg zzkgVarZzw = zzkgVar.zzw();
        try {
            zzlr zzlrVarZzb = zzlo.zza().zzb(zzkgVarZzw.getClass());
            zzlrVarZzb.zzi(zzkgVarZzw, bArr, 0, i2, new zziv(zzjsVar));
            zzlrVarZzb.zzj(zzkgVarZzw);
            return zzkgVarZzw;
        } catch (zzkv e) {
            throw e;
        } catch (zzlz e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzkv) {
                throw ((zzkv) e3.getCause());
            }
            throw new zzkv(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzlo.zza().zzb(getClass()).zzb(this, (zzkg) obj);
    }

    public final int hashCode() {
        if (zzr()) {
            return zzx();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzx = zzx();
        this.zza = iZzx;
        return iZzx;
    }

    public final String toString() {
        return zzlj.zza(this, super.toString());
    }

    public final zzkb zzA() {
        zzkb zzkbVar = (zzkb) zze(5, null, null);
        zzkbVar.zzs(this);
        return zzkbVar;
    }

    final void zzB(int i) {
        if (i >= 0) {
            this.zzb = i | (this.zzb & Integer.MIN_VALUE);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.gms.internal.dtdi.zzlh
    public final void zzC(zzjl zzjlVar) throws IOException {
        zzlo.zza().zzb(getClass()).zzf(this, zzjm.zza(zzjlVar));
    }

    @Override // com.google.android.gms.internal.dtdi.zzlh
    public final int zzD() {
        return zzq(null);
    }

    protected abstract Object zze(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.dtdi.zzli
    public final boolean zzo() {
        return zzb(this, true);
    }

    final boolean zzr() {
        return this.zzb < 0;
    }

    final void zzs() {
        this.zzb &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.dtdi.zzli
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final zzkg zzu() {
        return (zzkg) zze(6, null, null);
    }

    @Override // com.google.android.gms.internal.dtdi.zzlh
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public final zzkb zzL() {
        return (zzkb) zze(5, null, null);
    }

    final zzkg zzw() {
        return (zzkg) zze(4, null, null);
    }

    final int zzx() {
        return zzlo.zza().zzb(getClass()).zzc(this);
    }

    protected final void zzy() {
        zzlo.zza().zzb(getClass()).zzj(this);
        zzs();
    }

    protected final zzkb zzz() {
        return (zzkb) zze(5, null, null);
    }

    @Override // com.google.android.gms.internal.dtdi.zzir
    final int zzq(zzlr zzlrVar) {
        if (!zzr()) {
            int i = this.zzb & Integer.MAX_VALUE;
            if (i != Integer.MAX_VALUE) {
                return i;
            }
            int iZza = zza(zzlrVar);
            zzB(iZza);
            return iZza;
        }
        int iZza2 = zza(zzlrVar);
        if (iZza2 >= 0) {
            return iZza2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iZza2).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(iZza2);
        throw new IllegalStateException(sb.toString());
    }
}
