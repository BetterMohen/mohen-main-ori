package com.mohen.edu.main.util.secret;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class Results {
    public static Result<Bundle> fromBundle(Bundle bundle) {
        if (!bundle.getBoolean("result", false)) {
            return Result.fail(bundle.getString("error", "unknown error"));
        }
        return Result.ok(bundle);
    }

    public static String getString(Bundle bundle) {
        return bundle.getString("data");
    }

    public static byte[] getByteArray(Bundle bundle) {
        return bundle.getByteArray("data");
    }

    public static String requireString(Bundle bundle) throws RemoteException {
        if (!bundle.getBoolean("success", false)) {
            throw new RemoteException(bundle.getString("error", "remote error"));
        }
        String string = bundle.getString("data");
        if (string != null) {
            return string;
        }
        throw new RemoteException("missing string data");
    }
}
