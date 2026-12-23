package com.mohen.edu.main.database.entity;

import android.provider.BaseColumns;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NewInformationData implements BaseColumns {
    public static final String CONTENT = "content";
    public static final String COURSE = "course";
    public static final String CREATE_TABLE = "create table new_information(_id text,uid text,date text,course text,status integer,content text,type integer);";
    public static final String DATE = "date";
    public static final String ID = "_id";
    public static final String STATUS = "status";
    public static final String TABLE_NAME = "new_information";
    public static final String TYPE = "type";
    public static final String UID = "uid";
    public static final int _HOMEWORK = 1;
    public static final int _MICRO_VIDEO = 9;
    public static final int _NOTE = 2;
    public static final int _PRACTICE = 0;
    public static final int _SAVE_CANCEL = 0;
    public static final int _SAVE_GOOD = 1;
    public static final int _SAVE_WRONG = 2;
    private String content;
    private String course;
    private int date;
    private String id;
    private int status;
    private int type;
    private String uid;

    public NewInformationData(String str) {
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public int getDate() {
        return this.date;
    }

    public void setDate(int i) {
        this.date = i;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String str) {
        this.course = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public NewInformationData() {
    }

    public NewInformationData(JSONObject jSONObject, int i, String str) {
        try {
            this.id = jSONObject.getString("_id");
            this.uid = str;
            this.date = jSONObject.getInt("uDate");
            this.course = jSONObject.getString("extstr");
            this.status = jSONObject.getInt("mark");
            String string = jSONObject.toString();
            this.content = string;
            this.type = i;
            if (i == 9 || ContentParser.parserPracticeFormat(string) != 0) {
                return;
            }
            this.type = 2;
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<NewInformationData> optInformation(JSONArray jSONArray, int i, String str) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return null;
        }
        ArrayList<NewInformationData> arrayList = new ArrayList<>(length);
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            try {
                if (jSONObjectOptJSONObject.getInt("exttype") != 51) {
                    arrayList.add(new NewInformationData(jSONObjectOptJSONObject, i, str));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }
}
