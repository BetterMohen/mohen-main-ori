package com.mohen.edu.main.util.secret;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class Result<T> implements Serializable {
    private static final String KEY_RAW = "_raw_bundle";
    public final T data;
    public final String error;
    private final Bundle extra;
    public final boolean success;

    private Result(boolean z, T t, String str, Bundle bundle) {
        this.success = z;
        this.data = t;
        this.error = str;
        this.extra = bundle;
    }

    public static Result<Bundle> ok() {
        return new Result<>(true, null, null, null);
    }

    public static <T> Result<T> ok(T t) {
        return new Result<>(true, t, null, null);
    }

    public static <T> Result<T> ok(T t, Bundle bundle) {
        return new Result<>(true, t, null, bundle);
    }

    public static <T> Result<T> fail(String str) {
        return new Result<>(false, null, str, null);
    }

    public static Result<Bundle> rawOk(Bundle bundle) {
        return new Result<>(true, bundle, null, bundle);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", this.success);
        if (!this.success) {
            bundle.putString("error", this.error);
            return bundle;
        }
        T t = this.data;
        if (t instanceof Bundle) {
            bundle.putAll((Bundle) t);
        } else if (t instanceof String) {
            bundle.putString("data", (String) t);
        } else if (t instanceof byte[]) {
            bundle.putByteArray("data", (byte[]) t);
        } else if (t instanceof Serializable) {
            bundle.putSerializable("data", (Serializable) t);
        }
        Bundle bundle2 = this.extra;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }
}
