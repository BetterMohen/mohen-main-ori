package com.mohen.edu.main.util;

import android.content.Context;
import com.mohen.edu.main.server.CommandService;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectCheckUtils {
    private CheckCallback mCallback;
    private Context mContext;

    public interface CheckCallback {
        void networkNotAvaliable();

        void unknownError(String str);
    }

    public void setCheckCallback(CheckCallback checkCallback) {
        this.mCallback = checkCallback;
    }

    public ConnectCheckUtils(Context context) {
        this.mContext = context;
    }

    public void check() {
        try {
            if (!ToolsUtil.networkIsAvaliable(this.mContext)) {
                CheckCallback checkCallback = this.mCallback;
                if (checkCallback != null) {
                    checkCallback.networkNotAvaliable();
                    return;
                }
                return;
            }
            IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.CommandService", CommandService.class);
        } catch (Exception e) {
            e.printStackTrace();
            CheckCallback checkCallback2 = this.mCallback;
            if (checkCallback2 != null) {
                checkCallback2.unknownError(e.getMessage());
            }
        }
    }
}
