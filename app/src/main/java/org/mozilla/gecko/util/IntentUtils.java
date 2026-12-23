package org.mozilla.gecko.util;

import android.content.Intent;
import android.net.Uri;
import java.net.URISyntaxException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class IntentUtils {
    private IntentUtils() {
    }

    private static Uri normalizeUriScheme(Uri uri) {
        String scheme = uri.getScheme();
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        return lowerCase.equals(scheme) ? uri : uri.buildUpon().scheme(lowerCase).build();
    }

    public static Uri normalizeUri(String str) {
        Uri uriBuild;
        if (str.indexOf(58) >= 0) {
            uriBuild = Uri.parse(str);
        } else {
            uriBuild = new Uri.Builder().scheme(str).build();
        }
        return normalizeUriScheme(uriBuild);
    }

    public static boolean isUriSafeForScheme(String str) {
        return isUriSafeForScheme(normalizeUri(str));
    }

    public static boolean isUriSafeForScheme(Uri uri) {
        String scheme = uri.getScheme();
        if ("tel".equals(scheme) || "sms".equals(scheme)) {
            String schemeSpecificPart = uri.getSchemeSpecificPart();
            if (schemeSpecificPart.contains("#") || schemeSpecificPart.contains("*") || uri.getFragment() != null) {
                return false;
            }
        }
        return (("intent".equals(scheme) || "android-app".equals(scheme)) && getSafeIntent(uri) == null) ? false : true;
    }

    public static Intent getSafeIntent(Uri uri) {
        try {
            Intent uri2 = Intent.parseUri(uri.toString(), 0);
            Uri data = uri2.getData();
            if (data != null && "file".equals(normalizeUriScheme(data).getScheme())) {
                return null;
            }
            uri2.addCategory("android.intent.category.BROWSABLE");
            uri2.setComponent(null);
            nullIntentSelector(uri2);
            return uri2;
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    private static void nullIntentSelector(Intent intent) {
        intent.setSelector(null);
    }
}
