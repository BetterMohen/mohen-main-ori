package com.mohen.edu.main.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class HangUtils {
    public static void hideHome(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.example.edcationcloud/hideHomeButton"), null, str, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return;
        }
        cursorQuery.moveToFirst();
        cursorQuery.getString(0);
        cursorQuery.close();
    }

    public static void hideBack(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.example.edcationcloud/hideBackButton"), null, str, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return;
        }
        cursorQuery.moveToFirst();
        cursorQuery.getString(0);
        cursorQuery.close();
    }

    public static void hideMenu(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.example.edcationcloud/hideTaskButton"), null, str, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            return;
        }
        cursorQuery.moveToFirst();
        cursorQuery.getString(0);
        cursorQuery.close();
    }

    public static String captureScreen(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://com.example.edcationcloud/screen_shot"), null, null, new String[]{str}, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            if (cursorQuery == null) {
                return "";
            }
            cursorQuery.close();
            return "";
        }
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(0);
        cursorQuery.close();
        return string;
    }
}
