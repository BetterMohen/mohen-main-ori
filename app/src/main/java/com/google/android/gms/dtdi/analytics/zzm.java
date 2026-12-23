package com.google.android.gms.dtdi.analytics;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzm extends SuspendLambda implements Function2 {
    final /* synthetic */ AnalyticsLogger zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ CorrelationData zzc;
    final /* synthetic */ ClientInfo zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(AnalyticsLogger analyticsLogger, Object obj, CorrelationData correlationData, ClientInfo clientInfo, Continuation continuation) {
        super(2, continuation);
        this.zza = analyticsLogger;
        this.zzb = obj;
        this.zzc = correlationData;
        this.zzd = clientInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzm(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.zza.logInternal(this.zzb, this.zzc, this.zzd);
        return Unit.INSTANCE;
    }
}
