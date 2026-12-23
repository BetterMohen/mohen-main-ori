package com.mohen.edu.main.database.entity;

import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.MD5Utils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ContentParser {
    public static final String _FORMAT_ANSWER_ITEM_LOCUS = ".ans.locus";
    public static final String _FORMAT_ANSWER_TOTAL_LOCUS = ".tol.locus";
    public static final String _FORMAT_CARD_ITEM_COMBINE_THRUMB = ".card.com.thrumb";
    public static final String _FORMAT_CARD_ITEM_CORRECT = ".card.cor";
    public static final String _FORMAT_CARD_ITEM_CORRECT_THRUMB = ".card.cor.thrumb";
    public static final String _FORMAT_CARD_ITEM_LOCUS = ".card.locus";
    public static final String _FORMAT_CARD_ITEM_THRUMB = ".card.thrumb";
    public static final String _FORMAT_CHANGE_ME = ".chg";
    public static final String _FORMAT_CHANGE_OTHER = ".ochg";
    public static final String _FORMAT_FILE_SCORE = ".fle.sco";
    public static final String _FORMAT_FILE_STYLE_ANSWER = ".fle.ans";
    public static final String _FORMAT_FILE_TOTAL_CORRECT = ".fle.cor";
    public static final String _FORMAT_HOMEWORK_CORRECT_COMBINE = ".com.locus";
    public static final String _FORMAT_HOMEWORK_CORRECT_LOCUS = ".cor.locus";
    public static final String _FORMAT_ITEM_WRITE_LOCUS = ".wri.locus";
    public static final String _FORMAT_LOCAL_PHOTO = ".pho";
    public static final String _FORMAT_LOCUS_ME = ".db";
    public static final String _FORMAT_LOCUS_OTHER = ".odb";
    public static final String _FORMAT_PHOTO_ANSWER = ".pho";
    public static final String _FORMAT_PHOTO_OTHER_ANSWER = ".opho";
    public static final String _FORMAT_PHOTO_REAL_ANSWER = ".rel.pho";
    public static final String _FORMAT_PHOTO_TEMP = ".jpeg";
    public static final String _FORMAT_PRACTICE_SHARE = ".sha";
    public static final String _FORMAT_PRACTICE_THRUMB = ".thr";
    public static final String _FORMAT_SRC = ".bit";
    public static final String _FORMAT_SYNC_PHOTO = ".spho";
    public static final String _FORMAT_VIDEO_DATA = ".vid";
    public static final int _PRACTICE_COMMITED = 1;
    public static final int _PRACTICE_CORRECTED = 2;
    public static final int _PRACTICE_FORMAT_COMMON = 1;
    public static final int _PRACTICE_FORMAT_NOTE = 0;
    public static final int _PRACTICE_FORMAT_PHOTO = 2;
    public static final int _PRACTICE_FORMAT_SHEET = 3;
    public static final int _PRACTICE_FORMAT_SIMPLE_SHEET = 6;
    public static final int _PRACTICE_MODEL_CHANGE = 1;
    public static final int _PRACTICE_MODEL_LOOK = 0;
    public static final int _PRACTICE_UNDO = 0;

    public static String parserPracticePhotoId(String str) {
        return null;
    }

    public static String getFileStyleSubmitAnswer(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + _FORMAT_FILE_STYLE_ANSWER;
    }

    public static String getFileStyleScore(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + _FORMAT_FILE_SCORE;
    }

    public static String getFileTotalCorrect(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + _FORMAT_FILE_TOTAL_CORRECT;
    }

    public static String getAnswerCardItemLocusName(int i, String str) {
        return Configure.PRACTICE_METE + str + "_item_" + i + _FORMAT_CARD_ITEM_LOCUS;
    }

    public static String getAnswerCardItemThrumbName(int i, String str) {
        return Configure.PRACTICE_METE + str + "_item_" + i + _FORMAT_CARD_ITEM_THRUMB;
    }

    public static String getAnswerItemLocusName(int i, String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + "_item_" + i + ".ans.locus";
    }

    public static String getAnswerItemCorrectLocusName(int i, String str) {
        return Configure.PRACTICE_METE + str + "_item_" + i + _FORMAT_CARD_ITEM_CORRECT;
    }

    public static String getAnswerItemCorrectThrumbName(int i, String str) {
        return Configure.PRACTICE_METE + str + "_item_" + i + _FORMAT_CARD_ITEM_CORRECT_THRUMB;
    }

    public static String getAnswerItemCombineThrumbName(int i, String str) {
        return Configure.PRACTICE_METE + str + "_item_" + i + _FORMAT_CARD_ITEM_COMBINE_THRUMB;
    }

    public static String getAnswerTotalLocus(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + ".tol.locus";
    }

    public static String getHomeworkCorrectLocusName(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + ".cor.locus";
    }

    public static String getHomeworkCorrectCombineName(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + ".com.locus";
    }

    public static String getWriteItemLocus(String str, int i) {
        return Configure.PRACTICE_METE + parserBmpId(str) + "_item_" + i + _FORMAT_ITEM_WRITE_LOCUS;
    }

    public static String parserDetailName(String str) {
        try {
            String string = new JSONObject(str).getString("name");
            return string.contains(LatexConstant.DECIMAL_POINT) ? string.substring(0, string.lastIndexOf(LatexConstant.DECIMAL_POINT)) : string;
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserDetailTime(String str) {
        try {
            return new JSONObject(str).getString("updateDate");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserBmpId(String str) {
        try {
            return new JSONObject(str).getString("_id");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String parserCommitAnswerFileId(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserCommitAnswerFileMD5(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int parserSaveStatus(String str) {
        try {
            return new JSONObject(str).getInt("mark");
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String parserLocusId(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserOtherLocusId(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserMyCorretId(String str) {
        try {
            return new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist")).getJSONObject(0).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserOtherCorretId(String str) {
        Log.d("johnson", "parserOtherCorretId content is " + str);
        try {
            return new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean isExistOtherCorrectFile(String str) {
        try {
            return !new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("fid").contains("000000000000000000000000");
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int parserPracticeFormat(String str) {
        try {
            int i = new JSONObject(str).getJSONObject("examInfo").getInt("type");
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 3;
            }
            return i == 6 ? 6 : 0;
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getQuestionSourcePath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".bit";
    }

    public static String getMyLocusPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".db";
    }

    public static String getLessonNoteLocusPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".db";
    }

    public static String getOtherLocusPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".odb";
    }

    public static String getMyCorretPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".chg";
    }

    public static String getOtherCorretPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".ochg";
    }

    public static String getPracticeCaptureTempPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + _FORMAT_PHOTO_TEMP;
    }

    public static String getPracticeCapturePhotoPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".pho";
    }

    public static String getPracticeRealCapturePhotoPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".rel.pho";
    }

    public static String getPracticeCorretPhotoPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str2 + "_" + parserBmpId(str)) + ".opho";
    }

    public static String getLocalTempPhotoPath(String str) {
        return Configure.TEMP_PHOTO_METE + str + _FORMAT_PHOTO_TEMP;
    }

    public static String getLocalPhotoPath(String str) {
        return Configure.LOCAL_PHOTO_METE + str + ".pho";
    }

    public static String getSyncPhotoPath(String str) {
        return Configure.SYNC_PHOTO_METE + str + _FORMAT_SYNC_PHOTO;
    }

    public static String getPracticeThrumb(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + _FORMAT_PRACTICE_THRUMB;
    }

    public static String getPracticeShare(String str) {
        return Configure.PRACTICE_METE + parserBmpId(str) + _FORMAT_PRACTICE_SHARE;
    }

    public static String getPersonNoteLocusPath(String str) {
        return Configure.PERSON_NOTE_METE + str + ".db";
    }

    public static String getPersonNoteLocusCache(String str) {
        return Configure.PERSON_NOTE_METE + str + _FORMAT_PHOTO_TEMP;
    }

    public static String getPersonNoteLocusThrumb(String str) {
        return Configure.PERSON_NOTE_METE + str + ".bit";
    }

    public static String getCaptureNoteLocus(String str) {
        return Configure.CAPTURE_NOTE_METE + str + ".db";
    }

    public static String getCaptureNoteBackground(String str) {
        return Configure.CAPTURE_NOTE_METE + str + ".bit";
    }

    public static String getCaptureNoteTotal(String str) {
        return Configure.CAPTURE_NOTE_METE + str + ".tol.locus";
    }

    public static String getCompositionTempPhotoPath(String str, String str2) {
        return str + str2 + _FORMAT_PHOTO_TEMP;
    }

    public static String getCompositionLocalPhotoPath(String str, String str2) {
        return str + str2 + ".pho";
    }

    public static String getVideoUseDataPath(String str, String str2) {
        return Configure.PRACTICE_METE + MD5Utils.stringToMD5(str + "_" + str2) + _FORMAT_VIDEO_DATA;
    }

    public static String parserUserId(String str) {
        try {
            return new JSONObject(str).getJSONObject("mainfb").getString("uid");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static int parserCreateDate(String str) {
        try {
            return new JSONObject(str).getInt("uDate");
        } catch (JSONException unused) {
            return 0;
        }
    }

    public static String parserBitmapFileMD5(String str) {
        String string;
        try {
            Log.d("johnson", "content is " + str);
            string = new JSONObject(str).getJSONObject("examInfo").getString("MD5");
        } catch (JSONException unused) {
            string = "";
        }
        Log.d("johnson", "bitmap md5 is " + string);
        return string;
    }

    public static String parserLocusFileMD5(String str) {
        String string;
        try {
            string = new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (JSONException unused) {
            string = "";
        }
        Log.d("johnson", "locus md5 is " + string);
        return string;
    }

    public static String parserOtherLocusMD5(String str) {
        String string;
        try {
            string = new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            string = "";
        }
        Log.d("johnson", "locus md5 is " + string);
        return string;
    }

    public static String parserMyCorretLocusMD5(String str) {
        try {
            return new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist")).getJSONObject(0).getString("MD5");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String parserOtherCorretLocusMD5(String str) {
        try {
            return new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("MD5");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String parserHomeworkSubmitAnswerId(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserHomeworkSubmitAnswerMD5(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserHomeworkCorrectLocusId(String str) {
        try {
            return new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserHomeworkCorrectLocusMD5(String str) {
        try {
            return new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserHomeworkCombineLocusId(String str) {
        try {
            return new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("fid_card");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserHomeworkCombineLocusMD5(String str) {
        try {
            return new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("MD5_card");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean parserSubmitAnswerExist(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC) != null;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserMyAnswerExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("ans"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserRightAnswerExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject("mainfb").getString("ans"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserCorretExist(String str) {
        try {
            return new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck") != null;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserMyCorretExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserCorrectExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserTeacherCorrectExist(String str) {
        try {
            return !isNull(new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("ans"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserChangeExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserPracticeCardInfoExist(String str) {
        try {
            return !isNull(new JSONObject(str).getJSONObject("examInfo").getString("cfg"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserHomeworkCorrectLocusExist(String str) {
        try {
            return !new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("fid").equals("000000000000000000000000");
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean parserHomeworkCombineCorrectExist(String str) {
        try {
            return !new JSONArray(new JSONObject(new JSONObject(str).getString(ServerConfigInfo.CONFIG_DESC)).getString("checkedlist")).getJSONObject(0).getString("fid_card").equals("000000000000000000000000");
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<AnswerData> parserCardInfo(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject("examInfo").getString("cfg"));
            for (int i = 0; i < jSONArray.length(); i++) {
                AnswerData answerData = new AnswerData();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                answerData.setId(jSONObject.getInt("id"));
                answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                answerData.setType(jSONObject.getInt("type"));
                answerData.setAnswer(jSONObject.getString("answer"));
                answerData.setRight(jSONObject.getInt("right"));
                answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                answerData.setScore(jSONObject.getInt("score"));
                arrayList.add(answerData);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<AnswerData> parserMyAnswer(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("ans"));
            for (int i = 0; i < jSONArray.length(); i++) {
                AnswerData answerData = new AnswerData();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                answerData.setId(jSONObject.getInt("id"));
                answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                answerData.setType(jSONObject.getInt("type"));
                answerData.setAnswer(jSONObject.getString("answer"));
                answerData.setRight(jSONObject.getInt("right"));
                answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                answerData.setScore(jSONObject.getInt("score"));
                arrayList.add(answerData);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<AnswerData> parserObjectiveAnswer(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("ans"));
            for (int i = 0; i < jSONArray.length(); i++) {
                AnswerData answerData = new AnswerData();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                answerData.setId(jSONObject.getInt("id"));
                answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                answerData.setType(jSONObject.getInt("type"));
                answerData.setAnswer(jSONObject.getString("answer"));
                answerData.setRight(jSONObject.getInt("right"));
                answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                answerData.setScore(jSONObject.getInt("score"));
                arrayList.add(answerData);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<AnswerData> parserSubmitAnswer(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONArray("checkedlist");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i == 0) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(i).getString("ans"));
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        AnswerData answerData = new AnswerData();
                        JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                        answerData.setId(jSONObject.getInt("id"));
                        answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                        answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                        answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                        answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                        answerData.setType(jSONObject.getInt("type"));
                        answerData.setAnswer(jSONObject.getString("answer"));
                        answerData.setRight(jSONObject.getInt("right"));
                        answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                        answerData.setScore(jSONObject.getInt("score"));
                        arrayList.add(answerData);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<AnswerData> parserRightAnswer(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject("mainfb").getString("ans"));
            for (int i = 0; i < jSONArray.length(); i++) {
                AnswerData answerData = new AnswerData();
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                answerData.setId(jSONObject.getInt("id"));
                answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                answerData.setType(jSONObject.getInt("type"));
                answerData.setAnswer(jSONObject.getString("answer"));
                answerData.setRight(jSONObject.getInt("right"));
                answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                answerData.setScore(jSONObject.getInt("score"));
                arrayList.add(answerData);
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static List<AnswerData> parserAnswers(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONArray("checkedlist");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i == 0) {
                    JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(i).getString("ans"));
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        AnswerData answerData = new AnswerData();
                        JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                        answerData.setId(jSONObject.getInt("id"));
                        answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                        answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                        answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                        answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                        answerData.setType(jSONObject.getInt("type"));
                        answerData.setAnswer(jSONObject.getString("answer"));
                        answerData.setRight(jSONObject.getInt("right"));
                        answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                        answerData.setScore(jSONObject.getInt("score"));
                        arrayList.add(answerData);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static List<AnswerData> parserTeacherCorrectAnswer(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
            JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(0).getString("ans"));
            for (int i = 0; i < jSONArray2.length(); i++) {
                AnswerData answerData = new AnswerData();
                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                answerData.setId(jSONObject.getInt("id"));
                answerData.setX(jSONObject.getJSONObject("rect").getInt("x"));
                answerData.setY(jSONObject.getJSONObject("rect").getInt("y"));
                answerData.setWidth(jSONObject.getJSONObject("rect").getInt("w"));
                answerData.setHeight(jSONObject.getJSONObject("rect").getInt("h"));
                answerData.setType(jSONObject.getInt("type"));
                answerData.setAnswer(jSONObject.getString("answer"));
                answerData.setRight(jSONObject.getInt("right"));
                answerData.setAnswerFromTeacher(jSONObject.getString("ans_tc"));
                answerData.setScore(jSONObject.getInt("score"));
                arrayList.add(answerData);
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static HashMap<Integer, Integer> parserMyCorretScore(String str) {
        HashMap<Integer, Integer> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist"));
            JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(0).getString("ans"));
            for (int i = 0; i < jSONArray2.length(); i++) {
                map.put(Integer.valueOf(jSONArray2.getJSONObject(i).getInt("id") + 1), Integer.valueOf(jSONArray2.getJSONObject(i).getInt("score")));
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public static HashMap<Integer, Integer> parserOtherCorretScore(String str) {
        HashMap<Integer, Integer> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(str).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
            JSONArray jSONArray2 = new JSONArray(jSONArray.getJSONObject(0).getString("ans"));
            for (int i = 0; i < jSONArray2.length(); i++) {
                map.put(Integer.valueOf(jSONArray2.getJSONObject(i).getInt("id") + 1), Integer.valueOf(jSONArray2.getJSONObject(i).getInt("score")));
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public static String parserKnowledgeInfo(String str) {
        try {
            return new JSONObject(str).getString("kpath");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static int parserDate(String str) {
        try {
            return new JSONObject(str).getInt("uDate");
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String getPracticeOrNoteBmpUrl(UserInfo userInfo, String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
        requestParams.put("mode", Configure.transferUrl("downloadExamPic"));
        requestParams.put("key", Configure.transferUrl(userInfo.getUserKey()));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        return ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
    }

    public static String getPracticePictureOrLocus(UserInfo userInfo, String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
        requestParams.put("mode", Configure.transferUrl("downloadByFid"));
        requestParams.put("key", Configure.transferUrl(userInfo.getUserKey()));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        String str2 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
        Log.d("johnson", "~~get file url is " + str2);
        return str2;
    }

    public static boolean isNull(String str) {
        return str.equals("") || str.equals("[]") || str.equalsIgnoreCase("NULL");
    }
}
