package com.mohen.edu.main.core;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.DynamicLauncherActivity;
import com.mohen.edu.main.ViewPagerLauncherActivity;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.FileUtil;
import java.io.File;
import java.io.IOException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class MainViewPagerJsBridge {
    public static final int LIMIT_TIME = 2000;
    private Activity activity;
    private Context mContext;
    private long sendTime = 0;

    public MainViewPagerJsBridge(Context context, Activity activity) {
        this.mContext = context;
        this.activity = activity;
    }

    @JavascriptInterface
    public void callApplication(String str) {
        Activity activity;
        JSONObject object = JSONObject.parseObject(str);
        String string = object.getString("cmd");
        String string2 = object.getString("mode");
        if (string.equals("Group")) {
            if (string2.equals("Select")) {
                String string3 = object.getString("id");
                if (Configure.nowLauncherType == 2) {
                    Activity activity2 = this.activity;
                    if (activity2 == null || !(activity2 instanceof ViewPagerLauncherActivity)) {
                        return;
                    }
                    ((ViewPagerLauncherActivity) activity2).callOpenClassGroup(string3);
                    return;
                }
                if (Configure.nowLauncherType == 3 && (activity = this.activity) != null && (activity instanceof DynamicLauncherActivity)) {
                    ((DynamicLauncherActivity) activity).callOpenClassGroup(string3);
                    return;
                }
                return;
            }
            if (string2.equals("OpenFile")) {
                JSONObject object2 = JSONObject.parseObject(object.getString("txt"));
                LauncherNetUtils.downloadFile(object2.getString("fid"), object2.getString("MD5"), object2.getString("ext"), object2.getString("filename"), ((BaseActivity) this.mContext).getMyInfo().getUserKey(), new LauncherNetUtils.DownloadCallback() { // from class: com.mohen.edu.main.core.MainViewPagerJsBridge.1
                    @Override // com.mohen.edu.main.core.LauncherNetUtils.DownloadCallback
                    public void download(boolean z, String str2, String str3) {
                        if (z) {
                            LauncherNetUtils.openFile(MainViewPagerJsBridge.this.mContext, str2);
                        } else if (MainViewPagerJsBridge.this.activity instanceof ClassGroupActivity) {
                            ((ClassGroupActivity) MainViewPagerJsBridge.this.activity).showMessage("下载文件出现错误:" + str3);
                        }
                    }

                    @Override // com.mohen.edu.main.core.LauncherNetUtils.DownloadCallback
                    public void downloadStage(int i) {
                        Log.d("johnson", "downloadStage progress " + i);
                        if (MainViewPagerJsBridge.this.activity instanceof ClassGroupActivity) {
                            ((ClassGroupActivity) MainViewPagerJsBridge.this.activity).callJs("setDownloadPercentage", i + "", "");
                        }
                    }
                });
                return;
            }
            if (string2.equalsIgnoreCase("OpenTest")) {
                JSONObject object3 = JSONObject.parseObject(object.getString("txt"));
                int iIntValue = object3.getInteger("flag").intValue();
                if (iIntValue == 0) {
                    PracticeTool.startSingleSuitang(this.mContext, ((BaseActivity) this.mContext).getMyInfo(), object3.getString("oid"));
                    return;
                } else {
                    if (iIntValue == 1) {
                        PracticeTool.startSingleSuitang(this.mContext, ((BaseActivity) this.mContext).getMyInfo(), object3.getString("oid"));
                        return;
                    }
                    return;
                }
            }
            if (string2.equalsIgnoreCase("SendMsg")) {
                try {
                    if (System.currentTimeMillis() - this.sendTime > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                        String string4 = object.getJSONObject("info").getString("gid");
                        Activity activity3 = this.activity;
                        if (activity3 instanceof ClassGroupActivity) {
                            ((ClassGroupActivity) activity3).callSendTeacherCommand(string4);
                        }
                        this.sendTime = System.currentTimeMillis();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    this.sendTime = 0L;
                    return;
                }
            }
            if (string2.equalsIgnoreCase("TakePhoto")) {
                Activity activity4 = this.activity;
                if (activity4 instanceof ClassGroupActivity) {
                    ((ClassGroupActivity) activity4).callTakePicture(object.getJSONObject("info").toString());
                    return;
                }
                return;
            }
            return;
        }
        if (string.equalsIgnoreCase("Window")) {
            if (string2.equalsIgnoreCase("Mounted")) {
                Activity activity5 = this.activity;
                if (activity5 instanceof ClassGroupActivity) {
                    ((ClassGroupActivity) activity5).webPageHasLoaded();
                    return;
                }
                return;
            }
            if (string2.equalsIgnoreCase("Error")) {
                if (Configure.nowLauncherType == 2) {
                    Activity activity6 = this.activity;
                    if (activity6 instanceof ViewPagerLauncherActivity) {
                        ((ViewPagerLauncherActivity) activity6).openClassGroupError();
                        return;
                    }
                    return;
                }
                if (Configure.nowLauncherType == 3) {
                    Activity activity7 = this.activity;
                    if (activity7 instanceof DynamicLauncherActivity) {
                        ((DynamicLauncherActivity) activity7).openClassGroupError();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (string.equalsIgnoreCase("File")) {
            if (string2.equalsIgnoreCase("WriteFile")) {
                saveMessageInfo(object.getString("fid"), object.getString("id"), object.getString("data"), object.getString("callbackName"), this.activity);
                return;
            }
            if (string2.equalsIgnoreCase("ReadFile")) {
                readMessageInfo(object.getString("fid"), object.getString("id"), object.getString("callbackName"), this.activity);
                return;
            }
            if (string2.equalsIgnoreCase("DeleteFolder")) {
                deleteMessageFile(object.getString("fid"), object.getString("callbackName"), this.activity);
                return;
            }
            if (string2.equalsIgnoreCase("uploadPicAndDoAI")) {
                String string5 = object.getString("callbackName");
                Activity activity8 = this.activity;
                if (activity8 == null || !(activity8 instanceof ClassGroupActivity)) {
                    return;
                }
                ((ClassGroupActivity) this.activity).openCameraOrChoosePicture(string5, object.getJSONObject("info").getString("cmd"), object.getJSONObject("info").getString("mode"), object.getJSONObject("info").getString("id"), object.getJSONObject("info").toString(), object.getJSONObject("info").containsKey("type") ? object.getJSONObject("info").getString("type") : "takePhoto");
            }
        }
    }

    private void saveMessageInfo(String str, String str2, String str3, String str4, Activity activity) {
        JSONObject jSONObject = new JSONObject();
        try {
            File file = new File(Configure.NET_MESSAGE_PATH + str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file.getPath() + "/" + str2);
            if (file2.exists()) {
                file2.delete();
            }
            file2.createNewFile();
            FileUtil.writeLogToFile(file2.getPath(), str3);
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str4, Base64Utils.stringToBase64(jSONObject.toString()), "");
            } else if (activity instanceof ClassGroupActivity) {
                ((ClassGroupActivity) activity).callJs(str4, Base64Utils.stringToBase64(jSONObject.toString()), "");
            }
        } catch (IOException e) {
            e.printStackTrace();
            jSONObject.put("result", (Object) (-1));
            jSONObject.put("reason", (Object) ("出现异常：" + e.getMessage()));
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str4, Base64Utils.stringToBase64(jSONObject.toString()), "");
            } else if (activity instanceof ClassGroupActivity) {
                ((ClassGroupActivity) activity).callJs(str4, Base64Utils.stringToBase64(jSONObject.toString()), "");
            }
        }
    }

    private void readMessageInfo(String str, String str2, String str3, Activity activity) {
        JSONObject jSONObject = new JSONObject();
        File file = new File(Configure.NET_MESSAGE_PATH + str + "/" + str2);
        if (!file.exists()) {
            jSONObject.put("result", (Object) (-1));
            jSONObject.put("reason", (Object) "file not exist");
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
                return;
            } else {
                if (activity instanceof ClassGroupActivity) {
                    ((ClassGroupActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
                    return;
                }
                return;
            }
        }
        String saveNumber = FileUtil.readSaveNumber(file.getPath());
        try {
            JSONArray.parseArray(saveNumber);
            jSONObject.put("result", (Object) 0);
            jSONObject.put("data", (Object) saveNumber);
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
            } else if (activity instanceof ClassGroupActivity) {
                ((ClassGroupActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            file.delete();
            jSONObject.put("result", (Object) (-1));
            jSONObject.put("data", (Object) "file not exist");
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
            } else if (activity instanceof ClassGroupActivity) {
                ((ClassGroupActivity) activity).callJs(str3, Base64Utils.stringToBase64(jSONObject.toString()), "");
            }
        }
    }

    private void deleteMessageFile(String str, String str2, Activity activity) {
        JSONObject jSONObject = new JSONObject();
        File file = new File(Configure.NET_MESSAGE_PATH + str);
        if (!file.exists()) {
            jSONObject.put("result", (Object) (-1));
            jSONObject.put("reason", (Object) (str + "对应的目录不存在"));
            if (activity instanceof DynamicLauncherActivity) {
                ((DynamicLauncherActivity) activity).callJs(str2, Base64Utils.stringToBase64(jSONObject.toString()), "");
                return;
            } else {
                if (activity instanceof ClassGroupActivity) {
                    ((ClassGroupActivity) activity).callJs(str2, Base64Utils.stringToBase64(jSONObject.toString()), "");
                    return;
                }
                return;
            }
        }
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
        file.delete();
        jSONObject.put("result", (Object) 0);
        if (activity instanceof DynamicLauncherActivity) {
            ((DynamicLauncherActivity) activity).callJs(str2, Base64Utils.stringToBase64(jSONObject.toString()), "");
        } else if (activity instanceof ClassGroupActivity) {
            ((ClassGroupActivity) activity).callJs(str2, Base64Utils.stringToBase64(jSONObject.toString()), "");
        }
    }
}
