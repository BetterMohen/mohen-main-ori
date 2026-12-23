package com.downloader.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppDbHelper implements DbHelper {
    public static final String TABLE_NAME = "prdownloader";

    /* JADX INFO: renamed from: db */
    private final SQLiteDatabase f56db;

    public AppDbHelper(Context context) {
        this.f56db = new DatabaseOpenHelper(context).getWritableDatabase();
    }

    @Override // com.downloader.database.DbHelper
    public DownloadModel find(int i) throws Throwable {
        DownloadModel downloadModel;
        Cursor cursor = null;
        downloadModel = null;
        DownloadModel downloadModel2 = null;
        cursor = null;
        try {
            try {
                Cursor cursorRawQuery = this.f56db.rawQuery("SELECT * FROM prdownloader WHERE id = " + i, null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                downloadModel = new DownloadModel();
                                try {
                                    downloadModel.setId(i);
                                    downloadModel.setUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
                                    downloadModel.setETag(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("etag")));
                                    downloadModel.setDirPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dir_path")));
                                    downloadModel.setFileName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("file_name")));
                                    Log.d("johnson", "total bytes is " + cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("total_bytes")));
                                    downloadModel.setTotalBytes(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("total_bytes")));
                                    downloadModel.setDownloadedBytes(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("downloaded_bytes")));
                                    downloadModel.setLastModifiedAt(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified_at")));
                                    downloadModel2 = downloadModel;
                                } catch (Exception e) {
                                    e = e;
                                    cursor = cursorRawQuery;
                                    e.printStackTrace();
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return downloadModel;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        downloadModel = null;
                    }
                }
                if (cursorRawQuery == null) {
                    return downloadModel2;
                }
                cursorRawQuery.close();
                return downloadModel2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            downloadModel = null;
        }
    }

    @Override // com.downloader.database.DbHelper
    public void insert(DownloadModel model) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(model.getId()));
            contentValues.put("url", model.getUrl());
            contentValues.put("etag", model.getETag());
            contentValues.put("dir_path", model.getDirPath());
            contentValues.put("file_name", model.getFileName());
            contentValues.put("total_bytes", Long.valueOf(model.getTotalBytes()));
            contentValues.put("downloaded_bytes", Long.valueOf(model.getDownloadedBytes()));
            contentValues.put("last_modified_at", Long.valueOf(model.getLastModifiedAt()));
            this.f56db.insert(TABLE_NAME, null, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.downloader.database.DbHelper
    public void update(DownloadModel model) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("url", model.getUrl());
            contentValues.put("etag", model.getETag());
            contentValues.put("dir_path", model.getDirPath());
            contentValues.put("file_name", model.getFileName());
            contentValues.put("total_bytes", Long.valueOf(model.getTotalBytes()));
            contentValues.put("downloaded_bytes", Long.valueOf(model.getDownloadedBytes()));
            contentValues.put("last_modified_at", Long.valueOf(model.getLastModifiedAt()));
            this.f56db.update(TABLE_NAME, contentValues, "id = ? ", new String[]{String.valueOf(model.getId())});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.downloader.database.DbHelper
    public void updateProgress(int id, long downloadedBytes, long lastModifiedAt) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("downloaded_bytes", Long.valueOf(downloadedBytes));
            contentValues.put("last_modified_at", Long.valueOf(lastModifiedAt));
            this.f56db.update(TABLE_NAME, contentValues, "id = ? ", new String[]{String.valueOf(id)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.downloader.database.DbHelper
    public void remove(int id) {
        try {
            this.f56db.execSQL("DELETE FROM prdownloader WHERE id = " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b9 A[DONT_GENERATE, PHI: r7
      0x00b9: PHI (r7v7 android.database.Cursor) = (r7v5 android.database.Cursor), (r7v8 android.database.Cursor) binds: [B:15:0x00b7, B:9:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.downloader.database.DbHelper
    public List<DownloadModel> getUnwantedModels(int days) {
        ArrayList arrayList = new ArrayList();
        long j = ((long) (days * 24 * 60 * 60)) * 1000;
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.f56db.rawQuery("SELECT * FROM prdownloader WHERE last_modified_at <= " + (System.currentTimeMillis() - j), null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    do {
                        DownloadModel downloadModel = new DownloadModel();
                        downloadModel.setId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id")));
                        downloadModel.setUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")));
                        downloadModel.setETag(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("etag")));
                        downloadModel.setDirPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dir_path")));
                        downloadModel.setFileName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("file_name")));
                        downloadModel.setTotalBytes(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("total_bytes")));
                        downloadModel.setDownloadedBytes(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("downloaded_bytes")));
                        downloadModel.setLastModifiedAt(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified_at")));
                        arrayList.add(downloadModel);
                    } while (cursorRawQuery.moveToNext());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return arrayList;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    @Override // com.downloader.database.DbHelper
    public void clear() {
        try {
            this.f56db.delete(TABLE_NAME, null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
