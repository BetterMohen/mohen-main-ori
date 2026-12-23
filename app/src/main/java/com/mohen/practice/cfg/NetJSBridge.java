package com.mohen.practice.cfg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.Base64;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.database.entity.NewPhoto;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.practice.MyApplication;
import com.mohen.practice.activity.M10PhotoActivity;
import com.mohen.practice.activity.OldNewPracticeActivity;
import com.mohen.practice.entity.CorrectEntity;
import com.mohen.practice.entity.RichFileParserBean;
import com.mohen.practice.entity.WebUnit;
import com.mohen.practice.rich.NewRichFile;
import com.mohen.practice.rich.RichFile;
import com.mohen.practice.utils.Base64Utils;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.DateUtil;
import com.mohen.practice.utils.DownloadUtils;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.JsonUtil;
import com.mohen.practice.utils.MyCaptureHelper;
import com.mohen.practice.utils.PracticePermissionManager;
import com.mohen.practice.utils.UploadUtils;
import com.mohen.practice.utils.UriUtils;
import com.tianshaokai.mathkeyboard.KeyboardFragment;
import com.tianshaokai.mathkeyboard.adapter.LineAnswer;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class NetJSBridge {
    public static final String COMMIT_CALLBACK_WORDS = "invokeToWeb_saveExam";
    public static final String HISTORY_BACK = "handleToWeb_historyBack";
    public static final String MARK_SUFFIX = ".mrk";
    public static final String PATH_METE = PracticeHelper.PRACTICE_METE;
    public static final int REQUEST_CAMERA = 1;
    public static final int REQUEST_CAMERA_SUITANG = 2;
    public static final int REQUEST_CROP = 101;
    public static final int REQUEST_FUXI_CROP = 102;
    public static final int REQUEST_FUXI_TAKE_PICTURE = 3;
    private Activity activity;
    private String json;
    private KeyboardFragment keyboardFragment;
    private String keyboardJson;
    private Context mContext;
    private WebView webview;

    public NetJSBridge(Activity activity, Context mContext, WebView webView) {
        this.activity = activity;
        this.mContext = mContext;
        this.webview = webView;
    }

    @JavascriptInterface
    public void callApplication(String json) throws Throwable {
        Log.d("johnson", "json is " + json);
        try {
            setJson(json);
            String string = NetPracticeHelper.getFirstInfoObject(json).getString("cmd");
            String string2 = NetPracticeHelper.getFirstInfoObject(json).getString("mode");
            JSONObject object = JSONObject.parseObject(json);
            if (string.equalsIgnoreCase("Log")) {
                if (string2.equalsIgnoreCase("log")) {
                    recordWebLog(json);
                    return;
                }
                return;
            }
            boolean z = true;
            if (string.equalsIgnoreCase("Tools")) {
                if (string2.equalsIgnoreCase("keyboard")) {
                    callKeyboardSubjective(json);
                    return;
                }
                if (string2.equalsIgnoreCase("objective")) {
                    callKeyboardObjective(json);
                    return;
                }
                if (string2.equalsIgnoreCase("closeWebview")) {
                    ((OldNewPracticeActivity) this.mContext).end();
                    return;
                }
                if (string2.equalsIgnoreCase("historyBack")) {
                    ((OldNewPracticeActivity) this.mContext).webBack();
                    return;
                }
                if (string2.equalsIgnoreCase("camera")) {
                    ((OldNewPracticeActivity) this.mContext).callTakePicture();
                    return;
                }
                if (string2.equalsIgnoreCase("drawingboard")) {
                    ((OldNewPracticeActivity) this.mContext).addDrawingBoard(json);
                    return;
                }
                if (string2.equalsIgnoreCase("toggleAnswerSheet")) {
                    ((OldNewPracticeActivity) this.mContext).setAnswerSheetInfo(json);
                    return;
                }
                if (string2.equalsIgnoreCase("openConfirmDialog")) {
                    ((OldNewPracticeActivity) this.mContext).showDialog(json);
                    return;
                }
                if (string2.equalsIgnoreCase("changePaintType")) {
                    changePaintType(json);
                    return;
                }
                if (string2.equalsIgnoreCase("changePaintSettingShow")) {
                    ((OldNewPracticeActivity) this.mContext).showPenSettings();
                    return;
                }
                if (string2.equalsIgnoreCase("clearPainting")) {
                    ((OldNewPracticeActivity) this.mContext).clearPaint(json);
                    return;
                }
                if (string2.equalsIgnoreCase("takePhoto")) {
                    callTakePicture();
                    return;
                }
                if (string2.equalsIgnoreCase("screenCapture")) {
                    ((OldNewPracticeActivity) this.mContext).showScreenCap(json);
                    return;
                }
                if (string2.equalsIgnoreCase("handwritten")) {
                    JSONObject jSONObject = object.getJSONObject("info");
                    if (jSONObject.containsKey("newType") && jSONObject.getInteger("newType").intValue() == 1) {
                        z = false;
                    }
                    if (z) {
                        callHandWrite(json);
                        return;
                    } else {
                        ((OldNewPracticeActivity) this.activity).showHandWriteReEdit(jSONObject.getString("md5"));
                        return;
                    }
                }
                if (string2.equalsIgnoreCase("reEditAnswer")) {
                    reEditAnswer(json);
                    return;
                } else {
                    if (string2.equalsIgnoreCase("isShowDraft")) {
                        ((OldNewPracticeActivity) this.activity).showOrHideDraft(object.getJSONObject("info").getBoolean("flag").booleanValue());
                        return;
                    }
                    return;
                }
            }
            if (string.equalsIgnoreCase("File")) {
                if (string2.equalsIgnoreCase("uploadFile")) {
                    uploadFile(json);
                    return;
                }
                if (string2.equalsIgnoreCase("callThumb")) {
                    callThrumb(json);
                    return;
                }
                if (string2.equalsIgnoreCase("loadFile")) {
                    loadFileBase64(json);
                    return;
                }
                if (string2.equalsIgnoreCase("createRichFile")) {
                    callCreateRichFile(json);
                    return;
                }
                if (string2.equalsIgnoreCase("getRichFileCfg")) {
                    callGetRichFile(json);
                    return;
                }
                if (string2.equalsIgnoreCase("delFile")) {
                    deleteFile(json);
                    return;
                }
                if (string2.equalsIgnoreCase("parseRichFile")) {
                    callParserRichFile(json);
                    return;
                }
                if (string2.equalsIgnoreCase("uploadMark")) {
                    saveMark(json);
                    return;
                } else if (string2.equalsIgnoreCase("loadMark")) {
                    loadMark(json);
                    return;
                } else {
                    if (string2.equalsIgnoreCase("savePicAnswer")) {
                        saveWebInkFile(json);
                        return;
                    }
                    return;
                }
            }
            if (string.equalsIgnoreCase("DB")) {
                if (string2.equalsIgnoreCase("Download")) {
                    downloadFile(json);
                    return;
                }
                return;
            }
            if (string.equalsIgnoreCase("test")) {
                if (string2.equalsIgnoreCase("trail")) {
                    callSuitangTrail(json);
                    return;
                } else {
                    if (string2.equalsIgnoreCase("photo")) {
                        callSuitangPhoto(json);
                        return;
                    }
                    return;
                }
            }
            if (string.equalsIgnoreCase("Global")) {
                if (string2.equalsIgnoreCase("TakePhoto")) {
                    String string3 = object.getString("id");
                    String string4 = object.getString("callbackName");
                    Activity activity = this.activity;
                    if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                        return;
                    }
                    ((OldNewPracticeActivity) activity).fuxiCallTakePicture(string3, string4);
                    return;
                }
                return;
            }
            if (string.equalsIgnoreCase("OpenFile") && string2.equalsIgnoreCase("openPDF")) {
                String string5 = object.getString("url");
                Log.d("johnson", "open new web page url is " + string5);
                final String str = string5.substring(string5.lastIndexOf("\\") + 1, string5.lastIndexOf(LatexConstant.DECIMAL_POINT)) + PracticeHelper.FORMAT_EXERISE_PDF;
                StringBuilder sb = new StringBuilder();
                String str2 = PATH_METE;
                File file = new File(sb.append(str2).append(str).toString());
                Log.d("johnson", "name is " + str);
                if (file.exists()) {
                    Log.d("johnson", "direct open");
                    ((OldNewPracticeActivity) this.activity).startOpenFile(str2 + str);
                } else {
                    Log.d("johnson", "download url is " + string5);
                    PRDownloader.download(string5, str2, str).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.practice.cfg.NetJSBridge.2
                        @Override // com.downloader.OnProgressListener
                        public void onProgress(Progress progress) {
                            Log.d("johnson", "NetJsBridge progress is " + progress.totalBytes + ", download " + progress.currentBytes);
                            ((OldNewPracticeActivity) NetJSBridge.this.activity).downloadPdfProgress((int) ((progress.currentBytes * 100) / progress.totalBytes));
                        }
                    }).start(new OnDownloadListener() { // from class: com.mohen.practice.cfg.NetJSBridge.1
                        @Override // com.downloader.OnDownloadListener
                        public void onDownloadComplete() {
                            Log.d("johnson", "download complete");
                            ((OldNewPracticeActivity) NetJSBridge.this.activity).downloadPdfSuccess();
                            ((OldNewPracticeActivity) NetJSBridge.this.activity).startOpenFile(NetJSBridge.PATH_METE + str);
                        }

                        @Override // com.downloader.OnDownloadListener
                        public void onError(Error error) {
                            Log.d("johnson", "download error");
                            ((OldNewPracticeActivity) NetJSBridge.this.activity).downloadPdfError(error.getServerErrorMessage());
                        }
                    });
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public String getBaseUrl() {
        return MyApplication.getBaseUrl();
    }

    @JavascriptInterface
    public String getImageFromWeb(String file) {
        Log.d("johnson", "enter getImageFromWeb");
        return Base64Utils.imageToBase64(file);
    }

    private void callSuitangTrail(String json) {
        ((OldNewPracticeActivity) this.mContext).receiveSuitangTrailData(json);
    }

    private void callSuitangPhoto(String json) {
        ((OldNewPracticeActivity) this.mContext).receiveSuitangPhotoData(json);
    }

    public void callTakePicture() {
        try {
            String string = JSONObject.parseObject(getJson()).getJSONObject("info").getString("md5");
            if (MyApplication.getDeviceStyle() == 43) {
                String str = PracticeHelper.PRACTICE_METE + string + "_temp";
                Intent intent = new Intent(this.mContext, (Class<?>) M10PhotoActivity.class);
                intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str);
                intent.putExtra("requestCode", 1);
                ((OldNewPracticeActivity) this.mContext).startActivityForResult(intent, 1);
            } else {
                Intent intent2 = new Intent();
                intent2.setAction("android.media.action.IMAGE_CAPTURE");
                intent2.addCategory("android.intent.category.DEFAULT");
                intent2.putExtra("output", UriUtils.getUri(this.mContext, intent2, new File(PracticeHelper.PRACTICE_METE + string + "_temp")));
                intent2.putExtra("return-data", false);
                ((OldNewPracticeActivity) this.mContext).startActivityForResult(intent2, 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (e.getMessage().contains("No Activity found")) {
                Toast.makeText(this.mContext, "相机异常，请联系工作人员", 0).show();
            }
        }
    }

    private void callHandWrite(String json) {
        try {
            JSONObject.parseObject(json).getJSONObject("info").getString("md5");
            ((OldNewPracticeActivity) this.activity).addViewToScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void reEditAnswer(String json) {
        try {
            JSONObject object = JSONObject.parseObject(json);
            int iIntValue = object.getJSONObject("info").getInteger("newType").intValue();
            String string = object.getJSONObject("info").getString("md5");
            if (iIntValue == 1) {
                ((OldNewPracticeActivity) this.activity).showHandWriteReEdit(string);
            } else if (iIntValue == 2) {
                ((OldNewPracticeActivity) this.activity).showKeyboardReEdit(string);
            } else if (iIntValue == 3) {
                ((OldNewPracticeActivity) this.activity).showPhotoReEdit(string);
            } else if (iIntValue == 4) {
                ((OldNewPracticeActivity) this.activity).showCropReEdit(string);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callThrumb(String json) throws Throwable {
        Bitmap scaleBitmap;
        Log.d("johnson", "callPictureThrumb");
        try {
            JSONObject object = JSONObject.parseObject(json);
            JSONObject jSONObject = object.getJSONObject("info");
            String string = object.getString("callback");
            String string2 = jSONObject.getString("md5");
            int iIntValue = jSONObject.getInteger(HtmlTags.WIDTH).intValue();
            int iIntValue2 = jSONObject.getInteger(HtmlTags.HEIGHT).intValue();
            int iIntValue3 = jSONObject.getInteger("SubType").intValue();
            StringBuilder sb = new StringBuilder();
            String str = PATH_METE;
            if (new File(sb.append(str).append(string2).toString()).exists()) {
                if (iIntValue3 == 4) {
                    scaleBitmap = BitmapUtil.getPictureThrumb(str + string2, iIntValue, iIntValue2);
                } else {
                    scaleBitmap = BitmapUtil.getScaleBitmap(str + string2, iIntValue, iIntValue2);
                }
                Base64Utils.bitmapToBase64(scaleBitmap);
            }
            WebUnit webUnit = new WebUnit(1, 0, object, null);
            Activity activity = this.activity;
            if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity).callJs(string, getWebJsonString(webUnit), str + string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveMark(String json) {
        try {
            JSONObject jSONObject = JSONObject.parseObject(json).getJSONObject("info");
            FileUtil.saveByteToFile(jSONObject.getString("markImg").getBytes(), PATH_METE + jSONObject.getString("md5") + MARK_SUFFIX);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMark(String json) {
        try {
            JSONObject object = JSONObject.parseObject(json);
            JSONObject jSONObject = object.getJSONObject("info");
            String string = object.getString("callback");
            File file = new File(PATH_METE + jSONObject.getString("md5") + MARK_SUFFIX);
            if (file.exists()) {
                String saveNumber = FileUtil.readSaveNumber(file.getPath());
                WebUnit webUnit = new WebUnit(1, 0, object, null);
                Activity activity = this.activity;
                if (activity != null && (activity instanceof OldNewPracticeActivity)) {
                    ((OldNewPracticeActivity) activity).callJs(string, getWebJsonString(webUnit), saveNumber);
                }
            } else {
                WebUnit webUnit2 = new WebUnit(1, 0, object, null);
                Activity activity2 = this.activity;
                if (activity2 != null && (activity2 instanceof OldNewPracticeActivity)) {
                    ((OldNewPracticeActivity) activity2).callJs(string, getWebJsonString(webUnit2), "");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveWebInkFile(String json) {
        try {
            JSONObject object = JSONObject.parseObject(json);
            JSONObject jSONObject = object.getJSONObject("info");
            object.getString("callback");
            FileUtil.saveByteToFile(jSONObject.getString("b64").getBytes(), PATH_METE + jSONObject.getString("md5"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadFileBase64(String json) throws Throwable {
        try {
            JSONObject object = JSONObject.parseObject(json);
            JSONObject jSONObject = object.getJSONObject("info");
            String string = object.getString("callback");
            String strImageToBase64 = Base64Utils.imageToBase64(PATH_METE + jSONObject.getString("md5"));
            WebUnit webUnit = new WebUnit(1, 0, object, null);
            Activity activity = this.activity;
            if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity).callJs(string, getWebJsonString(webUnit), strImageToBase64);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callGetRichFile(String json) {
        try {
            JSONObject object = JSONObject.parseObject(json);
            String string = object.getJSONObject("info").getString("md5");
            String string2 = object.getString("callback");
            String richFileCfg = new NewRichFile().getRichFileCfg(PATH_METE + string);
            Log.d("johnson", "callGetRichFile result is " + richFileCfg);
            WebUnit webUnit = new WebUnit(1, 0, object, richFileCfg);
            Activity activity = this.activity;
            if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity).callJs(string2, getWebJsonString(webUnit), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callParserRichFile(String json) {
        try {
            JSONObject object = JSONObject.parseObject(json);
            String string = object.getJSONObject("info").getString("md5");
            if (object.getJSONObject("info").getInteger("mode").intValue() == 0) {
                NewRichFile newRichFile = new NewRichFile();
                StringBuilder sb = new StringBuilder();
                String str = PATH_METE;
                newRichFile.decodeRichFile(sb.append(str).append(string).toString(), str);
                String string2 = object.getString("callback");
                WebUnit webUnit = new WebUnit(1, 0, object, "");
                Activity activity = this.activity;
                if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                    return;
                }
                ((OldNewPracticeActivity) activity).callJs(string2, getWebJsonString(webUnit), "");
                return;
            }
            JSONArray jSONArray = object.getJSONObject("info").getJSONArray("fileList");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.size(); i++) {
                arrayList.add(new RichFileParserBean(jSONArray.getJSONObject(i).getString("md5"), jSONArray.getJSONObject(i).getInteger("id").intValue(), jSONArray.getJSONObject(i).getInteger("index").intValue(), jSONArray.getJSONObject(i).getInteger("SID").intValue()));
            }
            NewRichFile newRichFile2 = new NewRichFile();
            StringBuilder sb2 = new StringBuilder();
            String str2 = PATH_METE;
            newRichFile2.decodeRichFile(sb2.append(str2).append(string).toString(), str2, arrayList);
            String string3 = object.getString("callback");
            WebUnit webUnit2 = new WebUnit(1, 0, object, "");
            Activity activity2 = this.activity;
            if (activity2 == null || !(activity2 instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity2).callJs(string3, getWebJsonString(webUnit2), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callCreateRichFile(String json) {
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        String str4;
        String strTransferJson;
        String str5 = "newType";
        try {
            JSONObject object = JSONObject.parseObject(json);
            JSONArray jSONArray = object.getJSONObject("info").getJSONArray("content");
            int size = jSONArray.size();
            int i = 0;
            while (true) {
                str = "name";
                if (i >= size) {
                    z = false;
                    break;
                } else {
                    if (jSONArray.getJSONObject(i).getString("name").equalsIgnoreCase("tiansCorrect")) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            String str6 = "file";
            String str7 = "cfg";
            String str8 = MyCaptureHelper.FILE_CROP_SUFFIX;
            if (z) {
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        strTransferJson = "";
                        break;
                    }
                    if (jSONArray.getJSONObject(i2).getString("name").equalsIgnoreCase("tiansCorrect")) {
                        JSONArray jSONArray2 = jSONArray.getJSONObject(i2).getJSONArray("cfg");
                        int size2 = jSONArray2.size();
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < size2) {
                            int iIntValue = jSONArray2.getJSONObject(i3).getInteger("id").intValue();
                            if (iIntValue != 0) {
                                int iIntValue2 = jSONArray2.getJSONObject(i3).getJSONArray("tiAreaList").getJSONObject(0).getInteger("score").intValue();
                                CorrectEntity correctEntity = new CorrectEntity();
                                correctEntity.setId(iIntValue);
                                correctEntity.setType(1);
                                correctEntity.setPath("");
                                correctEntity.setAnswer("");
                                correctEntity.setScore(iIntValue2);
                                arrayList.add(correctEntity);
                            }
                            i3++;
                            jSONArray2 = jSONArray2;
                        }
                        strTransferJson = JsonUtil.transferJson(arrayList);
                        break;
                    }
                    i2++;
                }
                RichFile richFile = new RichFile();
                richFile.addFile(0, strTransferJson, null);
                for (int i4 = 0; i4 < size; i4++) {
                    if (jSONArray.getJSONObject(i4).getString("name").equalsIgnoreCase("tiansCorrect_file")) {
                        File file = new File(PATH_METE + jSONArray.getJSONObject(i4).getString("file"));
                        if (file.exists()) {
                            richFile.addFile(1, "", file.getAbsolutePath());
                        }
                    }
                }
                richFile.outPut(PATH_METE + object.getJSONObject("info").getString("md5"));
                String string = object.getString("callback");
                WebUnit webUnit = new WebUnit(1, 0, object, null);
                Activity activity = this.activity;
                if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                    return;
                }
                ((OldNewPracticeActivity) activity).callJs(string, getWebJsonString(webUnit), "");
                return;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z2 = false;
                    break;
                } else {
                    if (jSONArray.getJSONObject(i5).getString("name").equalsIgnoreCase("tiansV3")) {
                        z2 = true;
                        break;
                    }
                    i5++;
                }
            }
            String str9 = "type";
            if (z2) {
                String string2 = object.getJSONObject("info").getString("md5");
                NewRichFile newRichFile = new NewRichFile();
                int i6 = 0;
                while (i6 < size) {
                    String string3 = jSONArray.getJSONObject(i6).getString(str);
                    int iIntValue3 = jSONArray.getJSONObject(i6).getInteger("type").intValue();
                    String string4 = jSONArray.getJSONObject(i6).getString(str7);
                    String str10 = str7;
                    String string5 = jSONArray.getJSONObject(i6).getString(str6);
                    if (iIntValue3 == 0 && string5 == null) {
                        newRichFile.addBuf(iIntValue3, string4, null, string3);
                    } else {
                        newRichFile.addFile(iIntValue3, string4, PATH_METE + string5, string3);
                    }
                    i6++;
                    str7 = str10;
                    str6 = str6;
                    str = str;
                }
                newRichFile.outPut(PATH_METE + string2);
                String string6 = object.getString("callback");
                WebUnit webUnit2 = new WebUnit(1, 0, object, null);
                Activity activity2 = this.activity;
                if (activity2 == null || !(activity2 instanceof OldNewPracticeActivity)) {
                    return;
                }
                ((OldNewPracticeActivity) activity2).callJs(string6, getWebJsonString(webUnit2), "");
                return;
            }
            String str11 = "name";
            String str12 = "file";
            String str13 = "cfg";
            String string7 = object.getJSONObject("info").getString("md5");
            NewRichFile newRichFile2 = new NewRichFile();
            int i7 = 0;
            while (i7 < size) {
                int iIntValue4 = jSONArray.getJSONObject(i7).getInteger(str9).intValue();
                String str14 = str11;
                String string8 = jSONArray.getJSONObject(i7).getString(str14);
                int i8 = size;
                String str15 = str13;
                String string9 = jSONArray.getJSONObject(i7).getString(str15);
                str13 = str15;
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                JSONArray jSONArray3 = jSONArray;
                String str16 = str12;
                String string10 = jSONObject.getString(str16);
                if (iIntValue4 == 0 && string10 == null) {
                    str12 = str16;
                    newRichFile2.addBuf(iIntValue4, string9, null, string8);
                    str2 = str5;
                    str3 = str9;
                } else {
                    str12 = str16;
                    JSONObject object2 = JSONObject.parseObject(string9);
                    if (object2.containsKey(str5)) {
                        int iIntValue5 = object2.getInteger(str5).intValue();
                        str2 = str5;
                        if (iIntValue5 == 1) {
                            StringBuilder sb = new StringBuilder();
                            str3 = str9;
                            String str17 = PATH_METE;
                            File file2 = new File(sb.append(str17).append(string10).toString());
                            if (file2.exists()) {
                                newRichFile2.addFile(iIntValue4, string9, file2.getPath(), string10);
                            } else {
                                newRichFile2.addFile(iIntValue4, string9, null, string10);
                            }
                            File file3 = new File(str17 + string10 + PracticeHelper.HANDWRITE_INK_FORMAT);
                            if (file3.exists()) {
                                newRichFile2.addFile(iIntValue4, string9, file3.getPath(), string10 + PracticeHelper.HANDWRITE_INK_FORMAT);
                            } else {
                                newRichFile2.addFile(iIntValue4, string9, null, string10 + PracticeHelper.HANDWRITE_INK_FORMAT);
                            }
                        } else {
                            str3 = str9;
                            if (iIntValue5 == 2) {
                                StringBuilder sb2 = new StringBuilder();
                                String str18 = PATH_METE;
                                File file4 = new File(sb2.append(str18).append(string10).toString());
                                if (file4.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file4.getPath(), string10);
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10);
                                }
                                File file5 = new File(str18 + string10 + ".key");
                                if (file5.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file5.getPath(), string10 + ".key");
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10 + ".key");
                                }
                            } else if (iIntValue5 == 3) {
                                File file6 = new File(PATH_METE + string10);
                                if (file6.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file6.getPath(), string10);
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10);
                                }
                            } else if (iIntValue5 == 4) {
                                StringBuilder sb3 = new StringBuilder();
                                String str19 = PATH_METE;
                                File file7 = new File(sb3.append(str19).append(string10).toString());
                                if (file7.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file7.getPath(), string10);
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10);
                                }
                                File file8 = new File(str19 + string10 + PracticeHelper.HANDWRITE_INK_FORMAT);
                                if (file8.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file8.getPath(), string10 + ".inK");
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10 + PracticeHelper.HANDWRITE_INK_FORMAT);
                                }
                                StringBuilder sbAppend = new StringBuilder().append(str19).append(string10);
                                str4 = str8;
                                File file9 = new File(sbAppend.append(str4).toString());
                                if (file9.exists()) {
                                    newRichFile2.addFile(iIntValue4, string9, file9.getPath(), string10 + str4);
                                } else {
                                    newRichFile2.addFile(iIntValue4, string9, null, string10 + str4);
                                }
                            }
                        }
                    } else {
                        str2 = str5;
                        str3 = str9;
                        str4 = str8;
                        String str20 = PATH_METE + string10;
                        if (new File(str20).exists()) {
                            newRichFile2.addFile(iIntValue4, string9, str20, string8);
                        } else {
                            newRichFile2.addFile(iIntValue4, string9, null, string8);
                        }
                    }
                    i7++;
                    str8 = str4;
                    size = i8;
                    jSONArray = jSONArray3;
                    str5 = str2;
                    str9 = str3;
                    str11 = str14;
                }
                str4 = str8;
                i7++;
                str8 = str4;
                size = i8;
                jSONArray = jSONArray3;
                str5 = str2;
                str9 = str3;
                str11 = str14;
            }
            newRichFile2.outPut(PATH_METE + string7);
            String string11 = object.getString("callback");
            WebUnit webUnit3 = new WebUnit(1, 0, object, null);
            FileUtil.saveByteToFile(getWebJsonString(webUnit3).getBytes(), "/sdcard/mohen/test.txt");
            Activity activity3 = this.activity;
            if (activity3 == null || !(activity3 instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity3).callJs(string11, getWebJsonString(webUnit3), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteFile(String json) {
        int i;
        try {
            JSONObject object = JSONObject.parseObject(json);
            String string = object.getJSONObject("info").getString("name");
            String string2 = object.getString("callback");
            File file = new File(PATH_METE + string);
            if (file.exists()) {
                file.delete();
                i = 1;
            } else {
                i = -1;
            }
            WebUnit webUnit = new WebUnit(i, 0, object, null);
            Activity activity = this.activity;
            if (activity == null || !(activity instanceof OldNewPracticeActivity)) {
                return;
            }
            ((OldNewPracticeActivity) activity).callJs(string2, getWebJsonString(webUnit), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callKeyboardSubjective(final String json) {
        try {
            this.webview.requestFocus(130);
            FragmentManager supportFragmentManager = ((AppCompatActivity) this.activity).getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("johnson");
            if (fragmentFindFragmentByTag != null) {
                supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commit();
            }
            final JSONObject object = JSONObject.parseObject(json);
            final String string = object.getJSONObject("info").getString("answer");
            final String string2 = object.getJSONObject("info").getString("md5");
            JSONArray jSONArray = object.getJSONObject("info").getJSONArray("lineAnswer");
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.size(); i++) {
                    arrayList.add(new LineAnswer(jSONArray.getJSONObject(i).getString(NewPhoto.PHOTO_THRUMB), jSONArray.getJSONObject(i).getString("locusPath"), jSONArray.getJSONObject(i).getBooleanValue("select"), Config.getRandomString()));
                }
            }
            KeyboardFragment keyboardFragment = new KeyboardFragment();
            this.keyboardFragment = keyboardFragment;
            keyboardFragment.showSubjectiveBoard(KeyboardFragment.KeyboardParams.KEYBOARD, string, arrayList, MyApplication.getUserId(), string2, MyApplication.isUseFingerWrite(), MyApplication.getDeviceStyle(), MyApplication.isIsOld(), false, 60);
            this.keyboardFragment.setKeyboardSubjectiveCallback(new KeyboardFragment.KeyboardSubjectiveCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.3
                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void setSubjectiveAnswer(int type, String s, String s1, List<LineAnswer> lineAnswers) {
                    try {
                        Log.d("johnson", "callKeyboard setSubjectiveAnswer type is " + type + ", lineAnswers is " + lineAnswers);
                        if (type == 6) {
                            if (s.equalsIgnoreCase(string)) {
                                return;
                            }
                            Bitmap bitmapBase64ToBitmap = Base64Utils.base64ToBitmap(s1);
                            BitmapUtil.saveBitmap("/sdcard/mohen/keycallback.png", bitmapBase64ToBitmap);
                            Log.d("johnson", "callback width = " + bitmapBase64ToBitmap.getWidth() + ",height = " + bitmapBase64ToBitmap.getHeight() + ",file size is " + new File(NetJSBridge.PATH_METE + string2).length());
                            String string3 = object.getString("callback");
                            object.getJSONObject("info").put("answer", (Object) s);
                            object.getJSONObject("info").put("SubType", (Object) Integer.valueOf(type));
                            object.getJSONObject("info").put("lineAnswer", (Object) JSONObject.toJSONString(new ArrayList()));
                            ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string3, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                            return;
                        }
                        if (type != 2) {
                            if (type == 3) {
                                Log.d("johnson", "audio answer type = " + type + ", path = " + NetJSBridge.PATH_METE + s);
                                String string4 = object.getString("callback");
                                object.getJSONObject("info").put("answer", (Object) Base64Utils.base64ToBitmap(NetJSBridge.PATH_METE + s));
                                object.getJSONObject("info").put("SubType", (Object) Integer.valueOf(type));
                                ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string4, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                                return;
                            }
                            return;
                        }
                        String string5 = object.getString("callback");
                        object.getJSONObject("info").put("SubType", (Object) Integer.valueOf(type));
                        if (lineAnswers != null && lineAnswers.size() != 0) {
                            object.getJSONObject("info").put("lineAnswer", (Object) JSONObject.toJSONString(lineAnswers));
                        }
                        Log.d("johnson", "object is " + object.toJSONString());
                        ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string5, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), Base64.encodeToString(s1.getBytes(), 0));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void takePhoto(String s) {
                    Log.d("johnson", "need take photo");
                    PracticePermissionManager.checkPhotoPermission(NetJSBridge.this.activity, new PracticePermissionManager.PermissionManagerCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.3.1
                        @Override // com.mohen.practice.utils.PracticePermissionManager.PermissionManagerCallback
                        public void goOnDirect() {
                            NetJSBridge.this.callTakePicture();
                        }
                    });
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void keyboardDismiss() {
                    Log.d("johnson", "practice keyboard dismiss");
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void startRecord() {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).startRecord(json);
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void stopRecord() {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).stopRecord(json);
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void playRecord() {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).startPlay(json);
                }

                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSubjectiveCallback
                public void resetRecord() {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).resetRecord(json);
                }
            });
            this.keyboardFragment.setKeyboardSwitchToSystemCallback(new KeyboardFragment.KeyboardSwitchToSystemCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.4
                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardSwitchToSystemCallback
                public void openSystemKeyboard() {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).showSystemInput("");
                }
            });
            supportFragmentManager.beginTransaction().add(this.keyboardFragment, "johnson").commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callKeyboardObjective(final String json) {
        try {
            FragmentManager supportFragmentManager = ((AppCompatActivity) this.activity).getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("johnson");
            if (fragmentFindFragmentByTag != null) {
                supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commit();
            }
            final JSONObject object = JSONObject.parseObject(json);
            String string = object.getJSONObject("info").getString("answer");
            KeyboardFragment keyboardFragment = new KeyboardFragment();
            this.keyboardFragment = keyboardFragment;
            keyboardFragment.showObjectiveBoard(string, MyApplication.isIsOld());
            this.keyboardFragment.setKeyboardObjectiveCallback(new KeyboardFragment.KeyboardObjectiveCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.5
                @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.KeyboardObjectiveCallback
                public void chooseObjective(String s) {
                    try {
                        Log.d("johnson", "chooseObjective~ answer is " + s);
                        String string2 = object.getString("callback");
                        object.getJSONObject("info").put("answer", (Object) s);
                        Log.d("johnson", "callback objective answer is " + s);
                        ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string2, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            supportFragmentManager.beginTransaction().add(this.keyboardFragment, "johnson").commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void changePaintType(String json) {
        try {
            ((OldNewPracticeActivity) this.mContext).setWriteProperties(JSONObject.parseObject(json).getJSONObject("info").getInteger("type").intValue());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void uploadFile(String json) {
        try {
            final JSONObject object = JSONObject.parseObject(json);
            final String string = object.getString("callback");
            String string2 = object.getJSONObject("info").getString("content");
            String string3 = object.getJSONObject("info").getString("md5");
            UploadUtils uploadUtils = new UploadUtils();
            StringBuilder sb = new StringBuilder();
            String str = PATH_METE;
            uploadUtils.uploadFile(string2, sb.append(str).append(string3).toString());
            Log.d("johnson", "upload file is " + str + string3);
            uploadUtils.setUploadCallback(new UploadUtils.UploadCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.6
                @Override // com.mohen.practice.utils.UploadUtils.UploadCallback
                public void uploadFail(String error) {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string, NetJSBridge.getWebJsonString(new WebUnit(-1, 0, object, error)), "");
                }

                @Override // com.mohen.practice.utils.UploadUtils.UploadCallback
                public void uploadSuccess(String result) {
                    JSONObject object2 = JSONObject.parseObject(result);
                    if (object2.getInteger("result").intValue() != 0) {
                        Toast.makeText(NetJSBridge.this.mContext, "后台接口返回提交失败：" + object2.getString("data"), 0).show();
                    } else {
                        ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                    }
                }

                @Override // com.mohen.practice.utils.UploadUtils.UploadCallback
                public void uploadProgress(int progress) {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string, NetJSBridge.getWebJsonString(new WebUnit(0, progress, object, null)), "");
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void downloadFile(String json) {
        try {
            final JSONObject object = JSONObject.parseObject(json);
            final int iIntValue = object.getJSONObject("info").getInteger("type").intValue();
            String string = object.getJSONObject("info").getString("md5");
            String string2 = object.getJSONObject("info").getString("file_md5");
            String string3 = object.getJSONObject("info").getString("path");
            final String string4 = object.getString("callback");
            DownloadUtils downloadUtils = new DownloadUtils();
            downloadUtils.setDownloadCallback(new DownloadUtils.DownloadCallback() { // from class: com.mohen.practice.cfg.NetJSBridge.7
                @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                public void downloadFail(String error) {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string4, NetJSBridge.getWebJsonString(new WebUnit(-1, 0, object, error)), "");
                }

                @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                public void downloadSuccess(String path) {
                    WebUnit webUnit = new WebUnit(1, 0, object, null);
                    int i = iIntValue;
                    if (i == 0) {
                        ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string4, NetJSBridge.getWebJsonString(webUnit), "");
                    } else if (i == 1) {
                        ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string4, NetJSBridge.getWebJsonString(webUnit), Base64Utils.imageToBase64(path));
                    }
                }

                @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                public void downloadProgress(int progress) {
                    ((OldNewPracticeActivity) NetJSBridge.this.activity).callJs(string4, NetJSBridge.getWebJsonString(new WebUnit(0, progress, object, null)), "");
                }
            });
            downloadUtils.download(string3, string, string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void recordWebLog(String json) throws Throwable {
        try {
            String string = JSONObject.parseObject(json).getJSONObject("info").getString("log");
            FileUtil.writeLogToFile("/sdcard/mohen/weblog.txt", DateUtil.getCurrentDetailTime() + StringUtils.LF);
            FileUtil.writeLogToFile("/sdcard/mohen/weblog.txt", string + StringUtils.LF);
            Log.d("johnson", "log is " + string);
            String str = string.split(LatexConstant.Colon)[1];
            Log.d("johnson", "version is " + str);
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < str.length()) {
                int i2 = i + 1;
                if (str.substring(i, i2).matches("[0-9]")) {
                    sb.append(str.substring(i, i2));
                }
                i = i2;
            }
            Log.d("johnson", "version is " + sb.toString());
            if (Integer.parseInt(sb.toString()) >= 325) {
                Log.d("johnson", "web correct version");
            } else {
                ((OldNewPracticeActivity) this.activity).exitForWrongVersion();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissKeyboard(boolean clearTempLocus) {
        KeyboardFragment keyboardFragment = this.keyboardFragment;
        if (keyboardFragment != null) {
            if (clearTempLocus) {
                keyboardFragment.clearLocusTempAnswer();
            }
            this.keyboardFragment.dismiss();
        }
    }

    public String getJson() {
        return this.json;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public static String getWebJsonString(WebUnit unit) {
        try {
            return Base64.encodeToString(JSONObject.toJSONString(unit).getBytes(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
