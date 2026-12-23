package com.mohen.practice.cfg;

import android.content.Context;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class Config {
    public static final int OPEN_TYPE_APP = 2;
    public static final int OPEN_TYPE_CEF = 1;
    public static final int OPEN_TYPE_NET = 0;
    public static boolean closeWrite = false;
    public static boolean debug = false;

    public static boolean isPad(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public class BroadcastKey {
        public static final String AUTO_CREATE_ANSWER_COMMIT = "auto create answer commit";
        public static final String FORCE_COMMIT_ANSWER = "force commit answer to teacher";

        public BroadcastKey() {
        }
    }

    public class getTiInfo {
        public static final String cmd = "cmd";
        public static final String cmd_value = "Space";
        public static final String cmd_value_from_zhihui = "ClassSpace";
        public static final String id = "id";
        public static final String key = "key";
        public static final String mode = "mode";
        public static final String mode_value = "getMyDoc";

        public getTiInfo() {
        }
    }

    public class getCdnPracticeFileUrl {
        public static final String _app = "_app";
        public static final String _app_value = "mhChat";
        public static final String _app_value_from_zhihui = "/home";
        public static final String _page = "_page";
        public static final String _page_value = "mpcmd.ashx";
        public static final String cmd = "cmd";
        public static final String cmd_value = "Space";
        public static final String cmd_value_from_zhihui = "ClassSpace";
        public static final String file_suffix = ".dat";
        public static final String id = "id";
        public static final String key = "key";
        public static final String mode = "mode";
        public static final String mode_value = "downloadByFid";

        public getCdnPracticeFileUrl() {
        }
    }

    public class getServerTime {
        public static final String cmd = "cmd";
        public static final String cmd_value = "Third";
        public static final String cmd_value_from_zhihui = "School";
        public static final String mode = "mode";
        public static final String mode_value = "getTime";
        public static final String rid = "rid";

        public getServerTime() {
        }
    }

    public class submitAnswer {
        public static final String cmd = "cmd";
        public static final String cmd_value = "Space";
        public static final String cmd_value_from_zhihui = "ClassSpace";
        public static final String file = "file";
        public static final String id = "id";
        public static final String key = "key";
        public static final String mode = "mode";
        public static final String mode_value = "subAnswer";
        public static final String rid = "rid";
        public static final String type = "type";

        public submitAnswer() {
        }
    }

    public class openAPI {
        public static final String cmd = "cmd";
        public static final String cmd_value = "openAPI";
        public static final String file = "file";
        public static final String key = "key";
        public static final String mode = "mode";
        public static final String mode_value = "getObject";

        public openAPI() {
        }
    }

    public static String transferUrl(String text) {
        return URLEncoder.encode(text);
    }

    public static String getRandomString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(((int) (Math.random() * 10.0d)) + "");
        }
        return sb.toString();
    }
}
