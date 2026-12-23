package com.google.android.gms.dtdi.analytics;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(m95d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000Ê\u0001\u000e\b\u0004\u0012\n\b\u0005\u0012\u0006\b\n0\u00068\u0007¨\u0006\u0003"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/BuildTypes;", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface BuildTypes {
    public static final int BUILD_TYPE_DEBUG = 1;
    public static final int BUILD_TYPE_PROD = 2;
    public static final int BUILD_TYPE_UNKNOWN = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/BuildTypes$Companion;", "", "<init>", "()V", "BUILD_TYPE_UNKNOWN", "", "BUILD_TYPE_DEBUG", "BUILD_TYPE_PROD", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        public static final int BUILD_TYPE_DEBUG = 1;
        public static final int BUILD_TYPE_PROD = 2;
        public static final int BUILD_TYPE_UNKNOWN = 0;
        static final /* synthetic */ Companion zza = new Companion();

        private Companion() {
        }
    }
}
