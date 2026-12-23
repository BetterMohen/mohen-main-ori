package com.mohen.edu.main.util;

import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CdnUtils {

    public interface CdnAllUrlCallback {
        void getCdnAllUrlFail(String str);

        void getCdnAllUrlSuccess(String str, String str2);
    }

    public interface CdnCallback {
        void getCdnUrlFail(String str);

        void getCdnUrlSuccess(String str);
    }

    public static void getSyncPhotoAllUrl(final String str, final String str2, final CdnAllUrlCallback cdnAllUrlCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.1
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", Configure.transferUrl("MySpace"));
                requestParams.put("mode", Configure.transferUrl("download"));
                requestParams.put("key", Configure.transferUrl(str2));
                requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
                requestParams.put("id", Configure.transferUrl(str));
                requestParams.put("_getFileToken", "1");
                String str3 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "syncPhoto url is " + str3);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            final RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnUtils.getSyncPhotoUrl(str, str2, true, new CdnCallback() { // from class: com.mohen.edu.main.util.CdnUtils.1.1
                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlSuccess(String str4) {
                                    if (cdnAllUrlCallback != null) {
                                        cdnAllUrlCallback.getCdnAllUrlSuccess(str4, MoHenApplication.moHenSelf.getCDNURLHeader() + "?" + requestParams2.toString());
                                    }
                                }

                                @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
                                public void getCdnUrlFail(String str4) {
                                    if (cdnAllUrlCallback != null) {
                                        cdnAllUrlCallback.getCdnAllUrlFail(str4);
                                    }
                                }
                            });
                        } else {
                            CdnAllUrlCallback cdnAllUrlCallback2 = cdnAllUrlCallback;
                            if (cdnAllUrlCallback2 != null) {
                                cdnAllUrlCallback2.getCdnAllUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnAllUrlCallback cdnAllUrlCallback3 = cdnAllUrlCallback;
                        if (cdnAllUrlCallback3 != null) {
                            cdnAllUrlCallback3.getCdnAllUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void getSyncPhotoUrl(final String str, final String str2, final boolean z, final CdnCallback cdnCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.2
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", Configure.transferUrl("MySpace"));
                requestParams.put("mode", Configure.transferUrl("download"));
                requestParams.put("key", Configure.transferUrl(str2));
                requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
                requestParams.put("id", Configure.transferUrl(str));
                if (z) {
                    requestParams.put("type", Configure.transferUrl("1"));
                }
                requestParams.put("_getFileToken", "1");
                String str3 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "syncPhoto url is " + str3);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnCallback cdnCallback2 = cdnCallback;
                            if (cdnCallback2 != null) {
                                cdnCallback2.getCdnUrlSuccess(MoHenApplication.moHenSelf.getCDNURLHeader() + "?" + requestParams2.toString());
                            }
                        } else {
                            CdnCallback cdnCallback3 = cdnCallback;
                            if (cdnCallback3 != null) {
                                cdnCallback3.getCdnUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnCallback cdnCallback4 = cdnCallback;
                        if (cdnCallback4 != null) {
                            cdnCallback4.getCdnUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void getPracticeOrNoteBackgroundUrl(final String str, final String str2, final CdnCallback cdnCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.3
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
                requestParams.put("mode", Configure.transferUrl("downloadExamPic"));
                requestParams.put("key", Configure.transferUrl(str2));
                requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
                requestParams.put("id", Configure.transferUrl(str));
                requestParams.put("_getFileToken", "1");
                String str3 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "getPracticeOrNote bitmap url is " + str3);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnCallback cdnCallback2 = cdnCallback;
                            if (cdnCallback2 != null) {
                                cdnCallback2.getCdnUrlSuccess(MoHenApplication.moHenSelf.getCDNURLHeader() + "?" + requestParams2.toString());
                            }
                        } else {
                            CdnCallback cdnCallback3 = cdnCallback;
                            if (cdnCallback3 != null) {
                                cdnCallback3.getCdnUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnCallback cdnCallback4 = cdnCallback;
                        if (cdnCallback4 != null) {
                            cdnCallback4.getCdnUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void getPracticeLocus(final String str, final String str2, final CdnCallback cdnCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.4
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
                requestParams.put("mode", Configure.transferUrl("downloadByFid"));
                requestParams.put("key", Configure.transferUrl(str2));
                requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
                requestParams.put("id", Configure.transferUrl(str));
                requestParams.put("_getFileToken", "1");
                String str3 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "getPracticeLocus bitmap url is " + str3);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnCallback cdnCallback2 = cdnCallback;
                            if (cdnCallback2 != null) {
                                cdnCallback2.getCdnUrlSuccess(MoHenApplication.moHenSelf.getCDNURLHeader() + "?" + requestParams2.toString());
                            }
                        } else {
                            CdnCallback cdnCallback3 = cdnCallback;
                            if (cdnCallback3 != null) {
                                cdnCallback3.getCdnUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnCallback cdnCallback4 = cdnCallback;
                        if (cdnCallback4 != null) {
                            cdnCallback4.getCdnUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void getCommonDownloadUrl(final String str, final String str2, final String str3, final String str4, final String str5, final CdnCallback cdnCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.5
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", str);
                requestParams.put("mode", str2);
                requestParams.put("id", str3);
                requestParams.put("key", str4);
                requestParams.put("devID", str5);
                requestParams.put("_getFileToken", "1");
                String str6 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "getCommonDownload url is " + str6);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str6).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnCallback cdnCallback2 = cdnCallback;
                            if (cdnCallback2 != null) {
                                cdnCallback2.getCdnUrlSuccess(MoHenApplication.moHenSelf.getCDNURLHeader() + "?" + requestParams2.toString());
                            }
                        } else {
                            CdnCallback cdnCallback3 = cdnCallback;
                            if (cdnCallback3 != null) {
                                cdnCallback3.getCdnUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnCallback cdnCallback4 = cdnCallback;
                        if (cdnCallback4 != null) {
                            cdnCallback4.getCdnUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void getDownloadStuUrl(final String str, final String str2, final String str3, final CdnCallback cdnCallback) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.CdnUtils.6
            @Override // java.lang.Runnable
            public void run() {
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", "Load");
                requestParams.put("mode", "downStu");
                requestParams.put("package", str);
                requestParams.put("vname", str2);
                requestParams.put("vcode", str3);
                requestParams.put("_getFileToken", "1");
                String str4 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "getDownloadStu url is " + str4);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM1);
                            String string2 = jSONObject.getJSONObject("data").getString(CFG.OTHER.DownLoadByToken.PARAM2);
                            Log.d("johnson", "resultCode is " + string);
                            Log.d("johnson", "fileToken is " + string2);
                            RequestParams requestParams2 = new RequestParams();
                            requestParams2.put("cmd", CFG.OTHER.myCmd);
                            requestParams2.put("mode", CFG.OTHER.DownLoadByToken.myMode);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM1, string);
                            requestParams2.put(CFG.OTHER.DownLoadByToken.PARAM2, string2);
                            CdnCallback cdnCallback2 = cdnCallback;
                            if (cdnCallback2 != null) {
                                cdnCallback2.getCdnUrlSuccess(requestParams2.toString());
                            }
                        } else {
                            CdnCallback cdnCallback3 = cdnCallback;
                            if (cdnCallback3 != null) {
                                cdnCallback3.getCdnUrlFail("获取cdn下载信息失败：" + jSONObject.getString("data"));
                            }
                        }
                    } else {
                        CdnCallback cdnCallback4 = cdnCallback;
                        if (cdnCallback4 != null) {
                            cdnCallback4.getCdnUrlFail("获取cdn下载信息失败：" + responseCode);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static boolean isInSchool(String str) {
        return str.split("/").length == 5;
    }

    public static boolean isUseOldDownload() {
        Log.d("johnson", "cdn url is " + MoHenApplication.moHenSelf.getCDNURLHeader());
        boolean z = true;
        if (MoHenApplication.moHenSelf.getCDNURLHeader() != null && !MoHenApplication.moHenSelf.getCDNURLHeader().equals("")) {
            Log.d("johnson", "baseUrl is " + ImportantUrl.getActualAddressPreURL());
            if (isInSchool(ImportantUrl.getActualAddressPreURL())) {
                z = false;
            }
        }
        Log.d("johnson", "useOldDownload is " + z);
        return z;
    }
}
