package com.mohen.edu.main.response;

import android.database.Cursor;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UserInfo implements Serializable {
    public static final int LOGIN_EXIT = 1;
    public static final int LOGIN_INIT = -1;
    public static final int LOGIN_USE = 0;
    private int UIMode;
    private String content;
    private String userAccount;
    private String userBaseUrl;
    private int userBlackStatus;
    private int userBroadcastStatus;
    private String userCdnUrl;
    private String userCfg;
    private String userClassId;
    private String userClassName;
    private String userClasslist;
    private String userConfig;
    private int userConnectStatus;
    private String userCourseId;
    private String userGpId;
    private String userGrade;
    private String userGradeName;
    private String userIcon;
    private String userId;
    private String userIsreg;
    private String userJob;
    private String userKey;
    private String userKnowledgeId;
    private String userLastLoginDate;
    private int userLockStatus;
    private String userLoginCount;
    private String userMarkName;
    private String userName;
    private String userNumber;
    private String userPhone;
    private String userRights;
    private String userSchool;
    private String userSex;
    private String userSublist;
    private String userTeacherIP;
    private String userType;
    private String userYear;

    public UserInfo(JSONObject jSONObject) throws JSONException {
        this.userName = jSONObject.optString("name");
        this.userKey = jSONObject.optString("key");
        this.userSchool = jSONObject.optString(JSONDataFlag.JSON_STU_SCHOOL);
        this.userClassName = jSONObject.optString("classname");
        this.userIcon = jSONObject.optString("icon");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
        this.userNumber = jSONObjectOptJSONObject.optString("number");
        this.userMarkName = jSONObjectOptJSONObject.optString(JSONDataFlag.JSON_STU_MARKNAME);
        this.userAccount = jSONObjectOptJSONObject.optString("account");
        this.userLoginCount = jSONObjectOptJSONObject.optString(JSONDataFlag.JSON_STU_LOGINCOUNT);
        this.userCfg = jSONObjectOptJSONObject.optString("cfg");
        this.userGpId = LatexConstant.Num_0;
        this.userLastLoginDate = jSONObjectOptJSONObject.optString(JSONDataFlag.JSON_STU_LASTLOGIN);
        this.userYear = jSONObjectOptJSONObject.optString("year");
        this.userType = jSONObjectOptJSONObject.optString("type");
        this.userSublist = jSONObjectOptJSONObject.optString("sublist");
        this.userClasslist = jSONObjectOptJSONObject.optString("classlist");
        this.userSex = jSONObjectOptJSONObject.optString("sex");
        this.userIsreg = jSONObjectOptJSONObject.optString(JSONDataFlag.JSON_STU_ISREG);
        this.userConfig = jSONObjectOptJSONObject.optString("config");
        this.userRights = jSONObjectOptJSONObject.optString("rights");
        this.userGradeName = jSONObjectOptJSONObject.optString(JSONDataFlag.JSON_STU_GRADENAME);
        this.userGrade = jSONObjectOptJSONObject.optString("grade");
        this.userJob = jSONObjectOptJSONObject.optString("job");
        this.userBaseUrl = ImportantUrl.getActualAddressPreURL();
        this.userCdnUrl = "";
        try {
            this.userId = jSONObject.optString("id");
            this.userClassId = jSONObject.optString("classid");
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.userConnectStatus = 0;
        this.userLockStatus = 0;
        this.userBroadcastStatus = 0;
        this.userBlackStatus = 0;
        this.userTeacherIP = "";
        this.userCourseId = "";
        this.userKnowledgeId = "";
        this.UIMode = ProtectedEyesUtils.getUIMode();
        this.content = jSONObject.toString();
    }

    public UserInfo(Cursor cursor) {
        this.userId = cursor.getString(cursor.getColumnIndex("id"));
        this.userName = cursor.getString(cursor.getColumnIndex("name"));
        this.userKey = cursor.getString(cursor.getColumnIndex("key"));
        this.userClassName = cursor.getString(cursor.getColumnIndex("classname"));
        this.userClassId = cursor.getString(cursor.getColumnIndex("classid"));
        this.userNumber = cursor.getString(cursor.getColumnIndex("number"));
        this.userMarkName = cursor.getString(cursor.getColumnIndex("mark_name"));
        this.userPhone = cursor.getString(cursor.getColumnIndex("phone"));
        this.userAccount = cursor.getString(cursor.getColumnIndex("account"));
        this.userLoginCount = cursor.getString(cursor.getColumnIndex("login_count"));
        this.userCfg = cursor.getString(cursor.getColumnIndex("cfg"));
        this.userGpId = LatexConstant.Num_0;
        this.userLastLoginDate = cursor.getString(cursor.getColumnIndex("last_login_date"));
        this.userYear = cursor.getString(cursor.getColumnIndex("year"));
        this.userType = cursor.getString(cursor.getColumnIndex("type"));
        this.userSublist = cursor.getString(cursor.getColumnIndex("sublist"));
        this.userClasslist = cursor.getString(cursor.getColumnIndex("classlist"));
        this.userSex = cursor.getString(cursor.getColumnIndex("sex"));
        this.userIsreg = cursor.getString(cursor.getColumnIndex("isreg"));
        this.userConfig = cursor.getString(cursor.getColumnIndex("config"));
        this.userRights = cursor.getString(cursor.getColumnIndex("rights"));
        this.userGradeName = cursor.getString(cursor.getColumnIndex("grade_name"));
        this.userGrade = cursor.getString(cursor.getColumnIndex("grade"));
        this.userJob = cursor.getString(cursor.getColumnIndex("job"));
        this.userIcon = cursor.getString(cursor.getColumnIndex("icon"));
        this.userBaseUrl = ImportantUrl.getActualAddressPreURL();
        this.userCdnUrl = "";
        this.userConnectStatus = cursor.getInt(cursor.getColumnIndex("connect"));
        this.userLockStatus = cursor.getInt(cursor.getColumnIndex("lock"));
        this.userBroadcastStatus = cursor.getInt(cursor.getColumnIndex("broadcast"));
        this.userBlackStatus = cursor.getInt(cursor.getColumnIndex("black"));
        this.userTeacherIP = cursor.getString(cursor.getColumnIndex("teacherIP"));
        this.userCourseId = cursor.getString(cursor.getColumnIndex("courseId"));
        this.userKnowledgeId = cursor.getString(cursor.getColumnIndex("knowledgeId"));
        this.UIMode = ProtectedEyesUtils.getUIMode();
        this.content = cursor.getString(cursor.getColumnIndex("content"));
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getUserKey() {
        return this.userKey;
    }

    public void setUserKey(String str) {
        this.userKey = str;
    }

    public String getUserNumber() {
        return this.userNumber;
    }

    public void setUserNumber(String str) {
        this.userNumber = str;
    }

    public String getUserMarkName() {
        return this.userMarkName;
    }

    public void setUserMarkName(String str) {
        this.userMarkName = str;
    }

    public String getUserPhone() {
        return this.userPhone;
    }

    public void setUserPhone(String str) {
        this.userPhone = str;
    }

    public String getUserAccount() {
        return this.userAccount;
    }

    public void setUserAccount(String str) {
        this.userAccount = str;
    }

    public String getUserLoginCount() {
        return this.userLoginCount;
    }

    public void setUserLoginCount(String str) {
        this.userLoginCount = str;
    }

    public String getUserCfg() {
        return this.userCfg;
    }

    public void setUserCfg(String str) {
        this.userCfg = str;
    }

    public String getUserGpId() {
        return this.userGpId;
    }

    public void setUserGpId(String str) {
        this.userGpId = str;
    }

    public String getUserLastLoginDate() {
        return this.userLastLoginDate;
    }

    public void setUserLastLoginDate(String str) {
        this.userLastLoginDate = str;
    }

    public String getUserYear() {
        return this.userYear;
    }

    public void setUserYear(String str) {
        this.userYear = str;
    }

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public String getUserSublist() {
        return this.userSublist;
    }

    public void setUserSublist(String str) {
        this.userSublist = str;
    }

    public String getUserClasslist() {
        return this.userClasslist;
    }

    public void setUserClasslist(String str) {
        this.userClasslist = str;
    }

    public String getUserSex() {
        return this.userSex;
    }

    public void setUserSex(String str) {
        this.userSex = str;
    }

    public String getUserIsreg() {
        return this.userIsreg;
    }

    public void setUserIsreg(String str) {
        this.userIsreg = str;
    }

    public String getUserConfig() {
        return this.userConfig;
    }

    public void setUserConfig(String str) {
        this.userConfig = str;
    }

    public String getUserRights() {
        return this.userRights;
    }

    public void setUserRights(String str) {
        this.userRights = str;
    }

    public String getUserGradeName() {
        return this.userGradeName;
    }

    public void setUserGradeName(String str) {
        this.userGradeName = str;
    }

    public String getUserGrade() {
        return this.userGrade;
    }

    public void setUserGrade(String str) {
        this.userGrade = str;
    }

    public String getUserJob() {
        return this.userJob;
    }

    public void setUserJob(String str) {
        this.userJob = str;
    }

    public String getUserIcon() {
        return this.userIcon;
    }

    public void setUserIcon(String str) {
        this.userIcon = str;
    }

    public String getUserClassName() {
        return this.userClassName;
    }

    public void setUserClassName(String str) {
        this.userClassName = str;
    }

    public String getUserClassId() {
        return this.userClassId;
    }

    public void setUserClassId(String str) {
        this.userClassId = str;
    }

    public String getUserBaseUrl() {
        return this.userBaseUrl;
    }

    public void setUserBaseUrl(String str) {
        this.userBaseUrl = str;
    }

    public String getUserCdnUrl() {
        return this.userCdnUrl;
    }

    public void setUserCdnUrl(String str) {
        this.userCdnUrl = str;
    }

    public int getUserConnectStatus() {
        return this.userConnectStatus;
    }

    public void setUserConnectStatus(int i) {
        this.userConnectStatus = i;
    }

    public int getUserLockStatus() {
        return this.userLockStatus;
    }

    public void setUserLockStatus(int i) {
        this.userLockStatus = i;
    }

    public int getUserBroadcastStatus() {
        return this.userBroadcastStatus;
    }

    public void setUserBroadcastStatus(int i) {
        this.userBroadcastStatus = i;
    }

    public int getUserBlackStatus() {
        return this.userBlackStatus;
    }

    public void setUserBlackStatus(int i) {
        this.userBlackStatus = i;
    }

    public String getUserTeacherIP() {
        return this.userTeacherIP;
    }

    public void setUserTeacherIP(String str) {
        this.userTeacherIP = str;
    }

    public String getUserCourseId() {
        return this.userCourseId;
    }

    public void setUserCourseId(String str) {
        this.userCourseId = str;
    }

    public String getUserKnowledgeId() {
        return this.userKnowledgeId;
    }

    public void setUserKnowledgeId(String str) {
        this.userKnowledgeId = str;
    }

    public int getUIMode() {
        return this.UIMode;
    }

    public void setUIMode(int i) {
        this.UIMode = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getUserSchool() {
        return this.userSchool;
    }

    public void setUserSchool(String str) {
        this.userSchool = str;
    }
}
