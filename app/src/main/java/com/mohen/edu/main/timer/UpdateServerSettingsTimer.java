package com.mohen.edu.main.timer;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.DateUtil;
import java.io.File;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class UpdateServerSettingsTimer {
    private IHttpService iHttpService;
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
            UpdateServerSettingsTimer.this.execute();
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
    public void execute() {
        getSoftwareSettings();
    }

    private void getSoftwareSettings() {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getSoftwareSettingsParams(), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.UpdateServerSettingsTimer.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                try {
                    JSONObject object = JSONObject.parseObject(str);
                    if (object.getInteger("result").intValue() == 0) {
                        ServerConfigInfo.setSoftwareConfig(object.getString("data"));
                        UpdateServerSettingsTimer.this.checkIllegalFile();
                        UpdateServerSettingsTimer.this.checkNeedDeleteFile();
                        UpdateServerSettingsTimer.this.checkCloseHuaweiMenu();
                        Log.d("johnson", "will send broadcast logo_changed_settings_broadcast");
                        UpdateServerSettingsTimer.this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                Log.d("johnson", "get software settings fail, error is " + str);
            }
        });
    }

    private RequestParams getSoftwareSettingsParams() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "getSetting");
        requestParams.put("rid", Configure.getRandomString());
        requestParams.put("firstTime", (Object) false);
        return requestParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIllegalFile() {
        try {
            Log.d("johnson", "checkIllegalFile");
            String functionIllegalFile = MoHenApplication.moHenSelf.getFunctionIllegalFile();
            if (functionIllegalFile != null && !functionIllegalFile.equalsIgnoreCase("")) {
                Log.d("johnson", "has set illegal file");
                JSONArray jSONArray = new JSONArray(functionIllegalFile);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getJSONObject(i).getString("name");
                    Log.d("johnson", "file is " + string + ", will delete");
                    File file = new File("/sdcard/mohen/store/books/" + string);
                    if (file.exists()) {
                        file.delete();
                    }
                }
                return;
            }
            Log.d("johnson", "has not set illegal file");
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNeedDeleteFile() {
        boolean functionHasSetDeleteFile = MoHenApplication.moHenSelf.getFunctionHasSetDeleteFile();
        Log.d("johnson", "will checkNeedDeleteFile~：" + functionHasSetDeleteFile);
        if (functionHasSetDeleteFile) {
            Log.d("johnson", "need delete file");
            String functionDeleteFileTime = MoHenApplication.moHenSelf.getFunctionDeleteFileTime();
            try {
                Log.d("johnson", "last save time is " + DateUtil.getSystemTime(Long.parseLong(functionDeleteFileTime)));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
            if (!functionDeleteFileTime.equalsIgnoreCase("000000")) {
                Log.d("johnson", "first get info will delete file");
                String functionDeleteFileConfig = MoHenApplication.moHenSelf.getFunctionDeleteFileConfig();
                Log.d("johnson", "dir is " + functionDeleteFileConfig);
                if (isJSONArray(functionDeleteFileConfig)) {
                    com.alibaba.fastjson.JSONArray array = com.alibaba.fastjson.JSONArray.parseArray(functionDeleteFileConfig);
                    for (int i = 0; i < array.size(); i++) {
                        String string = array.getJSONObject(i).getString("deletePath");
                        Log.d("johnson", "delete path is " + string);
                        com.alibaba.fastjson.JSONArray jSONArray = array.getJSONObject(i).getJSONArray("clsIds");
                        int size = jSONArray.size();
                        String[] strArr = new String[size];
                        for (int i2 = 0; i2 < jSONArray.size(); i2++) {
                            strArr[i2] = jSONArray.getString(i2);
                        }
                        Log.d("johnson", "defineClsIds is " + Arrays.toString(strArr));
                        com.alibaba.fastjson.JSONArray jSONArray2 = array.getJSONObject(i).getJSONArray("keepPath");
                        String[] strArr2 = new String[jSONArray2.size()];
                        for (int i3 = 0; i3 < jSONArray2.size(); i3++) {
                            strArr2[i3] = jSONArray2.getString(i3);
                        }
                        if (size == 0) {
                            deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string, strArr2);
                            MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                        } else if (isClsIdContain(MoHenApplication.moHenSelf.getMyInfo().getUserClassId(), strArr)) {
                            deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string, strArr2);
                            MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                        }
                    }
                    return;
                }
                Log.d("johnson", "will execute delete file:" + functionDeleteFileConfig + ", sdcard is " + Environment.getExternalStorageDirectory().toString());
                if (functionDeleteFileConfig == null || functionDeleteFileConfig.equalsIgnoreCase("")) {
                    deleteFile(Environment.getExternalStorageDirectory().toString());
                } else {
                    deleteFile(Environment.getExternalStorageDirectory().toString() + "/" + functionDeleteFileConfig);
                }
                MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                return;
            }
            String functionDeleteFileConfig2 = MoHenApplication.moHenSelf.getFunctionDeleteFileConfig();
            if (isJSONArray(functionDeleteFileConfig2)) {
                com.alibaba.fastjson.JSONArray array2 = com.alibaba.fastjson.JSONArray.parseArray(functionDeleteFileConfig2);
                for (int i4 = 0; i4 < array2.size(); i4++) {
                    if (array2.getJSONObject(i4).containsKey("force") ? array2.getJSONObject(i4).getBoolean("force").booleanValue() : false) {
                        String string2 = array2.getJSONObject(i4).getString("deletePath");
                        com.alibaba.fastjson.JSONArray jSONArray3 = array2.getJSONObject(i4).getJSONArray("clsIds");
                        int size2 = jSONArray3.size();
                        String[] strArr3 = new String[size2];
                        for (int i5 = 0; i5 < jSONArray3.size(); i5++) {
                            strArr3[i5] = jSONArray3.getString(i5);
                        }
                        com.alibaba.fastjson.JSONArray jSONArray4 = array2.getJSONObject(i4).getJSONArray("keepPath");
                        String[] strArr4 = new String[jSONArray4.size()];
                        for (int i6 = 0; i6 < jSONArray4.size(); i6++) {
                            strArr4[i6] = jSONArray4.getString(i6);
                        }
                        if (size2 == 0) {
                            deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string2, strArr4);
                            MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                        } else if (isClsIdContain(MoHenApplication.moHenSelf.getMyInfo().getUserClassId(), strArr3)) {
                            deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string2, strArr4);
                            MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                        }
                    } else {
                        int functionDeleteCircle = MoHenApplication.moHenSelf.getFunctionDeleteCircle();
                        if (functionDeleteCircle == 0 || functionDeleteCircle == 1) {
                            functionDeleteCircle = 1;
                        }
                        if (System.currentTimeMillis() - Long.parseLong(MoHenApplication.moHenSelf.getFunctionDeleteFileTime()) < functionDeleteCircle * 24 * 60 * 60 * 1000) {
                            Log.d("johnson", "time is not enough, do not need delete file");
                        } else {
                            Log.d("johnson", "exceed set day time, will delete file");
                            String string3 = array2.getJSONObject(i4).getString("deletePath");
                            com.alibaba.fastjson.JSONArray jSONArray5 = array2.getJSONObject(i4).getJSONArray("clsIds");
                            int size3 = jSONArray5.size();
                            String[] strArr5 = new String[size3];
                            for (int i7 = 0; i7 < jSONArray5.size(); i7++) {
                                strArr5[i7] = jSONArray5.getString(i7);
                            }
                            com.alibaba.fastjson.JSONArray jSONArray6 = array2.getJSONObject(i4).getJSONArray("keepPath");
                            String[] strArr6 = new String[jSONArray6.size()];
                            for (int i8 = 0; i8 < jSONArray6.size(); i8++) {
                                strArr6[i8] = jSONArray6.getString(i8);
                            }
                            if (size3 == 0) {
                                deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string3, strArr6);
                                MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                            } else if (isClsIdContain(MoHenApplication.moHenSelf.getMyInfo().getUserClassId(), strArr5)) {
                                deleteFileWithKeep(Environment.getExternalStorageDirectory().toString() + "/" + string3, strArr6);
                                MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
                            }
                        }
                    }
                }
                return;
            }
            Log.d("johnson", "will execute delete file:" + functionDeleteFileConfig2 + ", sdcard is " + Environment.getExternalStorageDirectory().toString());
            if (functionDeleteFileConfig2 == null || functionDeleteFileConfig2.equalsIgnoreCase("")) {
                deleteFile(Environment.getExternalStorageDirectory().toString());
            } else {
                deleteFile(Environment.getExternalStorageDirectory().toString() + "/" + functionDeleteFileConfig2);
            }
            MoHenApplication.moHenSelf.setFunctionDeleteFileTime(System.currentTimeMillis() + "");
            return;
        }
        Log.d("johnson", "do not need delete file");
    }

    private boolean isClsIdContain(String str, String[] strArr) {
        Log.d("johnson", "clsId is " + str + ", clsIds is " + Arrays.toString(strArr));
        for (String str2 : strArr) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean isPathInKeepPath(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.equalsIgnoreCase(new File(Environment.getExternalStorageDirectory().toString() + "/" + str2).getPath())) {
                return true;
            }
        }
        return false;
    }

    private void deleteFileWithKeep(String str, String[] strArr) {
        try {
            Log.d("johnson", "deleteFileWithKeep dir is " + str);
            File file = new File(str);
            Log.d("johnson", "file is " + file.getPath());
            File[] fileArrListFiles = file.listFiles();
            Log.d("johnson", "files is " + fileArrListFiles);
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (strArr.length == 0) {
                    keepDeleteFile(fileArrListFiles[i]);
                } else if (!isPathInKeepPath(fileArrListFiles[i].getPath(), strArr)) {
                    keepDeleteFile(fileArrListFiles[i]);
                }
            }
            this.mContext.getContentResolver().delete(Uri.parse("content://com.mohen.edu.store.define.content.provider/share_data"), null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteFile(String str) {
        try {
            Log.d("johnson", "delete dir is " + str);
            File[] fileArrListFiles = new File(str).listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (!fileArrListFiles[i].getPath().contains("control")) {
                    keepDeleteFile(fileArrListFiles[i]);
                }
            }
            this.mContext.getContentResolver().delete(Uri.parse("content://com.mohen.edu.store.define.content.provider/share_data"), null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void keepDeleteFile(File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            Log.d("johnson", "delete file " + file.getPath());
            file.delete();
        } else {
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.getPath().contains("control")) {
                    keepDeleteFile(file2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCloseHuaweiMenu() {
        Log.d("johnson", "will check close huawei menu");
        if (MoHenApplication.moHenSelf.isControlLing()) {
            if (MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
            } else {
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
            }
        }
    }

    private boolean isJSONArray(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
