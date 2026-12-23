package com.mohen.edu.main.database.entity;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.mohen.edu.main.bean.ActiveClass;
import com.mohen.edu.main.composition.CompositionBlock;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.person.note.PersonNoteSinglePageEntity;
import com.mohen.edu.main.util.DateUtil;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DbManager {
    private static final int VERSION = 37;
    private static DbManager mInstance;
    private DbHelper myHelper;

    private class DbHelper extends SQLiteOpenHelper {
        private void updateToVersion24(SQLiteDatabase sQLiteDatabase) {
        }

        private void updateToVersion25(SQLiteDatabase sQLiteDatabase) {
        }

        public DbHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            createAllTable(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            dropAllTable(sQLiteDatabase);
            createAllTable(sQLiteDatabase);
            while (i < i2) {
                if (i == 23) {
                    updateToVersion24(sQLiteDatabase);
                } else if (i == 24) {
                    updateToVersion25(sQLiteDatabase);
                }
                i++;
            }
        }

        private void createNewTable(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL(str);
        }

        private void updateTable(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("ALTER TABLE t_region RENAME TO t_region_temp");
            sQLiteDatabase.execSQL("CREATE TABLE t_region(_id integer primary key autoincrement, region varchar, code varchar, country varchar)");
            sQLiteDatabase.execSQL("insert into t_region(_id, region, code, country) select _id, region, code, \"CHINA\" from t_region_temp");
            sQLiteDatabase.execSQL("DROP TABLE t_region_temp");
        }

        private void createAllTable(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(NewInformationData.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewPageData.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewPersonNoteBook.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewCompositionBook.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewCompositionData.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewCompositionPage.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewPersonNotePage.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewPhoto.CREATE_TABLE);
            sQLiteDatabase.execSQL(CaptureNoteBook.CREATE_TABLE);
            sQLiteDatabase.execSQL("create table crashLog(uuid text,msg text,md5 text,status integer);");
            sQLiteDatabase.execSQL(PracticeOfficialData.CREATE_TABLE);
            sQLiteDatabase.execSQL(NewNotePage.CREATE_TABLE);
            sQLiteDatabase.execSQL(ForbidActivityData.CREATE_TABLE);
        }

        private void dropAllTable(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewInformationData.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewPageData.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewPersonNoteBook.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewCompositionBook.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewCompositionData.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewCompositionPage.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewPersonNotePage.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewPhoto.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + CaptureNoteBook.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS crashLog");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + PracticeOfficialData.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NewNotePage.TABLE_NAME);
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + ForbidActivityData.TABLE_NAME);
        }
    }

    protected DbManager(Context context) {
        this.myHelper = null;
        this.myHelper = new DbHelper(context, "database.db", null, 37);
    }

    public static DbManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new DbManager(context);
        }
        return mInstance;
    }

    public synchronized SQLiteDatabase getDb(boolean z) {
        try {
            if (z) {
                return this.myHelper.getWritableDatabase();
            }
            return this.myHelper.getReadableDatabase();
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getUserConnectStatus(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(User.CONTENT_URI, null, "key=" + str, null, null);
        int i = 0;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getColumnCount() != 0) {
                    cursorQuery.moveToFirst();
                    i = cursorQuery.getInt(cursorQuery.getColumnIndex("connect"));
                    return i;
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return 0;
    }

    public String getUserTeacherIP(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(User.CONTENT_URI, null, "key=" + str, null, null);
        if (cursorQuery == null) {
            return "";
        }
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(cursorQuery.getColumnIndex("teacherIP"));
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return string;
    }

    public void updateUserConnectInfo(Context context, String str, int i, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("connect", Integer.valueOf(i));
        if (str2.equals("")) {
            contentValues.put("teacherIP", str2);
        } else {
            contentValues.put("teacherIP", ImportantUrl.getActualTeacherPreURL(str2));
        }
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserLockStatus(Context context, String str, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("lock", Integer.valueOf(i));
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserBroadcastStatus(Context context, String str, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("broadcast", Integer.valueOf(i));
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserBlackStatus(Context context, String str, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("black", Integer.valueOf(i));
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserCourseAndKnowledgeId(Context context, String str, String str2, String str3) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("courseId", str2);
        contentValues.put("knowledgeId", str3);
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserBaseUrlInfo(Context context, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("baseUrl", str2);
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserCdnUrlInfo(Context context, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("cdnUrl", str2);
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserUIMode(Context context, String str, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uiMode", Integer.valueOf(i));
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public void updateUserPhoneNumber(Context context, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("phone", str2);
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    public boolean isExistLoginUserInfo(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(User.CONTENT_URI, null, "gpId='0'", null, null);
        if (cursorQuery == null) {
            return false;
        }
        boolean z = cursorQuery.getCount() != 0;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public boolean isExistUnuseUser(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(User.CONTENT_URI, null, "gpId='1' and number='" + str + "'", null, null);
        if (cursorQuery == null) {
            return false;
        }
        boolean z = cursorQuery.getCount() != 0;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public void deleteAllExitLoginInfo(Context context) {
        context.getContentResolver().delete(User.CONTENT_URI, null, null);
    }

    public void updateUserLoginInfoStatus(Context context, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("gpId", str2);
        contentResolver.update(User.CONTENT_URI, contentValues, "key=" + str, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009e A[DONT_GENERATE] */
    public List<ActiveClass> parserMyActiveClass(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(User.CONTENT_URI, null, "key=" + str, null, null);
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(cursorQuery.getColumnIndex("content"));
        ActiveClass activeClass = new ActiveClass();
        activeClass.setClassId(cursorQuery.getString(cursorQuery.getColumnIndex("classid")));
        activeClass.setName(cursorQuery.getString(cursorQuery.getColumnIndex("classname")));
        arrayList.add(activeClass);
        try {
            JSONArray jSONArray = new JSONObject(string).getJSONArray("classlist");
            for (int i = 0; i < jSONArray.length(); i++) {
                ActiveClass activeClass2 = new ActiveClass();
                activeClass2.setClassId(jSONArray.getJSONObject(i).getString("_id"));
                activeClass2.setName(jSONArray.getJSONObject(i).getString("name"));
                arrayList.add(activeClass2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
        return arrayList;
    }

    public List<UserPhoneInfo> getAllUserPhones(Context context, String str, int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(UserPhoneInfo.CONTENT_URI, null, "account='" + str + "' and type" + LatexConstant.EQUAL + i, null, null);
        cursorQuery.moveToFirst();
        while (!cursorQuery.isAfterLast()) {
            UserPhoneInfo userPhoneInfo = new UserPhoneInfo();
            userPhoneInfo.setAccount(cursorQuery.getString(cursorQuery.getColumnIndex("account")));
            userPhoneInfo.setDomainId(cursorQuery.getString(cursorQuery.getColumnIndex(UserPhoneInfo._DOMAIN_ID)));
            userPhoneInfo.setWhiteType(cursorQuery.getInt(cursorQuery.getColumnIndex("type")));
            userPhoneInfo.setWhiteNumber(cursorQuery.getString(cursorQuery.getColumnIndex(UserPhoneInfo._WHITE_NUMBER)));
            userPhoneInfo.setWhiteCall(cursorQuery.getString(cursorQuery.getColumnIndex(UserPhoneInfo._WHITE_CALL)));
            userPhoneInfo.setBack1(cursorQuery.getString(cursorQuery.getColumnIndex(UserPhoneInfo._BACK_1)));
            userPhoneInfo.setBack2(cursorQuery.getString(cursorQuery.getColumnIndex(UserPhoneInfo._BACK_2)));
            arrayList.add(userPhoneInfo);
            cursorQuery.moveToNext();
        }
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public void insertUserPhoneInfo(Context context, UserPhoneInfo userPhoneInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("account", userPhoneInfo.getAccount());
        contentValues.put(UserPhoneInfo._DOMAIN_ID, userPhoneInfo.getDomainId());
        contentValues.put("user_number", userPhoneInfo.getUserNumber());
        contentValues.put("type", Integer.valueOf(userPhoneInfo.getWhiteType()));
        contentValues.put(UserPhoneInfo._WHITE_NUMBER, userPhoneInfo.getWhiteNumber());
        contentValues.put(UserPhoneInfo._WHITE_CALL, userPhoneInfo.getWhiteCall());
        contentValues.put(UserPhoneInfo._BACK_1, userPhoneInfo.getBack1());
        contentValues.put(UserPhoneInfo._BACK_2, userPhoneInfo.getBack2());
        context.getContentResolver().insert(UserPhoneInfo.CONTENT_URI, contentValues);
    }

    public void deleteAllPhoneInfos(Context context) {
        context.getContentResolver().delete(UserPhoneInfo.CONTENT_URI, null, null);
    }

    public boolean isCourseExist(String str, Context context) {
        Cursor cursorQuery = context.getContentResolver().query(NewCourse.CONTENT_URI, null, "name='" + str + "'", null, null);
        if (cursorQuery == null) {
            return false;
        }
        boolean z = cursorQuery.getCount() != 0;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public void updateOneCourse(NewCourse newCourse, Context context) {
        if (isCourseExist(newCourse.getName(), context)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", newCourse.getId());
            contentValues.put("color", newCourse.getColor());
            contentValues.put("name", newCourse.getName());
            context.getContentResolver().update(NewCourse.CONTENT_URI, contentValues, "name='" + newCourse.getName() + "'", null);
            return;
        }
        insertOneCourse(newCourse, context);
    }

    private void insertOneCourse(NewCourse newCourse, Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", newCourse.getId());
        contentValues.put("color", newCourse.getColor());
        contentValues.put("name", newCourse.getName());
        context.getContentResolver().insert(NewCourse.CONTENT_URI, contentValues);
    }

    public List<NewCourse> getCourseList(Context context) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(NewCourse.CONTENT_URI, null, null, null, null);
        cursorQuery.moveToFirst();
        while (!cursorQuery.isAfterLast()) {
            NewCourse newCourse = new NewCourse();
            newCourse.setId(cursorQuery.getString(cursorQuery.getColumnIndex("_id")));
            newCourse.setName(cursorQuery.getString(cursorQuery.getColumnIndex("name")));
            newCourse.setColor(cursorQuery.getString(cursorQuery.getColumnIndex("color")));
            arrayList.add(newCourse);
            cursorQuery.moveToNext();
        }
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public void insertInformationData(List<NewInformationData> list) {
        for (int i = 0; i < list.size(); i++) {
            insertPracticeRecord(list.get(i));
        }
    }

    public void insertOneNewInformationData(NewInformationData newInformationData) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", newInformationData.getId());
        contentValues.put("uid", newInformationData.getUid());
        contentValues.put("date", Integer.valueOf(newInformationData.getDate()));
        contentValues.put("course", newInformationData.getCourse());
        contentValues.put("status", Integer.valueOf(newInformationData.getStatus()));
        contentValues.put("content", newInformationData.getContent());
        contentValues.put("type", Integer.valueOf(newInformationData.getType()));
        db.replace(NewInformationData.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void updateNewInformationStatus(String str, int i) {
        getDb(false).execSQL("update new_information set status=" + i + " where _id='" + str + "'");
    }

    public void deleteNewInformationDataByDate(int i, int i2) {
        getDb(false).execSQL("delete from new_information where date='" + i + "' and type='" + i2 + "'");
    }

    public void deleteNewInformationByType(int i) {
        getDb(false).execSQL("delete from new_information where type='" + i + "'");
    }

    public void deleteLessonNoteByCourse(String str, int i) {
        getDb(false).execSQL("delete from new_information where type='" + i + "' and course='" + str + "'");
    }

    public List<NewInformationData> queryAllNewInformationDataByDate(int i, int i2) {
        String str;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        if (i2 == 0) {
            str = "select * from new_information where date='" + i + "' and type='0'";
        } else {
            str = "select * from new_information where date='" + i + "' and type='9'";
        }
        Cursor cursorRawQuery = db.rawQuery(str, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            arrayList.add(newInformationData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewInformationData> queryAllObjectiveInformation(int i) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where date='" + i + "' and type='0'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            if (ContentParser.parserPracticeFormat(newInformationData.getContent()) == 3) {
                arrayList.add(newInformationData);
            }
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewInformationData> queryNoteByCourse(int i, String str) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        String str2 = "select * from new_information where course='" + str + "' and type='2'";
        Log.d("johnson", "sql is " + str2);
        Cursor cursorRawQuery = db.rawQuery(str2, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            arrayList.add(newInformationData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public NewInformationData queryNewInformationDataById(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where _id='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return null;
        }
        NewInformationData newInformationData = new NewInformationData();
        newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
        newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
        newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
        newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
        newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
        newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
        newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return newInformationData;
    }

    public int queryNewInformationDate(String str, String str2) {
        SQLiteDatabase db = getDb(false);
        String str3 = "select * from new_information where _id='" + str2 + "' and uid='" + str + "'";
        Log.d("johnson", "sql is " + str3);
        Cursor cursorRawQuery = db.rawQuery(str3, null);
        cursorRawQuery.moveToFirst();
        Log.d("johnson", "cursor length is " + cursorRawQuery.getCount());
        int i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return i;
    }

    public List<NewInformationData> queryExistHomework(int i, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where type=" + i + " and uid='" + str + "' order by date desc", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            arrayList.add(newInformationData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void deleteNewInformationDataById(String str) {
        getDb(false).execSQL("delete from new_information where _id='" + str + "'");
    }

    public boolean isPracticeRecordExist(NewInformationData newInformationData) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where _id='" + newInformationData.getId() + "' and uid='" + newInformationData.getUid() + "'", null);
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

    public void insertPracticeRecord(NewInformationData newInformationData) {
        if (isPracticeRecordExist(newInformationData)) {
            updatePracticeRecord(newInformationData);
        } else {
            insertOneNewInformationData(newInformationData);
        }
    }

    public void updatePracticeRecord(NewInformationData newInformationData) {
        getDb(false).execSQL("update new_information set status='" + newInformationData.getStatus() + "' , content='" + newInformationData.getContent() + "' where _id='" + newInformationData.getId() + "'");
    }

    public List<NewInformationData> getDurationHomeworkRecord(int i, int i2, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where type='1' and date >= '" + i + "' and date<= '" + i2 + "' and uid='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            arrayList.add(newInformationData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewInformationData> getDurationNoteRecord(int i, int i2, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_information where type='2' and date >= '" + i + "' and date<= '" + i2 + "' and course='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewInformationData newInformationData = new NewInformationData();
            newInformationData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
            newInformationData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newInformationData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
            newInformationData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newInformationData.setStatus(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("status")));
            newInformationData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newInformationData.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            arrayList.add(newInformationData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void removeHomeworkRecrod(int i, int i2) {
        getDb(false).execSQL("delete from new_information where type='1' and date >= '" + i + "' and date<= '" + i2 + "'");
    }

    public List<NoteItem> queryPersonNote(String str, int i, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note where course='" + str + "' and sync" + LatexConstant.EQUAL + i + " and " + NewPersonNoteBook._USERID + "='" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NoteItem noteItem = new NoteItem();
            noteItem.setParentId("");
            noteItem.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            noteItem.setNoteName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            noteItem.setPid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            noteItem.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            noteItem.setSingleNoteType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            noteItem.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            noteItem.setShowProgress(false);
            arrayList.add(noteItem);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public String queryNoteId(String str) {
        String string;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note where uuid='" + str + "'", null);
        if (cursorRawQuery.getCount() != 1) {
            string = "";
        } else {
            cursorRawQuery.moveToFirst();
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public List<NoteItem> queryPersonNote(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note where course='" + str + "' and " + NewPersonNoteBook._USERID + "='" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NoteItem noteItem = new NoteItem();
            noteItem.setParentId("");
            noteItem.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            noteItem.setNoteName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            noteItem.setPid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            noteItem.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            noteItem.setSingleNoteType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            noteItem.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            noteItem.setShowProgress(false);
            arrayList.add(noteItem);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void deleteSyncPersonNote(String str) {
        getDb(false).execSQL("delete from new_person_note where course='" + str + "' and sync" + LatexConstant.EQUAL + 1);
    }

    public void deletePersonNote(NoteItem noteItem) {
        getDb(false).execSQL("delete from new_person_note where uuid='" + noteItem.getUuid() + "'");
    }

    public boolean isPersonNoteExist(NoteItem noteItem) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note where uuid='" + noteItem.getUuid() + "'", null);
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

    public void updatePersonNote(NoteItem noteItem, String str) {
        if (isPersonNoteExist(noteItem)) {
            deletePersonNote(noteItem);
            insertPersonNote(noteItem, str);
        } else {
            insertPersonNote(noteItem, str);
        }
    }

    public void updatePersonNoteByUUID(NoteItem noteItem, int i) {
        getDb(false).execSQL("update new_person_note set sync='" + i + "' , id='" + noteItem.getPid() + "' where uuid='" + noteItem.getUuid() + "'");
    }

    public void insertPersonNote(NoteItem noteItem, String str) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", noteItem.getPid());
        contentValues.put("course", noteItem.getCourse());
        contentValues.put("name", noteItem.getNoteName());
        contentValues.put("id", noteItem.getPid());
        contentValues.put("uuid", noteItem.getUuid());
        contentValues.put("type", Integer.valueOf(noteItem.getSingleNoteType()));
        contentValues.put("sync", Integer.valueOf(noteItem.getSync()));
        contentValues.put(NewPersonNoteBook._USERID, str);
        db.replace(NewPersonNoteBook.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public boolean isCompositionRootExist(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='composition_root' and uid='" + str + "'", null);
        boolean z = cursorRawQuery.getCount() != 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public boolean isCompositionBookExist(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='" + str + "' and uid='" + str2 + "'", null);
        boolean z = cursorRawQuery.getCount() != 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public boolean isCompositionDataExist(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where uuid='" + str + "' and uid='" + str2 + "'", null);
        boolean z = cursorRawQuery.getCount() != 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public boolean isCompositionPageExist(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where uuid='" + str + "' and uid='" + str2 + "'", null);
        boolean z = cursorRawQuery.getCount() != 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public String getCompositionRootId(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='composition_root' and uid='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() == 0) {
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public NoteItem queryCompositionBookByUUID(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        NoteItem noteItem = new NoteItem();
        noteItem.setParentId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewCompositionBook._PARENT_ID)));
        noteItem.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
        noteItem.setNoteName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
        noteItem.setPid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
        noteItem.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
        noteItem.setSingleNoteType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
        noteItem.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
        noteItem.setShowProgress(false);
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return noteItem;
    }

    public void updateSyncStatusCompostionBook(int i, String str, String str2) {
        getDb(false).execSQL("update new_composition_book set sync='" + i + "' , id='" + str + "' where uuid='" + str2 + "'");
    }

    public void updateCompositionBookParentId(String str, String str2, String str3) {
        getDb(false).execSQL("update new_composition_book set parentId='" + str + "' where uuid='" + str2 + "' and uid='" + str3 + "'");
    }

    public void deleteSyncCompositionBook() {
        getDb(false).execSQL("delete from new_composition_book where sync=1");
    }

    public void insertCompositionBook(NoteItem noteItem, String str) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NewCompositionBook._PARENT_ID, noteItem.getParentId());
        contentValues.put("uid", str);
        contentValues.put("id", noteItem.getPid());
        contentValues.put("course", noteItem.getCourse());
        contentValues.put("name", noteItem.getNoteName());
        contentValues.put("uuid", noteItem.getUuid());
        contentValues.put("type", Integer.valueOf(noteItem.getSingleNoteType()));
        contentValues.put("sync", Integer.valueOf(noteItem.getSync()));
        db.replace(NewCompositionBook.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public boolean isCompositionBookExist(NoteItem noteItem) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='" + noteItem.getUuid() + "'", null);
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

    public void updateCompositionBook(NoteItem noteItem) {
        getDb(false).execSQL("update new_composition_book set sync='" + noteItem.getSync() + "' , id='" + noteItem.getPid() + "' where uuid='" + noteItem.getUuid() + "'");
    }

    public void insertCompositionBook(NewCompositionBook newCompositionBook) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NewCompositionBook._PARENT_ID, newCompositionBook.getParentId());
        contentValues.put("uid", newCompositionBook.getUid());
        contentValues.put("id", newCompositionBook.getId());
        contentValues.put("course", newCompositionBook.getCourse());
        contentValues.put("name", newCompositionBook.getName());
        contentValues.put("uuid", newCompositionBook.getUuid());
        contentValues.put("type", Integer.valueOf(newCompositionBook.getType()));
        contentValues.put("sync", Integer.valueOf(newCompositionBook.getSync()));
        db.replace(NewCompositionBook.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public List<NoteItem> queryAllCompositionBook(String str, int i) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uid = '" + str + "' and uuid != 'composition_root' and type = " + i, null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NoteItem noteItem = new NoteItem();
            noteItem.setParentId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewCompositionBook._PARENT_ID)));
            noteItem.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            noteItem.setNoteName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            noteItem.setPid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            noteItem.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            noteItem.setSingleNoteType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            noteItem.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            noteItem.setShowProgress(false);
            noteItem.setSelected(false);
            arrayList.add(noteItem);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewPersonNotePage> queryPersonNotePagesByParent(NoteItem noteItem, int i, String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note_page where note_id='" + noteItem.getPid() + "' and sync" + LatexConstant.EQUAL + i + " and user_id='" + str + "' or note_uuid='" + noteItem.getUuid() + "' and sync" + LatexConstant.EQUAL + i + " and user_id='" + str + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewPersonNotePage newPersonNotePage = new NewPersonNotePage();
            newPersonNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newPersonNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newPersonNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newPersonNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newPersonNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newPersonNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newPersonNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newPersonNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newPersonNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newPersonNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newPersonNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newPersonNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newPersonNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newPersonNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newPersonNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<PersonNoteSinglePageEntity> queryAllPersonNotePages(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note_page where note_uuid='" + str + "' and user_id='" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            PersonNoteSinglePageEntity personNoteSinglePageEntity = new PersonNoteSinglePageEntity();
            personNoteSinglePageEntity.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            personNoteSinglePageEntity.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            personNoteSinglePageEntity.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            personNoteSinglePageEntity.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            personNoteSinglePageEntity.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            personNoteSinglePageEntity.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            personNoteSinglePageEntity.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            personNoteSinglePageEntity.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            personNoteSinglePageEntity.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            personNoteSinglePageEntity.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            personNoteSinglePageEntity.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            personNoteSinglePageEntity.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            personNoteSinglePageEntity.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            personNoteSinglePageEntity.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(personNoteSinglePageEntity);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<PersonNoteSinglePageEntity> queryCaptureNotePages(String str, String str2) {
        SQLiteDatabase db = getDb(false);
        String str3 = "select * from new_person_note_page where note_id='" + str + "' and user_id='" + str2 + "'";
        Log.d("johnson", "sql is " + str3);
        Cursor cursorRawQuery = db.rawQuery(str3, null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            PersonNoteSinglePageEntity personNoteSinglePageEntity = new PersonNoteSinglePageEntity();
            personNoteSinglePageEntity.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            personNoteSinglePageEntity.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            personNoteSinglePageEntity.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            personNoteSinglePageEntity.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            personNoteSinglePageEntity.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            personNoteSinglePageEntity.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            personNoteSinglePageEntity.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            personNoteSinglePageEntity.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            personNoteSinglePageEntity.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            personNoteSinglePageEntity.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            personNoteSinglePageEntity.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            personNoteSinglePageEntity.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            personNoteSinglePageEntity.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            personNoteSinglePageEntity.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(personNoteSinglePageEntity);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public boolean isPersonNotePageExist(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_person_note_page where uuid='" + personNoteSinglePageEntity.getUuid() + "' and user_id='" + personNoteSinglePageEntity.getUserId() + "'", null);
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

    public void checkPersonNotePage(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        if (isPersonNotePageExist(personNoteSinglePageEntity)) {
            updatePersonNotePage(personNoteSinglePageEntity);
        } else {
            insertPersonNotePage(personNoteSinglePageEntity);
        }
    }

    public void insertPersonNotePage(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("back_up_one", personNoteSinglePageEntity.getBackUpOne());
        contentValues.put("back_up_two", personNoteSinglePageEntity.getBackUpTwo());
        contentValues.put("back_up_three", personNoteSinglePageEntity.getBackUpThree());
        contentValues.put("content", personNoteSinglePageEntity.getContent());
        contentValues.put("course", personNoteSinglePageEntity.getCourse());
        contentValues.put("id", personNoteSinglePageEntity.getId());
        contentValues.put("note", personNoteSinglePageEntity.getNote());
        contentValues.put("note_id", personNoteSinglePageEntity.getNoteId());
        contentValues.put("note_uuid", personNoteSinglePageEntity.getNoteUUID());
        contentValues.put("page", Integer.valueOf(personNoteSinglePageEntity.getPageNumber()));
        contentValues.put("singleType", Integer.valueOf(personNoteSinglePageEntity.getSingleType()));
        contentValues.put("sync", Integer.valueOf(personNoteSinglePageEntity.getSync()));
        contentValues.put("type", Integer.valueOf(personNoteSinglePageEntity.getType()));
        contentValues.put("user_id", personNoteSinglePageEntity.getUserId());
        contentValues.put("uuid", personNoteSinglePageEntity.getUuid());
        db.replace(NewPersonNotePage.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void updatePersonNotePage(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        getDb(false).execSQL("update new_person_note_page set sync='" + personNoteSinglePageEntity.getSync() + "' , id='" + personNoteSinglePageEntity.getId() + "' , content = '" + personNoteSinglePageEntity.getContent() + "' where uuid='" + personNoteSinglePageEntity.getUuid() + "' and user_id='" + personNoteSinglePageEntity.getUserId() + "'");
    }

    public void updatePersonNotePageNoteId(String str, String str2, String str3) {
        getDb(false).execSQL("update new_person_note_page set note_id='" + str + "' where uuid='" + str2 + "' and user_id='" + str3 + "'");
    }

    public void deletePersonNotePage(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        getDb(false).execSQL("delete from new_person_note_page where uuid='" + personNoteSinglePageEntity.getUuid() + "' and user_id='" + personNoteSinglePageEntity.getUserId() + "'");
    }

    public List<NewCompositionData> queryCompositionByParentId(String str, String str2) {
        Log.d("johnson", "queryCompositionByParentId");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where note_id='" + str + "' and uid = '" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewCompositionData newCompositionData = new NewCompositionData();
            newCompositionData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newCompositionData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newCompositionData.setLocalCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_create_time")));
            newCompositionData.setSyncCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sync_create_time")));
            newCompositionData.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newCompositionData.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            newCompositionData.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newCompositionData.setNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("number")));
            newCompositionData.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newCompositionData.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            arrayList.add(newCompositionData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void insertLocalCompostionData(NewCompositionData newCompositionData) {
        Log.d("johnson", "insertLocalCompostionData");
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", newCompositionData.getId());
        contentValues.put("uid", newCompositionData.getUid());
        contentValues.put("local_create_time", newCompositionData.getLocalCreateTime());
        contentValues.put("md5", newCompositionData.getMd5());
        contentValues.put("name", newCompositionData.getName());
        contentValues.put("note_id", newCompositionData.getNoteId());
        contentValues.put("number", Integer.valueOf(newCompositionData.getNumber()));
        contentValues.put("sync", Integer.valueOf(newCompositionData.getSync()));
        contentValues.put("sync_create_time", newCompositionData.getSyncCreateTime());
        contentValues.put("uuid", newCompositionData.getUuid());
        db.replace(NewCompositionData.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public boolean isCompositionDataExist(NewCompositionData newCompositionData) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where uuid='" + newCompositionData.getUuid() + "' and uid='" + newCompositionData.getUid() + "'", null);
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

    public void updateCompositionData(NewCompositionData newCompositionData) {
        getDb(false).execSQL("update new_composition_data set sync='" + newCompositionData.getSync() + "' , id='" + newCompositionData.getId() + "' , sync_create_time = '" + newCompositionData.getSyncCreateTime() + "' where uuid='" + newCompositionData.getUuid() + "' and uid='" + newCompositionData.getUid() + "'");
    }

    public synchronized void insertOneCompositionPage(NewCompositionPage newCompositionPage) {
        Log.d("johnson", "insertOneCompositionPage");
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("note_id", newCompositionPage.getNoteId());
        contentValues.put("uid", newCompositionPage.getUid());
        contentValues.put("local_create_time", newCompositionPage.getLocalCreateTime());
        contentValues.put("sync_create_time", newCompositionPage.getSyncCreateTime());
        contentValues.put(NewCompositionPage._PREVIOUS_ID, newCompositionPage.getPreviousId());
        contentValues.put("name", newCompositionPage.getName());
        contentValues.put("uuid", newCompositionPage.getUuid());
        contentValues.put("id", newCompositionPage.getId());
        contentValues.put("md5", newCompositionPage.getMd5());
        contentValues.put("sync", Integer.valueOf(newCompositionPage.getSync()));
        contentValues.put(NewCompositionPage._BACKGROUND, Integer.valueOf(newCompositionPage.getBackground()));
        db.replace(NewCompositionPage.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void updateSyncStatusCompostionData(int i, String str, String str2, String str3, String str4) {
        Log.d("johnson", "updateSyncStatusCompostionData");
        getDb(false).execSQL("update new_composition_data set sync='" + i + "' , id='" + str + "' , sync_create_time = '" + str2 + "' where uuid='" + str3 + "' and uid='" + str4 + "'");
    }

    public boolean isCompositionExist(String str, String str2) {
        Log.d("johnson", "isCompositionExist");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where uuid='" + str + "' and uid='" + str2 + "'", null);
        boolean z = cursorRawQuery.getCount() != 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public List<NewCompositionPage> getCompositionPageData(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where note_id='" + str + "' and uid = '" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewCompositionPage newCompositionPage = new NewCompositionPage();
            newCompositionPage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newCompositionPage.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
            newCompositionPage.setLocalCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_create_time")));
            newCompositionPage.setSyncCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sync_create_time")));
            newCompositionPage.setPreviousId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewCompositionPage._PREVIOUS_ID)));
            newCompositionPage.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            newCompositionPage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newCompositionPage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newCompositionPage.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newCompositionPage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newCompositionPage.setBackground(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(NewCompositionPage._BACKGROUND)));
            arrayList.add(newCompositionPage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewCompositionPage> getNoSyncCompositionPage(String str, String str2) {
        Log.d("johnson", "getNoSyncCompositionPage");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where sync='0' and uid='" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewCompositionPage newCompositionPage = new NewCompositionPage();
            newCompositionPage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newCompositionPage.setLocalCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_create_time")));
            newCompositionPage.setSyncCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sync_create_time")));
            newCompositionPage.setPreviousId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewCompositionPage._PREVIOUS_ID)));
            newCompositionPage.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            newCompositionPage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newCompositionPage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newCompositionPage.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newCompositionPage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newCompositionPage.setBackground(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(NewCompositionPage._BACKGROUND)));
            arrayList.add(newCompositionPage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewCompositionPage> getUnSyncCompositionPage(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where sync='0' and uid='" + str + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewCompositionPage newCompositionPage = new NewCompositionPage();
            newCompositionPage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newCompositionPage.setLocalCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_create_time")));
            newCompositionPage.setSyncCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sync_create_time")));
            newCompositionPage.setPreviousId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewCompositionPage._PREVIOUS_ID)));
            newCompositionPage.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            newCompositionPage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newCompositionPage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newCompositionPage.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newCompositionPage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newCompositionPage.setBackground(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(NewCompositionPage._BACKGROUND)));
            arrayList.add(newCompositionPage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public String getCompositionDataId(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public String getCompositionDataName(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public synchronized String getCompositionDataUUID(String str) {
        Log.d("johnson", "getCompositionDataUUID");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where id='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public String getCompositionBookId(String str, String str2) {
        Log.d("johnson", "getCompositionBookId");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public String getCompositionBookUUID(String str, String str2) {
        Log.d("johnson", "getCompositionBookUUID");
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where id='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public List<NewCompositionData> getCompositionData(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where note_id='" + str + "' and uid='" + str2 + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewCompositionData newCompositionData = new NewCompositionData();
            newCompositionData.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newCompositionData.setLocalCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_create_time")));
            newCompositionData.setSyncCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sync_create_time")));
            newCompositionData.setNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("number")));
            newCompositionData.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            newCompositionData.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newCompositionData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newCompositionData.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newCompositionData.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            arrayList.add(newCompositionData);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public String queryCompositionDataNoteId(String str, String str2) {
        String string;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_data where uuid='" + str + "' and uid='" + str2 + "'", null);
        if (cursorRawQuery.getCount() != 1) {
            string = "";
        } else {
            cursorRawQuery.moveToFirst();
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id"));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public String queryCompositionBookNoteId(String str, String str2) {
        String string;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_book where uuid='" + str + "' and uid='" + str2 + "'", null);
        if (cursorRawQuery.getCount() != 1) {
            string = "";
        } else {
            cursorRawQuery.moveToFirst();
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public void deleteOneCompositionBook(NoteItem noteItem) {
        getDb(false).execSQL("delete from new_composition_book where uuid='" + noteItem.getUuid() + "'");
    }

    public void deleteOneCompositionData(NewCompositionData newCompositionData) {
        getDb(false).execSQL("delete from new_composition_data where uuid='" + newCompositionData.getUuid() + "' and uid='" + newCompositionData.getUid() + "'");
    }

    public void deleteOneCompositionPage(CompositionBlock compositionBlock, String str) {
        Log.d("johnson", "deleteOneCompositionPage");
        getDb(false).execSQL("delete from new_composition_page where uuid='" + compositionBlock.getUuid() + "' and uid='" + str + "'");
    }

    public void deleteOneCompositionPage(NewCompositionPage newCompositionPage) {
        Log.d("johnson", "deleteOneCompositionPage");
        getDb(false).execSQL("delete from new_composition_page where note_id='" + newCompositionPage.getNoteId() + "' and id='" + newCompositionPage.getId() + "' and uuid='" + newCompositionPage.getUuid() + "' and uid='" + newCompositionPage.getUid() + "'");
    }

    public void updateOneCompositionPageStatus(String str, String str2, String str3, String str4, int i, String str5) {
        Log.d("johnson", "updateOneCompositionPageStatus");
        getDb(false).execSQL("update new_composition_page set id='" + str2 + "' , sync" + LatexConstant.EQUAL + i + " , sync_create_time = '" + str3 + "' , name='" + str4 + "' where uuid='" + str + "' and uid='" + str5 + "'");
    }

    public void updateOneCompositionPageSyncStatus(String str, int i, String str2) {
        getDb(false).execSQL("update new_composition_page set sync=" + i + " where uuid='" + str + "' and uid='" + str2 + "'");
    }

    public void updateOneCompositionPageLocusMD5(String str, String str2, String str3) {
        getDb(false).execSQL("update new_composition_page set md5='" + str2 + "' where uuid='" + str + "' and uid='" + str3 + "'");
    }

    public String getCompositionPageMD5(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public void updateOneCompositionPageBackgroundSign(int i, String str, String str2) {
        Log.d("johnson", "updateOneCompositionPageBackgroundSign");
        getDb(false).execSQL("update new_composition_page set background='" + i + "' where uuid='" + str + "' and uid='" + str2 + "'");
    }

    public void updateOneCompositionPageMD5(String str, String str2, String str3) {
        Log.d("johnson", "updateOneCompositionPageMD5");
        getDb(false).execSQL("update new_composition_page set md5='" + str + "' , sync='0' where uuid='" + str2 + "' and uid='" + str3 + "'");
    }

    public boolean isCompositionPageSync(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            return false;
        }
        boolean z = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")) == 1;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return z;
    }

    public String getCompositionSyncPageId(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_composition_page where uuid='" + str + "' and uid='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.getCount() != 1) {
            if (cursorRawQuery.isClosed()) {
                return "";
            }
            cursorRawQuery.close();
            return "";
        }
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public boolean isCompositionPageSync(NewCompositionPage newCompositionPage) {
        Log.d("johnson", "isCompositionPageSync");
        return newCompositionPage.getSync() == 1;
    }

    public boolean isCompositionDataSync(String str, String str2) {
        Log.d("johnson", "isCompositionDataSync");
        List<NewCompositionPage> compositionPageData = getCompositionPageData(str, str2);
        boolean zIsCompositionPageSync = true;
        for (int i = 0; i < compositionPageData.size(); i++) {
            zIsCompositionPageSync &= isCompositionPageSync(compositionPageData.get(i));
        }
        return zIsCompositionPageSync;
    }

    public boolean isCompositionBookSync(String str, String str2) {
        Log.d("johnson", "isCompositionBookSync");
        List<NewCompositionData> compositionData = getCompositionData(str, str2);
        boolean zIsCompositionDataSync = true;
        for (int i = 0; i < compositionData.size(); i++) {
            zIsCompositionDataSync &= isCompositionDataSync(compositionData.get(i).getUuid(), str2);
        }
        return zIsCompositionDataSync;
    }

    public boolean isCompositionSync(String str, int i) {
        Log.d("johnson", "isCompositionSync");
        List<NoteItem> listQueryAllCompositionBook = queryAllCompositionBook(str, i);
        boolean zIsCompositionBookSync = true;
        for (int i2 = 0; i2 < listQueryAllCompositionBook.size(); i2++) {
            zIsCompositionBookSync &= isCompositionBookSync(listQueryAllCompositionBook.get(i2).getUuid(), str);
        }
        return zIsCompositionBookSync;
    }

    public boolean isPhotoRecordExist(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_photo where photoId='" + str + "' and userId='" + str2 + "'", null);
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

    public void insertNewPhotoRecord(NewPhoto newPhoto) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uuid", newPhoto.getUuid());
        contentValues.put("userId", newPhoto.getUserId());
        contentValues.put(NewPhoto.PHOTO_ID, newPhoto.getPhotoId());
        contentValues.put("path", newPhoto.getPath());
        contentValues.put("url", newPhoto.getUrl());
        contentValues.put("md5", newPhoto.getMd5());
        contentValues.put(NewPhoto.PHOTO_THRUMB, newPhoto.getThrumbPath());
        contentValues.put("sync", Integer.valueOf(newPhoto.getSync()));
        contentValues.put(NewPhoto.PHOTO_CREATE_TIME, newPhoto.getCreateTime());
        contentValues.put(NewPhoto.PHOTO_SYNC_TIME, newPhoto.getSyncTime());
        db.replace(NewPhoto.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public List<NewPhoto> queryAllNewPhoto(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_photo where userId='" + str + "'", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewPhoto newPhoto = new NewPhoto();
            newPhoto.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newPhoto.setPhotoId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_ID)));
            newPhoto.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("userId")));
            newPhoto.setPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path")));
            newPhoto.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newPhoto.setUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
            newPhoto.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newPhoto.setThrumbPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_THRUMB)));
            newPhoto.setSyncTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_SYNC_TIME)));
            newPhoto.setCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_CREATE_TIME)));
            arrayList.add(newPhoto);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewPhoto> queryUnsyncPhotos(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_photo where userId='" + str + "' and sync" + LatexConstant.EQUAL + 0, null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewPhoto newPhoto = new NewPhoto();
            newPhoto.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newPhoto.setPhotoId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_ID)));
            newPhoto.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("userId")));
            newPhoto.setPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path")));
            newPhoto.setMd5(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("md5")));
            newPhoto.setUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
            newPhoto.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newPhoto.setThrumbPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_THRUMB)));
            newPhoto.setSyncTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_SYNC_TIME)));
            newPhoto.setCreateTime(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NewPhoto.PHOTO_CREATE_TIME)));
            arrayList.add(newPhoto);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void refreshNewPhotoAfterSync(String str, int i, String str2, String str3, String str4, String str5) {
        SQLiteDatabase db = getDb(false);
        String str6 = "update new_photo set sync='" + i + "' , " + NewPhoto.PHOTO_ID + "='" + str2 + "' , " + NewPhoto.PHOTO_SYNC_TIME + " = '" + str4 + "' , url ='" + str3 + "' where uuid='" + str + "' and userId='" + str5 + "'";
        Log.d("johnson", "sql is " + str6);
        db.execSQL(str6);
    }

    public void clearPhotoSyncStatus(String str, String str2) {
        SQLiteDatabase db = getDb(false);
        String str3 = "update new_photo set sync='0' , photoId='' , syncTime = '' , url ='' where uuid='" + str + "' and userId='" + str2 + "'";
        Log.d("johnson", "sql is " + str3);
        db.execSQL(str3);
    }

    public void rebackNewPhotoSyncStatus(String str, int i, String str2, String str3, String str4) {
        getDb(false).execSQL("update new_photo set sync='" + i + "' , url ='" + str2 + "', " + NewPhoto.PHOTO_SYNC_TIME + " = '" + str3 + "' where " + NewPhoto.PHOTO_ID + "='" + str + "' and userId='" + str4 + "'");
    }

    public String getNewPhotoPathById(String str, String str2) {
        String string;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_photo where photoId='" + str + "' and userId='" + str2 + "'", null);
        if (cursorRawQuery.getCount() != 0) {
            cursorRawQuery.moveToFirst();
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path"));
        } else {
            string = "";
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public String getNewPhotoPathByUuid(String str, String str2) {
        String string;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_photo where uuid='" + str + "' and userId='" + str2 + "'", null);
        if (cursorRawQuery.getCount() != 0) {
            cursorRawQuery.moveToFirst();
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("path"));
        } else {
            string = "";
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public void deleteNewPhotoInfo(String str, String str2) {
        getDb(false).execSQL("delete from new_photo where uuid='" + str + "' and userId='" + str2 + "'");
    }

    public void deleteNewPhotoById(String str, String str2) {
        getDb(false).execSQL("delete from new_photo where photoId='" + str + "' and userId='" + str2 + "'");
    }

    public boolean isCaptureNoteBookExist(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from capture_note where courseId='" + str + "' and userId='" + str2 + "'", null);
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

    public String getCaptureNoteRootId(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from capture_note where courseId='" + str + "' and userId='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        String string = cursorRawQuery.getCount() == 0 ? "" : cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public void insertCaptureNote(CaptureNoteBook captureNoteBook) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", captureNoteBook.getId());
        contentValues.put("course", captureNoteBook.getCourse());
        contentValues.put("courseId", captureNoteBook.getCourseId());
        contentValues.put("userId", captureNoteBook.getUserId());
        db.replace(CaptureNoteBook.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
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

    public void insertCrashLog(CrashLog crashLog) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("uuid", crashLog.getUuid());
        contentValues.put("msg", crashLog.getMsg());
        contentValues.put("md5", crashLog.getMd5());
        contentValues.put("status", Integer.valueOf(crashLog.getStatus()));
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

    public void updateCrashLogStatus(String str) {
        getDb(false).execSQL("update crashLog set status=1 where uuid='" + str + "'");
    }

    public void deleteCrashLog(String str) {
        getDb(false).execSQL("delete from crashLog where uuid='" + str + "'");
    }

    public boolean isPracticeOfficialExist(PracticeOfficialData practiceOfficialData) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_official where _id='" + practiceOfficialData.getId() + "' and uid='" + practiceOfficialData.getUid() + "'", null);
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

    public void insertPracticeOfficialData(List<PracticeOfficialData> list) {
        for (int i = 0; i < list.size(); i++) {
            insertPracticeOfficialRecord(list.get(i));
        }
    }

    public void insertPracticeOfficialRecord(PracticeOfficialData practiceOfficialData) {
        if (isPracticeOfficialExist(practiceOfficialData)) {
            updatePracticeOfficialRecord(practiceOfficialData);
        } else {
            insertSinglePracticeOfficialData(practiceOfficialData);
        }
    }

    public void updatePracticeOfficialRecord(PracticeOfficialData practiceOfficialData) {
        getDb(false).execSQL("update practice_official set content='" + practiceOfficialData.getContent() + "' where _id='" + practiceOfficialData.getId() + "'");
    }

    public void insertSinglePracticeOfficialData(PracticeOfficialData practiceOfficialData) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", practiceOfficialData.getId());
        contentValues.put("uid", practiceOfficialData.getUid());
        contentValues.put("date", Integer.valueOf(practiceOfficialData.getDate()));
        contentValues.put("course", practiceOfficialData.getCourse());
        contentValues.put("name", practiceOfficialData.getName());
        contentValues.put("type", Integer.valueOf(practiceOfficialData.getType()));
        contentValues.put("content", practiceOfficialData.getContent());
        db.replace(PracticeOfficialData.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public void deletePracticeOfficialDataByDate(int i, String str) {
        getDb(false).execSQL("delete from practice_official where date='" + i + "' and uid='" + str + "'");
    }

    public List<PracticeOfficialData> queryPracticeOfficialDataByDate(int i, String str, int i2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_official where date='" + i + "' and uid='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")) == i2) {
                PracticeOfficialData practiceOfficialData = new PracticeOfficialData();
                practiceOfficialData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
                practiceOfficialData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
                practiceOfficialData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
                practiceOfficialData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
                practiceOfficialData.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
                practiceOfficialData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
                practiceOfficialData.setType(i2);
                arrayList.add(practiceOfficialData);
            }
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<PracticeOfficialData> queryPracticeOfficialMessages(int i, String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        if (i == 0) {
            str2 = "select * from practice_official where date='" + DateUtil.transferDateOfYear(Configure.getCurDate()) + "' and uid='" + str + "'";
        } else if (i == 1) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 7) + "' and uid='" + str + "'";
        } else if (i == 2) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 30) + "' and uid='" + str + "'";
        } else if (i == 3) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 180) + "' and uid='" + str + "'";
        } else {
            str2 = i == 4 ? "select * from practice_official where uid='" + str + "'" : null;
        }
        Cursor cursorRawQuery = db.rawQuery(str2, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")) == 25) {
                PracticeOfficialData practiceOfficialData = new PracticeOfficialData();
                practiceOfficialData.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id")));
                practiceOfficialData.setUid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uid")));
                practiceOfficialData.setDate(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date")));
                practiceOfficialData.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
                practiceOfficialData.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
                practiceOfficialData.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
                practiceOfficialData.setType(i);
                arrayList.add(practiceOfficialData);
            }
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<Integer> queryPracticeOfficialDate(int i, String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        if (i == 0) {
            str2 = "select * from practice_official where date='" + DateUtil.transferDateOfYear(Configure.getCurDate()) + "' and uid='" + str + "'";
        } else if (i == 1) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 7) + "' and uid='" + str + "'order by date desc";
        } else if (i == 2) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 30) + "' and uid='" + str + "'order by date desc";
        } else if (i == 3) {
            str2 = "select * from practice_official where date>='" + (DateUtil.transferDateOfYear(Configure.getCurDate()) - 180) + "' and uid='" + str + "'order by date desc";
        } else {
            str2 = i == 4 ? "select * from practice_official where uid='" + str + "'order by date desc" : null;
        }
        Cursor cursorRawQuery = db.rawQuery(str2, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")) == 25) {
                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date"))));
            }
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public int queryPracticeOfficialDate(String str, String str2) {
        int i = 0;
        SQLiteDatabase db = getDb(false);
        String str3 = "select * from practice_official where _id='" + str2 + "' and uid='" + str + "'";
        Log.d("johnson", "sql is " + str3);
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = db.rawQuery(str3, null);
            cursorRawQuery.moveToFirst();
            Log.d("johnson", "cursor length is " + cursorRawQuery.getCount());
            i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("date"));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return i;
    }

    public String queryPracticeOfficialContent(String str, String str2) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from practice_official where _id='" + str2 + "' and uid='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content"));
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return string;
    }

    public boolean isExistNotePage(NewNotePage newNotePage) {
        String str;
        SQLiteDatabase db = getDb(false);
        if (newNotePage.getUuid().equals("")) {
            str = "select * from new_note_page where id='" + newNotePage.getId() + "' and user_id='" + newNotePage.getUserId() + "'";
        } else {
            str = "select * from new_note_page where uuid='" + newNotePage.getUuid() + "' and user_id='" + newNotePage.getUserId() + "'";
        }
        Cursor cursorRawQuery = db.rawQuery(str, null);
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

    public void checkNewNotePage(NewNotePage newNotePage) {
        if (isExistNotePage(newNotePage)) {
            return;
        }
        insertNewNotePage(newNotePage);
    }

    public void updateNewNotePage(NewNotePage newNotePage) {
        if (isExistNotePage(newNotePage)) {
            if (getNotePageSyncStatus(newNotePage.getId(), newNotePage.getUserId()) == 1) {
                updateNotePageContent(newNotePage);
                return;
            }
            return;
        }
        insertNewNotePage(newNotePage);
    }

    public void updateNotePageContent(NewNotePage newNotePage) {
        getDb(false).execSQL("update new_note_page set content='" + newNotePage.getContent() + "' where id='" + newNotePage.getId() + "' and user_id='" + newNotePage.getUserId() + "'");
    }

    public void insertNewNotePage(NewNotePage newNotePage) {
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("user_id", newNotePage.getUserId());
        contentValues.put("page", Integer.valueOf(newNotePage.getPageNumber()));
        contentValues.put("uuid", newNotePage.getUuid());
        contentValues.put("id", newNotePage.getId());
        contentValues.put("course", newNotePage.getCourse());
        contentValues.put("note", newNotePage.getNote());
        contentValues.put("time", Long.valueOf(newNotePage.getTime()));
        contentValues.put("type", Integer.valueOf(newNotePage.getType()));
        contentValues.put("singleType", Integer.valueOf(newNotePage.getSingleType()));
        contentValues.put("note_id", newNotePage.getNoteId());
        contentValues.put("note_uuid", newNotePage.getNoteUUID());
        contentValues.put("sync", Integer.valueOf(newNotePage.getSync()));
        contentValues.put("content", newNotePage.getContent());
        contentValues.put("back_up_one", newNotePage.getBackUpOne());
        contentValues.put("back_up_two", newNotePage.getBackUpTwo());
        contentValues.put("back_up_three", newNotePage.getBackUpThree());
        db.replace(NewNotePage.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public int getNotePageSyncStatus(String str, String str2) {
        int i = 0;
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_note_page where id='" + str + "' and user_id='" + str2 + "'", null);
        if (cursorRawQuery.getCount() != 0 && cursorRawQuery.getCount() == 1) {
            cursorRawQuery.moveToFirst();
            i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync"));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return i;
    }

    public List<NewNotePage> queryNotePages(int i, String str) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        String str2 = "select * from new_note_page where type='" + i + "' and user_id='" + str + "' order by time desc";
        Log.d("johnson", "sql is " + str2);
        Cursor cursorRawQuery = db.rawQuery(str2, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewNotePage> queryUnsyncNotePages(int i, String str) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        String str2 = "select * from new_note_page where type='" + i + "' and user_id='" + str + "' and sync='0'order by time desc";
        Log.d("johnson", "sql is " + str2);
        Cursor cursorRawQuery = db.rawQuery(str2, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void updateUnsyncCpatureNotePid(NewNotePage newNotePage, String str, String str2) {
        getDb(false).execSQL("update new_note_page set note_id='" + str + "' where uuid='" + newNotePage.getUuid() + "' and user_id='" + str2 + "'");
    }

    public List<NewNotePage> queryNotePages(int i, String str, long j, String str2) {
        String str3;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        if (j == 0) {
            str3 = "select * from new_note_page where type='" + i + "' and course='" + str + "' and user_id='" + str2 + "' order by time desc";
        } else {
            str3 = "select * from new_note_page where type='" + i + "' and time >= " + j + " and course='" + str + "' and user_id='" + str2 + "' order by time desc";
        }
        Log.d("johnson", "sql is " + str3);
        Cursor cursorRawQuery = db.rawQuery(str3, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewNotePage> queryPersonNotePages(int i, String str, String str2, String str3) {
        String str4;
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase db = getDb(false);
        if (str.equals("")) {
            str4 = "select * from new_note_page where type='" + i + "' and note_id='" + str + "' and user_id='" + str3 + "'";
        } else {
            str4 = "select * from new_note_page where type='" + i + "' and note_uuid='" + str2 + "' and user_id='" + str3 + "'";
        }
        Log.d("johnson", "sql is " + str4);
        Cursor cursorRawQuery = db.rawQuery(str4, null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewNotePage> getUnsyncedPages(int i, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_note_page where type='" + i + "' and course='" + str + "' and sync" + LatexConstant.EQUAL + "0 and user_id='" + str2 + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewNotePage> getUnsyncedPages(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_note_page where sync=0 and user_id='" + str + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public List<NewNotePage> getUnsyncedPersonPages(int i, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_note_page where type='" + i + "' and course='" + str + "' and note_uuid='" + str2 + "' and sync" + LatexConstant.EQUAL + "0 and user_id='" + str3 + "'", null);
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            NewNotePage newNotePage = new NewNotePage();
            newNotePage.setUserId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("user_id")));
            newNotePage.setPageNumber(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("page")));
            newNotePage.setUuid(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid")));
            newNotePage.setId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
            newNotePage.setCourse(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("course")));
            newNotePage.setNote(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note")));
            newNotePage.setTime(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time")));
            newNotePage.setType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type")));
            newNotePage.setSingleType(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("singleType")));
            newNotePage.setNoteId(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_id")));
            newNotePage.setNoteUUID(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("note_uuid")));
            newNotePage.setSync(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("sync")));
            newNotePage.setContent(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
            newNotePage.setBackUpOne(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_one")));
            newNotePage.setBackUpTwo(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_two")));
            newNotePage.setBackUpThree(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("back_up_three")));
            arrayList.add(newNotePage);
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public int getPersonNotePagesNumber(int i, String str, String str2, String str3) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from new_note_page where type='" + i + "' and course='" + str + "' and note_uuid='" + str2 + "' and user_id='" + str3 + "'", null);
        int count = cursorRawQuery.getCount();
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return count;
    }

    public void updateNotePageSyncStatus(NewNotePage newNotePage, int i, String str) {
        String str2;
        SQLiteDatabase db = getDb(false);
        if (newNotePage.getId().equals("")) {
            str2 = "update new_note_page set sync=" + i + " where uuid='" + newNotePage.getUuid() + "' and user_id='" + str + "'";
        } else {
            str2 = "update new_note_page set sync=" + i + " where id='" + newNotePage.getId() + "' and user_id='" + str + "'";
        }
        db.execSQL(str2);
    }

    public void updatePersonNotePageStatusAfterSync(String str, String str2, String str3, String str4) {
        getDb(false).execSQL("update new_note_page set id='" + str2 + "' , content='" + str3 + "' , sync" + LatexConstant.EQUAL + "1 where uuid='" + str + "' and user_id='" + str4 + "'");
    }

    public void deleteNotePage(NewNotePage newNotePage) {
        getDb(false).execSQL("delete from new_note_page where uuid='" + newNotePage.getUuid() + "' and user_id='" + newNotePage.getUserId() + "'");
    }

    public void clearSyncStatus(NewNotePage newNotePage) {
        getDb(false).execSQL("update new_note_page set id='' , content='' , sync=0 where uuid='" + newNotePage.getUuid() + "' and user_id='" + newNotePage.getUserId() + "'");
    }

    public void insertForbidDataList(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            insertForbidData(list.get(i));
        }
    }

    public void insertForbidData(String str) {
        if (isForbidDataExist(str)) {
            return;
        }
        SQLiteDatabase db = getDb(true);
        db.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        db.replace(ForbidActivityData.TABLE_NAME, null, contentValues);
        db.setTransactionSuccessful();
        db.endTransaction();
    }

    public boolean isForbidDataExist(String str) {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from forbidactivity where name='" + str + "'", null);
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

    public List<String> getAllForbidData() {
        Cursor cursorRawQuery = getDb(false).rawQuery("select * from forbidactivity", null);
        ArrayList arrayList = new ArrayList();
        cursorRawQuery.moveToFirst();
        while (!cursorRawQuery.isAfterLast()) {
            arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
            cursorRawQuery.moveToNext();
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public void deleteAllForbidData() {
        getDb(false).execSQL("delete from forbidactivity");
    }

    public void close() {
        this.myHelper.close();
    }
}
