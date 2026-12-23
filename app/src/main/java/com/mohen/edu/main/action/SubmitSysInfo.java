package com.mohen.edu.main.action;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.SysInfoEntity;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.JsonUtil;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SubmitSysInfo {
    private Context mContext;
    private String userKey;

    public SubmitSysInfo(Context context) {
        this.mContext = context;
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (cursorQuery.isClosed()) {
                return;
            }
            cursorQuery.close();
        } else {
            cursorQuery.moveToFirst();
            UserInfo userInfo = new UserInfo(cursorQuery);
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            this.userKey = userInfo.getUserKey();
        }
    }

    public void submit() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = this.mContext.getContentResolver().query(SysInfoEntity.CONTENT_URI, null, null, null, null);
        cursorQuery.moveToFirst();
        while (!cursorQuery.isAfterLast()) {
            SysInfoEntity sysInfoEntity = new SysInfoEntity();
            sysInfoEntity.setData(cursorQuery.getString(cursorQuery.getColumnIndex("data")));
            arrayList.add(sysInfoEntity);
            cursorQuery.moveToNext();
        }
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " will submit data is " + arrayList.get(i).getData() + StringUtils.LF);
        }
        submitData(arrayList);
    }

    private void submitData(final List<SysInfoEntity> list) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.action.SubmitSysInfo.1
            @Override // java.lang.Runnable
            public void run() {
                if (list.size() == 0 || SubmitSysInfo.this.userKey == null || SubmitSysInfo.this.userKey.equalsIgnoreCase("")) {
                    return;
                }
                byte[] bytes = JsonUtil.transferSysInfos(list).getBytes();
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", "School");
                requestParams.put("mode", "postUserDeviceState");
                requestParams.put("key", SubmitSysInfo.this.userKey);
                requestParams.put("rid", Configure.getRandomString());
                try {
                    URL url = new URL(ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString());
                    Log.d("johnson", "submit action list url is " + url);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty("Content-Type", "text/html");
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                    httpURLConnection.getOutputStream().write(bytes);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                        JSONObject jSONObject = new JSONObject(new String(byteArrayOutputStream.toByteArray()));
                        Log.d("johnson", "submit sysinfo result is " + jSONObject.toString());
                        if (jSONObject.getInt("result") == 0) {
                            SubmitSysInfo.this.mContext.getContentResolver().delete(SysInfoEntity.CONTENT_URI, null, null);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
