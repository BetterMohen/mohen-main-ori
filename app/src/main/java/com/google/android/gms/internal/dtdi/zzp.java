package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzp implements zzkl {
    static final zzkl zza = new zzp();

    private zzp() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkl
    public final boolean zza(int i) {
        zzq zzqVar;
        if (i == 0) {
            zzqVar = zzq.RESULT_CODE_UNKNOWN;
        } else if (i == 1) {
            zzqVar = zzq.RESULT_CODE_SUCCESS;
        } else if (i == 2) {
            zzqVar = zzq.RESULT_CODE_ERROR;
        } else if (i != 3) {
            zzqVar = i != 4 ? null : zzq.RESULT_CODE_SUCCESS_CACHED;
        } else {
            zzqVar = zzq.RESULT_CODE_CANCELLED;
        }
        return zzqVar != null;
    }
}
