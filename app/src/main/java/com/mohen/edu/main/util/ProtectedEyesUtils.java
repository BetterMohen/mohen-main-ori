package com.mohen.edu.main.util;

import com.mohen.edu.main.application.MoHenApplication;

/* JADX INFO: loaded from: classes2.dex */
public class ProtectedEyesUtils {
    public static final String BRAODCAST_CHANGED_UI_MODEL = "broadcast_changed_ui_model";
    public static final String KEY_UI_MODEL = "key_ui_model";
    public static final int UI_MODEL_NORMAL = 0;
    public static final int UI_MODEL_PROTECT_EYE = 1;

    public static void setUIModel(int i) {
        MoHenApplication.moHenSelf.getSharedEditor().putInt(KEY_UI_MODEL, i).commit();
    }

    public static int getUIMode() {
        return MoHenApplication.moHenSelf.getSharedPreferences().getInt(KEY_UI_MODEL, 0);
    }
}
