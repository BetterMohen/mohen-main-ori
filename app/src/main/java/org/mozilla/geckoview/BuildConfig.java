package org.mozilla.geckoview;

import android.os.Build;
import com.itextpdf.text.pdf.PdfBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig {
    public static final String APPLICATION_ID = "org.mozilla.geckoview";
    public static final String BUILD_TYPE = "debug";
    public static final boolean DEBUG_BUILD = false;
    public static final String FLAVOR = "withGeckoBinaries";
    public static final String GRE_MILESTONE = "92.0.1";
    public static final int MIN_SDK_VERSION = 21;
    public static final boolean MOZILLA_OFFICIAL = true;
    public static final String MOZILLA_VERSION = "92.0.1";
    public static final int MOZ_ANDROID_CONTENT_SERVICE_COUNT = 40;
    public static final boolean MOZ_ANDROID_CONTENT_SERVICE_ISOLATED_PROCESS = false;
    public static final String MOZ_APP_BASENAME = "Fennec";
    public static final String MOZ_APP_BUILDID = "20210922161155";
    public static final String MOZ_APP_DISPLAYNAME = "Firefox Nightly";
    public static final String MOZ_APP_ID = "{aa3c5121-dab2-40e2-81ca-7ea25febc110}";
    public static final String MOZ_APP_NAME = "fennec";
    public static final String MOZ_APP_UA_NAME = "Firefox";
    public static final String MOZ_APP_VENDOR = "Mozilla";
    public static final String MOZ_APP_VERSION = "92.0.1";
    public static final boolean MOZ_CRASHREPORTER = true;
    public static final String MOZ_UPDATE_CHANNEL = "release";
    public static final boolean NIGHTLY_BUILD = false;
    public static final String OMNIJAR_NAME = "assets/omni.ja";
    public static final boolean RELEASE_OR_BETA = true;
    public static final int VERSION_CODE = 9200001;
    public static final String VERSION_NAME = "92.0.1-release";
    public static final boolean DEBUG = Boolean.parseBoolean(PdfBoolean.TRUE);
    public static final String USER_AGENT_GECKOVIEW_MOBILE = "Mozilla/5.0 (Android " + Build.VERSION.RELEASE + "; Mobile; rv:92.0) Gecko/92.0 Firefox/92.0";
    public static final String USER_AGENT_GECKOVIEW_TABLET = "Mozilla/5.0 (Android " + Build.VERSION.RELEASE + "; Tablet; rv:92.0) Gecko/92.0 Firefox/92.0";
}
