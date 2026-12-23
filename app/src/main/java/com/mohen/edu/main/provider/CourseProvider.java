package com.mohen.edu.main.provider;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.ParentSQLiteOpenHelper;

/* JADX INFO: loaded from: classes.dex */
public class CourseProvider extends ContentProvider {
    private static final int DELETE_BACK = 0;
    private ParentSQLiteOpenHelper mSqliteHelper;

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mSqliteHelper = new ParentSQLiteOpenHelper(getContext(), null);
        return true;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        long jInsert = this.mSqliteHelper.getWritableDatabase().insert(NewCourse.TABLE_NAME, null, contentValues);
        if (jInsert >= 0) {
            return ContentUris.withAppendedId(uri, jInsert);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return this.mSqliteHelper.getWritableDatabase().update(NewCourse.TABLE_NAME, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteDatabase writableDatabase = this.mSqliteHelper.getWritableDatabase();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(NewCourse.TABLE_NAME);
        return sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        this.mSqliteHelper.getWritableDatabase().delete(NewCourse.TABLE_NAME, str, strArr);
        return 0;
    }
}
