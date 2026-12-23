package com.google.android.gms.dtdi.core;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001J\u001c\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0007b\u0002\b\u0017¨\u0006\u001b"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/GetDevicesResultSerializer;", "", "<init>", "()V", "VERSION_KEY", "", "DEVICE_KEY_PREFIX", "SELECTED_DEVICE_TOKEN_KEY", "SELECTED_DEVICE_DISPLAY_NAME_KEY", "SELECTED_DEVICE_REMOTE_SCOPE_KEY", "ANALYTICS_INFO_KEY", "serialize", "", "result", "Lcom/google/android/gms/dtdi/core/GetDevicesResult;", "intent", "Landroid/content/Intent;", "extra", "serialize$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "serializeVersion1", "serializeVersion1$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "Landroidx/annotation/VisibleForTesting;", "deserialize", "Lkotlin/jvm/JvmStatic;", "deserializeVersion1", "bundle", "Landroid/os/Bundle;", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class GetDevicesResultSerializer {
    public static final GetDevicesResultSerializer INSTANCE = new GetDevicesResultSerializer();

    private GetDevicesResultSerializer() {
    }

    @JvmStatic
    public static final GetDevicesResult deserialize(Intent intent, String extra) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Bundle bundleExtra = intent.getBundleExtra(extra);
        if (bundleExtra == null) {
            throw new IllegalStateException("Missing extra.");
        }
        int i = 0;
        int i2 = bundleExtra.getInt("com.google.android.gms.dtdi.core.extra.SELECTED_DEVICES_VERSION", 0);
        if (i2 == 0) {
            throw new IllegalStateException("Missing version.");
        }
        if (i2 != 1) {
            throw new IllegalStateException("Invalid version.");
        }
        AnalyticsInfo analyticsInfo = (AnalyticsInfo) SafeParcelableSerializer.deserializeFromBytes(bundleExtra.getByteArray("com.google.android.gms.dtdi.core.extra.ANALYTICS_INFO"), AnalyticsInfo.CREATOR);
        ArrayList arrayList = new ArrayList();
        while (true) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 46);
            sb.append("com.google.android.gms.dtdi.core.extra.DEVICE_");
            sb.append(i);
            Bundle bundle = bundleExtra.getBundle(sb.toString());
            if (bundle == null) {
                Intrinsics.checkNotNull(analyticsInfo);
                return new GetDevicesResult(arrayList, analyticsInfo);
            }
            String string = bundle.getString("com.google.android.gms.dtdi.core.extra.SELECTED_DEVICE_DISPLAY_NAME");
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            IBinder binder = bundle.getBinder("com.google.android.gms.dtdi.core.extra.SELECTED_DEVICE_TOKEN");
            if (binder == null) {
                throw new IllegalStateException("Required value was null.");
            }
            byte[] byteArray = bundle.getByteArray("com.google.android.gms.dtdi.core.extra.SELECTED_DEVICE_REMOTE_SCOPE");
            arrayList.add(new SelectedDevice(binder, string, byteArray != null ? (RemoteAppScope) SafeParcelableSerializer.deserializeFromBytes(byteArray, RemoteAppScope.CREATOR) : null));
            i++;
        }
    }
}
