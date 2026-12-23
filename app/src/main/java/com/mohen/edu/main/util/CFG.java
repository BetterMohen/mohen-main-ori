package com.mohen.edu.main.util;

/* JADX INFO: loaded from: classes2.dex */
public class CFG {
    public static final String CID = "cid";
    public static final String CMD = "cmd";
    public static final String KEY = "key";
    public static final String MODE = "mode";
    public static final String RID = "rid";
    public static final String _DEFAULT_APPLICATION = "home";
    public static final String _DEFAULT_CLOUD = "cloud";
    public static final String _DEFINE_DEFAULT_APPLICATION = "home";
    public static final String _NULL = "";
    public static final String key = "thisismohenkeyen";

    public static class CLASS_SPACE {
        public static final String myCmd = "ClassSpace";

        public static class deleteNode {
            public static final String PARAM1 = "ids";
            public static final String myMode = "deleteNode";
        }

        public static class downloadByFid {
            public static final String PARAM1 = "id";
            public static final String myMode = "downloadByFid";
        }

        public static class downloadExamPic {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "_getFileToken";
            public static final String myMode = "downloadExamPic";
        }

        public static class getClassDoc {
            public static final String PARAM1 = "cid";
            public static final String PARAM2 = "top";
            public static final String PARAM3 = "type";
            public static final String PARAM4 = "date";
            public static final String myMode = "getClassDoc";
        }

        public static class getMarkExam {
            public static final String PARAM1 = "mark";
            public static final String myMode = "getMarkExam";
        }

        public static class getMyDoc {
            public static final String PARAM1 = "type";
            public static final String PARAM2 = "top";
            public static final String PARAM3 = "date";
            public static final String PARAM4 = "flag";
            public static final String PARAM5 = "len";
            public static final String PARAM6 = "startID";
            public static final String PARAM7 = "subid";
            public static final int exam_and_note = 7;
            public static final int flag_common = 0;
            public static final int flag_homework = 1;
            public static final int micro_video = 9;
            public static final String myMode = "getMyDoc";
            public static final int not_apk_exam = 0;
            public static final int not_apk_video_exam = 3;
            public static final int note = 8;
            public static final int only_apk = 1;
            public static final int only_exam = 4;
            public static final int only_video = 2;
        }

        public static class getMyHomework {
            public static final String myMode = "getMyHomework";
        }

        public static class getNode {
            public static final String PARAM1 = "id";
            public static final String myMode = "getNode";
        }

        public static class markExam {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "mark";
            public static final String myMode = "markExam";
        }

        public static class pubExam {
            public static final String PARAM1 = "cid";
            public static final String PARAM2 = "name";
            public static final String PARAM3 = "kpath";
            public static final String PARAM4 = "subid";
            public static final String myMode = "pubExam";
        }

        public static class setAnswer {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "ans";
            public static final String PARAM3 = "type";
            public static final String myMode = "setAnswer";
        }

        public static class subAnswer {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "cfg";
            public static final String PARAM3 = "file";
            public static final String PARAM4 = "type";
            public static final String PARAM5 = "solution";
            public static final int _TYPE_JSON = 2;
            public static final int _TYPE_LOCUS = 0;
            public static final int _TYPE_PHOTO = 1;
            public static final int _TYPE_TOTAL = 3;
            public static final String myMode = "subAnswer";
        }

        public static class subEach {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "type";
            public static final String PARAM3 = "file";
            public static final int TYPE_NEW = 1;
            public static final int TYPE_OLD = 0;
            public static final String myMode = "subEach";
        }
    }

    public static class CLOUD {
        public static final String myCmd = "Cloud";

        public static class applykey {
            public static final String myMode = "applykey";
        }

        public static class getTaiWK {
            public static final String PARAM1 = "id";
            public static final String myMode = "getTaiWK";
        }
    }

    public static class GROUP {
        public static final String myCmd = "Group";

        public static class getMyGroup {
            public static final String myMode = "getMyGroup";
        }

        public static class getMyRank {
            public static final int ORDER_BY_DAY = 1;
            public static final int ORDER_BY_WEEK = 2;
            public static final int ORDER_TOTAL = 0;
            public static final String PARAM1 = "type";
            public static final String myMode = "getMyRank";
        }
    }

    public static class LOG {
        public static final String myCmd = "Log";

        public static class SubLogStu {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "ck";
            public static final String PARAM3 = "_uuid";
            public static final String myMode = "SubLogStu";
        }

        public static class add {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "name";
            public static final String PARAM3 = "filename";
            public static final String PARAM4 = "type";
            public static final String PARAM5 = "value";
            public static final String PARAM6 = "durable";
            public static final String PARAM7 = "x";
            public static final String PARAM8 = "y";
            public static final String PARAM9 = "info";
            public static final String myMode = "add";
        }
    }

