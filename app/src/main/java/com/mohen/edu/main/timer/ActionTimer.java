package com.mohen.edu.main.timer;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.UserAction;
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
import java.util.Timer;
import java.util.TimerTask;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ActionTimer {
    private Context mContext;
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " start action timer\n");
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = ActionTimer.this.mContext.getContentResolver().query(UserAction.CONTENT_URI, null, null, null, null);
            cursorQuery.moveToFirst();
            while (!cursorQuery.isAfterLast()) {
                ActionEntity actionEntity = new ActionEntity();
                actionEntity.setV1(cursorQuery.getInt(cursorQuery.getColumnIndex("v1")));
                actionEntity.setV2(cursorQuery.getInt(cursorQuery.getColumnIndex("v2")));
                actionEntity.setName(cursorQuery.getString(cursorQuery.getColumnIndex("name")));
                actionEntity.setKid(cursorQuery.getString(cursorQuery.getColumnIndex("kid")));
                actionEntity.setSid(cursorQuery.getString(cursorQuery.getColumnIndex("sid")));
                actionEntity.setType(cursorQuery.getInt(cursorQuery.getColumnIndex("type")));
                actionEntity.setCfg(cursorQuery.getString(cursorQuery.getColumnIndex("cfg")));
                arrayList.add(actionEntity);
                cursorQuery.moveToNext();
            }
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            for (int i = 0; i < arrayList.size(); i++) {
                FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " action:" + ((ActionEntity) arrayList.get(i)).getName() + ", " + ((ActionEntity) arrayList.get(i)).getV2() + StringUtils.LF);
            }
            if (arrayList.size() != 0) {
                FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " will submit action data\n");
                ActionTimer.this.submitActionList(arrayList);
            }
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    public void stop() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitActionList(List<ActionEntity> list) {
        UserInfo myInfo;
        if (list.size() == 0 || (myInfo = MoHenApplication.moHenSelf.getMyInfo()) == null) {
            return;
        }
        byte[] bytes = JsonUtil.transferActions(list).getBytes();
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Report");
        requestParams.put("mode", "uploadReport");
        requestParams.put("key", myInfo.getUserKey());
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
                Log.d("johnson", "submit result is " + jSONObject.toString());
                if (jSONObject.getInt("result") == 0) {
                    this.mContext.getContentResolver().delete(UserAction.CONTENT_URI, null, null);
                    FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " submit action data success\n");
                } else {
                    FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " submit action data fail\n");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            FileUtil.saveActionLog(DateUtil.getCurrentDetailTime() + " submit action data fail\n");
        }
    }
}
