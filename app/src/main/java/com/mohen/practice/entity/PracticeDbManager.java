package com.mohen.practice.entity;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeDbManager {
    private static final int VERSION = 5;
    private static PracticeDbManager mInstance;
    private PracticeDbHelper myHelper;

    private class PracticeDbHelper extends SQLiteOpenHelper {
        private void updateToVersion24(SQLiteDatabase db) {
        }

        private void updateToVersion25(SQLiteDatabase db) {
        }

        public PracticeDbHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            createAllTable(db);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            dropAllTable(db);
            createAllTable(db);
            while (oldVersion < newVersion) {
                if (oldVersion == 23) {
                    updateToVersion24(db);
                } else if (oldVersion == 24) {
                    updateToVersion25(db);
                }
                oldVersion++;
            }
        }

        private void createNewTable(SQLiteDatabase db, String sql) {
            db.execSQL(sql);
        }

        private void updateTable(SQLiteDatabase db) {
            db.execSQL("ALTER TABLE t_region RENAME TO t_region_temp");
            db.execSQL("CREATE TABLE t_region(_id integer primary key autoincrement, region varchar, code varchar, country varchar)");
            db.execSQL("insert into t_region(_id, region, code, country) select _id, region, code, \"CHINA\" from t_region_temp");
            db.execSQL("DROP TABLE t_region_temp");
        }

        private void createAllTable(SQLiteDatabase db) {
            db.execSQL(PracticeTimeEntity.CREATE_TABLE);
            db.execSQL(PracticeLimitTimeEntity.CREATE_TABLE);
            db.execSQL("create table crashLog(uuid text,msg text,md5 text,status integer);");
        }

        private void dropAllTable(SQLiteDatabase db) {
            db.execSQL("DROP TABLE IF EXISTS " + PracticeTimeEntity.TABLE_NAME);
            db.execSQL("DROP TABLE IF EXISTS " + PracticeLimitTimeEntity.TABLE_NAME);
            db.execSQL("DROP TABLE IF EXISTS crashLog");
        }
    }

    protected PracticeDbManager(Context context) {
        this.myHelper = null;
        this.myHelper = new PracticeDbHelper(context, "practice_database.db", null, 5);
    }

    public static PracticeDbManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new PracticeDbManager(context);
        }
        return mInstance;
    }

    public synchronized SQLiteDatabase getDb(boolean isWriteable) {
        try {
            if (isWriteable) {
                return this.myHelper.getWritableDatabase();
            }
            return this.myHelper.getReadableDatabase();
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean isExistPracticeTime(String userId, String id) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_time where user_id='" + userId + "' and practice_id='" + id + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() == 0) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return false;
        }
        if (cursorRawQuery.isClosed()) {
            return true;
        }
        cursorRawQuery.close();
        return true;
    }

    public PracticeTimeEntity getPracticeTime(String userId, String id) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_time where user_id='" + userId + "' and practice_id='" + id + "'", null);
        cursorRawQuery.moveToFirst();
        PracticeTimeEntity practiceTimeEntity = new PracticeTimeEntity();
        practiceTimeEntity.setUserId(userId);
        practiceTimeEntity.setLimit(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("limitTime")));
        practiceTimeEntity.setPracticeId(id);
        practiceTimeEntity.setStart(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("start")));
        return practiceTimeEntity;
    }

    public void insertPracticeTime(PracticeTimeEntity entity) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", entity.getUserId());
        contentValues.put("practice_id", entity.getPracticeId());
        contentValues.put("limitTime", Integer.valueOf(entity.getLimit()));
        contentValues.put("start", entity.getStart());
        db.replace(PracticeTimeEntity.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void deletePracticeTime(PracticeTimeEntity entity) {
        getDb(false).execSQL("delete from practice_time where user_id='" + entity.getUserId() + "' and practice_id='" + entity.getPracticeId() + "'");
    }

    public boolean isExistPracticeLimitTime(String userId, String practiceId) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_limit_time where user_id='" + userId + "' and practice_id='" + practiceId + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() == 0) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return false;
        }
        if (cursorRawQuery.isClosed()) {
            return true;
        }
        cursorRawQuery.close();
        return true;
    }

    public PracticeLimitTimeEntity getPracticeLimitTime(String userId, String id) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_limit_time where user_id='" + userId + "' and practice_id='" + id + "'", null);
        if (cursorRawQuery.getCount() == 0) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return null;
        }
        cursorRawQuery.moveToFirst();
        PracticeLimitTimeEntity practiceLimitTimeEntity = new PracticeLimitTimeEntity();
        practiceLimitTimeEntity.setUserId(userId);
        practiceLimitTimeEntity.setPracticeId(id);
        practiceLimitTimeEntity.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
        practiceLimitTimeEntity.setLimit(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("limitTime")));
        practiceLimitTimeEntity.setLimitStart(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PracticeLimitTimeEntity._LIMIT_START_TIME)));
        practiceLimitTimeEntity.setLimitEnd(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PracticeLimitTimeEntity._LIMIT_END_TIME)));
        practiceLimitTimeEntity.setStart(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("start")));
        practiceLimitTimeEntity.setServerStart(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PracticeLimitTimeEntity._SERVER_START)));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return practiceLimitTimeEntity;
    }

    public void insertPracticeLimitTime(PracticeLimitTimeEntity entity) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", entity.getUserId());
        contentValues.put("practice_id", entity.getPracticeId());
        contentValues.put("type", Integer.valueOf(entity.getType()));
        contentValues.put("limitTime", Integer.valueOf(entity.getLimit()));
        contentValues.put(PracticeLimitTimeEntity._LIMIT_START_TIME, entity.getLimitStart());
        contentValues.put(PracticeLimitTimeEntity._LIMIT_END_TIME, entity.getLimitEnd());
        contentValues.put("start", entity.getStart());
        contentValues.put(PracticeLimitTimeEntity._SERVER_START, entity.getServerStart());
        db.replace(PracticeLimitTimeEntity.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void deletePracticeLimitTime(PracticeLimitTimeEntity entity) {
        getDb(false).execSQL("delete from practice_limit_time where user_id='" + entity.getUserId() + "' and practice_id='" + entity.getPracticeId() + "'");
    }

    public boolean isExistUnSubmitCrashLog() {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from crashLog where status='0'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() == 0) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return false;
        }
        if (cursorRawQuery.isClosed()) {
            return true;
        }
        cursorRawQuery.close();
        return true;
    }

    public void insertCrashLog(CrashLog log) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uuid", log.getUuid());
        contentValues.put("msg", log.getMsg());
        contentValues.put("md5", log.getMd5());
        contentValues.put("status", Integer.valueOf(log.getStatus()));
        db.replace("crashLog", null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public List<CrashLog> getAllCrashLog() {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from crashLog where status='0'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            CrashLog crashLog = new CrashLog();
            crashLog.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            crashLog.setMsg(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("msg")));
            crashLog.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            crashLog.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            arrayList.add(crashLog);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void updateCrashLogStatus(String uuid) {
        getDb(false).execSQL("update crashLog set status=1 where uuid='" + uuid + "'");
    }

    public void deleteCrashLog(String uuid) {
        getDb(false).execSQL("delete from crashLog where uuid='" + uuid + "'");
    }

    public void close() {
        this.myHelper.close();
    }
}
