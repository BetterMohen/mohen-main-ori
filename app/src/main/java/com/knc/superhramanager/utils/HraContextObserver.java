package com.knc.superhramanager.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class HraContextObserver extends ContentObserver {
    public static final int ADB_INSTALL = 1;
    public static final String KEY = "HRA";
    ContentResolver contentResolver;
    Context mContext;
    Handler mHandler;
    MessageDigest md5;
    Uri uriAnswer;
    Uri uriQuest;

    public HraContextObserver(Context context, Handler handler) {
        super(handler);
        this.mContext = context;
        this.mHandler = handler;
        this.uriQuest = Uri.parse("content://com.android.server.hra.provider/UserQuestList");
        this.contentResolver = this.mContext.getContentResolver();
        try {
            this.md5 = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri, int i) {
        super.onChange(z, uri, i);
        Log.i("hra", "onChange abc");
        Cursor cursorQuery = this.contentResolver.query(this.uriQuest, null, null, null, "id DESC LIMIT 1");
        if (cursorQuery.moveToNext()) {
            int i2 = cursorQuery.getInt(0);
            String string = cursorQuery.getString(1);
            int i3 = cursorQuery.getInt(2);
            Log.i("hra", "onChange id " + i2);
            this.mHandler.obtainMessage(1, i3, 0, string).sendToTarget();
            cursorQuery.close();
        }
    }

    public void insert(int i, String str) {
        this.md5.update(KEY.getBytes(StandardCharsets.UTF_8));
        this.md5.update(str.getBytes(StandardCharsets.UTF_8));
        String strByteArray2HexString = HexUtils.byteArray2HexString(this.md5.digest());
        ContentValues contentValues = new ContentValues();
        contentValues.put("type_name", Integer.valueOf(i));
        contentValues.put("pkg_name", str);
        contentValues.put("flag", strByteArray2HexString);
        this.contentResolver.insert(this.uriAnswer, contentValues);
    }

    public void registerContentObserver() {
        this.contentResolver.registerContentObserver(this.uriQuest, true, this);
    }

    public void unregisterContentObserver() {
        this.contentResolver.unregisterContentObserver(this);
    }
}