    public static class Load {
        public static final String PARAM1 = "package";
        public static final String PARAM2 = "vname";
        public static final String PARAM3 = "self";
        public static final String PARAM4 = "path";
        public static final String PARAM5 = "vcode";
        public static final String PARAM6 = "_getFileToken";
        public static final String checkMode = "getAPK";
        public static final String downloadMode = "downStu";
        public static final String loadCmd = "Load";
    }

    public static class MSG {
        public static final String myCmd = "Msg";

        public static class GetMsg {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "cid";
            public static final String myMode = "GetMsg";
        }

        public static class GetSetMsg {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "type";
            public static final String myMode = "GetSetMsg";
        }

        public static class PubMsg {
            public static final String PARAM1 = "cid";
            public static final String PARAM2 = "type";
            public static final String PARAM3 = "kid";
            public static final String PARAM4 = "tag";
            public static final String PARAM5 = "info";
            public static final String PARAM6 = "file";
            public static final String PARAM7 = "uuid";
            public static final int PubTypeClass = 1;
            public static final int PubTypeGrade = 2;
            public static final int PubTypeGroup = 0;
            public static final int PubTypeSchool = 3;
            public static final String myMode = "PubMsg";
        }

        public static class SetMsg {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "type";
            public static final String PARAM3 = "set";
            public static final int SetMsgSetCancel = 0;
            public static final int SetMsgSetOk = 1;
            public static final int SetMsgTypeGoodJob = 0;
            public static final int SetMsgTypeSave = 1;
            public static final String myMode = "SetMsg";
        }

        public static class download {
            public static final String PARAM1 = "id";
            public static final String myMode = "download";
        }
    }

    public static class MYSPACE {
        public static final String myCmd = "MySpace";

        public static class deleteNode {
            public static final String PARAM1 = "ids";
            public static final String myMode = "deleteNode";
        }

        public static class download {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "type";
            public static final String PARAM3 = "_getFileToken";
            public static final int TYPE_THRUMB = 1;
            public static final String myMode = "download";
        }

        public static class getChild {
            public static final String PARAM1 = "pid";
            public static final String myMode = "getChild";
        }

        public static class getEssayRoot {
            public static final String myMode = "getEssayRoot";
        }

        public static class getNotes {
            public static final String PARAM1 = "subid";
            public static final String myMode = "getNotes";
        }

        public static class getPages {
            public static final String PARAM1 = "id";
            public static final String myMode = "getPages";
        }

        public static class getPhotoNoteRoot {
            public static final String myMode = "getPhotoNoteRoot";
        }

        public static class getPicNoteRoot {
            public static final String PARAM1 = "subid";
            public static final String myMode = "getPicNoteRoot";
        }

        public static class move {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "ids";
            public static final String myMode = "move";
        }

        public static class newFolder {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "id";
            public static final String myMode = "newFolder";
        }

        public static class newNote {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "type";
            public static final String PARAM3 = "subid";
            public static final String PARAM4 = "uuid";
            public static final String myMode = "newNote";
        }

        public static class publish {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "subid";
            public static final String PARAM3 = "kpath";
            public static final String PARAM4 = "ids";
            public static final String PARAM5 = "type";
            public static final String myMode = "publish";
        }

        public static class reName {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "id";
            public static final String myMode = "reName";
        }

        public static class upload {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "upload_uuid";
            public static final String PARAM3 = "filename";
            public static final String PARAM4 = "MD5";
            public static final String PARAM5 = "file";
            public static final String PARAM6 = "_uuid";
            public static final String myMode = "upload";
        }

        public static class uploadNote {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "id";
            public static final String PARAM3 = "MD5";
            public static final String PARAM4 = "file";
            public static final String PARAM5 = "uuid";
            public static final String myMode = "uploadNote";
        }

        public static class uploadWK {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "kpath";
            public static final String PARAM3 = "filename";
            public static final String PARAM4 = "ids";
            public static final String PARAM5 = "sub";
            public static final String PARAM6 = "kpath";
            public static final String PARAM7 = "upload_uuid";
            public static final String PARAM8 = "MD5";
            public static final String myMode = "uploadWK";
        }
    }

    public static class Manage {
        public static final String ManageCmd = "Manage";
        public static final String ManageMode = "getAppRules";
    }

    public static class OTHER {
        public static final String myCmd = "Other";

        public static class DownLoadByToken {
            public static final String PARAM1 = "code";
            public static final String PARAM2 = "fileToken";
            public static final String myMode = "DownLoadByToken";
        }
    }

    public static class SCHOOL {
        public static final String myCmd = "School";

        public static class GetSchoolLive {
            public static final String myMode = "GetSchoolLive";
        }

        public static class GetScreen {
            public static final String PARAM1 = "cid";
            public static final String PARAM2 = "key";
            public static final String PARAM3 = "tick";
            public static final String myMode = "GetScreen";
        }

