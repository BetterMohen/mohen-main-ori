package com.google.android.gms.dtdi.analytics;

import android.content.Context;
import com.google.android.gms.dtdi.Dtdi;
import com.google.android.gms.dtdi.core.DtdiClient;
import com.google.android.gms.dtdi.core.zzo;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¨\u0006\u000f"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/PackageLoggingConfigurationStrategy;", "Lcom/google/android/gms/dtdi/analytics/LoggingConfigurationStrategy;", "dtdiClient", "Lcom/google/android/gms/dtdi/core/DtdiClient;", "apiSurface", "", "<init>", "(Lcom/google/android/gms/dtdi/core/DtdiClient;I)V", "Landroidx/annotation/VisibleForTesting;", "packageConfigurationRequest", "Lcom/google/android/gms/dtdi/core/PackageConfigurationRequest;", "getLoggingConfiguration", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class PackageLoggingConfigurationStrategy implements LoggingConfigurationStrategy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DtdiClient zza;
    private final int zzb;
    private final zzo zzc;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u0010"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/PackageLoggingConfigurationStrategy$Companion;", "", "<init>", "()V", "fromContext", "Lcom/google/android/gms/dtdi/analytics/PackageLoggingConfigurationStrategy;", "context", "Landroid/content/Context;", "apiSurface", "", "getLoggingConfiguration", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;", "packageConfiguration", "Lcom/google/android/gms/dtdi/core/PackageConfiguration;", "Lcom/google/android/gms/common/internal/Hide;", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final PackageLoggingConfigurationStrategy fromContext(Context context, int apiSurface) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new PackageLoggingConfigurationStrategy(Dtdi.INSTANCE.getClient(context), apiSurface);
        }
    }

    public PackageLoggingConfigurationStrategy(DtdiClient dtdiClient, int i) {
        Intrinsics.checkNotNullParameter(dtdiClient, "dtdiClient");
        this.zza = dtdiClient;
        this.zzb = i;
        this.zzc = new zzo(CollectionsKt.listOf(Integer.valueOf(i)));
    }

    @Override // com.google.android.gms.dtdi.analytics.LoggingConfigurationStrategy
    public Task<LoggingConfiguration> getLoggingConfiguration() {
        Task packageConfiguration = this.zza.zza(this.zzc);
        Intrinsics.checkNotNullParameter(packageConfiguration, "packageConfiguration");
        final int i = this.zzb;
        Task<LoggingConfiguration> taskContinueWith = packageConfiguration.continueWith(new Continuation() { // from class: com.google.android.gms.dtdi.analytics.zzn
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task responseTask) throws ExecutionException {
                Intrinsics.checkNotNullParameter(responseTask, "responseTask");
                if (!responseTask.isSuccessful()) {
                    throw new ExecutionException("failed to get logging availability", responseTask.getException());
                }
                int i2 = i;
                com.google.android.gms.dtdi.core.zzm zzmVar = (com.google.android.gms.dtdi.core.zzm) responseTask.getResult();
                return new LoggingConfiguration(zzmVar.zzb(i2) == 1, zzmVar.zza());
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        return taskContinueWith;
    }
}
