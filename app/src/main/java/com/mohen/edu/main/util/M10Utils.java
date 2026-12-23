package com.mohen.edu.main.util;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.gson.Gson;
import com.mohen.edu.main.util.secret.Params;
import com.mohen.edu.main.util.secret.Result;
import com.mohen.edu.main.util.secret.Results;
import com.mohen.edu.main.util.secret.SecureClient;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class M10Utils {
    public static final String AUTH = "com.mohen.edu.setting.provider";

    public static Bundle executeMohenApi(Context context, String str, Object obj) {
        Log.d("RemoteMic", "executeMohenApi: " + str + " " + obj);
        try {
            Result<Bundle> resultFromBundle = Results.fromBundle(new SecureClient(context).callSys(new Params(str, new Gson().toJsonTree(obj))));
            boolean z = resultFromBundle.success;
            Bundle bundle = resultFromBundle.data;
            Log.d("RemoteMic", str + ": " + z);
            return bundle;
        } catch (JSONException unused) {
            Log.d("RemoteMic", "executeMohenApi: JSONException");
            return new Bundle();
        } catch (Exception e) {
            Log.d("RemoteMic", "runtimeException " + e.getMessage().toString());
            throw new RuntimeException(e);
        }
    }

    public static void m9InstallAppSilently(Context context, String str) {
        executeMohenApi(context, "installApp", str);
    }

    public static void m9UninstallAppSilently(Context context, String str) {
        executeMohenApi(context, "uninstallApp", str);
    }
}
