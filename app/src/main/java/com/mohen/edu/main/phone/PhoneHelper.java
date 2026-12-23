package com.mohen.edu.main.phone;

import android.content.Context;
import android.util.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.UserPhoneInfo;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.MD5Utils;

/* JADX INFO: loaded from: classes.dex */
public class PhoneHelper {
    private PhoneUtilCallback mCallback;
    private Context mContext;
    private DbManager mManager;

    public interface PhoneUtilCallback {
        void clearPhoneIccidInfo(boolean z, String str);

        void getIMEIAccountResult(boolean z, String str);

        void getMyPhoneICCID(boolean z, String str);

        void hasSetIMEI(boolean z, String str);

        void setIMEIResult(boolean z, String str);

        void updatePhoneInfoFail(String str);

        void updatePhoneInfoSuccess();
    }

    public void setPhoneUtilCallback(PhoneUtilCallback phoneUtilCallback) {
        this.mCallback = phoneUtilCallback;
    }

    public PhoneHelper(Context context) {
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    public void checkHasSetImei(String str) {
        Log.d("johnson", "checkHasSetImei");
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getPhoneDataParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                try {
                    JSONObject object = JSONObject.parseObject(str2);
                    if (object.getInteger("result").intValue() == 0) {
                        String string = object.getJSONObject("data").getString("IMEI");
                        if (string == null || string.equalsIgnoreCase("") || string.equalsIgnoreCase("null")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.hasSetIMEI(false, "");
                            }
                        } else if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.hasSetIMEI(true, "");
                        }
                    } else {
                        String string2 = object.getString("data");
                        if (!string2.contains("帐号验证错误")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.hasSetIMEI(false, object.getString("data"));
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast(string2);
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Log.d("johnson", "check set imei fail, error is " + str2);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.hasSetIMEI(false, "获取IMEI失败：" + str2);
                }
            }
        });
    }

    public void getBindICCID(String str) {
        Log.d("johnson", "getBindICCID");
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getPhoneDataParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.2
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                Log.d("johnson", "get bind iccid success, content is " + str2);
                try {
                    JSONObject object = JSONObject.parseObject(str2);
                    if (object.getInteger("result").intValue() == 0) {
                        String string = object.getJSONObject("data").getString("IMEI");
                        if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.getMyPhoneICCID(true, string);
                        }
                    } else {
                        String string2 = object.getString("data");
                        if (!string2.contains("帐号验证错误")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.getMyPhoneICCID(true, object.getString("data"));
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast(string2);
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Log.d("johnson", "get bind iccid fail, error is " + str2);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.getMyPhoneICCID(false, "获取IMEI失败：" + str2);
                }
            }
        });
    }

    public void updatePhoneInfos(String str, final String str2) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getPhoneDataParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.3
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str3, String str4) {
                Log.d("johnson", "get phone info success, content is " + str3);
                try {
                    JSONObject object = JSONObject.parseObject(str3);
                    if (object.getInteger("result").intValue() == 0) {
                        object.getJSONObject("data").getString("IMEI");
                        PhoneHelper phoneHelper = PhoneHelper.this;
                        phoneHelper.clearPhoneInfos(phoneHelper.mContext);
                        String string = object.getJSONObject("data").getString(CFG.Third.num);
                        String string2 = object.getJSONObject("data").getString("phone");
                        JSONArray jSONArray = object.getJSONObject("data").getJSONArray("contacters");
                        Log.d("johnson", "num is " + string + ", phone is " + string2);
                        for (int i = 0; i < jSONArray.size(); i++) {
                            String string3 = jSONArray.getJSONObject(i).getString("name");
                            String string4 = jSONArray.getJSONObject(i).getString("phone");
                            Log.d("johnson", "call is " + string3 + ", phoneNumber is " + string4);
                            int iIntValue = jSONArray.getJSONObject(i).containsKey("type") ? jSONArray.getJSONObject(i).getInteger("type").intValue() : 1;
                            UserPhoneInfo userPhoneInfo = new UserPhoneInfo();
                            userPhoneInfo.setDomainId(str2);
                            userPhoneInfo.setAccount(string);
                            userPhoneInfo.setUserNumber(string2);
                            userPhoneInfo.setWhiteType(iIntValue);
                            userPhoneInfo.setWhiteCall(string3);
                            userPhoneInfo.setWhiteNumber(string4);
                            userPhoneInfo.setBack1("");
                            userPhoneInfo.setBack2("");
                            PhoneHelper phoneHelper2 = PhoneHelper.this;
                            phoneHelper2.addPhoneInfos(phoneHelper2.mContext, userPhoneInfo);
                        }
                        if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.updatePhoneInfoSuccess();
                            return;
                        }
                        return;
                    }
                    String string5 = object.getString("data");
                    if (string5.contains("帐号验证错误")) {
                        MoHenApplication.moHenSelf.showToast(string5);
                        MoHenApplication.moHenSelf.executeLogout();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str3, String str4) {
                Log.d("johnson", "get phone info fail, error is " + str3);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.updatePhoneInfoFail("获取白名单列表失败：" + str3);
                }
            }
        });
    }

    private RequestParams getPhoneDataParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", CFG.SCHOOL.getContacters.myMode);
        requestParams.put("key", str);
        return requestParams;
    }

    public void setSIMCardIMEIToAccount(String str, String str2) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getIMEIParams(str, str2), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.4
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str3, String str4) {
                Log.d("johnson", "set imei success, content is " + str3);
                try {
                    JSONObject object = JSONObject.parseObject(str3);
                    if (object.getInteger("result").intValue() == 0) {
                        if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.setIMEIResult(true, "");
                        }
                    } else {
                        String string = object.getString("data");
                        if (!string.contains("帐号验证错误")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.setIMEIResult(false, object.getString("data"));
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast(string);
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str3, String str4) {
                Log.d("johnson", "set imei fail, error is " + str3);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.setIMEIResult(false, "绑定SIM卡信息到用户失败：" + str3);
                }
            }
        });
    }

    private RequestParams getIMEIParams(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "SetIMEI");
        requestParams.put("key", str);
        requestParams.put("number", str2);
        return requestParams;
    }

    public void checkAccountByICCID(String str, String str2) {
        Log.d("johnson", "checkAccountByICCID");
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getCheckIEMIParmas(str, str2), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.5
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str3, String str4) {
                Log.d("johnson", "set imei success, content is " + str3);
                try {
                    JSONObject object = JSONObject.parseObject(str3);
                    if (object.getInteger("result").intValue() == 0) {
                        if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.getIMEIAccountResult(true, object.getString("data"));
                        }
                    } else {
                        String string = object.getString("data");
                        if (!string.contains("帐号验证错误")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.getIMEIAccountResult(false, object.getString("data"));
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast(string);
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str3, String str4) {
                Log.d("johnson", "set imei fail, error is " + str3);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.getIMEIAccountResult(false, "查找SIM卡对应的用户失败：" + str3);
                }
            }
        });
    }

    private RequestParams getCheckIEMIParmas(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "CheckIMEI");
        requestParams.put("key", str);
        requestParams.put("number", str2);
        return requestParams;
    }

    public void clearPhoneICCID(String str) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getClearPhoneIccidParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.phone.PhoneHelper.6
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                Log.d("johnson", "clear iccid success, content is " + str2);
                try {
                    JSONObject object = JSONObject.parseObject(str2);
                    if (object.getInteger("result").intValue() == 0) {
                        if (PhoneHelper.this.mCallback != null) {
                            PhoneHelper.this.mCallback.clearPhoneIccidInfo(true, object.getString("data"));
                        }
                    } else {
                        String string = object.getString("data");
                        if (!string.contains("帐号验证错误")) {
                            if (PhoneHelper.this.mCallback != null) {
                                PhoneHelper.this.mCallback.clearPhoneIccidInfo(false, object.getString("data"));
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast(string);
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Log.d("johnson", "clear iccid fail, error is " + str2);
                if (PhoneHelper.this.mCallback != null) {
                    PhoneHelper.this.mCallback.clearPhoneIccidInfo(false, "清除学生已绑定的该SIM卡信息失败：" + str2);
                }
            }
        });
    }

    private RequestParams getClearPhoneIccidParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "UnSetIMEI");
        requestParams.put("vcode", new MD5Utils().getStrMD5(str + "mohen").toUpperCase());
        requestParams.put("number", str);
        return requestParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPhoneInfos(Context context, UserPhoneInfo userPhoneInfo) {
        this.mManager.insertUserPhoneInfo(context, userPhoneInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPhoneInfos(Context context) {
        this.mManager.deleteAllPhoneInfos(context);
    }
}
