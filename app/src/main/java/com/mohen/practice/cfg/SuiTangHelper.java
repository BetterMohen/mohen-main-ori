package com.mohen.practice.cfg;

import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.practice.MyApplication;
import com.mohen.practice.utils.MD5Utils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SuiTangHelper {
    public static final String _FORMAT_ANSWER_ITEM_LOCUS = ".ans.locus";
    public static final String _FORMAT_ANSWER_TOTAL_LOCUS = ".tol.locus";
    public static final String _FORMAT_CHANGE_ME = ".chg";
    public static final String _FORMAT_CHANGE_OTHER = ".ochg";
    public static final String _FORMAT_HOMEWORK_CORRECT_COMBINE = ".com.locus";
    public static final String _FORMAT_HOMEWORK_CORRECT_LOCUS = ".cor.locus";
    public static final String _FORMAT_LOCUS_ME = ".db";
    public static final String _FORMAT_LOCUS_OTHER = ".odb";
    public static final String _FORMAT_PHOTO_ANSWER = ".pho";
    public static final String _FORMAT_PHOTO_OTHER_ANSWER = ".opho";
    public static final String _FORMAT_PHOTO_REAL_ANSWER = ".rel.pho";
    public static final String _FORMAT_PHOTO_TEMP = ".tmp";
    public static final String _FORMAT_SRC = ".bit";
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

    public static int parserPracticeFormat(String content) {
        try {
            int i = new JSONObject(content).getJSONObject("examInfo").getInt("type");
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

    public static int parserPracticeStatus(String practiceInfo) {
        if (parserCorrectExist(practiceInfo)) {
            return 2;
        }
        return parserSubmitAnswerExist(practiceInfo) ? 1 : 0;
    }

    public static int parserPracticeModel(String practiceInfo) {
        if (parserChangeExist(practiceInfo)) {
            Log.d("johnson", "command look");
            return 0;
        }
        if (parserCorretExist(practiceInfo)) {
            Log.d("johnson", "command correct");
            return 1;
        }
        Log.d("johnson", "command do");
        return 0;
    }

    public static boolean parserCorrectExist(String content) {
        try {
            return !isNull(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserSubmitAnswerExist(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC) != null;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserChangeExist(String content) {
        try {
            return !isNull(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean parserCorretExist(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck") != null;
        } catch (JSONException unused) {
            return false;
        }
    }

    public static String getPracticeOrNoteBmpUrl(String key, String id) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "ClassSpace");
        requestParams.put("mode", "downloadExamPic");
        requestParams.put("key", key);
        requestParams.put("id", id);
        return MyApplication.getBaseUrl() + "?" + requestParams.toString();
    }

    public static String parserBmpId(String content) {
        try {
            return new JSONObject(content).getString("_id");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String getQuestionSourcePath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".bit";
    }

    public static String getPracticeBitmapPath(String id, String uid) {
        return MD5Utils.stringToMD5(uid + "_" + id) + ".bit";
    }

    public static String parserBitmapFileMD5(String content) {
        String string;
        try {
            Log.d("johnson", "content is " + content);
            string = new JSONObject(content).getJSONObject("examInfo").getString("MD5");
        } catch (JSONException unused) {
            string = "";
        }
        Log.d("johnson", "bitmap md5 is " + string);
        return string;
    }

    public static String getPracticePictureOrLocus(String key, String id) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "ClassSpace");
        requestParams.put("mode", "downloadByFid");
        requestParams.put("key", key);
        requestParams.put("id", id);
        String str = MyApplication.getBaseUrl() + "?" + requestParams.toString();
        Log.d("johnson", "~~get file url is " + str);
        return str;
    }

    public static String parserLocusId(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getMyLocusPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".db";
    }

    public static String getLocusPath(String id, String uid) {
        return MD5Utils.stringToMD5(uid + "_" + id) + ".db";
    }

    public static String getPhotoPath(String id, String uid) {
        return MD5Utils.stringToMD5(uid + "_" + id) + ".pho";
    }

    public static String parserLocusFileMD5(String content) {
        String string;
        try {
            string = new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (JSONException unused) {
            string = "";
        }
        Log.d("johnson", "locus md5 is " + string);
        return string;
    }

    public static String parserOtherCorretId(String content) {
        Log.d("johnson", "parserOtherCorretId content is " + content);
        try {
            return new JSONArray(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getOtherCorretPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".ochg";
    }

    public static String parserOtherCorretLocusMD5(String content) {
        try {
            return new JSONArray(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("checkedlist")).getJSONObject(0).getString("MD5");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String getPracticeRealCapturePhotoPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".rel.pho";
    }

    public static String parserCommitAnswerFileId(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("fid");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getAnswerTotalLocus(String content) {
        return NetJSBridge.PATH_METE + parserBmpId(content) + ".tol.locus";
    }

    public static String parserCommitAnswerFileMD5(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getString("MD5");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String parserOtherLocusId(String content) {
        try {
            return new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getOtherLocusPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".odb";
    }

    public static String parserOtherLocusMD5(String content) {
        String string;
        try {
            string = new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("MD5");
        } catch (JSONException e) {
            e.printStackTrace();
            string = "";
        }
        Log.d("johnson", "locus md5 is " + string);
        return string;
    }

    public static boolean parserMyCorretExist(String content) {
        try {
            return !isNull(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist"));
        } catch (JSONException unused) {
            return false;
        }
    }

    public static String parserMyCorretId(String content) {
        try {
            return new JSONArray(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist")).getJSONObject(0).getString("fid");
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getMyCorretPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".chg";
    }

    public static String parserMyCorretLocusMD5(String content) {
        try {
            return new JSONArray(new JSONObject(content).getJSONObject(ServerConfigInfo.CONFIG_DESC).getJSONObject("toCheck").getString("checkedlist")).getJSONObject(0).getString("MD5");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String getPracticeCorretPhotoPath(String content, String uid) {
        return NetJSBridge.PATH_METE + MD5Utils.stringToMD5(uid + "_" + parserBmpId(content)) + ".opho";
    }

    public static boolean isNull(String object) {
        return object.equals("") || object.equals("[]") || object.equalsIgnoreCase("NULL");
    }
}
