package com.mohen.practice.cfg;

import android.os.Environment;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.practice.entity.PaperCorrectQuestionUnit;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.entity.PracticeLimitTimeEntity;
import com.mohen.practice.utils.MD5Utils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sun.misc.BASE64Decoder;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeHelper {
    public static final int ACHIEVE_BY_LOCUS = 0;
    public static final int ACHIEVE_BY_PHOTO = 1;
    public static final String ANSBUF_FORMAT = ".a";
    public static final String BACKGROUND_FORMAT = ".b";
    public static final String BATCH_METE;
    public static final String BUG_REPORT;
    public static final String FORMAT_ANSWER_INPUT = ".png";
    public static final String FORMAT_ANSWER_LOCUS = ".lou";
    public static final String FORMAT_ANSWER_PHOTO = ".pho";
    public static final String FORMAT_AUDIO_ANSWER = ".mp3";
    public static final String FORMAT_CAPTURE_ANSWER_PICTURE = ".cap.pic";
    public static final String FORMAT_EXERISE_PDF = ".pdf";
    public static final String FORMAT_EXPAND_LOUCS = ".x.lou";
    public static final String FORMAT_EXPAND_PHOTO = ".p.lou";
    public static final String FORMAT_PICTURE_CORRECT = ".pic.cor";
    public static final String FORMAT_PRACTICE_ATTACH = ".att";
    public static final String FORMAT_PRACTICE_BITMAP = ".src";
    public static final String FORMAT_PRACTICE_SINGLE_LOCUS = ".sin.lou";
    public static final String FORMAT_PRACTICE_TOTAL_LOCUS = ".tal.lou";
    public static final String FORMAT_PREPARE_ANSWER_FILE = ".pre";
    public static final String FORMAT_QCODER_AFTER_TRANSFER = ".pic.tra";
    public static final String FORMAT_QCODER_PICTURE_INIT = ".pic.in";
    public static final String FORMAT_QCODER_TAKE_PICTURE = ".pic";
    public static final String FORMAT_TOTAL_SUBMIT_ANSWER = ".tol.ans";
    public static final String HANDWRITE_INK_FORMAT = ".ink";
    public static final int INPUT_CROP = 4;
    public static final int INPUT_KEYBOARD = 2;
    public static final int INPUT_PHOTO = 3;
    public static final int INPUT_WRITE = 1;
    public static final String MOHEN;
    public static final String PAGE_FORMAT = ".p";
    public static final String PART_FORMAT = ".par";
    public static final String PRACTICE_METE;
    public static final String SHEET_METE;
    public static final int STATUS_CORRECTED = 2;
    public static final int STATUS_SUBMITED = 1;
    public static final int STATUS_UNWRITE = 0;
    public static final String SUBMIT_COST_SIGN = "ticost";
    public static final String SUBMIT_LOCUS_KEY = "MHRTFEXAM_ANS";
    public static final String SUBMIT_LOCUS_SIGN = "tians";
    public static final String SUBMIT_PHOTO_KEY = "MHRTFEXAMPRT_ANS";
    public static final String SUBMIT_PHOTO_SIGN = "tiphoto";
    public static final String SUBMIT_TYPE_SIGN = "filetype";
    public static final String TEMP_PHOTO_METE;
    public static final int TYPE_AUDIO = 3;
    public static final int TYPE_BLANK = 3;
    public static final int TYPE_INPUT_MATH = 6;
    public static final int TYPE_LOCUS = 1;
    public static final int TYPE_LOCUS_EXPAND = 2;
    public static final int TYPE_OBJECTIVE = 1;
    public static final int TYPE_PIC = 4;
    public static final int TYPE_STRING = 0;
    public static final int TYPE_SUBJECTIVE = 2;
    public static final int TYPE_UNDEFINE = -1;
    private static long practiceStartTime;
    private static long rectStartTime;

    static {
        String str = Environment.getExternalStorageDirectory() + "/mohen/";
        MOHEN = str;
        BUG_REPORT = str + "bug_report.txt";
        String str2 = Environment.getExternalStorageDirectory() + "/mohen/practice/";
        PRACTICE_METE = str2;
        BATCH_METE = str2 + "batch/";
        String str3 = str + "sheet/";
        SHEET_METE = str3;
        String str4 = str + "photo/temp/";
        TEMP_PHOTO_METE = str4;
        practiceStartTime = 0L;
        rectStartTime = 0L;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str3);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(str4);
        if (file3.exists()) {
            return;
        }
        file3.mkdirs();
    }

    public static void practiceStart() {
        practiceStartTime = System.currentTimeMillis();
        rectStartTime = System.currentTimeMillis();
    }

    public static int rectSpendTime() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - rectStartTime);
        rectStartTime = System.currentTimeMillis();
        return iCurrentTimeMillis;
    }

    public static int practiceSpendTime() {
        return (int) (System.currentTimeMillis() - practiceStartTime);
    }

    public static String getSheetPagesBitmapPath(String md5, int pageId) {
        return SHEET_METE + md5 + "_" + pageId + PAGE_FORMAT;
    }

    public static String getSheetPartBitmapPath(String md5, int order) {
        return SHEET_METE + md5 + "_" + order + PART_FORMAT;
    }

    public static String getSheetRectBackgroundPath(String md5, int pageId, int order) {
        return SHEET_METE + md5 + "_" + pageId + "_" + order + BACKGROUND_FORMAT;
    }

    public static String getPracticeId(String info) {
        try {
            return new JSONObject(info).getString("_id");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getExeriseFid(String info) {
        try {
            return new JSONObject(info).getJSONObject("examInfo").getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getExeriseMD5(String info) {
        try {
            return new JSONObject(info).getJSONObject("examInfo").getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getExerisePDFName(String info) {
        return getPracticeId(info) + FORMAT_EXERISE_PDF;
    }

    public static String getPrepareAnswerFilePath(int id, int position, int sid, String info) {
        return MD5Utils.stringToMD5(getPracticeId(info) + "_" + id + "_" + position + "_" + sid) + FORMAT_PREPARE_ANSWER_FILE;
    }

    public static String getAnswerPictureCorrectPath(String uid, int id, int position, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + position + "_" + sid) + FORMAT_PICTURE_CORRECT;
    }

    public static boolean isSubmitPractice(String practiceInfo) {
        try {
            return new JSONObject(practiceInfo).getJSONObject(ServerConfigInfo.CONFIG_DESC) != null;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static int getPracticeStatus(String practiceInfo) {
        if (isSubmitPractice(practiceInfo)) {
            return isExistCorrect(practiceInfo) ? 2 : 1;
        }
        return 0;
    }

    public static String getSubmitAnswerFileId(String practiceInfo) {
        try {
            return new JSONObject(practiceInfo).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getSubmitAnswerFileMD5(String practiceInfo) {
        try {
            return new JSONObject(practiceInfo).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean isExistPrintInfo(String practiceInfo) {
        try {
            String string = new JSONObject(practiceInfo).getJSONObject("examInfo").getString("printInfo");
            return (string.equals("null") || string.equals("")) ? false : true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String getPracticeTotalLocusPath(String uid, String info) {
        return MD5Utils.stringToMD5(uid + "_" + getPracticeId(info)) + FORMAT_PRACTICE_TOTAL_LOCUS;
    }

    public static String getPracticeTotalLocusWholePath(String uid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info)) + FORMAT_PRACTICE_TOTAL_LOCUS;
    }

    public static String getCaptureAnswerPicturePath(String uid, int order, String practiceId) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + practiceId + "_" + order) + FORMAT_CAPTURE_ANSWER_PICTURE;
    }

    public static String getAnswerLocusPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + FORMAT_ANSWER_LOCUS;
    }

    public static String getAnswerPhotoPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + ".pho";
    }

    public static String getAnswerAudioPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + ".mp3";
    }

    public static String getAnswerExpandLocusPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + FORMAT_EXPAND_LOUCS;
    }

    public static String getAnswerExpandLocusThrumb(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + FORMAT_EXPAND_PHOTO;
    }

    public static String getLocusThrumbPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + ".pho";
    }

    public static String getLocalTempPhotoPath(String uuid) {
        return TEMP_PHOTO_METE + uuid + ".jpg";
    }

    public static String getPracticeAttachName(String uid, String info, int index, int order, String name) {
        return MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + index + "_" + order) + getFormat(name);
    }

    private static String getFormat(String name) {
        return name.contains(LatexConstant.DECIMAL_POINT) ? name.substring(name.lastIndexOf(LatexConstant.DECIMAL_POINT), name.length()) : "";
    }

    public static String getAnswerInputPath(String uid, int id, int rectId, int sid, String info) {
        return PRACTICE_METE + MD5Utils.stringToMD5(uid + "_" + getPracticeId(info) + "_" + id + "_" + rectId + "_" + sid) + FORMAT_ANSWER_INPUT;
    }

    public static List<PaperCorrectQuestionUnit> parserSupportRightAnswer(String practiceInfo, String submitCfg) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(practiceInfo).getJSONObject("examInfo").getString("cfg"));
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getJSONObject(i).getJSONObject("cfg").getString("answerlist");
                int i2 = jSONArray.getJSONObject(i).getInt("id");
                JSONArray jSONArray2 = new JSONArray(string);
                PaperCorrectQuestionUnit paperCorrectQuestionUnit = new PaperCorrectQuestionUnit();
                paperCorrectQuestionUnit.setId(i2);
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    PaperCorrectRectUnit paperCorrectRectUnit = new PaperCorrectRectUnit();
                    JSONObject jSONObject = jSONArray2.getJSONObject(i3);
                    paperCorrectRectUnit.setId(i2);
                    paperCorrectRectUnit.setRectId(jSONObject.getInt("index"));
                    paperCorrectRectUnit.setScore(0.0d);
                    paperCorrectRectUnit.setSetScore(jSONObject.getInt("score"));
                    paperCorrectRectUnit.setRightAnswer(jSONObject.getString("answer"));
                    paperCorrectRectUnit.setType(jSONObject.getInt("type"));
                    setCorrectRectSize(paperCorrectRectUnit, jSONObject);
                    paperCorrectRectUnit.setCorrectLocus(null);
                    paperCorrectRectUnit.setHint(null);
                    paperCorrectRectUnit.setFid(jSONObject.getString("fid"));
                    try {
                        paperCorrectRectUnit.setMd5(jSONObject.getString("MD5"));
                    } catch (Exception unused) {
                        paperCorrectRectUnit.setMd5("");
                    }
                    try {
                        paperCorrectRectUnit.setSid(jSONObject.getInt("SID"));
                    } catch (Exception unused2) {
                        paperCorrectRectUnit.setSid(0);
                    }
                    boolean z = true;
                    if (jSONArray2.length() != 1) {
                        z = false;
                    }
                    paperCorrectRectUnit.setSingle(z);
                    paperCorrectRectUnit.setAnswer(getSubmitAnswer(submitCfg, i2, paperCorrectRectUnit.getRectId(), paperCorrectRectUnit.getSid()));
                    arrayList2.add(paperCorrectRectUnit);
                }
                paperCorrectQuestionUnit.setmRectUnits(arrayList2);
                arrayList.add(paperCorrectQuestionUnit);
            }
        } catch (Exception unused3) {
        }
        return arrayList;
    }

    private static void setCorrectRectSize(PaperCorrectRectUnit mRectUnit, JSONObject correctRectObject) {
        try {
            mRectUnit.setMarginLeft(correctRectObject.getInt("x"));
            mRectUnit.setMarginTop(correctRectObject.getInt("y"));
            mRectUnit.setWidth(correctRectObject.getInt("w"));
            mRectUnit.setHeight(correctRectObject.getInt("h"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static String getSubmitAnswer(String cfg, int id, int index, int sid) {
        String string;
        if (cfg.equals("")) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(cfg);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getString("name").equalsIgnoreCase(SUBMIT_LOCUS_SIGN)) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                    try {
                        if (id == jSONObject.getInt("id") && index == jSONObject.getInt("index") && sid == jSONObject.getInt("SID")) {
                            string = jSONObject.getString("answer");
                            return string;
                        }
                    } catch (Exception unused) {
                        if (id != jSONObject.getInt("id")) {
                            continue;
                        } else if (index == jSONObject.getInt("index")) {
                            string = jSONObject.getString("answer");
                            return string;
                        }
                    }
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int parserLimitTime(String info) {
        try {
            return new JSONObject(info).getJSONObject("examInfo").getInt("date");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static PracticeLimitTimeEntity parserPracticeLimitTime(String info, String practiceId, String userId, String start, String serverTime) {
        PracticeLimitTimeEntity practiceLimitTimeEntity = new PracticeLimitTimeEntity();
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(info).getJSONObject("examInfo").getString("time"));
            int i = jSONObject.getInt("type");
            int i2 = jSONObject.getInt("duration");
            String string = jSONObject.getString("startTime");
            String string2 = jSONObject.getString("endTime");
            practiceLimitTimeEntity.setUserId(userId);
            practiceLimitTimeEntity.setPracticeId(practiceId);
            practiceLimitTimeEntity.setType(i);
            practiceLimitTimeEntity.setLimit(i2);
            practiceLimitTimeEntity.setLimitStart(string);
            practiceLimitTimeEntity.setLimitEnd(string2);
            practiceLimitTimeEntity.setStart(start);
            practiceLimitTimeEntity.setServerStart(serverTime);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return practiceLimitTimeEntity;
    }

    public static boolean isExistCorrect(String practiceInfo) {
        try {
            return new JSONObject(practiceInfo).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONArray("checkedlist").length() != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isPracticeExistRightAnswer(String practiceInfo) {
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(practiceInfo).getJSONObject("examInfo").getString("cfg"));
            boolean z2 = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(i).getJSONObject("cfg").getString("answerlist"));
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        if (!jSONArray2.getJSONObject(i2).getString("answer").equals("")) {
                            z2 = true;
                            break;
                        }
                    }
                } catch (JSONException e) {
                    e = e;
                    z = z2;
                    e.printStackTrace();
                    return z;
                }
            }
            return z2;
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public static List<PaperCorrectQuestionUnit> parserPaperCorrectResult(String practiceInfo) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(practiceInfo).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONArray("checkedlist").getJSONObject(0).getString("ans").toString());
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                PaperCorrectQuestionUnit paperCorrectQuestionUnit = new PaperCorrectQuestionUnit();
                paperCorrectQuestionUnit.setId(jSONObject.getInt("id"));
                JSONArray jSONArray2 = jSONObject.getJSONArray("tiAreaList");
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    PaperCorrectRectUnit paperCorrectRectUnit = new PaperCorrectRectUnit();
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    paperCorrectRectUnit.setId(jSONObject.getInt("id"));
                    paperCorrectRectUnit.setRectId(jSONObject2.getInt("index"));
                    paperCorrectRectUnit.setScore(jSONObject2.getDouble("score"));
                    paperCorrectRectUnit.setSetScore(jSONObject2.getDouble("setScore"));
                    paperCorrectRectUnit.setAnswer(jSONObject2.getString("answer"));
                    paperCorrectRectUnit.setRightAnswer(jSONObject2.getString("rightAnswer"));
                    paperCorrectRectUnit.setType(jSONObject2.getInt("type"));
                    setCorrectRectSize(paperCorrectRectUnit, jSONObject2);
                    String string = jSONObject2.getString("stroke");
                    if (string.equals("") || string == null || string.equalsIgnoreCase("null")) {
                        paperCorrectRectUnit.setCorrectLocus(null);
                    } else {
                        paperCorrectRectUnit.setCorrectLocus(base64String2ByteFun(string));
                    }
                    paperCorrectRectUnit.setHint(jSONObject2.getString("hint"));
                    try {
                        paperCorrectRectUnit.setSid(jSONObject2.getInt("SID"));
                    } catch (Exception unused) {
                        paperCorrectRectUnit.setSid(0);
                    }
                    boolean z = true;
                    if (jSONArray2.length() != 1) {
                        z = false;
                    }
                    paperCorrectRectUnit.setSingle(z);
                    arrayList2.add(paperCorrectRectUnit);
                }
                paperCorrectQuestionUnit.setmRectUnits(arrayList2);
                arrayList.add(paperCorrectQuestionUnit);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static byte[] base64String2ByteFun(String base64Str) {
        try {
            return new BASE64Decoder().decodeBuffer(base64Str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isPracticeExistAttach(int index, String info) {
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONObject(info).getJSONObject("examInfo").getJSONArray("tiInfo");
            boolean z2 = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    if (i == index) {
                        String string = jSONArray.getJSONObject(i).getJSONObject("cfg").getString("attachFile");
                        z2 = (string.toString().equals("") || string.toString().equals("[]")) ? false : true;
                    }
                } catch (Exception unused) {
                    z = z2;
                    return z;
                }
            }
            return z2;
        } catch (Exception unused2) {
        }
    }
}
