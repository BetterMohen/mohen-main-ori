package com.mohen.edu.main.note.update;

import com.mohen.edu.main.database.entity.NewInformationData;
import com.mohen.edu.main.database.entity.NewNotePage;
import com.mohen.edu.main.util.DateUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NotePageParser {
    public static List<NewNotePage> parserLesson(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                NewNotePage newNotePage = new NewNotePage();
                newNotePage.setUserId(str2);
                newNotePage.setId(jSONObject.getString("_id"));
                newNotePage.setCourse(jSONObject.getString("extstr"));
                newNotePage.setTime(DateUtil.stringToLong(jSONObject.getString("createDate")));
                newNotePage.setType(12);
                newNotePage.setContent(jSONObject.toString());
                newNotePage.setSync(1);
                arrayList.add(newNotePage);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static NewNotePage parserSingleLesson(String str, String str2) {
        NewNotePage newNotePage = new NewNotePage();
        try {
            JSONObject jSONObject = new JSONObject(str);
            newNotePage.setUserId(str2);
            newNotePage.setId(jSONObject.getString("_id"));
            newNotePage.setCourse(jSONObject.getString("extstr"));
            newNotePage.setTime(DateUtil.stringToLong(jSONObject.getString("createDate")));
            newNotePage.setType(12);
            newNotePage.setContent(jSONObject.toString());
            newNotePage.setSync(1);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return newNotePage;
    }

    public static NewNotePage transferToNewNotePage(NewInformationData newInformationData, String str) {
        NewNotePage newNotePage = new NewNotePage();
        try {
            JSONObject jSONObject = new JSONObject(newInformationData.getContent());
            newNotePage.setUserId(str);
            newNotePage.setId(jSONObject.getString("_id"));
            newNotePage.setCourse(jSONObject.getString("extstr"));
            newNotePage.setTime(DateUtil.stringToLong(jSONObject.getString("createDate")));
            newNotePage.setType(12);
            newNotePage.setContent(jSONObject.toString());
            newNotePage.setSync(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return newNotePage;
    }

    public static List<NewNotePage> parserScreen(String str, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                NewNotePage newNotePage = new NewNotePage();
                newNotePage.setContent(jSONObject.toString());
                newNotePage.setCourse(str3);
                newNotePage.setId(jSONObject.getString("_id"));
                newNotePage.setNote(str3);
                newNotePage.setNoteId(str4);
                newNotePage.setNoteUUID("");
                newNotePage.setPageNumber(0);
                newNotePage.setSingleType(2);
                newNotePage.setSync(1);
                newNotePage.setType(10);
                newNotePage.setUserId(str2);
                newNotePage.setUuid(jSONObject.getString("uuid"));
                arrayList.add(newNotePage);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }
}
