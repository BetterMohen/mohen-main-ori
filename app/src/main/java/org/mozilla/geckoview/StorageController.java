package org.mozilla.geckoview;

import android.util.Log;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public final class StorageController {
    private static final String LOGTAG = "StorageController";

    public static class ClearFlags {
        public static final long ALL = 512;
        public static final long ALL_CACHES = 6;
        public static final long AUTH_SESSIONS = 32;
        public static final long COOKIES = 1;
        public static final long DOM_STORAGES = 16;
        public static final long IMAGE_CACHE = 4;
        public static final long NETWORK_CACHE = 2;
        public static final long PERMISSIONS = 64;
        public static final long SITE_DATA = 471;
        public static final long SITE_SETTINGS = 192;
    }

    public GeckoResult<Void> clearData(long j) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putLong("flags", j);
        return EventDispatcher.getInstance().queryVoid("GeckoView:ClearData", geckoBundle);
    }

    public GeckoResult<Void> clearDataFromHost(String str, long j) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("host", str);
        geckoBundle.putLong("flags", j);
        return EventDispatcher.getInstance().queryVoid("GeckoView:ClearHostData", geckoBundle);
    }

    public GeckoResult<Void> clearDataFromBaseDomain(String str, long j) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("baseDomain", str);
        geckoBundle.putLong("flags", j);
        return EventDispatcher.getInstance().queryVoid("GeckoView:ClearBaseDomainData", geckoBundle);
    }

    public void clearDataForSessionContext(String str) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("contextId", createSafeSessionContextId(str));
        EventDispatcher.getInstance().dispatch("GeckoView:ClearSessionContextData", geckoBundle);
    }

    static String createSafeSessionContextId(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? "gvctxempty" : String.format("gvctx%x", new BigInteger(str.getBytes())).toLowerCase(Locale.ROOT);
    }

    static String retrieveUnsafeSessionContextId(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return "gvctxempty".equals(str) ? "" : new String(new BigInteger(str.substring(5), 16).toByteArray(), Charset.forName("UTF-8"));
    }

    public GeckoResult<List<GeckoSession.PermissionDelegate.ContentPermission>> getAllPermissions() {
        return EventDispatcher.getInstance().queryBundle("GeckoView:GetAllPermissions").map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.StorageController$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return GeckoSession.PermissionDelegate.ContentPermission.fromBundleArray(((GeckoBundle) obj).getBundleArray("permissions"));
            }
        });
    }

    public GeckoResult<List<GeckoSession.PermissionDelegate.ContentPermission>> getPermissions(String str) {
        return getPermissions(str, null);
    }

    public GeckoResult<List<GeckoSession.PermissionDelegate.ContentPermission>> getPermissions(String str, String str2) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("uri", str);
        geckoBundle.putString("contextId", createSafeSessionContextId(str2));
        return EventDispatcher.getInstance().queryBundle("GeckoView:GetPermissionsByURI", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.StorageController$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return GeckoSession.PermissionDelegate.ContentPermission.fromBundleArray(((GeckoBundle) obj).getBundleArray("permissions"));
            }
        });
    }

    public void setPermission(GeckoSession.PermissionDelegate.ContentPermission contentPermission, int i) {
        if (contentPermission.permission == 7 && i == 3) {
            Log.w(LOGTAG, "Cannot set a tracking permission to VALUE_PROMPT, aborting.");
            return;
        }
        GeckoBundle geckoBundle = contentPermission.toGeckoBundle();
        geckoBundle.putInt("newValue", i);
        EventDispatcher.getInstance().dispatch("GeckoView:SetPermission", geckoBundle);
    }

    @DeprecationSchedule(m318id = "setpermission-string", version = 93)
    public void setPermission(String str, int i, int i2) {
        setPermission(str, null, false, i, i2);
    }

    @DeprecationSchedule(m318id = "setpermission-string", version = 93)
    public void setPermission(String str, String str2, boolean z, int i, int i2) {
        if (i < 0 || i > 7) {
            Log.w(LOGTAG, "Invalid permission, aborting.");
            return;
        }
        if (i == 7 && i2 == 3) {
            Log.w(LOGTAG, "Cannot set a tracking permission to VALUE_PROMPT, aborting.");
            return;
        }
        if (i == 8) {
            Log.w(LOGTAG, "Cannot set storage access permission via String API.");
            return;
        }
        GeckoBundle geckoBundle = new GeckoBundle(5);
        geckoBundle.putString("uri", str);
        geckoBundle.putString("contextId", createSafeSessionContextId(str2));
        geckoBundle.putString("perm", GeckoSession.PermissionDelegate.ContentPermission.convertType(i, z));
        geckoBundle.putInt("newValue", i2);
        geckoBundle.putInt("privateId", z ? 1 : 0);
        EventDispatcher.getInstance().dispatch("GeckoView:SetPermissionByURI", geckoBundle);
    }
}
