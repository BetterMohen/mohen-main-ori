package com.mohen.edu.main.database.entity;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public class ParentSQLiteOpenHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "mohen_provider.db";
    private static final int DB_VERSION = 16;

    public ParentSQLiteOpenHelper(Context context, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, DB_NAME, cursorFactory, 16);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        createAllTable(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        dropAllTable(sQLiteDatabase);
        createAllTable(sQLiteDatabase);
    }

    private void createAllTable(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(User.CREATE_TABLE_SQL);
        sQLiteDatabase.execSQL(NewCourse.CREATE_TABLE);
        sQLiteDatabase.execSQL(UserAction.CREATE_TABLE);
        sQLiteDatabase.execSQL(SysInfoEntity.CREATE_TABLE);
        sQLiteDatabase.execSQL(UserPhoneInfo.CREATE_TABLE);
    }

    private void dropAllTable(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + User.USER_TABLE);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewCourse.TABLE_NAME);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + UserAction.TABLE_NAME);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + SysInfoEntity.TABLE_NAME);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + UserPhoneInfo.PHONE_TABLE);
    }
}
