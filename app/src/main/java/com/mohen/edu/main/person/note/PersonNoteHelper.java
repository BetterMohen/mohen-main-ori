package com.mohen.edu.main.person.note;

import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.util.MD5Utils;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PersonNoteHelper {
    public boolean isNoteLocusExist(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        return new File(ContentParser.getPersonNoteLocusPath(personNoteSinglePageEntity.getUuid())).exists();
    }

    public boolean isNoteThrumbExist(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        return new File(ContentParser.getPersonNoteLocusThrumb(personNoteSinglePageEntity.getUuid())).exists();
    }

    public boolean isCacheSameWithBefore(PersonNoteSinglePageEntity personNoteSinglePageEntity) {
        return new MD5Utils().getFileMD5(ContentParser.getPersonNoteLocusCache(personNoteSinglePageEntity.getUuid())).equals(new MD5Utils().getFileMD5(ContentParser.getPersonNoteLocusPath(personNoteSinglePageEntity.getUuid())));
    }

    public String parserLocusMd5(String str) {
        try {
            return new JSONObject(str).getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public boolean isSameMD5(String str, String str2) {
        return str.equals(parserLocusMd5(str2));
    }

    public String getDownloadFileUrl(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("MySpace"));
        requestParams.put("mode", Configure.transferUrl("download"));
        requestParams.put("key", Configure.transferUrl(str2));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }
}
