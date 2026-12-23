package com.mohen.edu.main.util;

import android.content.Context;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RootUtil {
    public static RootUtil mInstance;
    private Context mContext;
    private DbManager mManager;

    public static RootUtil getInstance(Context context) {
        RootUtil rootUtil = mInstance;
        return rootUtil == null ? new RootUtil(context) : rootUtil;
    }

    public RootUtil(Context context) {
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    public void getRootInfo() {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.RootUtil.1
            @Override // java.lang.Runnable
            public void run() {
                if (MoHenApplication.moHenSelf.getMyInfo() == null) {
                    return;
                }
                RequestParams requestParams = new RequestParams();
                requestParams.put("cmd", "School");
                requestParams.put("mode", "getRoot");
                String str = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
                Log.d("johnson", "getRoot url is " + str);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 200) {
                        JSONObject jSONObject = new JSONObject(new String(ByteUtil.getBytesByInputStream(httpURLConnection.getInputStream())));
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getJSONObject("data").getJSONObject("info").getString("cdn");
                            if (string == null || string.trim().equals("")) {
                                MoHenApplication.moHenSelf.setCDNURLHeader("");
                                if (RootUtil.this.mManager != null) {
                                    RootUtil.this.mManager.updateUserCdnUrlInfo(RootUtil.this.mContext, MoHenApplication.moHenSelf.getMyInfo().getUserKey(), "");
                                }
                            } else {
                                String str2 = "http://" + string + "/home/mpcmd.ashx";
                                Log.d("johnson", "will save cdn url header is " + str2);
                                MoHenApplication.moHenSelf.setCDNURLHeader(str2);
                                if (RootUtil.this.mManager != null) {
                                    RootUtil.this.mManager.updateUserCdnUrlInfo(RootUtil.this.mContext, MoHenApplication.moHenSelf.getMyInfo().getUserKey(), str2);
                                }
                            }
                        }
                    } else {
                        Log.d("johnson", "HttpConnection访问失败：" + httpURLConnection.getErrorStream());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
