package com.mohen.edu.main.action;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import com.mohen.edu.main.database.entity.User;

/* JADX INFO: loaded from: classes.dex */
public class ActionSystemInfo {
    private static ActionSystemInfo me;
    private String kid;
    private Context mContext;
    private String sid;

    public ActionSystemInfo(Context context) {
        this.mContext = context;
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0 && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        cursorQuery.moveToFirst();
        this.sid = cursorQuery.getString(cursorQuery.getColumnIndex("courseId"));
        this.kid = cursorQuery.getString(cursorQuery.getColumnIndex("knowledgeId"));
        if (cursorQuery.isClosed()) {
            return;
        }
        cursorQuery.close();
    }

    private int getCurrentBattery() {
        Intent intentRegisterReceiver = this.mContext.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (intentRegisterReceiver.getIntExtra("level", 0) * 100) / intentRegisterReceiver.getIntExtra("scale", 100);
    }
}
