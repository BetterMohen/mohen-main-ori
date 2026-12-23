package com.google.android.gms.dtdi.analytics;

import com.google.android.gms.internal.dtdi.zzck;
import com.google.android.gms.internal.dtdi.zzdj;
import com.google.android.gms.internal.dtdi.zzdk;
import com.google.android.gms.internal.dtdi.zzq;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u001c"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/Results;", "", "<init>", "()V", "SUCCESS", "Lcom/google/ambient/dtdi/logs/proto/ClientLogProtos$Result;", "getSUCCESS", "()Lcom/google/ambient/dtdi/logs/proto/ClientLogProtos$Result;", "SUCCESS_CACHED", "getSUCCESS_CACHED", "CANCELLED", "getCANCELLED", "ERROR_UNKNOWN", "getERROR_UNKNOWN", "ERROR_CODE_MEDIA_TRANSFER_NO_ELIGIBLE_MEDIA_CONTROLLER", "getERROR_CODE_MEDIA_TRANSFER_NO_ELIGIBLE_MEDIA_CONTROLLER", "Lcom/google/android/gms/common/internal/Hide;", "ERROR_CODE_MEDIA_TRANSFER_NO_ROUTE", "getERROR_CODE_MEDIA_TRANSFER_NO_ROUTE", "ERROR_CODE_MEDIA_TRANSFER_NULL_MEDIA_ROUTER", "getERROR_CODE_MEDIA_TRANSFER_NULL_MEDIA_ROUTER", "ERROR_CODE_RADIO_ERROR", "getERROR_CODE_RADIO_ERROR", "ERROR_CODE_CALL_CAST_SETTING_DISABLED", "getERROR_CODE_CALL_CAST_SETTING_DISABLED", "forError", "errorCode", "Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$ErrorCode;", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class Results {
    public static final Results INSTANCE;
    private static final zzck zza;
    private static final zzck zzb;
    private static final zzck zzc;
    private static final zzck zzd;
    private static final zzck zze;
    private static final zzck zzf;
    private static final zzck zzg;
    private static final zzck zzh;
    private static final zzck zzi;

    static {
        Results results = new Results();
        INSTANCE = results;
        zzdk zzdkVarZza = zzdj.zza(zzck.zza());
        zzdkVarZza.zzb(zzq.RESULT_CODE_SUCCESS);
        zza = zzdkVarZza.zza();
        zzdk zzdkVarZza2 = zzdj.zza(zzck.zza());
        zzdkVarZza2.zzb(zzq.RESULT_CODE_SUCCESS_CACHED);
        zzb = zzdkVarZza2.zza();
        zzdk zzdkVarZza3 = zzdj.zza(zzck.zza());
        zzdkVarZza3.zzb(zzq.RESULT_CODE_CANCELLED);
        zzc = zzdkVarZza3.zza();
        zzd = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_UNKNOWN);
        zze = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_MEDIA_TRANSFER_NO_ELIGIBLE_MEDIA_CONTROLLER);
        zzf = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_MEDIA_TRANSFER_NO_ROUTE);
        zzg = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_MEDIA_TRANSFER_NULL_MEDIA_ROUTER);
        zzh = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_RADIO_ERROR);
        zzi = results.forError(com.google.android.gms.internal.dtdi.zzh.ERROR_CODE_CALL_CAST_SETTING_DISABLED);
    }

    private Results() {
    }

    public final zzck forError(com.google.android.gms.internal.dtdi.zzh errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        zzdk zzdkVarZza = zzdj.zza(zzck.zza());
        zzdkVarZza.zzb(zzq.RESULT_CODE_ERROR);
        zzdkVarZza.zzc(errorCode);
        return zzdkVarZza.zza();
    }

    public final zzck getCANCELLED() {
        return zzc;
    }

    public final zzck getERROR_CODE_CALL_CAST_SETTING_DISABLED() {
        return zzi;
    }

    public final zzck getERROR_CODE_MEDIA_TRANSFER_NO_ELIGIBLE_MEDIA_CONTROLLER() {
        return zze;
    }

    public final zzck getERROR_CODE_MEDIA_TRANSFER_NO_ROUTE() {
        return zzf;
    }

    public final zzck getERROR_CODE_MEDIA_TRANSFER_NULL_MEDIA_ROUTER() {
        return zzg;
    }

    public final zzck getERROR_CODE_RADIO_ERROR() {
        return zzh;
    }

    public final zzck getERROR_UNKNOWN() {
        return zzd;
    }

    public final zzck getSUCCESS() {
        return zza;
    }

    public final zzck getSUCCESS_CACHED() {
        return zzb;
    }
}
