package com.google.android.gms.dtdi.analytics;

import android.os.SystemClock;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.internal.dtdi.zzij;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u001f\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/CorrelationData;", "", "identifiers", "Lcom/google/android/gms/dtdi/analytics/Identifiers;", "clock", "Lcom/google/android/libraries/clock/Clock;", "genesisMillis", "", "<init>", "(Lcom/google/android/gms/dtdi/analytics/Identifiers;Lcom/google/android/libraries/clock/Clock;J)V", "Landroidx/annotation/GuardedBy;", "value", "identifierLock", "getClock$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "()Lcom/google/android/libraries/clock/Clock;", "getIdentifiers", "getIdentifiersWithAge", "Lkotlin/Pair;", "Lcom/google/android/gms/dtdi/analytics/IdentifiersWithAge;", "Lcom/google/android/gms/common/internal/Hide;", "getAnalyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class CorrelationData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long zzd = TimeUnit.HOURS.toMillis(24);
    private static final zzij zze = new zzij();
    private Identifiers zza;
    private long zzb;
    private final Object zzc;
    private final zzij zzf;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f¨\u0006\u001f"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/CorrelationData$Companion;", "", "<init>", "()V", "IDENTIFIER_LIFESPAN_MILLIS", "", "getIDENTIFIER_LIFESPAN_MILLIS", "()J", "Lcom/google/android/gms/common/internal/Hide;", "SYSTEM_CLOCK", "Lcom/google/android/libraries/clock/impl/SystemClockImpl;", "createNew", "Lcom/google/android/gms/dtdi/analytics/CorrelationData;", "clock", "Lcom/google/android/libraries/clock/Clock;", "createFromParentAnalyticsInfo", "parentAnalyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "createFromExisting", "existingCorrelationId", "Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "createFromAnalyticsInfo", "analyticsInfo", "createFromComponents", "parentCorrelationId", "correlationId", "currentAgeMillis", "regenerated", "", "createParentFromChild", "childCorrelationData", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final CorrelationData zza(AnalyticsInfo analyticsInfo, zzij clock) {
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            Intrinsics.checkNotNullParameter(clock, "clock");
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            byte[] zze = analyticsInfo.getZze();
            return new CorrelationData(new Identifiers(zze != null ? new Identifiers.OpaqueId(zze) : null, new Identifiers.OpaqueId(analyticsInfo.getZzb()), new Identifiers.OpaqueId(analyticsInfo.getZzc()), analyticsInfo.getZzd(), null), clock, analyticsInfo.getZza(), null);
        }

        public static final CorrelationData zzb(zzij clock) {
            Intrinsics.checkNotNullParameter(clock, "clock");
            return new CorrelationData(new Identifiers(null, Identifiers.Companion.zza(null), Identifiers.Companion.zza(null), false, null), clock, 0L, 4, null);
        }

        public final CorrelationData createFromAnalyticsInfo(AnalyticsInfo analyticsInfo) {
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            return zza(analyticsInfo, CorrelationData.zze);
        }

        public final CorrelationData createNew() {
            return zzb(CorrelationData.zze);
        }

        public final CorrelationData createParentFromChild(CorrelationData childCorrelationData) {
            Intrinsics.checkNotNullParameter(childCorrelationData, "childCorrelationData");
            Pair pairZza = childCorrelationData.zza();
            Identifiers identifiers = (Identifiers) pairZza.component1();
            long jLongValue = ((Number) pairZza.component2()).longValue();
            if (identifiers.getParentCorrelationId() == null) {
                return zzb(childCorrelationData.getZzf());
            }
            Identifiers.OpaqueId correlationId = identifiers.getParentCorrelationId();
            boolean regenerated = identifiers.getRegenerated();
            zzij clock = childCorrelationData.getZzf();
            Intrinsics.checkNotNullParameter(correlationId, "correlationId");
            Intrinsics.checkNotNullParameter(clock, "clock");
            AnalyticsInfo.Builder builder = new AnalyticsInfo.Builder();
            builder.setGenesisMillis(SystemClock.elapsedRealtime() - jLongValue);
            builder.setRegenerated(regenerated);
            builder.setCorrelationId(correlationId.toByteArray());
            builder.setLocalEphemeralDeviceId(Identifiers.Companion.zza(null).toByteArray());
            return zza(builder.build(), clock);
        }
    }

    private CorrelationData(Identifiers identifiers, zzij zzijVar, long j) {
        this.zza = identifiers;
        this.zzf = zzijVar;
        this.zzb = j;
        this.zzc = new Object();
    }

    /* synthetic */ CorrelationData(Identifiers identifiers, zzij zzijVar, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(identifiers, zzijVar, SystemClock.elapsedRealtime());
    }

    public /* synthetic */ CorrelationData(Identifiers identifiers, zzij zzijVar, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(identifiers, zzijVar, j);
    }

    public final AnalyticsInfo getAnalyticsInfo() {
        AnalyticsInfo analyticsInfoBuild;
        byte[] byteArray;
        synchronized (this.zzc) {
            Identifiers identifiers = getIdentifiers();
            AnalyticsInfo.Builder builder = new AnalyticsInfo.Builder();
            builder.setCorrelationId(identifiers.getCorrelationId().toByteArray());
            builder.setLocalEphemeralDeviceId(identifiers.getEphemeralDeviceId().toByteArray());
            builder.setRegenerated(identifiers.getRegenerated());
            builder.setGenesisMillis(this.zzb);
            Identifiers.OpaqueId parentCorrelationId = identifiers.getParentCorrelationId();
            if (parentCorrelationId != null && (byteArray = parentCorrelationId.toByteArray()) != null) {
                builder.setParentCorrelationId(byteArray);
            }
            analyticsInfoBuild = builder.build();
        }
        return analyticsInfoBuild;
    }

    public final Identifiers getIdentifiers() {
        return (Identifiers) zza().getFirst();
    }

    public final Pair zza() {
        Pair pair;
        synchronized (this.zzc) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.zzb <= jElapsedRealtime - zzd) {
                this.zzb = SystemClock.elapsedRealtime();
                this.zza = this.zza.regenerate();
            }
            pair = new Pair(this.zza, Long.valueOf(jElapsedRealtime - this.zzb));
        }
        return pair;
    }

    /* JADX INFO: renamed from: zzc, reason: from getter */
    public final zzij getZzf() {
        return this.zzf;
    }
}
