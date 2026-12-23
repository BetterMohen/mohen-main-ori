package com.mohen.edu.main.sync.write;

/* JADX INFO: loaded from: classes2.dex */
public class SyncWriteConfig {
    private static String SYNC_WRITE_HOST = null;
    public static final int SYNC_WRITE_PORT = 6789;

    public static class SyncWriteCmd {
        public static final int FLAG_ALLOW_WRITE = 0;
        public static final int FLAG_FORBID_WRITE = 1;
        public static final int FLAG_HAND_CLEAR = 3;
        public static final int FLAG_HAND_CLOSE = 1;
        public static final int FLAG_HAND_DATA = 0;
        public static final int FLAG_HAND_ERASER = 2;
        public static final int FLAG_WRITE_DATA = 2;
        public static final int FLAG_WRITE_ERASER = 3;
    }

    public static String getSYNC_WRITE_HOST() {
        return SYNC_WRITE_HOST;
    }

    public static void setSYNC_WRITE_HOST(String str) {
        SYNC_WRITE_HOST = str;
    }
}
