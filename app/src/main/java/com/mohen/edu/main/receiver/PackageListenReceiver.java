package com.mohen.edu.main.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public class PackageListenReceiver extends BroadcastReceiver {
    public static final String ACTION_PACKAGE_CHANGED = "package_upgrade_broadcast";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().toString().equals("android.intent.action.PACKAGE_ADDED")) {
            Log.d("johnson", "receive broadcast android.intent.action.PACKAGE_ADDED");
            String string = intent.getDataString().toString();
            String str = string.contains(LatexConstant.Colon) ? string.split(LatexConstant.Colon)[1] : string;
            Log.d("johnson", "PackageListenReceiver package changed " + string);
            Intent intent2 = new Intent();
            intent2.setAction(ACTION_PACKAGE_CHANGED);
            intent2.putExtra("package", str);
            context.sendBroadcast(intent2);
        }
    }
}
