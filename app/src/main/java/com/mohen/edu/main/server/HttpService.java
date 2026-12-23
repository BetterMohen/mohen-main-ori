package com.mohen.edu.main.server;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.itextpdf.text.html.HtmlTags;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.Sm4Util;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HttpService extends Service {
    public static final String KEY_NAME = "filename";
    public static final String KEY_PHOTO = "photo_file";
    public static final String KEY_SERVICE_TYPE = "service_type";
    public static final String KEY_USER_KEY = "key_user_key";
    public static final int TYPE_CANCEL_SAVE_PRACTICE = 39;
    public static final int TYPE_CANCEL_SAVE_SHARE_MESSAGE = 71;
    public static final int TYPE_CANCEL_SAY_GOOD_SHARE_MESSAGE = 69;
    public static final int TYPE_CHECK_NEW_APPLICATION = 73;
    public static final int TYPE_CREATE_COMPOSITION_BOOK = 54;
    public static final int TYPE_CREATE_COMPOSITION_DATA = 55;
    public static final int TYPE_DELETE_NOTE = 34;
    public static final int TYPE_GET_ALL_PAGES = 36;
    public static final int TYPE_GET_CDN_DOWNLOAD_INFO = 119;
    public static final int TYPE_GET_CLIENT_SETTINGS = 89;
    public static final int TYPE_GET_CLIENT_SETTINGS_OUT_SCHOOL = 101;
    public static final int TYPE_GET_COMPOSITION_BOOK = 56;
    public static final int TYPE_GET_COMPOSITION_DATA = 57;
    public static final int TYPE_GET_COMPOSITION_PAGE = 64;
    public static final int TYPE_GET_COMPOSITION_ROOT = 53;
    public static final int TYPE_GET_DEFINE_HOMEWORK = 81;
    public static final int TYPE_GET_FORBID_ACTIVITY = 105;
    public static final int TYPE_GET_GROUP_INFO = 85;
    public static final int TYPE_GET_HOMEWORK = 80;
    public static final int TYPE_GET_ITEM_INFO_BY_ID = 114;
    public static final int TYPE_GET_KNOWLEDGE_DATA = 116;
    public static final int TYPE_GET_KNOWLEDGE_UUID = 115;
    public static final int TYPE_GET_LESSON_NOTE = 82;
    public static final int TYPE_GET_LESSON_NOTE_MORE = 98;
    public static final int TYPE_GET_MARK_EXAM = 40;
    public static final int TYPE_GET_MICRO_VIDEO = 103;
    public static final int TYPE_GET_NOTE_ROOT = 83;
    public static final int TYPE_GET_PERSON_NOTES = 32;
    public static final int TYPE_GET_PHOTO_ROOT = 48;
    public static final int TYPE_GET_SCHOOL_LIVE = 112;
    public static final int TYPE_GET_SERVER_TIME = 41;
    public static final int TYPE_GET_SHARE_MESSAGE = 67;
    public static final int TYPE_GET_SYNC_PHOTO_CHILD = 49;
    public static final int TYPE_GET_USER_CODER_STRING_FROM_SCHOOL = 99;
    public static final int TYPE_GET_USER_CODER_STRING_FROM_SERVER = 97;
    public static final int TYPE_GET_VOTE_INFO = 86;
    public static final int TYPE_GET_VOTE_LIST = 88;
    public static final int TYPE_JUDGE_CONNECT_SERVER = 100;
    public static final int TYPE_LOGIN_ASYNC = 1;
    public static final int TYPE_MODIFY_PASSWORD = 20;
    public static final int TYPE_NEW_LOGIN = 113;
    public static final int TYPE_PERSON_ORDER_BY_DAY = 51;
    public static final int TYPE_PERSON_ORDER_TOTAL = 52;
    public static final int TYPE_PHOTOT_UPLOAD = 9;
    public static final int TYPE_SAVE_PRACTICE = 38;
    public static final int TYPE_SAVE_SHARE_MESSAGE = 70;
    public static final int TYPE_SAY_GOOD_SHARE_MESSAGE = 68;
    public static final int TYPE_SHARE_ONE_COMPOSITION = 66;
    public static final int TYPE_SHARE_PRACTICE = 72;
    public static final int TYPE_SUBMIT_ACTION_SINGLE = 84;
    public static final int TYPE_SUBMIT_ANSWER_LOCUS = 22;
    public static final int TYPE_SUBMIT_COMPOSITION_PAGE = 65;
    public static final int TYPE_SUBMIT_CORRET_LOCUS = 23;
    public static final int TYPE_SUBMIT_MICRO_VIDEO_PLAY_DATA = 104;
    public static final int TYPE_SUBMIT_NOTE_BITMAP = 24;
    public static final int TYPE_SUBMIT_NOTE_LOCUS = 25;
    public static final int TYPE_SUBMIT_PERSON_NOTE = 33;
    public static final int TYPE_SUBMIT_PHOTO_TO_SERVER = 50;
    public static final int TYPE_SUBMIT_SOFTWARE_VERSION_INFO = 96;
    public static final int TYPE_SUBMIT_VOTE = 87;
    public static final int TYPE_SYNC_SERVER_IP = 37;
    public static final int TYPE_TI_LIST = 21;
    public static final int TYPE_TI_LIST_ALL = 118;
    public static final int TYPE_TI_LIST_BY_CONDITION = 117;
    public static final int TYPE_UPLOAD_NOTE_PAGE = 35;
    private Bundle bundle;
    private ICallback iCallback;
    private int serviceType;
    private final String URL_PHOTO_UPLOAD = "headimage";
    private IHttpService.Stub httpBinder = new IHttpService.Stub() { // from class: com.mohen.edu.main.server.HttpService.1
        @Override // com.mohen.edu.main.aidl.IHttpService
        public void unregistorCallback(ICallback iCallback) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.IHttpService
        public void registorCallback(ICallback iCallback) throws RemoteException {
            HttpService.this.iCallback = iCallback;
        }
    };
    private Handler handler = new Handler() { // from class: com.mohen.edu.main.server.HttpService.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                HttpService.this.executHttpByType();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private MoHenHttpClient.OkHttpCallBack mCallback = new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.server.HttpService.3
        @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
        public void onResponse(String str, String str2) {
            if (HttpService.this.iCallback != null) {
                try {
                    HttpService httpService = HttpService.this;
                    String strDecryptEcb = (!httpService.isServiceTypePost(httpService.serviceType) && Configure.isDebugForDengBao) ? Sm4Util.decryptEcb(Sm4Util.str2HexStr(CFG.key), str) : str;
                    Log.d("johnson", "result is " + strDecryptEcb);
                    JSONObject jSONObject = new JSONObject(strDecryptEcb);
                    int iOptInt = jSONObject.optInt("result");
                    if (iOptInt == 0) {
                        if (HttpService.this.serviceType == 50) {
                            HttpService.this.iCallback.onCompelete(HttpService.this.serviceType, str);
                            return;
                        } else if (HttpService.this.serviceType == 34) {
                            HttpService.this.iCallback.onCompelete(HttpService.this.serviceType, Configure.getURIValueByName(str2, "ids"));
                            return;
                        } else {
                            HttpService.this.iCallback.onCompelete(HttpService.this.serviceType, jSONObject.optString("data"));
                            return;
                        }
                    }
                    int iOptInt2 = 0;
                    try {
                        jSONObject.optString("data");
                        iOptInt2 = jSONObject.optInt(CFG.OTHER.DownLoadByToken.PARAM1);
                    } catch (Exception unused) {
                    }
                    if (iOptInt2 == 103) {
                        MoHenApplication.moHenSelf.executeLogout();
                    } else if (iOptInt == -1) {
                        HttpService.this.iCallback.onError(HttpService.this.serviceType, jSONObject.optString("data"));
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
        public void onFailure(String str, String str2) {
            try {
                if (HttpService.this.iCallback != null) {
                    HttpService httpService = HttpService.this;
                    if (!httpService.isServiceTypePost(httpService.serviceType) && Configure.isDebugForDengBao) {
                        str = Sm4Util.decryptEcb(Sm4Util.str2HexStr(CFG.key), str);
                    }
                    HttpService.this.iCallback.onError(HttpService.this.serviceType, str);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Logger.debug("http service onbind");
        this.bundle = intent.getExtras();
        this.handler.sendEmptyMessageDelayed(0, 500L);
        return this.httpBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executHttpByType() throws Exception {
        ArrayList arrayList = new ArrayList();
        this.serviceType = this.bundle.getInt(KEY_SERVICE_TYPE);
        RequestParams requestParams = new RequestParams();
        int i = this.serviceType;
        if (i == 1) {
            if (Configure.isDebugForDengBao) {
                arrayList.clear();
                arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                arrayList.add(new JsonUnit("pwd", this.bundle.getString("pwd")));
                MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                return;
            }
            requestParams.put("cmd", this.bundle.get("cmd"));
            requestParams.put("mode", this.bundle.get("mode"));
            requestParams.put("key", this.bundle.get("key"));
            requestParams.put("rid", this.bundle.get("rid"));
            requestParams.put("name", this.bundle.get("name"));
            requestParams.put("pwd", this.bundle.get("pwd"));
            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
        }
        if (i == 9) {
            requestParams.put("key", this.bundle.getString(KEY_USER_KEY));
            requestParams.put(HtmlTags.S, "png");
            MoHenHttpClient.okHttpPostMimeType("headimage?" + requestParams.toString(), this.bundle.getByteArray(KEY_PHOTO), this.bundle.getString("filename"), MimeTypesTools.MIMETYPE_JPEG, this.mCallback);
            return;
        }
        switch (i) {
            case 20:
                if (Configure.isDebugForDengBao) {
                    arrayList.clear();
                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                    arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                    arrayList.add(new JsonUnit("txt", this.bundle.getString("txt")));
                    arrayList.add(new JsonUnit("pwd", this.bundle.getString("pwd")));
                    arrayList.add(new JsonUnit("npwd", this.bundle.getString("npwd")));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                } else {
                    requestParams.put("cmd", this.bundle.getString("cmd"));
                    requestParams.put("mode", this.bundle.getString("mode"));
                    requestParams.put("key", this.bundle.getString("key"));
                    requestParams.put("rid", this.bundle.getString("rid"));
                    requestParams.put("name", this.bundle.get("name"));
                    requestParams.put("txt", this.bundle.get("txt"));
                    requestParams.put("pwd", this.bundle.get("pwd"));
                    requestParams.put("npwd", this.bundle.get("npwd"));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                }
                break;
            case 21:
                if (Configure.isDebugForDengBao) {
                    arrayList.clear();
                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                    arrayList.add(new JsonUnit("top", this.bundle.getString("top")));
                    arrayList.add(new JsonUnit("date", this.bundle.getString("date")));
                    arrayList.add(new JsonUnit("flag", this.bundle.getString("flag")));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                } else {
                    requestParams.put("cmd", this.bundle.getString("cmd"));
                    requestParams.put("mode", this.bundle.getString("mode"));
                    requestParams.put("key", this.bundle.getString("key"));
                    requestParams.put("rid", this.bundle.getString("rid"));
                    requestParams.put("type", this.bundle.get("type"));
                    requestParams.put("top", this.bundle.get("top"));
                    requestParams.put("date", this.bundle.get("date"));
                    requestParams.put("flag", this.bundle.get("flag"));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                }
                break;
            case 22:
                int i2 = this.bundle.getInt("type");
                if (i2 != 2) {
                    if (i2 == 3) {
                        File file = new File(this.bundle.getString("file"));
                        byte[] bytesFromFile = FileUtil.getBytesFromFile(file);
                        Log.d("johnson", "result is " + bytesFromFile);
                        if (bytesFromFile == null) {
                            requestParams.put("file", (InputStream) new ByteArrayInputStream(new byte[0]));
                        } else {
                            requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile));
                        }
                        RequestParams requestParams2 = new RequestParams();
                        requestParams2.put("cmd", this.bundle.getString("cmd"));
                        requestParams2.put("mode", this.bundle.getString("mode"));
                        requestParams2.put("key", this.bundle.getString("key"));
                        requestParams2.put("rid", this.bundle.getString("rid"));
                        requestParams2.put("id", this.bundle.get("id"));
                        requestParams2.put("cfg", this.bundle.get("cfg"));
                        requestParams2.put("type", this.bundle.get("type"));
                        requestParams2.put("solution", this.bundle.get("solution"));
                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams2.toString(), bytesFromFile, file.getName(), "application/octet-stream", this.mCallback);
                    } else {
                        File file2 = new File(this.bundle.getString("file"));
                        byte[] bytesFromFile2 = FileUtil.getBytesFromFile(file2);
                        requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile2));
                        RequestParams requestParams3 = new RequestParams();
                        requestParams3.put("cmd", this.bundle.getString("cmd"));
                        requestParams3.put("mode", this.bundle.getString("mode"));
                        requestParams3.put("key", this.bundle.getString("key"));
                        requestParams3.put("rid", this.bundle.getString("rid"));
                        requestParams3.put("id", this.bundle.get("id"));
                        requestParams3.put("cfg", this.bundle.get("cfg"));
                        requestParams3.put("type", this.bundle.get("type"));
                        requestParams3.put("solution", this.bundle.get("solution"));
                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams3.toString(), bytesFromFile2, file2.getName(), "application/octet-stream", this.mCallback);
                    }
                } else if (Configure.isDebugForDengBao) {
                    arrayList.clear();
                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                    arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                    arrayList.add(new JsonUnit("cfg", this.bundle.getString("cfg")));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                } else {
                    requestParams.put("cmd", this.bundle.getString("cmd"));
                    requestParams.put("mode", this.bundle.getString("mode"));
                    requestParams.put("key", this.bundle.getString("key"));
                    requestParams.put("rid", this.bundle.getString("rid"));
                    requestParams.put("id", this.bundle.get("id"));
                    requestParams.put("cfg", this.bundle.get("cfg"));
                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                }
                break;
            case 23:
                File file3 = new File(this.bundle.getString("file"));
                byte[] bytesFromFile3 = FileUtil.getBytesFromFile(file3);
                requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile3));
                RequestParams requestParams4 = new RequestParams();
                requestParams4.put("cmd", this.bundle.getString("cmd"));
                requestParams4.put("mode", this.bundle.getString("mode"));
                requestParams4.put("key", this.bundle.getString("key"));
                requestParams4.put("rid", this.bundle.getString("rid"));
                requestParams4.put("id", this.bundle.get("id"));
                requestParams4.put("type", this.bundle.get("type"));
                MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams4.toString(), bytesFromFile3, file3.getName(), "application/octet-stream", this.mCallback);
                break;
            default:
                switch (i) {
                    case 32:
                        Log.d("johnson", "HttpService get command TYPE_GET_PERSON_NOTES");
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("subid", this.bundle.get("subid"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 33:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                            arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                            arrayList.add(new JsonUnit("uuid", this.bundle.getString("uuid")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("name", this.bundle.get("name"));
                            requestParams.put("type", this.bundle.get("type"));
                            requestParams.put("subid", this.bundle.get("subid"));
                            requestParams.put("uuid", this.bundle.get("uuid"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 34:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("ids", this.bundle.getString("ids")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("ids", this.bundle.get("ids"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 35:
                        File file4 = new File(this.bundle.getString("file"));
                        byte[] bytesFromFile4 = FileUtil.getBytesFromFile(file4);
                        requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile4));
                        RequestParams requestParams5 = new RequestParams();
                        requestParams5.put("cmd", this.bundle.getString("cmd"));
                        requestParams5.put("mode", this.bundle.getString("mode"));
                        requestParams5.put("key", this.bundle.getString("key"));
                        requestParams5.put("rid", this.bundle.getString("rid"));
                        requestParams5.put("pid", this.bundle.get("pid"));
                        requestParams5.put("id", this.bundle.get("id"));
                        requestParams5.put("MD5", this.bundle.get("MD5"));
                        requestParams5.put("uuid", this.bundle.get("uuid"));
                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams5.toString(), bytesFromFile4, file4.getName(), "application/octet-stream", this.mCallback);
                        break;
                    case 36:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("id", this.bundle.get("id"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 37:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("domain", this.bundle.getString("domain")));
                            RequestParams requestParamsEncryptForDengBao = encryptForDengBao(arrayList);
                            if (this.bundle.getBoolean(CFG.SyncIPExt.useDominLogin)) {
                                MoHenHttpClient.okHttpGet(ImportantUrl.getCloudAddressPreURL(), requestParamsEncryptForDengBao, this.mCallback);
                            } else {
                                MoHenHttpClient.okHttpGet(ImportantUrl.getCloudAddressPreUrl2(), requestParamsEncryptForDengBao, this.mCallback);
                            }
                        } else {
                            boolean z = this.bundle.getBoolean(CFG.SyncIPExt.useDominLogin);
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("domain", this.bundle.getString("domain"));
                            if (z) {
                                MoHenHttpClient.okHttpGet(ImportantUrl.getCloudAddressPreURL(), requestParams, this.mCallback);
                            } else {
                                MoHenHttpClient.okHttpGet(ImportantUrl.getCloudAddressPreUrl2(), requestParams, this.mCallback);
                            }
                        }
                        break;
                    case 38:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                            arrayList.add(new JsonUnit("mark", this.bundle.getString("mark")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("id", this.bundle.get("id"));
                            requestParams.put("mark", this.bundle.get("mark"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 39:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                            arrayList.add(new JsonUnit("mark", this.bundle.getString("mark")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("id", this.bundle.get("id"));
                            requestParams.put("mark", this.bundle.get("mark"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 40:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            arrayList.add(new JsonUnit("mark", this.bundle.getString("mark")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            requestParams.put("mark", this.bundle.get("mark"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    case 41:
                        if (Configure.isDebugForDengBao) {
                            arrayList.clear();
                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                        } else {
                            requestParams.put("cmd", this.bundle.getString("cmd"));
                            requestParams.put("mode", this.bundle.getString("mode"));
                            requestParams.put("key", this.bundle.getString("key"));
                            requestParams.put("rid", this.bundle.getString("rid"));
                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                        }
                        break;
                    default:
                        switch (i) {
                            case 48:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 49:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("pid", this.bundle.getString("pid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("pid", this.bundle.get("pid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 50:
                                byte[] bytesFromFile5 = FileUtil.getBytesFromFile(this.bundle.getString("file"));
                                requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile5));
                                RequestParams requestParams6 = new RequestParams();
                                requestParams6.put("cmd", this.bundle.getString("cmd"));
                                requestParams6.put("mode", this.bundle.getString("mode"));
                                requestParams6.put("key", this.bundle.getString("key"));
                                requestParams6.put("rid", this.bundle.getString("rid"));
                                requestParams6.put("pid", this.bundle.get("pid"));
                                requestParams6.put("upload_uuid", this.bundle.get("upload_uuid"));
                                requestParams6.put("filename", this.bundle.get("filename"));
                                requestParams6.put("MD5", this.bundle.get("MD5"));
                                requestParams6.put("_uuid", this.bundle.get("_uuid"));
                                MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams6.toString(), bytesFromFile5, this.bundle.getString("filename"), MimeTypesTools.MIMETYPE_JPEG, this.mCallback);
                                break;
                            case 51:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("type", this.bundle.get("type"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 52:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("type", this.bundle.get("type"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 53:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 54:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                    arrayList.add(new JsonUnit("uuid", this.bundle.getString("uuid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("name", this.bundle.get("name"));
                                    requestParams.put("type", this.bundle.get("type"));
                                    requestParams.put("subid", this.bundle.get("subid"));
                                    requestParams.put("uuid", this.bundle.get("uuid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 55:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                    arrayList.add(new JsonUnit("uuid", this.bundle.getString("uuid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("name", this.bundle.get("name"));
                                    requestParams.put("type", this.bundle.get("type"));
                                    requestParams.put("subid", this.bundle.get("subid"));
                                    requestParams.put("uuid", this.bundle.get("uuid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 56:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("subid", this.bundle.getString("subid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            case 57:
                                if (Configure.isDebugForDengBao) {
                                    arrayList.clear();
                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                } else {
                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                    requestParams.put("mode", this.bundle.getString("mode"));
                                    requestParams.put("key", this.bundle.getString("key"));
                                    requestParams.put("rid", this.bundle.getString("rid"));
                                    requestParams.put("subid", this.bundle.getString("subid"));
                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                }
                                break;
                            default:
                                switch (i) {
                                    case 64:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 65:
                                        File file5 = new File(this.bundle.getString("file"));
                                        byte[] bytesFromFile6 = FileUtil.getBytesFromFile(file5);
                                        requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile6));
                                        RequestParams requestParams7 = new RequestParams();
                                        requestParams7.put("cmd", this.bundle.getString("cmd"));
                                        requestParams7.put("mode", this.bundle.getString("mode"));
                                        requestParams7.put("key", this.bundle.getString("key"));
                                        requestParams7.put("rid", this.bundle.getString("rid"));
                                        requestParams7.put("pid", this.bundle.get("pid"));
                                        requestParams7.put("id", this.bundle.get("id"));
                                        requestParams7.put("MD5", this.bundle.get("MD5"));
                                        requestParams7.put("uuid", this.bundle.get("uuid"));
                                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams7.toString(), bytesFromFile6, file5.getName(), "application/octet-stream", this.mCallback);
                                        break;
                                    case 66:
                                        File file6 = new File(this.bundle.getString("file"));
                                        byte[] bytesFromFile7 = FileUtil.getBytesFromFile(file6);
                                        requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile7));
                                        RequestParams requestParams8 = new RequestParams();
                                        requestParams8.put("cmd", this.bundle.getString("cmd"));
                                        requestParams8.put("mode", this.bundle.getString("mode"));
                                        requestParams8.put("key", this.bundle.getString("key"));
                                        requestParams8.put("rid", this.bundle.getString("rid"));
                                        requestParams8.put("cid", this.bundle.get("cid"));
                                        requestParams8.put("type", this.bundle.get("type"));
                                        requestParams8.put("kid", this.bundle.get("kid"));
                                        requestParams8.put("tag", this.bundle.get("tag"));
                                        requestParams8.put("info", this.bundle.get("info"));
                                        requestParams8.put("uuid", this.bundle.get("uuid"));
                                        Log.d("johnson", "pubmsg url is " + requestParams8.toString());
                                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams8.toString(), bytesFromFile7, file6.getName(), "application/octet-stream", this.mCallback);
                                        break;
                                    case 67:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 68:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                            arrayList.add(new JsonUnit("set", this.bundle.getString("set")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            requestParams.put("type", this.bundle.getString("type"));
                                            requestParams.put("set", this.bundle.getString("set"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 69:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                            arrayList.add(new JsonUnit("set", this.bundle.getString("set")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            requestParams.put("type", this.bundle.getString("type"));
                                            requestParams.put("set", this.bundle.getString("set"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 70:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                            arrayList.add(new JsonUnit("set", this.bundle.getString("set")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            requestParams.put("type", this.bundle.getString("type"));
                                            requestParams.put("set", this.bundle.getString("set"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 71:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                            arrayList.add(new JsonUnit("set", this.bundle.getString("set")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("key", this.bundle.getString("key"));
                                            requestParams.put("rid", this.bundle.getString("rid"));
                                            requestParams.put("id", this.bundle.getString("id"));
                                            requestParams.put("type", this.bundle.getString("type"));
                                            requestParams.put("set", this.bundle.getString("set"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    case 72:
                                        File file7 = new File(this.bundle.getString("file"));
                                        byte[] bytesFromFile8 = FileUtil.getBytesFromFile(file7);
                                        requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile8));
                                        RequestParams requestParams9 = new RequestParams();
                                        requestParams9.put("cmd", this.bundle.getString("cmd"));
                                        requestParams9.put("mode", this.bundle.getString("mode"));
                                        requestParams9.put("key", this.bundle.getString("key"));
                                        requestParams9.put("rid", this.bundle.getString("rid"));
                                        requestParams9.put("cid", this.bundle.get("cid"));
                                        requestParams9.put("type", this.bundle.get("type"));
                                        requestParams9.put("kid", this.bundle.get("kid"));
                                        requestParams9.put("tag", this.bundle.get("tag"));
                                        requestParams9.put("info", this.bundle.get("info"));
                                        requestParams9.put("uuid", this.bundle.get("uuid"));
                                        MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams9.toString(), bytesFromFile8, file7.getName(), "application/octet-stream", this.mCallback);
                                        break;
                                    case 73:
                                        if (Configure.isDebugForDengBao) {
                                            arrayList.clear();
                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                            arrayList.add(new JsonUnit("package", this.bundle.getString("package")));
                                            arrayList.add(new JsonUnit("vname", this.bundle.getString("vname")));
                                            arrayList.add(new JsonUnit("self", this.bundle.getString("self")));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                        } else {
                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                            requestParams.put("mode", this.bundle.getString("mode"));
                                            requestParams.put("package", this.bundle.get("package"));
                                            requestParams.put("vname", this.bundle.get("vname"));
                                            requestParams.put("self", this.bundle.get("self"));
                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                        }
                                        break;
                                    default:
                                        switch (i) {
                                            case 80:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 81:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                    arrayList.add(new JsonUnit("date", this.bundle.getString("date")));
                                                    arrayList.add(new JsonUnit("flag", this.bundle.getString("flag")));
                                                    arrayList.add(new JsonUnit("len", this.bundle.getString("len")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("type", this.bundle.get("type"));
                                                    requestParams.put("date", this.bundle.get("date"));
                                                    requestParams.put("flag", this.bundle.get("flag"));
                                                    requestParams.put("len", this.bundle.get("len"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 82:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                    arrayList.add(new JsonUnit("top", this.bundle.getString("top")));
                                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("type", this.bundle.get("type"));
                                                    requestParams.put("top", this.bundle.get("top"));
                                                    requestParams.put("subid", this.bundle.get("subid"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 83:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("subid", this.bundle.get("subid"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 84:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                                                    arrayList.add(new JsonUnit("v1", this.bundle.getString("v1")));
                                                    arrayList.add(new JsonUnit("v2", this.bundle.getString("v2")));
                                                    arrayList.add(new JsonUnit("kid", this.bundle.getString("kid")));
                                                    arrayList.add(new JsonUnit("sid", this.bundle.getString("sid")));
                                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                    arrayList.add(new JsonUnit("cfg", this.bundle.getString("cfg")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("name", this.bundle.get("name"));
                                                    requestParams.put("v1", this.bundle.get("v1"));
                                                    requestParams.put("v2", this.bundle.get("v2"));
                                                    requestParams.put("kid", this.bundle.get("kid"));
                                                    requestParams.put("sid", this.bundle.get("sid"));
                                                    requestParams.put("type", this.bundle.get("type"));
                                                    requestParams.put("cfg", this.bundle.get("cfg"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 85:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 86:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("id", this.bundle.get("id"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 87:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                                    arrayList.add(new JsonUnit("index", this.bundle.getString("index")));
                                                    arrayList.add(new JsonUnit("count", this.bundle.getString("count")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("id", this.bundle.get("id"));
                                                    requestParams.put("index", this.bundle.get("index"));
                                                    requestParams.put("count", this.bundle.get("count"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 88:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                    arrayList.add(new JsonUnit("len", this.bundle.getString("len")));
                                                    arrayList.add(new JsonUnit("date", this.bundle.getString("date")));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("key", this.bundle.getString("key"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    requestParams.put("type", this.bundle.get("type"));
                                                    requestParams.put("len", this.bundle.get("len"));
                                                    requestParams.put("date", this.bundle.get("date"));
                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                }
                                                break;
                                            case 89:
                                                if (Configure.isDebugForDengBao) {
                                                    arrayList.clear();
                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                    RequestParams requestParamsEncryptForDengBao2 = encryptForDengBao(arrayList);
                                                    if (this.bundle.getBoolean("firstTime")) {
                                                        MoHenHttpClient.okHttpGet(ImportantUrl.getAddressPreURL(), requestParamsEncryptForDengBao2, this.mCallback);
                                                    } else {
                                                        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParamsEncryptForDengBao2, this.mCallback);
                                                    }
                                                } else {
                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                    if (this.bundle.getBoolean("firstTime")) {
                                                        MoHenHttpClient.okHttpGet(ImportantUrl.getAddressPreURL(), requestParams, this.mCallback);
                                                    } else {
                                                        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (i) {
                                                    case 96:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            arrayList.add(new JsonUnit("name", this.bundle.getString("name")));
                                                            arrayList.add(new JsonUnit("info", this.bundle.getString("info")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("key", this.bundle.getString("key"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            requestParams.put("name", this.bundle.get("name"));
                                                            requestParams.put("info", this.bundle.get("info"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    case 97:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("key", this.bundle.getString("key"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getEncoderCloudAddressPreURL(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    case 98:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                            arrayList.add(new JsonUnit("top", this.bundle.getString("top")));
                                                            arrayList.add(new JsonUnit("startID", this.bundle.getString("startID")));
                                                            arrayList.add(new JsonUnit("subid", this.bundle.getString("subid")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("key", this.bundle.getString("key"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            requestParams.put("type", this.bundle.get("type"));
                                                            requestParams.put("top", this.bundle.get("top"));
                                                            requestParams.put("startID", this.bundle.get("startID"));
                                                            requestParams.put("subid", this.bundle.get("subid"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    case 99:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("key", this.bundle.getString("key"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    case 100:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getAddressPreURL(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    case 101:
                                                        if (Configure.isDebugForDengBao) {
                                                            arrayList.clear();
                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getVPNAddressPreURLDefine(), encryptForDengBao(arrayList), this.mCallback);
                                                        } else {
                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getVPNAddressPreURLDefine(), requestParams, this.mCallback);
                                                        }
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 103:
                                                                if (Configure.isDebugForDengBao) {
                                                                    arrayList.clear();
                                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                    arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                    arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                } else {
                                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                                    requestParams.put("key", this.bundle.getString("key"));
                                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                                    requestParams.put("id", this.bundle.get("id"));
                                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                }
                                                                break;
                                                            case 104:
                                                                File file8 = new File(this.bundle.getString("file"));
                                                                byte[] bytesFromFile9 = FileUtil.getBytesFromFile(file8);
                                                                requestParams.put("file", (InputStream) new ByteArrayInputStream(bytesFromFile9));
                                                                RequestParams requestParams10 = new RequestParams();
                                                                requestParams10.put("cmd", this.bundle.getString("cmd"));
                                                                requestParams10.put("mode", this.bundle.getString("mode"));
                                                                requestParams10.put("key", this.bundle.getString("key"));
                                                                requestParams10.put("rid", this.bundle.getString("rid"));
                                                                requestParams10.put("id", this.bundle.get("id"));
                                                                MoHenHttpClient.okHttpPostMimeType(ImportantUrl.getActualAddressPreURL() + "?" + requestParams10.toString(), bytesFromFile9, file8.getName(), "application/octet-stream", this.mCallback);
                                                                break;
                                                            case 105:
                                                                if (Configure.isDebugForDengBao) {
                                                                    arrayList.clear();
                                                                    arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                    arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                    arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                } else {
                                                                    requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                    requestParams.put("mode", this.bundle.getString("mode"));
                                                                    requestParams.put("rid", this.bundle.getString("rid"));
                                                                    MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                }
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 112:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 113:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            arrayList.add(new JsonUnit("domain", this.bundle.getString("domain")));
                                                                            arrayList.add(new JsonUnit(CFG.Third.num, this.bundle.getString(CFG.Third.num)));
                                                                            arrayList.add(new JsonUnit("pwd", this.bundle.getString("pwd")));
                                                                            MoHenHttpClient.okHttpGet("https://www.wuhen-weike.com/mhChat/mpcmd.ashx", encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            requestParams.put("domain", this.bundle.getString("domain"));
                                                                            requestParams.put(CFG.Third.num, this.bundle.getString(CFG.Third.num));
                                                                            requestParams.put("pwd", this.bundle.getString("pwd"));
                                                                            MoHenHttpClient.okHttpGet("https://www.wuhen-weike.com/mhChat/mpcmd.ashx", requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 114:
                                                                        Log.d("johnson", "HttpService TYPE_GET_ITEM_INFO_BY_ID");
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            arrayList.add(new JsonUnit("id", this.bundle.getString("id")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            requestParams.put("id", this.bundle.getString("id"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 115:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            requestParams.put("type", this.bundle.getString("type"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 116:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 117:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                                            arrayList.add(new JsonUnit("top", this.bundle.getString("top")));
                                                                            arrayList.add(new JsonUnit("date", this.bundle.getString("date")));
                                                                            arrayList.add(new JsonUnit("flag", this.bundle.getString("flag")));
                                                                            arrayList.add(new JsonUnit("len", this.bundle.getString("len")));
                                                                            arrayList.add(new JsonUnit("startID", this.bundle.getString("startID")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                                            requestParams.put("type", this.bundle.get("type"));
                                                                            requestParams.put("top", this.bundle.get("top"));
                                                                            requestParams.put("date", this.bundle.get("date"));
                                                                            requestParams.put("flag", this.bundle.get("flag"));
                                                                            requestParams.put("len", this.bundle.get("len"));
                                                                            requestParams.put("startID", this.bundle.get("startID"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                    case 118:
                                                                        if (Configure.isDebugForDengBao) {
                                                                            arrayList.clear();
                                                                            arrayList.add(new JsonUnit("cmd", this.bundle.getString("cmd")));
                                                                            arrayList.add(new JsonUnit("mode", this.bundle.getString("mode")));
                                                                            arrayList.add(new JsonUnit("key", this.bundle.getString("key")));
                                                                            arrayList.add(new JsonUnit("rid", this.bundle.getString("rid")));
                                                                            arrayList.add(new JsonUnit("type", this.bundle.getString("type")));
                                                                            arrayList.add(new JsonUnit("top", this.bundle.getString("top")));
                                                                            arrayList.add(new JsonUnit("flag", this.bundle.getString("flag")));
                                                                            arrayList.add(new JsonUnit("startID", this.bundle.getString("startID")));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), encryptForDengBao(arrayList), this.mCallback);
                                                                        } else {
                                                                            requestParams.put("cmd", this.bundle.getString("cmd"));
                                                                            requestParams.put("mode", this.bundle.getString("mode"));
                                                                            requestParams.put("key", this.bundle.getString("key"));
                                                                            requestParams.put("rid", this.bundle.getString("rid"));
                                                                            requestParams.put("type", this.bundle.get("type"));
                                                                            requestParams.put("top", this.bundle.get("top"));
                                                                            requestParams.put("flag", this.bundle.get("flag"));
                                                                            requestParams.put("startID", this.bundle.get("startID"));
                                                                            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, this.mCallback);
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    private RequestParams encryptForDengBao(List<JsonUnit> list) throws Exception {
        list.add(new JsonUnit("__en", CFG.key));
        JSONObject jSONObject = new JSONObject();
        for (JsonUnit jsonUnit : list) {
            if (!jsonUnit.getKey().equalsIgnoreCase("cmd") && !jsonUnit.getKey().equalsIgnoreCase("mode")) {
                jSONObject.put(jsonUnit.getKey(), jsonUnit.getValue());
            }
        }
        String str = System.currentTimeMillis() + "";
        Log.d("johnson", "trick is " + str);
        jSONObject.put("_rd", str);
        String strStr2HexStr = StringUtil.str2HexStr(Sm4Util.sm3encrypt(str + "mohen").substring(0, 16));
        Log.d("johnson", "sm3 key is " + strStr2HexStr);
        Log.d("johnson", "object is " + jSONObject.toString());
        String strEncryptEcb = Sm4Util.encryptEcb(strStr2HexStr, jSONObject.toString());
        RequestParams requestParams = new RequestParams();
        for (JsonUnit jsonUnit2 : list) {
            if (jsonUnit2.getKey().equalsIgnoreCase("cmd") || jsonUnit2.getKey().equalsIgnoreCase("mode")) {
                requestParams.put(jsonUnit2.getKey(), jsonUnit2.getValue());
            }
        }
        requestParams.put("__cfg", strEncryptEcb);
        requestParams.put("_rd", str);
        requestParams.put("__sign", "");
        Log.d("johnson", "params is " + requestParams);
        StringBuilder sb = new StringBuilder();
        for (String str2 : requestParams.toString().split("&")) {
            String[] strArrSplit = str2.split(LatexConstant.EQUAL);
            if (strArrSplit[0].equalsIgnoreCase("cmd") || strArrSplit[0].equalsIgnoreCase("mode") || strArrSplit[0].equalsIgnoreCase("__cfg") || strArrSplit[0].equalsIgnoreCase("_rd")) {
                sb.append(strArrSplit[0] + strArrSplit[1]);
            }
        }
        sb.append("mohen");
        Log.d("johnson", "sb is " + sb.toString());
        String strSm3encrypt = Sm4Util.sm3encrypt(sb.toString());
        Log.d("johnson", "__sign is " + strSm3encrypt);
        requestParams.put("__sign", strSm3encrypt);
        return requestParams;
    }

    class JsonUnit {
        String key;
        String value;

        public JsonUnit(String str, String str2) {
            this.key = str;
            this.value = str2;
        }

        public String getKey() {
            return this.key;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isServiceTypePost(int i) {
        int[] iArr = {9, 22, 23, 35, 50, 65, 66, 72, 84, 104};
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == Integer.valueOf(iArr[i2]).intValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Logger.debug("http service ondestory");
    }
}
