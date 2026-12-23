package com.google.android.gms.internal.dtdi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzjx {
    private static final zzjx zzd = new zzjx(true);
    final zzlw zza = new zzlw();
    boolean zzb;
    boolean zzc;

    private zzjx() {
    }

    public static zzjx zza() {
        return zzd;
    }

    public static int zze(zzjw zzjwVar, Object obj) {
        zzjwVar.zzb();
        int iZza = zzjwVar.zza();
        if (!zzjwVar.zzd()) {
            Integer.numberOfLeadingZeros(iZza << 3);
            zzmn zzmnVar = zzmn.DOUBLE;
            zzmo zzmoVar = zzmo.INT;
            throw null;
        }
        List list = (List) obj;
        int size = list.size();
        if (zzjwVar.zze()) {
            if (!list.isEmpty()) {
                if (size <= 0) {
                    return ((352 - (Integer.numberOfLeadingZeros(iZza << 3) * 9)) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(0) * 9)) >>> 6);
                }
                list.get(0);
                zzmn zzmnVar2 = zzmn.DOUBLE;
                zzmo zzmoVar2 = zzmo.INT;
                throw null;
            }
        } else if (size > 0) {
            list.get(0);
            Integer.numberOfLeadingZeros(iZza << 3);
            zzmn zzmnVar3 = zzmn.DOUBLE;
            zzmo zzmoVar3 = zzmo.INT;
            throw null;
        }
        return 0;
    }

    private static boolean zzf(Object obj) {
        if (obj instanceof zzli) {
            return ((zzli) obj).zzo();
        }
        if (obj instanceof zzkt) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private static final void zzg(zzjw zzjwVar, Object obj) {
        boolean z;
        zzjwVar.zzb();
        obj.getClass();
        zzmn zzmnVar = zzmn.DOUBLE;
        zzmo zzmoVar = zzmo.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzjf) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzkk)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzlh) || (obj instanceof zzkt)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzjwVar.zza()), zzjwVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzjx zzjxVar = new zzjx();
        zzlw zzlwVar = this.zza;
        int size = zzlwVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryZzb = zzlwVar.zzb(i);
            zzjw zzjwVarZza = ((zzlt) entryZzb).zza();
            Object value = entryZzb.getValue();
            if (!zzjwVarZza.zzd()) {
                zzg(zzjwVarZza, value);
            } else {
                if (!(value instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                List list = (List) value;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i2 = 0; i2 < size2; i2++) {
                    Object obj = list.get(i2);
                    zzg(zzjwVarZza, obj);
                    arrayList.add(obj);
                }
                value = arrayList;
            }
            if (value instanceof zzkt) {
                zzjxVar.zzc = true;
            }
            zzjxVar.zza.zzc(zzjwVarZza, value);
        }
        zzjxVar.zzc = this.zzc;
        return zzjxVar;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzjx)) {
            return false;
        }
        zzlw zzlwVar = this.zza;
        zzlw zzlwVar2 = ((zzjx) obj).zza;
        if (zzlwVar.size() == zzlwVar2.size() && zzlwVar.keySet().equals(zzlwVar2.keySet())) {
            for (Map.Entry entry : zzlwVar.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = zzlwVar2.get(key);
                if (value == obj2) {
                    zEquals = true;
                } else if (value == null || obj2 == null) {
                    zEquals = false;
                } else if (value instanceof zzkt) {
                    zEquals = value.equals(obj2);
                } else {
                    zEquals = obj2 instanceof zzkt ? obj2.equals(value) : value.equals(obj2);
                }
                if (!zEquals) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzlw zzlwVar = this.zza;
        int size = zzlwVar.size();
        for (int i = 0; i < size; i++) {
            Object value = zzlwVar.zzb(i).getValue();
            if (value instanceof zzkg) {
                ((zzkg) value).zzy();
            }
        }
        zzlwVar.zza();
        this.zzb = true;
    }

    public final Iterator zzc() {
        zzlw zzlwVar = this.zza;
        if (zzlwVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzks(zzlwVar.entrySet().iterator()) : zzlwVar.entrySet().iterator();
    }

    public final boolean zzd() {
        zzlw zzlwVar = this.zza;
        int size = zzlwVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryZzb = zzlwVar.zzb(i);
            zzjw zzjwVarZza = ((zzlt) entryZzb).zza();
            if (zzjwVarZza.zzc() == zzmo.MESSAGE) {
                if (zzjwVarZza.zzd()) {
                    List list = (List) entryZzb.getValue();
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (!zzf(list.get(i2))) {
                            return false;
                        }
                    }
                } else if (!zzf(entryZzb.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    private zzjx(boolean z) {
        zzb();
        zzb();
    }
}
