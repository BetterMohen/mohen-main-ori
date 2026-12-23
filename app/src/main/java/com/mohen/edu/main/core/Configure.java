package com.mohen.edu.main.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.practice.ClassRoomTestActivity;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.practice.activity.PracticeMainActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class Configure {
    public static final String[] ACHIEVEMENT_QUERY;
    public static final String[] APP_EVERYDAY_TEST;
    public static final String[] APP_LEARN_CIRCLE;
    public static final String[] APP_SYSTEM_EXPLORER;
    public static final String[] APP_SYSTEM_EXPLORER_M5;
    public static final String[] APP_SYSTEM_EXPLORER_NEW;
    public static final String[] APP_SYSTEM_GALLERY;
    public static final String[] APP_SYSTEM_SETTING;
    public static final String[] ASSI_SYSTEM;
    public static final String BATCH_METE;
    public static final String[] BOOK_QUERY;
    public static String BROADCAST_ADDRESS = null;
    public static final String[] BUBUGAO_SYSTEM;
    public static final String BUG_REPORT;
    public static final String CAPTURE_NOTE_METE;
    public static final String CDN_DOWNLOAD_URL = "http://cdn.mo-hen.com/mhcdn/";
    public static final int CHANGE_CHUNK_SIZE = 16;
    public static final String[] COMMON_WRONG;
    public static final String COMPONENT_NAME = "com.mohen.edu.setting";
    public static final String COMPONENT_RECEIVER = "com.mohen.edu.setting.ControlReceiver";
    public static final String COMPOSITION_METE;
    public static String COURSE = null;
    public static final String DATABASE_PATH;
    public static String DEBUG_IP = null;
    public static final int DEV_ID_ANDROID = 3;
    public static final int DEV_ID_DEFAULT = 0;
    public static final int DEV_ID_HELP = 4;
    public static final int DEV_ID_PHONE = 2;
    public static final int DEV_ID_TABLET = 1;
    public static final int DEV_ID_WEB = 5;
    public static final String DIARY_METE;
    public static final String DOWNLOAD_PATH;
    public static final String DOWNLOAD_PATH_DX4_2 = "/mohen/install/";
    public static final String GOOD_NOTE_METE;
    public static final String GUIDANCE_METE;
    public static final String[] HAND_CORRECT_SYSTEM;
    public static final String[] HAND_SETTINGS;
    public static final String[] HANG_APPS;
    public static final String[] HANG_SELF_APPS;
    public static final String[] HOMEWORK_SUBMIT_PHOTO;
    public static final int IMAGE_QUEUE_FRAME_COUNT = 2;
    public static final int IMAGE_QUEUE_FRAME_LENGTH = 2;
    public static final String INTERFACE_CALL;
    public static boolean IS_UDP = false;
    public static final String LESSON_NOTE_METE;
    public static final String[] LIBRARY_ENTER;
    public static final String LIVE_RELEASE_URL = "http://ti.mo-hen.com/mhChat/mpcmd.ashx";
    public static final String LOCAL_PHOTO_METE;
    public static final String[] LOCAL_RESOURCE;
    public static final String LOG_METE;
    public static final String[] MANAGER_DIRECT;
    public static final int MIDDLE_LAUNCHER = 2;
    public static final String[] MIDDLE_PRACTICE;
    public static final String MOHEN;
    public static final String MOHEN_MORE_SHARE;
    public static final String MOHEN_SHARE;
    public static final String[] Manager_DATE;
    public static final String NET_FILE_PATH;
    public static final String NET_MESSAGE_PATH;
    public static final String[] NEW_APPS;
    public static final String[] NEW_CONTROL;
    public static final String[] NEW_CONTROL_BUBUGAO;
    public static final String NEW_DOWNLOAD_PATH;
    public static final String[] NEW_EBOOK;
    public static final String[] NEW_ERROR_BOOK;
    public static final String[] NEW_HELP_ANGLES;
    public static final int NEW_LAUNCHER = 3;
    public static final String[] NEW_LIVE_PROJECT;
    public static final String[] NEW_MEDIA_PLAYER;
    public static final String[] NEW_MICRO_VIDEO;
    public static final String[] NEW_MIND_MANAGER;
    public static final String[] NEW_STORE;
    public static final String NOTE_METE;
    public static final int OLD_LAUNCHER = 1;
    public static final String PERSON_NOTE_METE;
    public static final String PHOTO_GALLERY_METE;
    public static final String PHOTO_METE;
    public static final String[] PHOTO_SYSTEM;
    public static final String PRACTICE_METE;
    public static String REMOTEDESKTOP_ADDRESS = null;
    public static final byte REMOTEDESKTOP_IMAGEDATA_DATA = 3;
    public static final byte REMOTEDESKTOP_IMAGEDATA_END = 5;
    public static final byte REMOTEDESKTOP_IMAGEDATA_HEAD = 2;
    public static final int REMOTEDESKTOP_SCREEN_RANGE_X = 32;
    public static final int REMOTEDESKTOP_SCREEN_RANGE_Y = 32;
    public static final int REMOTEDESKTOP_SCREEN_SIZE = 1;
    public static final int REQ_QR_CODE = 11002;
    public static final String[] RESTRANT_DATE;
    public static final String[] REVISION_BOOK;
    public static final String[] RONGJIE_HOMEWORK;
    public static final String SHARE_PATH;
    public static final String SHEET_METE;
    public static final String SHOTSCREEN_PATH;
    public static final String SYNC_PHOTO_METE;
    public static final String TEMP_PHOTO_METE;
    public static final int UDP_PORT = 21317;
    public static final int UDP_RECEIVE_BUFFER = 40960;
    public static final int UDP_RECEIVE_LENGTH = 4096000;
    public static final String UNINSTALLAPK_BROADCAST = "com.mohen.edu.setting.broadcast.Uninstall_Third_App_Control";
    public static final String[] VACATION_HOMEWORK;
    public static final String VOTE_FILE_METE;
    public static final String[] WISDOM_PRACTICE;
    public static final String XKP_CAP_PATH;
    private static HashMap<Integer, String> answerHashMap = null;
    private static String curDate = null;
    private static UserInfo curLoginUserInfo = null;
    private static String curTime = null;
    private static HashMap<Integer, Integer> hashMap = null;
    public static boolean hideSameScreenOperation = false;
    private static boolean isApply = false;
    public static boolean isContainResourceShare = false;
    public static boolean isDebugForDengBao = false;
    private static boolean isHasInitWhiteData = false;
    public static boolean isKeepStar = false;
    private static boolean isNewEnterLauncher = false;
    public static boolean isNoControl = false;
    public static boolean isOldVersion = false;
    public static boolean isOpenRemindUser = false;
    public static boolean isOpenSameScreen = false;
    public static boolean isOpenSubmitHomework = false;
    private static boolean isPhotoCapture = false;
    public static boolean isS8HasPermission = false;
    public static boolean isSupportProtectEyes = false;
    public static boolean isTeacherControl = false;
    public static final boolean isUserFor8Inch = false;
    public static int nowLauncherType;
    private static PracticeMainActivity nowManagerPractice;
    private static ClassRoomTestActivity nowPracticeActivity;
    public static boolean openLinglongEdu;
    private static long startTime;
    private static Bitmap tempCaptureBitmap;
    private static String userId;
    private static String userKey;
    public static boolean userYouxuePai;
    public static boolean webPracticeConfig;

    static {
        String str = Environment.getExternalStorageDirectory() + "/mohen/";
        MOHEN = str;
        BUG_REPORT = str + "bug_report.txt";
        INTERFACE_CALL = str + "call_interface.txt";
        XKP_CAP_PATH = str + "ckp_capture.jpg";
        String str2 = str + "data/";
        DATABASE_PATH = str2;
        SHOTSCREEN_PATH = str2 + "shotscreen/";
        DOWNLOAD_PATH = str + "install/";
        NEW_DOWNLOAD_PATH = str + "install";
        MOHEN_SHARE = str + "share.txt";
        MOHEN_MORE_SHARE = str + "more_share.txt";
        String str3 = str + "practice/";
        PRACTICE_METE = str3;
        SHEET_METE = str + "sheet/";
        PHOTO_METE = str + "photo/";
        TEMP_PHOTO_METE = str + "photo/temp/";
        LOCAL_PHOTO_METE = str + "photo/local/";
        SYNC_PHOTO_METE = str + "photo/sync/";
        PHOTO_GALLERY_METE = str + "photo/gallery";
        NOTE_METE = str + "note/";
        CAPTURE_NOTE_METE = str + "note/capture/";
        GOOD_NOTE_METE = str + "note/good/";
        LESSON_NOTE_METE = str + "note/lesson/";
        PERSON_NOTE_METE = str + "note/person/";
        COMPOSITION_METE = str + "note/composition/";
        DIARY_METE = str + "note/diary/";
        VOTE_FILE_METE = str + "vote/";
        LOG_METE = str + "log/";
        GUIDANCE_METE = str + "guidance/";
        BATCH_METE = str3 + "batch/";
        SHARE_PATH = str + "share/";
        String str4 = str + "net/";
        NET_FILE_PATH = str4;
        NET_MESSAGE_PATH = str4 + "message/";
        DEBUG_IP = null;
        COURSE = null;
        REMOTEDESKTOP_ADDRESS = "239.0.0.133";
        IS_UDP = true;
        APP_SYSTEM_SETTING = new String[]{"com.android.settings", "com.android.settings.Settings"};
        APP_SYSTEM_EXPLORER = new String[]{"com.android.rk", "com.android.rk.RockExplorer"};
        APP_SYSTEM_EXPLORER_NEW = new String[]{"com.mediatek.filemanager", "com.mediatek.filemanager.FileManagerOperationActivity"};
        APP_SYSTEM_EXPLORER_M5 = new String[]{"com.huawei.hidisk", "com.huawei.hidisk.filemanager.FileManager"};
        APP_SYSTEM_GALLERY = new String[]{"com.android.gallery3d", "com.android.gallery3d.app.Gallery"};
        APP_EVERYDAY_TEST = new String[]{"com.wuhen.everyday.test", "com.wuhen.everyday.test.EverydayPracticeLayoutActivity"};
        APP_LEARN_CIRCLE = new String[]{"com.mohen.edu.learningcircle", "com.mohen.edu.learningcircle.ScrollingActivity"};
        NEW_STORE = new String[]{"com.mohen.edu.store", "com.mohen.edu.store.LoginActivity"};
        NEW_EBOOK = new String[]{"com.mohen.edu.books", "com.mohen.edu.books.MainActivity"};
        LOCAL_RESOURCE = new String[]{"com.mohen.edu.store", "com.mohen.edu.store.LoginActivity"};
        NEW_APPS = new String[]{"com.mohen.edu.apps2", "com.mohen.edu.apps2.MainActivity"};
        NEW_CONTROL = new String[]{"com.mohen.edu.control", "com.mohen.edu.control.LoginActivity"};
        NEW_CONTROL_BUBUGAO = new String[]{"com.mohen.edu.control", "com.mohen.edu.control.AppListActivity"};
        HANG_APPS = new String[]{"com.example.edcationcloud", "com.example.edcationcloud.edcationcloud.activity.DownloadCenterActivity"};
        HAND_SETTINGS = new String[]{"com.hat.settings", "com.hat.settings.SettingsActivity"};
        NEW_MICRO_VIDEO = new String[]{"com.mohen.edu.smicrovideo", "com.mohen.edu.smicrovideo.MainActivity"};
        NEW_MEDIA_PLAYER = new String[]{"com.mohen.edu.videoplayer", "com.mohen.edu.videoplayer.SelectVideoActivity"};
        NEW_HELP_ANGLES = new String[]{"com.help_teens.school", "com.help_teens.school.MainActivity"};
        NEW_MIND_MANAGER = new String[]{"com.mohen.thinkmap", "com.mohen.thinkmap.ui.splash.SplashActivity"};
        NEW_ERROR_BOOK = new String[]{"com.mohen.collect.exercise", "collectexercise.com.lm.MainActivity"};
        NEW_LIVE_PROJECT = new String[]{"com.mohen.student.learn", "com.mohen.student.learn.LauncherActivity"};
        RONGJIE_HOMEWORK = new String[]{"com.xc.rongjie", "com.xc.rongjie.MainActivity"};
        VACATION_HOMEWORK = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.VacationHomeworkActivity"};
        HAND_CORRECT_SYSTEM = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.MohenHandCorrectActivity"};
        HOMEWORK_SUBMIT_PHOTO = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.PhotoHomeworkActivity"};
        ASSI_SYSTEM = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.AssiActivity"};
        PHOTO_SYSTEM = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.SyncPhotoActivity"};
        MANAGER_DIRECT = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.ManagerDirectCarActivity"};
        Manager_DATE = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.ManagerDateActivity"};
        COMMON_WRONG = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.CommonWrongBookActivity"};
        BOOK_QUERY = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.BookQueryActivity"};
        ACHIEVEMENT_QUERY = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.AchievementQueryActivity"};
        WISDOM_PRACTICE = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.WisdomPracticeActivity"};
        MIDDLE_PRACTICE = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.EduYunActivity"};
        HANG_SELF_APPS = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.HangAppsActivity"};
        REVISION_BOOK = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.PersonalLearningActivity"};
        RESTRANT_DATE = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.RestrantDateActivity"};
        LIBRARY_ENTER = new String[]{"com.mohen.edu.main", "com.mohen.edu.main.LibraryActivity"};
        BUBUGAO_SYSTEM = new String[]{"", ""};
        isApply = true;
        isHasInitWhiteData = false;
        isOpenSameScreen = false;
        hideSameScreenOperation = true;
        isOpenRemindUser = false;
        isKeepStar = false;
        isSupportProtectEyes = true;
        isNoControl = false;
        userYouxuePai = true;
        isS8HasPermission = true;
        isDebugForDengBao = false;
        isOldVersion = false;
        isContainResourceShare = true;
        openLinglongEdu = false;
        isOpenSubmitHomework = false;
        nowLauncherType = 3;
        webPracticeConfig = false;
        isTeacherControl = true;
        isPhotoCapture = false;
        curDate = MoHenApplication.moHenSelf.currentDate("yyyy-MM-dd");
        curTime = MoHenApplication.moHenSelf.currentDate("hh:mm:ss");
        curLoginUserInfo = null;
        isNewEnterLauncher = false;
        BROADCAST_ADDRESS = "239.0.0.133";
        startTime = 0L;
        nowPracticeActivity = null;
        nowManagerPractice = null;
        tempCaptureBitmap = null;
    }

    public class PORT {
        public static final int CONNETC_PORT = 21315;
        public static final int DETECT_PORT = 21332;
        public static final int GROUP_SAME_SCREEN_PORT = 21333;
        public static final int MICBLACKBOARD_UDP_PORT = 21322;
        private static final int P = 0;
        public static final int REMOTEDESKTOP_TCP_PORT = 21318;
        public static final int REMOTEDESKTOP_UDP_PORT = 21317;
        public static final int REMOTE_DESKTOP_MIC_PORT = 21311;
        public static final int REMOTE_DESKTOP_PORT = 21320;
        public static final int SHOTSCREEN_UDP_PORT = 21319;

        public PORT() {
        }
    }

    public class COMMAND {
        public static final int OPTION_ADD_ACORE = 113;
        public static final int OPTION_ANWSER = 7;
        public static final int OPTION_ANWSER_MUTIL_CHOICE = 2;
        public static final int OPTION_ANWSER_SINGLE_CHOICE = 1;
        public static final int OPTION_BLACK_SCREEN = 8;
        public static final int OPTION_BROADCAST_CONTROL = 115;
        public static final int OPTION_CANCEL_FILESHARE = 25;
        public static final int OPTION_CLIENT_ACTION_SUBMIT = 117;
        public static final int OPTION_CLIENT_IS_APPLY = 100;
        public static final int OPTION_CLIENT_RECEIVE_VOTE = 120;
        public static final int OPTION_CLIENT_SAME_SCREEN_REQUEST = 118;
        public static final int OPTION_CLIENT_SAME_SCREEN_RESPONSE = 119;
        public static final int OPTION_CLIENT_SHOW = 116;
        public static final int OPTION_COMMIT_ANSWER = 109;
        public static final int OPTION_CONECTED_COLOSED = 125;
        public static final int OPTION_COURSE_NOTE = 104;
        public static final int OPTION_COURSE_NOTE_END = 105;
        public static final int OPTION_DEBUG_FROM_TEACHER = -76;
        public static final int OPTION_FILESHARE = 23;
        public static final int OPTION_FILESHARE_COMPLETE = 24;
        public static final int OPTION_FORBID_INPUT = 51;
        public static final int OPTION_JUMP_TO_BUBUGAO = 64;
        public static final int OPTION_LOCK = 1;
        public static final int OPTION_NOTIFY_REFRESH = 123;
        public static final int OPTION_OPEN_NEW_NOTE = -9;
        public static final int OPTION_OPEN_NEW_PRACTICE = -8;
        public static final int OPTION_OPEN_RRACTICE_CORRECT = -57;
        public static final int OPTION_QIANGDA_SUCCESS = 114;
        public static final int OPTION_RECEIVER = 2;
        public static final int OPTION_RESPONSE_ANWSER = 8;
        public static final int OPTION_SCORE_NOTIFY = -10;
        public static final int OPTION_SELFINFO = 6;
        public static final int OPTION_SEND = 4;
        public static final int OPTION_SERVER_IP = 126;
        public static final int OPTION_SHUTDOWN = -6;
        public static final int OPTION_SUBMIT_SYS_INFO = -16;
        public static final int OPTION_TEACHER_COLSE = 127;
        public static final int OPTION_VERSION = 108;
        public static final int OPTION_VIBRATE = 112;
        public static final int OPTION_WEB_MESSAGE = 50;

        public COMMAND() {
        }
    }

    public class GROUP {
        public static final int GROUP_GROUP = 101;
        public static final int GROUP_GROUP_MEMBER = 103;
        public static final int GROUP_RESPONSE_GROUP = 102;

        public GROUP() {
        }
    }

    public class ANSWER {
        public static final int END_ANSWER = 9;
        public static final int GET_QIANDA = 27;
        public static final int GET_QIANDA_END = 28;
        public static final int QIANDA_ANSWER = 26;
        public static final int RESPONSE_ANSWER = 8;
        public static final int START_ANSWER = 7;

        public ANSWER() {
        }
    }

    public class SHOTSCREEN {
        public static final int IMAGEDATA_DATA = 20;
        public static final int IMAGEDATA_END = 21;
        public static final int IMAGEDATA_HEAD = 19;
        public static final int IMAGEDATA_REQUEST = 22;
        public static final int SHOTSCREEN = 18;

        public SHOTSCREEN() {
        }
    }

    public class MICBLACKBOARD {
        public static final int BACKGROUND_DATA = 11;
        public static final int BACKGROUND_END = 12;
        public static final int BACKGROUND_REQUEST = 13;
        public static final int CHANGE_BACKGROUND = 10;
        public static final int DRAW_BACK = 15;
        public static final int DRAW_CLEAR = 17;
        public static final int DRAW_DATA = 14;
        public static final int DRAW_REDRAW = 16;
        public static final int MIC_BLACKBOARD_CLOSE = 30;
        public static final int MIC_BLACKBOARD_OPEN = 29;

        public MICBLACKBOARD() {
        }
    }

    public class REMOTEDESKTOP {
        public static final int CHANGE_CHUNK_SIZE = 16;
        public static final int IMAGE_QUEUE_FRAME_COUNT = 2;
        public static final int IMAGE_QUEUE_FRAME_LENGTH = 2;
        public static final byte REMOTEDESKTOP_IMAGEDATA_DATA = 3;
        public static final byte REMOTEDESKTOP_IMAGEDATA_END = 5;
        public static final byte REMOTEDESKTOP_IMAGEDATA_HEAD = 2;
        public static final int REMOTEDESKTOP_SCREEN_RANGE_X = 32;
        public static final int REMOTEDESKTOP_SCREEN_RANGE_Y = 32;
        public static final int REMOTEDESKTOP_SCREEN_SIZE = 1;
        public static final int UDP_RECEIVE_BUFFER = 2048;
        public static final int UDP_RECEIVE_LENGTH = 204800;

        public REMOTEDESKTOP() {
        }
    }

    public class SharedPreferencesKeys {
        public static final String APPLICATION = "application";
        public static final String CDN_URL_HEADER = "cdn_url_header";
        public static final String FUNCTION_BROADCAST_SWITCH = "function_broadcast_switch";
        public static final String FUNCTION_CIRCLE_LEARN = "function_circle_learn";
        public static final String FUNCTION_CLASS_CONTROL = "function_class_control";
        public static final String FUNCTION_CLOSE_HUAWEI_MENU = "function_close_huawei_menu";
        public static final String FUNCTION_DAILY_LEARN = "function_daily_learn";
        public static final String FUNCTION_DELETE_CIRCLE = "function_delete_circle";
        public static final String FUNCTION_DELETE_FILE_TIME = "function_delete_file_time";
        public static final String FUNCTION_DIRECT_CAR_SHOW = "function_direct_card";
        public static final String FUNCTION_HAND_CORRECT = "function_hand_correct";
        public static final String FUNCTION_HAS_SET_DELETE_FILE = "function_has_set_delete_file";
        public static final String FUNCTION_HAS_SET_MODULE_ADDR = "function_has_set_module_addr";
        public static final String FUNCTION_HIDE_CORRECT = "function_hide_correct";
        public static final String FUNCTION_HIDE_WIFI_SETTINGS = "function_hide_wifi_settings";
        public static final String FUNCTION_LOCK_ACCOUNT = "function_lock_account";
        public static final String FUNCTION_MANUAL_SET_HAND = "function_manual_set_hand";
        public static final String FUNCTION_MODULE_ADDR_DATA = "function_module_addr_data";
        public static final String FUNCTION_NOT_ALLOW_WIFI_TIMES = "function_not_allow_wifi_times";
        public static final String FUNCTION_OPEN_LIEV = "function_open_live";
        public static final String FUNCTION_RELATED_HARDWARE = "function_related_hardware";
        public static final String FUNCTION_RESTRANT_DATE = "function_restrant_date";
        public static final String FUNCTION_SET_APPLICATION = "function_set_application";
        public static final String FUNCTION_SET_BROADCAST_IP = "function_set_broadcast_ip";
        public static final String FUNCTION_SET_BROWSWER = "function_set_browser";
        public static final String FUNCTION_SET_DEFINE_RESOURCE = "function_set_define_resource";
        public static final String FUNCTION_SET_DELETE_FILE_CONFIG = "function_delete_file_config";
        public static final String FUNCTION_SET_ILLEGAL_FILE = "function_illegal_file";
        public static final String FUNCTION_SET_WIFI = "function_set_wifi";
        public static final String FUNCTION_SHOW_VIDEO = "function_show_video";
        public static final String FUNCTION_SUPPORT_CAP_CLEAN = "function_support_cap_clean";
        public static final String FUNCTION_SUPPORT_DONGGUAN_RESOURCE = "function_support_dong_guan_resource";
        public static final String FUNCTION_SUPPORT_HOME_MODEL = "function_support_home_model";
        public static final String FUNCTION_SUPPORT_SWITCH_SCHOOL = "function_support_switch_school";
        public static final String FUNCTION_UNUSE_WIFI_MANAGER = "function_unuse_wifi_manager";
        public static final String FUNCTION_USE_WEN_XUE = "function_use_wen_xue";
        public static final String FUNCTION_VACATION_SHOW = "function_vacation_show";
        public static final String FUNCTION_VIDEO_SWITCH = "function_video_switch";
        public static final String FUNCTION_WRONG_BOOK_SWITCH = "function_wrong_book_switch";
        public static final String IPADDRESS_PRE = "ip_address_pre";
        public static final String KNOWLEDGE_UUID = "knowledge_uuid";
        public static final String LIMIT_SETTINGS = "limit_settings";
        public static final String LOGIN_RANGE = "login_range";
        public static final String MAIN_PREFERENCE = "mohen";
        public static final String MAIN_SHARE = "mohen_shared";
        public static final String PASSWORD = "password";
        public static final String PHONE_LOGOUT_MESSAGE = "phone_logout_message";
        public static final String PHONE_USER_KEY_TEMP = "phone_user_key_temp";
        public static final String REMENBER = "remember";
        public static final String SCHOOL_ID = "school_id";
        public static final String SETTINGS_LOGO = "settings_logo";
        public static final String TEACHER_IP = "teacher_ip";
        public static final String USEFUL_CLOUD_URL = "useful_cloud_url";
        public static final String USER_ENCODER_DATA = "user_encoder_data";
        public static final String USER_NUMBER = "user_number";
        public static final String VPN_IP_ADDRESS = "vpn_ip_address";
        public static final String VPN_IP_DOMIN = "vpn_ip_domin";

        public SharedPreferencesKeys() {
        }
    }

    public class BroadcastKey {
        public static final String AUTO_CREATE_ANSWER_COMMIT = "auto create answer commit";
        public static final String BROADCAST_CLOSE_SWITCH_BUBUGAO = "broadcast_close_switch_bubugao";
        public static final String BROADCAST_RECEIVE_CLASS_NOTE = "broadcast_receive_class_note";
        public static final String BROADCAST_RECEIVE_HOMEWORK = "broadcast_receive_homework";
        public static final String BROADCAST_SHOW_SWITCH_BUBUGAO = "broadcast_show_switch_bubugao";
        public static final String BROADCAST_UPDATE_CLASS_INFO = "broadcast_update_class_info";
        public static final String BROADCAST_UPDATE_LOGIN_RANGE = "broadcast_update_login_range";
        public static final String CONNECT_TEACHER_MACHINE = "connect_teacher_machine";
        public static final String DEFINE_ACTION_FORCE_LOGOUT = "define_action_force_logout";
        public static final String DEFINE_ACTION_LOGIN = "define_action_login";
        public static final String DEFINE_ACTION_LOGOUT = "define_action_logout";
        public static final String DEFINE_ACTION_USER_LOGIN_RESULT = "define_action_user_login_result";
        public static final String DISCONNECT_TEACHER_MACHINE = "disconnect_teacher_machine";
        public static final String END_TO_CAPTURE_SCREEN = "end_to_capture_screen";
        public static final String END_TO_LOCK_SCREEN = "end_to_lock_screen";
        public static final String FORCE_COMMIT_ANSWER = "force commit answer to teacher";
        public static final String INSTALLAPK_BROADCAST = "com.mohen.edu.setting.broadcast.Install_Third_App_Control";
        public static final String LING_CHUANG_ACTION_DISABLE_BACK = "com.linspirer.edu.disableback";
        public static final String LING_CHUANG_ACTION_DISABLE_HOME = "com.linspirer.edu.disablehome";
        public static final String LING_CHUANG_ACTION_DISABLE_RECENT = "com.linspirer.edu.disablerecent";
        public static final String LING_CHUANG_ACTION_ENABLE_BACK = "com.linspirer.edu.enableback";
        public static final String LING_CHUANG_ACTION_ENABLE_HOME = "com.linspirer.edu.enablehome";
        public static final String LING_CHUANG_ACTION_ENABLE_RECENT = "com.linspirer.edu.enablerecent";
        public static final String LING_CHUANG_ACTION_HOME = "com.linspirer.edu.homeaction";
        public static final String LING_CHUANG_ACTION_INIT_USER_OK = "com.android.launcher3.mdm.INIT_USER_OK";
        public static final String LING_CHUANG_ACTION_LOGOUT = "com.linspirer.edu.logout";
        public static final String LING_CHUANG_ACTION_OPEN_ADMIN = "com.android.launcher3.mdm.OPEN_ADMIN";
        public static final String LING_CHUANG_ACTION_SHUT_DOWN = "com.linspirer.edu.shutdown";
        public static final String LING_CHUNAG_ACTION_LOGIN_FINISH = "com.linspirer.edu.loginapkfinish";
        public static final String LOGO_CHANGED_SETTINGS_BROADCAST = "logo_changed_settings_broadcast";
        public static final String MODULE_CHANGED_BROADCAST = "module_changed_broadcast";
        public static final String MOHEN_START_LAUNCHER = "mohen_start_launcher";
        public static final String READY_TO_CAPTURE_SCREEN = "ready_to_capture_screen";
        public static final String READY_TO_LOCK_SCREEN = "ready_to_lock_screen";

        public BroadcastKey() {
        }
    }

    public static boolean isApply() {
        return isApply;
    }

    public static void setApply(boolean z) {
        isApply = z;
    }

    public static boolean isHasInitWhiteData() {
        return isHasInitWhiteData;
    }

    public static void setHasInitWhiteData(boolean z) {
        isHasInitWhiteData = z;
    }

    public static boolean isTeacherControl() {
        return isTeacherControl;
    }

    public static void setTeacherControl(boolean z) {
        isTeacherControl = z;
    }

    public static boolean isPhotoCapture() {
        return isPhotoCapture;
    }

    public static void setPhotoCapture(boolean z) {
        isPhotoCapture = z;
    }

    public static void refreshSystemTime() {
        curDate = MoHenApplication.moHenSelf.currentDate("yyyy-MM-dd");
        curTime = MoHenApplication.moHenSelf.currentDate("hh:mm:ss");
    }

    public static String getCurDate() {
        return curDate;
    }

    public static void setCurDate(String str) {
        curDate = str;
    }

    public static String getCurTime() {
        return curTime;
    }

    public static void setCurTime(String str) {
        curTime = str;
    }

    public static HashMap<Integer, Integer> getHashMap() {
        return hashMap;
    }

    public static void setHashMap(HashMap<Integer, Integer> map) {
        hashMap = map;
    }

    public static HashMap<Integer, String> getAnswerHashMap() {
        return answerHashMap;
    }

    public static void setAnswerHashMap(HashMap<Integer, String> map) {
        answerHashMap = map;
    }

    public static int getRandom(int i) {
        return (int) (Math.random() * ((double) i));
    }

    public static String getRandomUUID() {
        return UUID.randomUUID().toString();
    }

    public static UserInfo getCurLoginUserInfo() {
        return curLoginUserInfo;
    }

    public static void setCurLoginUserInfo(UserInfo userInfo) {
        curLoginUserInfo = userInfo;
    }

    public static boolean isNewEnterLauncher() {
        return isNewEnterLauncher;
    }

    public static void setNewEnterLauncher(boolean z) {
        isNewEnterLauncher = z;
    }

    public static String getURLValueByName(String str, String str2) {
        for (String str3 : str.substring(str.indexOf("?") + 1).split("&")) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3.replace(str2 + LatexConstant.EQUAL, "");
            }
            String[] strArrSplit = str3.split(LatexConstant.EQUAL);
            if (str2.equalsIgnoreCase(strArrSplit[0])) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public static String getURIValueByName(String str, String str2) {
        return Uri.parse(str).getQueryParameter(str2);
    }

    public static String transferUrl(String str) {
        return URLEncoder.encode(str);
    }

    public static String getLocalAddr(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        cursorQuery.moveToFirst();
        return cursorQuery.getString(cursorQuery.getColumnIndex("baseUrl"));
    }

    public static long getStartTime() {
        return startTime;
    }

    public static void setStartTime(long j) {
        startTime = j;
    }

    public static int getSpendTime(long j) {
        if (j <= getStartTime()) {
            return 0;
        }
        return (int) ((j - getStartTime()) / 1000);
    }

    public static String getRandomString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(((int) (Math.random() * 10.0d)) + "");
        }
        return sb.toString();
    }

    public static String getUserKey() {
        return userKey;
    }

    public static void setUserKey(String str) {
        userKey = str;
    }

    public static String getUserId() {
        return userId;
    }

    public static void setUserId(String str) {
        userId = str;
    }

    public static boolean isPad(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static int getDevId(Context context) {
        return isPad(context) ? 1 : 2;
    }

    public static Intent createExplicitFromImplicitIntent(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        ResolveInfo resolveInfo = listQueryIntentServices.get(0);
        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static ClassRoomTestActivity getNowPracticeActivity() {
        return nowPracticeActivity;
    }

    public static void setNowPracticeActivity(ClassRoomTestActivity classRoomTestActivity) {
        nowPracticeActivity = classRoomTestActivity;
    }

    public static PracticeMainActivity getNowManagerPractice() {
        return nowManagerPractice;
    }

    public static void setNowManagerPractice(PracticeMainActivity practiceMainActivity) {
        nowManagerPractice = practiceMainActivity;
    }

    public static Bitmap getTempCaptureBitmap() {
        return tempCaptureBitmap;
    }

    public static void setTempCaptureBitmap(Bitmap bitmap) {
        tempCaptureBitmap = bitmap;
    }
}
