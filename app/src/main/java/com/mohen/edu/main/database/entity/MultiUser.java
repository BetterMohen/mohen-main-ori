package com.mohen.edu.main.database.entity;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class MultiUser {
    public static final String CREATE_TABLE_SQL = "create table multi_user_info(id text,name text,key text,number text,mark_name text,phone text,account text,login_count text,cfg text,gpId text,last_login_date text,year text,type text,sublist text,classlist text,sex text,isreg text,config text,rights text,grade_name text,grade text,job text,icon text,classname text,classid text,baseUrl text,cdnUrl text,connect integer,lock integer,broadcast integer,black integer,teacherIP text,courseId text,knowledgeId text,uiMode integer,content text );";
    public static final String USER_TABLE = "multi_user_info";
    public static final String _ID = "id";
    public static final String _USER_ACCOUNT = "account";
    public static final String _USER_BASE_URL = "baseUrl";
    public static final int _USER_BLACK_CLOSE = 0;
    public static final int _USER_BLACK_OPEN = 1;
    public static final String _USER_BLACK_SCREEN_STATUS = "black";
    public static final int _USER_BROADCAST_CLOSE = 0;
    public static final int _USER_BROADCAST_OPEN = 1;
    public static final String _USER_BROADCAST_STATUS = "broadcast";
    public static final String _USER_CDN_URL = "cdnUrl";
    public static final String _USER_CFG = "cfg";
    public static final String _USER_CLASSLIST = "classlist";
    public static final String _USER_CLASS_ID = "classid";
    public static final String _USER_CLASS_NAME = "classname";
    public static final String _USER_CONFIG = "config";
    public static final int _USER_CONNECTED = 1;
    public static final String _USER_CONNECT_STATUS = "connect";
    public static final String _USER_CONTENT = "content";
    public static final String _USER_COURSE_ID = "courseId";
    public static final int _USER_DISCONNECTED = 0;
    public static final String _USER_GPID = "gpId";
    public static final String _USER_GRADE = "grade";
    public static final String _USER_GRADE_NAME = "grade_name";
    public static final String _USER_ICON = "icon";
    public static final String _USER_ISREG = "isreg";
    public static final String _USER_JOB = "job";
    public static final String _USER_KEY = "key";
    public static final String _USER_KNOWLEDGE_ID = "knowledgeId";
    public static final String _USER_LAST_LOGIN = "last_login_date";
    public static final int _USER_LOCK = 1;
    public static final String _USER_LOCK_STATUS = "lock";
    public static final String _USER_LOGIN_COUNT = "login_count";
    public static final String _USER_MARK_NAME = "mark_name";
    public static final String _USER_NAME = "name";
    public static final String _USER_NUMBER = "number";
    public static final String _USER_PHONE = "phone";
    public static final String _USER_RIGHTS = "rights";
    public static final String _USER_SEX = "sex";
    public static final String _USER_SUBLIST = "sublist";
    public static final String _USER_TEACHER_IP = "teacherIP";
    public static final String _USER_TYPE = "type";
    public static final String _USER_UI_MODE = "uiMode";
    public static final int _USER_UNLOCK = 0;
    public static final String _USER_YEAR = "year";
    private int UIMode;
    private int blackStatus;
    private int broadcastStatus;
    private int connectStatus;
    private String content;
    private int lockStatus;
    private String teacherIP;
    private String userAccount;
    private String userBaseUrl;
    private String userCdnUrl;
    private String userCfg;
    private String userClassId;
    private String userClassName;
    private String userClasslist;
    private String userConfig;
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
    private String userLoginCount;
    private String userMarkName;
    private String userName;
    private String userNumber;
    private String userPhone;
    private String userRights;
    private String userSex;
    private String userSublist;
    private String userType;
    private String userYear;
    public static final String userContent = "content://com.mohen.edu.main.provider.MULTI_USER_CONTENTPROVIDER/multi_user_info";
    public static final Uri CONTENT_URI = Uri.parse(userContent);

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

    public int getConnectStatus() {
        return this.connectStatus;
    }

    public void setConnectStatus(int i) {
        this.connectStatus = i;
    }

    public int getLockStatus() {
        return this.lockStatus;
    }

    public void setLockStatus(int i) {
        this.lockStatus = i;
    }

    public int getBroadcastStatus() {
        return this.broadcastStatus;
    }

    public void setBroadcastStatus(int i) {
        this.broadcastStatus = i;
    }

    public int getBlackStatus() {
        return this.blackStatus;
    }

    public void setBlackStatus(int i) {
        this.blackStatus = i;
    }

    public String getTeacherIP() {
        return this.teacherIP;
    }

    public void setTeacherIP(String str) {
        this.teacherIP = str;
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
}
