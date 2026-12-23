package com.google.android.gms.dtdi.analytics;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import com.google.android.gms.internal.dtdi.zzbh;
import com.google.android.gms.internal.dtdi.zzbi;
import com.google.android.gms.internal.dtdi.zzij;
import com.google.android.gms.internal.dtdi.zzip;
import com.google.android.gms.internal.dtdi.zzkb;
import com.google.android.gms.internal.dtdi.zzkg;
import com.google.android.gms.internal.dtdi.zzkv;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 6*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u000256J%\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010&J%\u0010'\u001a\u00020\u00142\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010&¨\u00067"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger;", "LogProtoT", "", "context", "Landroid/content/Context;", "logCreator", "Lkotlin/Function1;", "Lcom/google/ambient/dtdi/logs/proto/ClientLogProtos$DtdiClientLog;", "loggingConfigurationStrategy", "Lcom/google/android/gms/dtdi/analytics/LoggingConfigurationStrategy;", "loggerTransport", "Lcom/google/android/gms/dtdi/analytics/LoggerTransport;", "userType", "Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;", "ioScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lcom/google/android/gms/dtdi/analytics/LoggingConfigurationStrategy;Lcom/google/android/gms/dtdi/analytics/LoggerTransport;Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;Lkotlinx/coroutines/CoroutineScope;)V", "batteryStatisticsInjector", "Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$LogInjector;", "", "getBatteryStatisticsInjector", "()Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$LogInjector;", "batteryStatisticsInjector$delegate", "Lkotlin/Lazy;", "versionInfoInjector", "Lcom/google/android/gms/dtdi/analytics/ClientInfo;", "getVersionInfoInjector", "versionInfoInjector$delegate", "cookieBucketIdInjector", "", "getCookieBucketIdInjector", "cookieBucketIdInjector$delegate", "log", "event", "correlationData", "Lcom/google/android/gms/dtdi/analytics/CorrelationData;", "clientInfo", "(Ljava/lang/Object;Lcom/google/android/gms/dtdi/analytics/CorrelationData;Lcom/google/android/gms/dtdi/analytics/ClientInfo;)V", "logInternal", "createLog", "loggingConfiguration", "Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;", "(Ljava/lang/Object;Lcom/google/android/gms/dtdi/analytics/CorrelationData;Lcom/google/android/gms/dtdi/analytics/ClientInfo;Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;)Lcom/google/ambient/dtdi/logs/proto/ClientLogProtos$DtdiClientLog;", "injectBaseEventData", "Lcom/google/ambient/dtdi/logs/proto/ClientLogProtos$DtdiClientLog$Builder;", "isInstalledFromPlayStore", "", "packageName", "", "isInstalledFromPlayStore$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "Landroidx/annotation/VisibleForTesting;", "LogInjector", "AnalyticsUserType", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class AnalyticsLogger<LogProtoT> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DTDI_LOG_SOURCE = "DTDI";
    private static final Pattern zzi;
    private final Context zza;
    private final Function1 zzb;
    private final LoggingConfigurationStrategy zzc;
    private final LoggerTransport zzd;
    private final CoroutineScope zze;
    private final Lazy zzf;
    private final Lazy zzg;
    private final Lazy zzh;
    private final int zzj;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v1 com.google.android.gms.dtdi.analytics.AnalyticsLogger$AnalyticsUserType[], still in use, count: 1, list:
      (r12v1 com.google.android.gms.dtdi.analytics.AnalyticsLogger$AnalyticsUserType[]) from 0x004f: INVOKE (r12v1 com.google.android.gms.dtdi.analytics.AnalyticsLogger$AnalyticsUserType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$AnalyticsUserType;", "", "pbUserType", "Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;", "<init>", "(Ljava/lang/String;ILcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;)V", "getPbUserType$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "()Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;", "USER_TYPE_UNKNOWN", "USER_TYPE_PROD", "USER_TYPE_MOBLY", "USER_TYPE_TESTER", "USER_TYPE_OPT_IN_TESTER", "USER_TYPE_E2E_TESTER", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class AnalyticsUserType {
        USER_TYPE_UNKNOWN(1),
        USER_TYPE_PROD(2),
        USER_TYPE_MOBLY(3),
        USER_TYPE_TESTER(4),
        USER_TYPE_OPT_IN_TESTER(5),
        USER_TYPE_E2E_TESTER(6);

        private final int zzb;

        static {
            EnumEntriesKt.enumEntries(analyticsUserTypeArr);
        }

        private AnalyticsUserType(int i) {
            super(str, i);
            this.zzb = i;
        }

        public static AnalyticsUserType[] values() {
            return (AnalyticsUserType[]) zza.clone();
        }

        /* JADX INFO: renamed from: zza, reason: from getter */
        public final int getZzb() {
            return this.zzb;
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("\\((?:eng-)?(\\d+)-(.+?)[-)$]");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        zzi = patternCompile;
    }

    private AnalyticsLogger(Context context, Function1 function1, LoggingConfigurationStrategy loggingConfigurationStrategy, LoggerTransport loggerTransport, int i, CoroutineScope coroutineScope) {
        this.zza = context;
        this.zzb = function1;
        this.zzc = loggingConfigurationStrategy;
        this.zzd = loggerTransport;
        this.zzj = i;
        this.zze = coroutineScope;
        this.zzf = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.dtdi.analytics.zzf
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return AnalyticsLogger.zzb(this.zza);
            }
        });
        this.zzg = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.dtdi.analytics.zza
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return AnalyticsLogger.zzc(this.zza);
            }
        });
        this.zzh = LazyKt.lazy(zzb.zza);
    }

    public /* synthetic */ AnalyticsLogger(Context context, Function1 function1, LoggingConfigurationStrategy loggingConfigurationStrategy, LoggerTransport loggerTransport, int i, CoroutineScope coroutineScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, loggingConfigurationStrategy, loggerTransport, i, coroutineScope);
    }

    static /* synthetic */ zzl zzb(AnalyticsLogger analyticsLogger) {
        BatteryManager batteryManager;
        if (Build.VERSION.SDK_INT < 26 || (batteryManager = (BatteryManager) analyticsLogger.zza.getSystemService(BatteryManager.class)) == null) {
            return null;
        }
        return new zzj(batteryManager, new zzij());
    }

    static /* synthetic */ zzl zzc(AnalyticsLogger analyticsLogger) {
        return new zzk(analyticsLogger.zza);
    }

    static /* synthetic */ Unit zzd(AnalyticsLogger analyticsLogger, Object obj, CorrelationData correlationData, ClientInfo clientInfo, LoggingConfiguration loggingConfiguration) {
        if (loggingConfiguration.isLoggingAllowed()) {
            Intrinsics.checkNotNull(loggingConfiguration);
            zzkb zzkbVarZzA = ((zzbi) analyticsLogger.zzb.invoke(obj)).zzA();
            Intrinsics.checkNotNullExpressionValue(zzkbVarZzA, "toBuilder(...)");
            zzbh zzbhVar = (zzbh) zzkbVarZzA;
            if (clientInfo != null) {
                zzbhVar.zza(clientInfo.getZza());
                zzbhVar.zzb(clientInfo.getZzb());
                int iZza = com.google.android.gms.internal.dtdi.zzc.zza(clientInfo.getZzc());
                if (iZza != 0) {
                    zzbhVar.zzj(iZza);
                }
            }
            zzbhVar.zzk(analyticsLogger.zzj);
            Identifiers identifiers = correlationData.getIdentifiers();
            Identifiers.OpaqueId parentCorrelationId = identifiers.getParentCorrelationId();
            if (parentCorrelationId != null) {
                zzbhVar.zzc(parentCorrelationId.toByteString());
            }
            zzbhVar.zzd(identifiers.getCorrelationId().toByteString());
            zzbhVar.zze(identifiers.getEphemeralDeviceId().toByteString());
            zzbhVar.zzf(identifiers.getRegenerated());
            zzl zzlVar = (zzl) analyticsLogger.zzf.getValue();
            if (zzlVar != null) {
                zzlVar.zza(zzbhVar, Unit.INSTANCE);
            }
            ((zzl) analyticsLogger.zzg.getValue()).zza(zzbhVar, clientInfo);
            ((zzl) analyticsLogger.zzh.getValue()).zza(zzbhVar, loggingConfiguration.getCookieBucketId());
            zzkg zzkgVarZzr = zzbhVar.zzr();
            Intrinsics.checkNotNullExpressionValue(zzkgVarZzr, "build(...)");
            LoggerTransport loggerTransport = analyticsLogger.zzd;
            byte[] bArrZzp = ((zzbi) zzkgVarZzr).zzp();
            Intrinsics.checkNotNullExpressionValue(bArrZzp, "toByteArray(...)");
            loggerTransport.send(bArrZzp);
        }
        return Unit.INSTANCE;
    }

    public final void log(LogProtoT event, CorrelationData correlationData, ClientInfo clientInfo) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(correlationData, "correlationData");
        CoroutineScope coroutineScope = this.zze;
        if (coroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzm(this, event, correlationData, clientInfo, null), 3, null);
        } else {
            logInternal(event, correlationData, clientInfo);
        }
    }

    public final void logInternal(final LogProtoT event, final CorrelationData correlationData, final ClientInfo clientInfo) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(correlationData, "correlationData");
        Task<LoggingConfiguration> loggingConfiguration = this.zzc.getLoggingConfiguration();
        Executor executorZza = zzip.zza();
        final Function1 function1 = new Function1() { // from class: com.google.android.gms.dtdi.analytics.zzc
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return AnalyticsLogger.zzd(this.zza, event, correlationData, clientInfo, (LoggingConfiguration) obj);
            }
        };
        loggingConfiguration.addOnSuccessListener(executorZza, new OnSuccessListener() { // from class: com.google.android.gms.dtdi.analytics.zzd
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final /* synthetic */ void onSuccess(Object obj) {
                AnalyticsLogger.Companion companion = AnalyticsLogger.INSTANCE;
                function1.invoke(obj);
            }
        }).addOnFailureListener(zzip.zza(), zze.zza);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001JJ\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\b\b\u0001\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020)JT\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0013\"\b\b\u0001\u0010\u0014*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u00020(0'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020)2\b\u0010\"\u001a\u0004\u0018\u00010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00063"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$Companion;", "", "<init>", "()V", "DTDI_LOG_SOURCE", "", "TAG", "GMS_PACKAGE", "PACKAGE_PLAY_STORE", "MAX_VERSION_LENGTH", "", "GMS_BUILD_NUMBER_PATTERN", "Ljava/util/regex/Pattern;", "GMS_BUILD_NUMBER_UNKNOWN", "", "BATTERY_STATISTICS_CACHE_DURATION_MILLIS", "getBATTERY_STATISTICS_CACHE_DURATION_MILLIS$java_com_google_android_gmscore_integ_client_dtdi_dtdi$annotations", "Landroidx/annotation/VisibleForTesting;", "createInternal", "Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger;", "T", "context", "Landroid/content/Context;", "logInjector", "Lkotlin/Function2;", "Lcom/google/ambient/dtdi/logs/proto/DtdiClientLogKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "loggingConfigurationStrategy", "Lcom/google/android/gms/dtdi/analytics/LoggingConfigurationStrategy;", "loggerTransport", "Lcom/google/android/gms/dtdi/analytics/LoggerTransport;", "userType", "Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$UserType;", "ioScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/google/android/gms/common/internal/Hide;", "create", "logCreator", "Lkotlin/Function1;", "", "Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$AnalyticsUserType;", "getBatteryStatisticsInjector", "Lcom/google/android/gms/dtdi/analytics/AnalyticsLogger$LogInjector;", "getVersionInfoInjector", "Lcom/google/android/gms/dtdi/analytics/ClientInfo;", "getCookieBucketIdInjector", "parseBuildNumber", "versionName", "parseBuildNumber$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "BatteryStatisticsInjector", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final <T> AnalyticsLogger<T> create(Context context, final Function1<? super T, byte[]> logCreator, LoggingConfigurationStrategy loggingConfigurationStrategy, LoggerTransport loggerTransport, AnalyticsUserType userType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(logCreator, "logCreator");
            Intrinsics.checkNotNullParameter(loggingConfigurationStrategy, "loggingConfigurationStrategy");
            Intrinsics.checkNotNullParameter(loggerTransport, "loggerTransport");
            Intrinsics.checkNotNullParameter(userType, "userType");
            return new AnalyticsLogger<>(context, new Function1() { // from class: com.google.android.gms.dtdi.analytics.zzi
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object it) throws zzkv {
                    Intrinsics.checkNotNullParameter(it, "it");
                    zzbi zzbiVarZza = zzbi.zza((byte[]) logCreator.invoke(it));
                    Intrinsics.checkNotNullExpressionValue(zzbiVarZza, "parseFrom(...)");
                    return zzbiVarZza;
                }
            }, loggingConfigurationStrategy, loggerTransport, userType.getZzb(), null, null);
        }

        public final <T> AnalyticsLogger<T> create(Context context, final Function1<? super T, byte[]> logCreator, LoggingConfigurationStrategy loggingConfigurationStrategy, LoggerTransport loggerTransport, AnalyticsUserType userType, CoroutineScope ioScope) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(logCreator, "logCreator");
            Intrinsics.checkNotNullParameter(loggingConfigurationStrategy, "loggingConfigurationStrategy");
            Intrinsics.checkNotNullParameter(loggerTransport, "loggerTransport");
            Intrinsics.checkNotNullParameter(userType, "userType");
            return new AnalyticsLogger<>(context, new Function1() { // from class: com.google.android.gms.dtdi.analytics.zzg
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object it) throws zzkv {
                    Intrinsics.checkNotNullParameter(it, "it");
                    zzbi zzbiVarZza = zzbi.zza((byte[]) logCreator.invoke(it));
                    Intrinsics.checkNotNullExpressionValue(zzbiVarZza, "parseFrom(...)");
                    return zzbiVarZza;
                }
            }, loggingConfigurationStrategy, loggerTransport, userType.getZzb(), ioScope, null);
        }
    }
}
