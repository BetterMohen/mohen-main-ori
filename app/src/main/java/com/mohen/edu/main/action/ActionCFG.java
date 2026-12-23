package com.mohen.edu.main.action;

/* JADX INFO: loaded from: classes.dex */
public class ActionCFG {
    public static final int type_action = 30;
    public static final int type_action_app = 302;
    public static final int type_action_broad = 303;
    public static final int type_action_doc = 306;
    public static final int type_action_everyday_test = 310;
    public static final int type_action_hit = 301;
    public static final int type_action_note = 305;
    public static final int type_action_other = 300;
    public static final int type_action_photo = 308;
    public static final int type_action_photo_self = 309;
    public static final int type_action_qiang = 304;
    public static final int type_action_setting = 341;
    public static final int type_action_video = 307;
    public static final int type_action_write = 320;

    public static class Action {
        public static final String myCmd = "Report";

        public static class addReport {
            public static final String PARAM1 = "name";
            public static final String PARAM2 = "v1";
            public static final String PARAM3 = "v2";
            public static final String PARAM4 = "kid";
            public static final String PARAM5 = "sid";
            public static final String PARAM6 = "type";
            public static final String PARAM7 = "cfg";
            public static final String myMode = "addReport";
        }

        public static class uploadReport {
            public static final String myMode = "uploadReport";
        }
    }

    public static class BroadcastType {
        public static final String _NAME = "广播";
        public static final int type_action_broadcast = 303;
    }

    public static class DocType {
        public static final String _NAME = "文档";
        public static final int type_action_doc = 306;
    }

    public static class NoteType {
        public static final String _CLASS_NOTE_NAME = "课堂笔记";
        public static final String _COMPOSITION_NOTE_NAME = "作文本";
        public static final String _PERSON_NOTE_NAME = "个人笔记";
        public static final String _SCREENCAP_NOTE_NAME = "截屏笔记";
        public static final int type_action_note = 305;
    }

    public static class OtherType {
        public static final String _NAME_ACHIEVEMENT = "个人成就";
        public static final String _NAME_CUOTI = "错题本";
        public static final String _NAME_EDU_RESOURCE = "教育资源网";
        public static final String _NAME_GEXING = "个性化学习";
        public static final String _NAME_GUIDENCE = "导学案";
        public static final String _NAME_HOMEWORK = "家庭作业";
        public static final String _NAME_MIND = "思维导图";
        public static final String _NAME_MOHEN_WEIKE = "墨痕微课";
        public static final String _NAME_SCREEN_OFF = "黑屏";
        public static final String _NAME_SCREEN_ON = "亮屏";
        public static final String _NAME_SHOW = "展示";
        public static final String _NAME_SUITANG = "随堂测试";
        public static final String _NAME_TAI_WEIKE = "泰微课";
        public static final String _NAME_VOTE = "投票";
        public static final String _NAME_WENXUE = "问学系统";
        public static final String _NAME_YUN_EDU = "中小学云平台";
        public static final int type_action_other = 300;
    }

    public static class PhotoType {
        public static final String _NAME = "照相机";
        public static final int type_action_photo = 308;
    }

    public static class QiangdaType {
        public static final String _NAME = "抢答";
        public static final int type_action_qiangda = 304;
    }

    public static class UseAppType {
        public static final String _NAME = "第三方应用";
        public static final int type_action_app = 302;
    }

    public static class VideoType {
        public static final String _NAME = "视频";
        public static final int type_action_video = 307;
    }
}
