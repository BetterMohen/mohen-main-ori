package com.google.android.gms.dtdi.core;

import com.google.zxing.decoding.Intents;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.PARAMETER, ElementType.TYPE_USE})
@Metadata(m95d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000Ê\u0001\u000e\b\u0004\u0012\n\b\u0005\u0012\u0006\b\n0\u00068\u0007Ê\u0001\u001a\b\b\u0012\u0016\b\t\u0012\u0012\b\fJ\u0006\b\n0\n8\u000bJ\u0006\b\n0\n8\f¨\u0006\u0003"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DiscoveryFeature;", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", Intents.WifiConnect.TYPE, "VALUE_PARAMETER"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE, AnnotationTarget.VALUE_PARAMETER})
@Retention(RetentionPolicy.SOURCE)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface DiscoveryFeature {
    public static final int CAST = 2;
    public static final int CROSS_DEVICE_SDK = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;
    public static final int MULTIDEVICE_SYNC = 3;
    public static final int UNKNOWN = 0;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DiscoveryFeature$Companion;", "", "<init>", "()V", "UNKNOWN", "", "CROSS_DEVICE_SDK", "CAST", "MULTIDEVICE_SYNC", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        public static final int CAST = 2;
        public static final int CROSS_DEVICE_SDK = 1;
        public static final int MULTIDEVICE_SYNC = 3;
        public static final int UNKNOWN = 0;
        static final /* synthetic */ Companion zza = new Companion();

        private Companion() {
        }
    }
}
