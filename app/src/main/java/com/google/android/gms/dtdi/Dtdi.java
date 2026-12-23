package com.google.android.gms.dtdi;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.dtdi.core.DtdiClient;
import com.google.android.gms.internal.dtdi.zzfx;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004¨\u0006\u0005"}, m96d2 = {"Lcom/google/android/gms/dtdi/Dtdi;", "", "<init>", "()V", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class Dtdi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007b\u0002\b\b¨\u0006\u0010"}, m96d2 = {"Lcom/google/android/gms/dtdi/Dtdi$Companion;", "", "<init>", "()V", "getClient", "Lcom/google/android/gms/dtdi/core/DtdiClient;", "context", "Landroid/content/Context;", "Lkotlin/jvm/JvmStatic;", "activity", "Landroid/app/Activity;", "getCrossDeviceClient", "Lcom/google/android/gms/dtdi/crossdevice/CrossDeviceClient;", "Lcom/google/android/gms/common/internal/Hide;", "getIdentityManagerClient", "Lcom/google/android/gms/dtdi/identity/IdentityManagerClient;", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        public final DtdiClient getClient(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new zzfx(activity);
        }

        @JvmStatic
        public final DtdiClient getClient(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new zzfx(context);
        }
    }

    private Dtdi() {
    }

    @JvmStatic
    public static final DtdiClient getClient(Activity activity) {
        return INSTANCE.getClient(activity);
    }

    @JvmStatic
    public static final DtdiClient getClient(Context context) {
        return INSTANCE.getClient(context);
    }
}
