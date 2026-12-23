package org.mozilla.geckoview;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public class ContentBlocking {

    /* JADX INFO: renamed from: AD */
    private static final String f1783AD = "ads-track-digest256";
    private static final String ANALYTIC = "analytics-track-digest256";
    private static final String CONTENT = "content-track-digest256";
    private static final String CRYPTOMINING = "base-cryptomining-track-digest256";
    private static final String FINGERPRINTING = "base-fingerprinting-track-digest256";
    public static final SafeBrowsingProvider GOOGLE_LEGACY_SAFE_BROWSING_PROVIDER = SafeBrowsingProvider.withName("google").version("2.2").lists("goog-badbinurl-shavar", "goog-downloadwhite-digest256", "goog-phish-shavar", "googpub-phish-shavar", "goog-malware-shavar", "goog-unwanted-shavar").updateUrl("https://safebrowsing.google.com/safebrowsing/downloads?client=SAFEBROWSING_ID&appver=%MAJOR_VERSION%&pver=2.2&key=%GOOGLE_SAFEBROWSING_API_KEY%").getHashUrl("https://safebrowsing.google.com/safebrowsing/gethash?client=SAFEBROWSING_ID&appver=%MAJOR_VERSION%&pver=2.2").reportUrl("https://safebrowsing.google.com/safebrowsing/diagnostic?site=").reportPhishingMistakeUrl("https://%LOCALE%.phish-error.mozilla.com/?url=").reportMalwareMistakeUrl("https://%LOCALE%.malware-error.mozilla.com/?url=").advisoryUrl("https://developers.google.com/safe-browsing/v4/advisory").advisoryName("Google Safe Browsing").build();
    public static final SafeBrowsingProvider GOOGLE_SAFE_BROWSING_PROVIDER = SafeBrowsingProvider.withName("google4").version(LatexConstant.Num_4).lists("goog-badbinurl-proto", "goog-downloadwhite-proto", "goog-phish-proto", "googpub-phish-proto", "goog-malware-proto", "goog-unwanted-proto", "goog-harmful-proto", "goog-passwordwhite-proto").updateUrl("https://safebrowsing.googleapis.com/v4/threatListUpdates:fetch?$ct=application/x-protobuf&key=%GOOGLE_SAFEBROWSING_API_KEY%&$httpMethod=POST").getHashUrl("https://safebrowsing.googleapis.com/v4/fullHashes:find?$ct=application/x-protobuf&key=%GOOGLE_SAFEBROWSING_API_KEY%&$httpMethod=POST").reportUrl("https://safebrowsing.google.com/safebrowsing/diagnostic?site=").reportPhishingMistakeUrl("https://%LOCALE%.phish-error.mozilla.com/?url=").reportMalwareMistakeUrl("https://%LOCALE%.malware-error.mozilla.com/?url=").advisoryUrl("https://developers.google.com/safe-browsing/v4/advisory").advisoryName("Google Safe Browsing").dataSharingUrl("https://safebrowsing.googleapis.com/v4/threatHits?$ct=application/x-protobuf&key=%GOOGLE_SAFEBROWSING_API_KEY%&$httpMethod=POST").dataSharingEnabled(false).build();
    private static final String SOCIAL = "social-track-digest256";
    private static final long STATE_COOKIES_BLOCKED_ALL = 1073741824;
    private static final long STATE_COOKIES_BLOCKED_FOREIGN = 128;
    private static final long STATE_COOKIES_BLOCKED_SOCIALTRACKER = 16777216;
    private static final long STATE_COOKIES_BLOCKED_TRACKER = 536870912;
    private static final long STATE_COOKIES_LOADED = 32768;
    private static final long STATE_COOKIES_LOADED_SOCIALTRACKER = 524288;
    private static final long STATE_COOKIES_LOADED_TRACKER = 262144;
    private static final String STP = "social-tracking-protection-facebook-digest256,social-tracking-protection-linkedin-digest256,social-tracking-protection-twitter-digest256";
    private static final String TEST = "moztest-track-simple";

    public interface Delegate {
        default void onContentBlocked(GeckoSession geckoSession, BlockEvent blockEvent) {
        }

        default void onContentLoaded(GeckoSession geckoSession, BlockEvent blockEvent) {
        }
    }

    public static class EtpLevel {
        public static final int DEFAULT = 1;
        public static final int NONE = 0;
        public static final int STRICT = 2;
    }

    static boolean catToCmPref(int i) {
        return (i & 64) != 0;
    }

    static boolean catToFpPref(int i) {
        return (i & 128) != 0;
    }

    static boolean catToSbMalware(int i) {
        return (i & 7168) != 0;
    }

    static boolean catToSbPhishing(int i) {
        return (i & 8192) != 0;
    }

    static boolean catToStPref(int i) {
        return (i & 256) != 0;
    }

    static int errorToSbCat(long j) {
        if (j == 2153578527L) {
            return 8192;
        }
        if (j == 2153578526L) {
            return 1024;
        }
        if (j == 2153578531L) {
            return 2048;
        }
        return j == 2153578534L ? 4096 : 0;
    }

    static int geckoCatToCbCat(long j) {
        if ((32768 & j) != 0) {
            return 2;
        }
        if ((128 & j) != 0) {
            return 1;
        }
        if ((554434560 & j) != 0) {
            return 4;
        }
        return (j & STATE_COOKIES_BLOCKED_ALL) != 0 ? 2 : 0;
    }

    static boolean isBlockingGeckoCbCat(long j) {
        return (j & 1627390080) != 0;
    }

    static int sbMalwareToSbCat(boolean z) {
        return z ? 7168 : 0;
    }

    static int sbPhishingToSbCat(boolean z) {
        return z ? 8192 : 0;
    }

    protected ContentBlocking() {
    }

    public static class Settings extends RuntimeSettings {
        final RuntimeSettings.Pref<String> mAt;
        final RuntimeSettings.Pref<Boolean> mCm;
        final RuntimeSettings.Pref<String> mCmList;
        final RuntimeSettings.Pref<Integer> mCookieBehavior;
        final RuntimeSettings.Pref<Integer> mCookieBehaviorPrivateMode;
        final RuntimeSettings.Pref<Integer> mCookieLifetime;
        final RuntimeSettings.Pref<Boolean> mCookiePurging;
        final RuntimeSettings.Pref<Boolean> mEtpEnabled;
        final RuntimeSettings.Pref<Boolean> mEtpStrict;
        final RuntimeSettings.Pref<Boolean> mFp;
        final RuntimeSettings.Pref<String> mFpList;
        final RuntimeSettings.Pref<String> mSafeBrowsingMalwareTable;
        final RuntimeSettings.Pref<String> mSafeBrowsingPhishingTable;
        private final Map<String, SafeBrowsingProvider> mSafeBrowsingProviders;
        final RuntimeSettings.Pref<Boolean> mSbMalware;
        final RuntimeSettings.Pref<Boolean> mSbPhishing;
        final RuntimeSettings.Pref<Boolean> mSt;
        final RuntimeSettings.Pref<String> mStList;
        final RuntimeSettings.Pref<Boolean> mStStrict;
        private static final SafeBrowsingProvider[] DEFAULT_PROVIDERS = {ContentBlocking.GOOGLE_LEGACY_SAFE_BROWSING_PROVIDER, ContentBlocking.GOOGLE_SAFE_BROWSING_PROVIDER};
        public static final Parcelable.Creator<Settings> CREATOR = new Parcelable.Creator<Settings>() { // from class: org.mozilla.geckoview.ContentBlocking.Settings.1
            @Override // android.os.Parcelable.Creator
            public Settings createFromParcel(Parcel parcel) {
                Settings settings = new Settings();
                settings.readFromParcel(parcel);
                return settings;
            }

            @Override // android.os.Parcelable.Creator
            public Settings[] newArray(int i) {
                return new Settings[i];
            }
        };

        public static class Builder extends RuntimeSettings.Builder<Settings> {
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // org.mozilla.geckoview.RuntimeSettings.Builder
            public Settings newSettings(Settings settings) {
                return new Settings(settings);
            }

            public Builder safeBrowsingProviders(SafeBrowsingProvider... safeBrowsingProviderArr) {
                getSettings().setSafeBrowsingProviders(safeBrowsingProviderArr);
                return this;
            }

            public Builder safeBrowsingPhishingTable(String[] strArr) {
                getSettings().setSafeBrowsingPhishingTable(strArr);
                return this;
            }

            public Builder safeBrowsingMalwareTable(String[] strArr) {
                getSettings().setSafeBrowsingMalwareTable(strArr);
                return this;
            }

            public Builder antiTracking(int i) {
                getSettings().setAntiTracking(i);
                return this;
            }

            public Builder safeBrowsing(int i) {
                getSettings().setSafeBrowsing(i);
                return this;
            }

            public Builder cookieBehavior(int i) {
                getSettings().setCookieBehavior(i);
                return this;
            }

            public Builder cookieBehaviorPrivateMode(int i) {
                getSettings().setCookieBehaviorPrivateMode(i);
                return this;
            }

            public Builder cookieLifetime(int i) {
                getSettings().setCookieLifetime(i);
                return this;
            }

            public Builder enhancedTrackingProtectionLevel(int i) {
                getSettings().setEnhancedTrackingProtectionLevel(i);
                return this;
            }

            public Builder strictSocialTrackingProtection(boolean z) {
                getSettings().setStrictSocialTrackingProtection(z);
                return this;
            }

            public Builder cookiePurging(boolean z) {
                getSettings().setCookiePurging(z);
                return this;
            }
        }

        Settings() {
            this(null);
        }

        Settings(Settings settings) {
            this(null, settings);
        }

        Settings(RuntimeSettings runtimeSettings, Settings settings) {
            super(runtimeSettings);
            this.mSafeBrowsingProviders = new HashMap();
            this.mAt = new RuntimeSettings.Pref<>("urlclassifier.trackingTable", ContentBlocking.catToAtPref(46));
            this.mCm = new RuntimeSettings.Pref<>("privacy.trackingprotection.cryptomining.enabled", false);
            this.mCmList = new RuntimeSettings.Pref<>("urlclassifier.features.cryptomining.blacklistTables", ContentBlocking.catToCmListPref(0));
            this.mFp = new RuntimeSettings.Pref<>("privacy.trackingprotection.fingerprinting.enabled", false);
            this.mFpList = new RuntimeSettings.Pref<>("urlclassifier.features.fingerprinting.blacklistTables", ContentBlocking.catToFpListPref(0));
            this.mSt = new RuntimeSettings.Pref<>("privacy.socialtracking.block_cookies.enabled", false);
            this.mStStrict = new RuntimeSettings.Pref<>("privacy.trackingprotection.socialtracking.enabled", false);
            this.mStList = new RuntimeSettings.Pref<>("urlclassifier.features.socialtracking.annotate.blacklistTables", ContentBlocking.catToStListPref(0));
            this.mSbMalware = new RuntimeSettings.Pref<>("browser.safebrowsing.malware.enabled", true);
            this.mSbPhishing = new RuntimeSettings.Pref<>("browser.safebrowsing.phishing.enabled", true);
            this.mCookieBehavior = new RuntimeSettings.Pref<>("network.cookie.cookieBehavior", 4);
            this.mCookieBehaviorPrivateMode = new RuntimeSettings.Pref<>("network.cookie.cookieBehavior.pbmode", 4);
            this.mCookieLifetime = new RuntimeSettings.Pref<>("network.cookie.lifetimePolicy", 0);
            this.mCookiePurging = new RuntimeSettings.Pref<>("privacy.purge_trackers.enabled", false);
            this.mEtpEnabled = new RuntimeSettings.Pref<>("privacy.trackingprotection.annotate_channels", false);
            this.mEtpStrict = new RuntimeSettings.Pref<>("privacy.annotate_channels.strict_list.enabled", false);
            this.mSafeBrowsingMalwareTable = new RuntimeSettings.Pref<>("urlclassifier.malwareTable", ContentBlocking.listsToPref("goog-malware-proto", "goog-unwanted-proto", "moztest-harmful-simple", "moztest-malware-simple", "moztest-unwanted-simple"));
            this.mSafeBrowsingPhishingTable = new RuntimeSettings.Pref<>("urlclassifier.phishTable", ContentBlocking.listsToPref("goog-phish-proto", "moztest-phish-simple"));
            if (settings != null) {
                updatePrefs(settings);
            } else {
                setSafeBrowsingProviders(DEFAULT_PROVIDERS);
            }
        }

        @Override // org.mozilla.geckoview.RuntimeSettings
        protected void updatePrefs(RuntimeSettings runtimeSettings) {
            super.updatePrefs(runtimeSettings);
            for (SafeBrowsingProvider safeBrowsingProvider : ((Settings) runtimeSettings).mSafeBrowsingProviders.values()) {
                this.mSafeBrowsingProviders.put(safeBrowsingProvider.getName(), new SafeBrowsingProvider(this, safeBrowsingProvider));
            }
        }

        public Collection<SafeBrowsingProvider> getSafeBrowsingProviders() {
            return Collections.unmodifiableCollection(this.mSafeBrowsingProviders.values());
        }

        public Settings setSafeBrowsingProviders(SafeBrowsingProvider... safeBrowsingProviderArr) {
            this.mSafeBrowsingProviders.clear();
            for (SafeBrowsingProvider safeBrowsingProvider : safeBrowsingProviderArr) {
                this.mSafeBrowsingProviders.put(safeBrowsingProvider.getName(), new SafeBrowsingProvider(this, safeBrowsingProvider));
            }
            return this;
        }

        public String[] getSafeBrowsingPhishingTable() {
            return ContentBlocking.prefToLists(this.mSafeBrowsingPhishingTable.get());
        }

        public Settings setSafeBrowsingPhishingTable(String... strArr) {
            this.mSafeBrowsingPhishingTable.commit(ContentBlocking.listsToPref(strArr));
            return this;
        }

        public String[] getSafeBrowsingMalwareTable() {
            return ContentBlocking.prefToLists(this.mSafeBrowsingMalwareTable.get());
        }

        public Settings setSafeBrowsingMalwareTable(String... strArr) {
            this.mSafeBrowsingMalwareTable.commit(ContentBlocking.listsToPref(strArr));
            return this;
        }

        public Settings setAntiTracking(int i) {
            this.mAt.commit(ContentBlocking.catToAtPref(i));
            this.mCm.commit(Boolean.valueOf(ContentBlocking.catToCmPref(i)));
            this.mCmList.commit(ContentBlocking.catToCmListPref(i));
            this.mFp.commit(Boolean.valueOf(ContentBlocking.catToFpPref(i)));
            this.mFpList.commit(ContentBlocking.catToFpListPref(i));
            this.mSt.commit(Boolean.valueOf(ContentBlocking.catToStPref(i)));
            this.mStList.commit(ContentBlocking.catToStListPref(i));
            return this;
        }

        public Settings setEnhancedTrackingProtectionLevel(int i) {
            this.mEtpEnabled.commit(Boolean.valueOf(i == 1 || i == 2));
            this.mEtpStrict.commit(Boolean.valueOf(i == 2));
            return this;
        }

        public Settings setStrictSocialTrackingProtection(boolean z) {
            this.mStStrict.commit(Boolean.valueOf(z));
            return this;
        }

        public Settings setSafeBrowsing(int i) {
            this.mSbMalware.commit(Boolean.valueOf(ContentBlocking.catToSbMalware(i)));
            this.mSbPhishing.commit(Boolean.valueOf(ContentBlocking.catToSbPhishing(i)));
            return this;
        }

        public int getAntiTrackingCategories() {
            return ContentBlocking.atListToAtCat(this.mAt.get()) | ContentBlocking.cmListToAtCat(this.mCmList.get()) | ContentBlocking.fpListToAtCat(this.mFpList.get()) | ContentBlocking.stListToAtCat(this.mStList.get());
        }

        public int getEnhancedTrackingProtectionLevel() {
            if (this.mEtpStrict.get().booleanValue()) {
                return 2;
            }
            return this.mEtpEnabled.get().booleanValue() ? 1 : 0;
        }

        public boolean getStrictSocialTrackingProtection() {
            return this.mStStrict.get().booleanValue();
        }

        public int getSafeBrowsingCategories() {
            return ContentBlocking.sbMalwareToSbCat(this.mSbMalware.get().booleanValue()) | ContentBlocking.sbPhishingToSbCat(this.mSbPhishing.get().booleanValue());
        }

        public int getCookieBehavior() {
            return this.mCookieBehavior.get().intValue();
        }

        public Settings setCookieBehavior(int i) {
            this.mCookieBehavior.commit(Integer.valueOf(i));
            return this;
        }

        public int getCookieBehaviorPrivateMode() {
            return this.mCookieBehaviorPrivateMode.get().intValue();
        }

        public Settings setCookieBehaviorPrivateMode(int i) {
            this.mCookieBehaviorPrivateMode.commit(Integer.valueOf(i));
            return this;
        }

        public int getCookieLifetime() {
            return this.mCookieLifetime.get().intValue();
        }

        public Settings setCookieLifetime(int i) {
            this.mCookieLifetime.commit(Integer.valueOf(i));
            return this;
        }

        public boolean getCookiePurging() {
            return this.mCookiePurging.get().booleanValue();
        }

        public Settings setCookiePurging(boolean z) {
            this.mCookiePurging.commit(Boolean.valueOf(z));
            return this;
        }
    }

    public static class SafeBrowsingProvider extends RuntimeSettings {
        public static final Parcelable.Creator<SafeBrowsingProvider> CREATOR = new Parcelable.Creator<SafeBrowsingProvider>() { // from class: org.mozilla.geckoview.ContentBlocking.SafeBrowsingProvider.1
            @Override // android.os.Parcelable.Creator
            public SafeBrowsingProvider createFromParcel(Parcel parcel) {
                SafeBrowsingProvider safeBrowsingProvider = new SafeBrowsingProvider((String) parcel.readValue(getClass().getClassLoader()));
                safeBrowsingProvider.readFromParcel(parcel);
                return safeBrowsingProvider;
            }

            @Override // android.os.Parcelable.Creator
            public SafeBrowsingProvider[] newArray(int i) {
                return new SafeBrowsingProvider[i];
            }
        };
        private static final String ROOT = "browser.safebrowsing.provider.";
        final RuntimeSettings.Pref<String> mAdvisoryName;
        final RuntimeSettings.Pref<String> mAdvisoryUrl;
        final RuntimeSettings.Pref<Boolean> mDataSharingEnabled;
        final RuntimeSettings.Pref<String> mDataSharingUrl;
        final RuntimeSettings.Pref<String> mGetHashUrl;
        final RuntimeSettings.Pref<String> mLists;
        private final String mName;
        final RuntimeSettings.Pref<String> mReportMalwareMistakeUrl;
        final RuntimeSettings.Pref<String> mReportPhishingMistakeUrl;
        final RuntimeSettings.Pref<String> mReportUrl;
        final RuntimeSettings.Pref<String> mUpdateUrl;
        final RuntimeSettings.Pref<String> mVersion;

        public static Builder withName(String str) {
            if ("mozilla".equals(str)) {
                throw new IllegalArgumentException("The 'mozilla' name is reserved for internal use.");
            }
            return new Builder(str);
        }

        public static Builder from(SafeBrowsingProvider safeBrowsingProvider) {
            return new Builder();
        }

        public static class Builder {
            final SafeBrowsingProvider mProvider;

            private Builder(String str) {
                this.mProvider = new SafeBrowsingProvider(str);
            }

            private Builder(SafeBrowsingProvider safeBrowsingProvider) {
                this.mProvider = new SafeBrowsingProvider(safeBrowsingProvider);
            }

            public Builder version(String str) {
                this.mProvider.mVersion.set(str);
                return this;
            }

            public Builder lists(String... strArr) {
                this.mProvider.mLists.set(ContentBlocking.listsToPref(strArr));
                return this;
            }

            public Builder updateUrl(String str) {
                this.mProvider.mUpdateUrl.set(str);
                return this;
            }

            public Builder getHashUrl(String str) {
                this.mProvider.mGetHashUrl.set(str);
                return this;
            }

            public Builder reportUrl(String str) {
                this.mProvider.mReportUrl.set(str);
                return this;
            }

            public Builder reportPhishingMistakeUrl(String str) {
                this.mProvider.mReportPhishingMistakeUrl.set(str);
                return this;
            }

            public Builder reportMalwareMistakeUrl(String str) {
                this.mProvider.mReportMalwareMistakeUrl.set(str);
                return this;
            }

            public Builder advisoryUrl(String str) {
                this.mProvider.mAdvisoryUrl.set(str);
                return this;
            }

            public Builder advisoryName(String str) {
                this.mProvider.mAdvisoryName.set(str);
                return this;
            }

            public Builder dataSharingUrl(String str) {
                this.mProvider.mDataSharingUrl.set(str);
                return this;
            }

            public Builder dataSharingEnabled(boolean z) {
                this.mProvider.mDataSharingEnabled.set(Boolean.valueOf(z));
                return this;
            }

            public SafeBrowsingProvider build() {
                return new SafeBrowsingProvider(this.mProvider);
            }
        }

        SafeBrowsingProvider(SafeBrowsingProvider safeBrowsingProvider) {
            this(null, null, safeBrowsingProvider);
        }

        SafeBrowsingProvider(RuntimeSettings runtimeSettings, SafeBrowsingProvider safeBrowsingProvider) {
            this(null, runtimeSettings, safeBrowsingProvider);
        }

        SafeBrowsingProvider(String str) {
            this(str, null, null);
        }

        SafeBrowsingProvider(String str, RuntimeSettings runtimeSettings, SafeBrowsingProvider safeBrowsingProvider) {
            super(runtimeSettings);
            if (str != null) {
                this.mName = str;
            } else if (safeBrowsingProvider != null) {
                this.mName = safeBrowsingProvider.mName;
            } else {
                throw new IllegalArgumentException("Either name or source must be non-null");
            }
            this.mVersion = new RuntimeSettings.Pref<>(ROOT + this.mName + ".pver", null);
            this.mLists = new RuntimeSettings.Pref<>(ROOT + this.mName + ".lists", null);
            this.mUpdateUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".updateURL", null);
            this.mGetHashUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".gethashURL", null);
            this.mReportUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".reportURL", null);
            this.mReportPhishingMistakeUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".reportPhishMistakeURL", null);
            this.mReportMalwareMistakeUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".reportMalwareMistakeURL", null);
            this.mAdvisoryUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".advisoryURL", null);
            this.mAdvisoryName = new RuntimeSettings.Pref<>(ROOT + this.mName + ".advisoryName", null);
            this.mDataSharingUrl = new RuntimeSettings.Pref<>(ROOT + this.mName + ".dataSharingURL", null);
            this.mDataSharingEnabled = new RuntimeSettings.Pref<>(ROOT + this.mName + ".dataSharing.enabled", false);
            if (safeBrowsingProvider != null) {
                updatePrefs(safeBrowsingProvider);
            }
        }

        public String getName() {
            return this.mName;
        }

        public String getVersion() {
            return this.mVersion.get();
        }

        public String[] getLists() {
            return ContentBlocking.prefToLists(this.mLists.get());
        }

        public String getUpdateUrl() {
            return this.mUpdateUrl.get();
        }

        public String getGetHashUrl() {
            return this.mGetHashUrl.get();
        }

        public String getReportUrl() {
            return this.mReportUrl.get();
        }

        public String getReportPhishingMistakeUrl() {
            return this.mReportPhishingMistakeUrl.get();
        }

        public String getReportMalwareMistakeUrl() {
            return this.mReportMalwareMistakeUrl.get();
        }

        public String getAdvisoryUrl() {
            return this.mAdvisoryUrl.get();
        }

        public String getAdvisoryName() {
            return this.mAdvisoryName.get();
        }

        public String getDataSharingUrl() {
            return this.mDataSharingUrl.get();
        }

        public Boolean getDataSharingEnabled() {
            return this.mDataSharingEnabled.get();
        }

        @Override // org.mozilla.geckoview.RuntimeSettings, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeValue(this.mName);
            super.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String listsToPref(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (str.contains(LatexConstant.COMMA)) {
                throw new IllegalArgumentException("List name cannot contain ',' character.");
            }
            sb.append(str);
            sb.append(LatexConstant.COMMA);
        }
        if (strArr.length > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] prefToLists(String str) {
        return str != null ? str.split(LatexConstant.COMMA) : new String[0];
    }

    public static class AntiTracking {

        /* JADX INFO: renamed from: AD */
        public static final int f1784AD = 2;
        public static final int ANALYTIC = 4;
        public static final int CONTENT = 16;
        public static final int CRYPTOMINING = 64;
        public static final int DEFAULT = 46;
        public static final int FINGERPRINTING = 128;
        public static final int NONE = 0;
        public static final int SOCIAL = 8;
        public static final int STP = 256;
        public static final int STRICT = 254;
        public static final int TEST = 32;

        protected AntiTracking() {
        }
    }

    public static class SafeBrowsing {
        public static final int DEFAULT = 15360;
        public static final int HARMFUL = 4096;
        public static final int MALWARE = 1024;
        public static final int NONE = 0;
        public static final int PHISHING = 8192;
        public static final int UNWANTED = 2048;

        protected SafeBrowsing() {
        }
    }

    public static class CookieBehavior {
        public static final int ACCEPT_ALL = 0;
        public static final int ACCEPT_FIRST_PARTY = 1;
        public static final int ACCEPT_FIRST_PARTY_AND_ISOLATE_OTHERS = 5;
        public static final int ACCEPT_NONE = 2;
        public static final int ACCEPT_NON_TRACKERS = 4;
        public static final int ACCEPT_VISITED = 3;

        protected CookieBehavior() {
        }
    }

    public static class CookieLifetime {
        public static final int DAYS = 3;
        public static final int NORMAL = 0;
        public static final int RUNTIME = 2;

        protected CookieLifetime() {
        }
    }

    public static class BlockEvent {
        private final int mAntiTrackingCat;
        private final int mCookieBehaviorCat;
        private final boolean mIsBlocking;
        private final int mSafeBrowsingCat;
        public final String uri;

        public BlockEvent(String str, int i, int i2, int i3, boolean z) {
            this.uri = str;
            this.mAntiTrackingCat = i;
            this.mSafeBrowsingCat = i2;
            this.mCookieBehaviorCat = i3;
            this.mIsBlocking = z;
        }

        public int getAntiTrackingCategory() {
            return this.mAntiTrackingCat;
        }

        public int getSafeBrowsingCategory() {
            return this.mSafeBrowsingCat;
        }

        public int getCookieBehaviorCategory() {
            return this.mCookieBehaviorCat;
        }

        static BlockEvent fromBundle(GeckoBundle geckoBundle) {
            String string = geckoBundle.getString("uri");
            String string2 = geckoBundle.getString("blockedList");
            String strJoin = TextUtils.join(LatexConstant.COMMA, geckoBundle.getStringArray("loadedLists"));
            long j = geckoBundle.getLong("error", 0L);
            long j2 = geckoBundle.getLong("category", 0L);
            if (string2 != null) {
                strJoin = string2;
            }
            return new BlockEvent(string, ContentBlocking.atListToAtCat(strJoin) | ContentBlocking.cmListToAtCat(strJoin) | ContentBlocking.fpListToAtCat(strJoin) | ContentBlocking.stListToAtCat(strJoin), ContentBlocking.errorToSbCat(j), ContentBlocking.geckoCatToCbCat(j2), (string2 == null && j == 0 && !ContentBlocking.isBlockingGeckoCbCat(j2)) ? false : true);
        }

        public boolean isBlocking() {
            return this.mIsBlocking;
        }
    }

    static String catToAtPref(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 32) != 0) {
            sb.append(TEST).append(',');
        }
        if ((i & 2) != 0) {
            sb.append(f1783AD).append(',');
        }
        if ((i & 4) != 0) {
            sb.append(ANALYTIC).append(',');
        }
        if ((i & 8) != 0) {
            sb.append(SOCIAL).append(',');
        }
        if ((i & 16) != 0) {
            sb.append(CONTENT).append(',');
        }
        return sb.length() == 0 ? "" : sb.substring(0, sb.length() - 1);
    }

    static String catToCmListPref(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 64) != 0) {
            sb.append(CRYPTOMINING);
        }
        return sb.toString();
    }

    static String catToFpListPref(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 128) != 0) {
            sb.append(FINGERPRINTING);
        }
        return sb.toString();
    }

    static int fpListToAtCat(String str) {
        return (str == null || str.indexOf(FINGERPRINTING) == -1) ? 0 : 128;
    }

    static String catToStListPref(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 256) != 0) {
            sb.append(STP).append(LatexConstant.COMMA);
        }
        return sb.length() == 0 ? "" : sb.substring(0, sb.length() - 1);
    }

    static int atListToAtCat(String str) {
        if (str == null) {
            return 0;
        }
        int i = str.indexOf(TEST) != -1 ? 32 : 0;
        if (str.indexOf(f1783AD) != -1) {
            i |= 2;
        }
        if (str.indexOf(ANALYTIC) != -1) {
            i |= 4;
        }
        if (str.indexOf(SOCIAL) != -1) {
            i |= 8;
        }
        return str.indexOf(CONTENT) != -1 ? i | 16 : i;
    }

    static int cmListToAtCat(String str) {
        return (str == null || str.indexOf(CRYPTOMINING) == -1) ? 0 : 64;
    }

    static int stListToAtCat(String str) {
        return (str == null || str.indexOf(STP) == -1) ? 0 : 256;
    }
}