        public static class cfg {
            public static final String PARAM1 = "txt";
            public static final String myMode = "cfg";
        }

        public static class deleteNode {
            public static final String PARAM1 = "ids";
            public static final String myMode = "deleteNode";
        }

        public static class getChild {
            public static final String PARAM1 = "type";
            public static final String myMode = "getChild";
        }

        public static class getClasslist {
            public static final String myMode = "getClasslist";
        }

        public static class getContacters {
            public static final String PARAM1 = "key";
            public static final String myMode = "getContacters";
        }

        public static class getKnowList {
            public static final String PARAM1 = "sub";
            public static final String PARAM2 = "grade";
            public static final String myMode = "getKnowList";
        }

        public static class getMyBindCode {
            public static final String myMode = "getMyBindCode";
        }

        public static class getMyInfo {
            public static final String myMode = "getMyInfo";
        }

        public static class getRoot {
            public static final String PARAM1 = "mac";
            public static final String myMode = "getRoot";
        }

        public static class getSetting {
            public static final String myMode = "getSetting";
        }

        public static class getTime {
            public static final String myMode = "getTime";
        }

        public static class login {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "pwd";
            public static final String PARAM3 = "_ck";
            public static final String PARMA4 = "_timer";
            public static final String myMode = "login";
        }

        public static class moveStudent {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "ids";
            public static final String myMode = "moveStudent";
        }

        public static class newClass {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "grade";
            public static final String myMode = "newClass";
        }

        public static class newUser {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "name";
            public static final String PARAM3 = "number";
            public static final String PARAM4 = "pwd";
            public static final String PARAM5 = "sex";
            public static final String PARAM6 = "type";
            public static final String myMode = "newUser";
        }

        public static class reName {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "id";
            public static final String myMode = "reName";
        }

        public static class setFavClass {
            public static final String PARAM1 = "type";
            public static final String PARAM2 = "id";
            public static final String myMode = "setFavClass";
        }

        public static class setMyInfo {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "txt";
            public static final String PARAM3 = "pwd";
            public static final String PARAM4 = "npwd";
            public static final String myMode = "setMyInfo";
        }

        public static class subDevice {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "info";
            public static final String myMode = "subDevice";
        }
    }

    public static class SCHOOL_SPACE {
        public static final String myCmd = "SchoolSpace";

        public static class deleteNode {
            public static final String PARAM1 = "ids";
            public static final String myMode = "deleteNode";
        }

        public static class download {
            public static final String PARAM1 = "id";
            public static final String myMode = "download";
        }

        public static class getChild {
            public static final String PARAM1 = "pid";
            public static final String myMode = "getChild";
        }

        public static class move {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "ids";
            public static final String myMode = "move";
        }

        public static class newFolder {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "id";
            public static final String myMode = "newFolder";
        }

        public static class publish {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "subid";
            public static final String PARAM3 = "ids";
            public static final String PARAM4 = "type";
            public static final String myMode = "publish";
        }

        public static class reName {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "id";
            public static final String myMode = "reName";
        }

        public static class upload {
            public static final String PARAM1 = "pid";
            public static final String PARAM2 = "upload_uuid";
            public static final String PARAM3 = "filename";
            public static final String PARAM4 = "MD5";
            public static final String myMode = "upload";
        }
    }

    public static class Sync {
        public static final String SyncCmd = "Sync";
        public static final String SyncDomin = "domain";
        public static final String SyncMode = "SyncIP";
    }

    public static class SyncIPExt {
        public static final String SyncCmd = "Sync";
        public static final String SyncDomin = "domain";
        public static final String SyncMode = "SyncIPExt";
        public static final String useDominLogin = "userDominLogin";
    }

    public static class Third {
        public static final String cmd = "Third";
        public static final String domain = "domain";
        public static final String mode = "MHLogin";
        public static final String num = "num";
        public static final String pwd = "pwd";
    }

    public static class Ti {
        public static final String PARAM1 = "key";
        public static final String PARAM2 = "type";
        public static final String cmd = "Ti";
        public static final String mode = "getAllKnowPoint";
    }

    public static class VOTE {
        public static final String myCmd = "Vote";

        public static class getVoteInfo {
            public static final String PARAM1 = "id";
            public static final String myMode = "getVoteInfo";
        }

        public static class getVotes {
            public static final String PARAM1 = "type";
            public static final String PARAM2 = "cid";
            public static final String PARAM3 = "startid";
            public static final String PARAM4 = "len";
            public static final String PARAM5 = "date";
            public static final String myMode = "getVotes";
        }

        public static class setVote {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "flag";
            public static final String myMode = "setVote";
        }

        public static class vote {
            public static final String PARAM1 = "id";
            public static final String PARAM2 = "index";
            public static final String PARAM3 = "count";
            public static final String myMode = "Vote";
        }
    }
}
