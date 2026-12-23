package com.google.android.gms.dtdi.analytics;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zze implements OnFailureListener {
    static final /* synthetic */ zze zza = new zze();

    private /* synthetic */ zze() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final /* synthetic */ void onFailure(Exception e) {
        AnalyticsLogger.Companion companion = AnalyticsLogger.INSTANCE;
        Intrinsics.checkNotNullParameter(e, "e");
        Log.w("AnalyticsLogger", "unable to determine logging consent", e);
    }
}
