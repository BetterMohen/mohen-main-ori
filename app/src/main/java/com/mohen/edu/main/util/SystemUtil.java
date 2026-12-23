package com.mohen.edu.main.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SystemUtil {
    public static void hideAllBar(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    public static boolean isBroadcastRegister(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("path", "com.mohen.broadcast");
        List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) ? false : true;
    }
}
