package com.google.android.gms.dtdi.core;

import android.app.BackgroundServiceStartNotAllowedException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.dtdi.zzia;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzr extends BroadcastReceiver {
    public zzr() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ zzr(zzia zziaVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzia startServiceWrapper = new zzia();
        Intrinsics.checkNotNullParameter(startServiceWrapper, "startServiceWrapper");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("com.google.android.gms.dtdi.core.extra.SERVICE_COMPONENT");
        ComponentName componentNameUnflattenFromString = stringExtra != null ? ComponentName.unflattenFromString(stringExtra) : null;
        if (componentNameUnflattenFromString == null) {
            Log.e("Dtdi.RoutingReceiver", "No component found in intent; not starting service");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder(componentNameUnflattenFromString.toString().length() + 18);
            sb.append("Starting service: ");
            sb.append(componentNameUnflattenFromString);
            Log.i("Dtdi.RoutingReceiver", sb.toString());
            Intent intent2 = new Intent().setComponent(componentNameUnflattenFromString).addFlags(4);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                intent2.putExtras(extras);
            }
            Unit unit = Unit.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(intent2, "apply(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent2, "intent");
            context.startService(intent2);
        } catch (IllegalStateException e) {
            if (PlatformVersion.isAtLeastS() && (e instanceof BackgroundServiceStartNotAllowedException)) {
                Log.e("Dtdi.RoutingReceiver", "Failed to start service due to background service start not allowed", e);
            }
        } catch (SecurityException e2) {
            Log.e("Dtdi.RoutingReceiver", "Failed to start service due to security exception", e2);
        }
    }
}
