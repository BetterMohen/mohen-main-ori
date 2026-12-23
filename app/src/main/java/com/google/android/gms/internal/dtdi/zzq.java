package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public enum zzq implements zzkk {
    RESULT_CODE_UNKNOWN(0),
    RESULT_CODE_SUCCESS(1),
    RESULT_CODE_ERROR(2),
    RESULT_CODE_CANCELLED(3),
    RESULT_CODE_SUCCESS_CACHED(4);

    private final int zzf;

    zzq(int i) {
        this.zzf = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
