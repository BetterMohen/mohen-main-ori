package org.mozilla.geckoview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class ContentBlockingController {
    private static final String LOGTAG = "GeckoContentBlocking";

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public static class ContentBlockingException {
        private final String mEncodedPrincipal;
        public final String uri;

        ContentBlockingException(String str, String str2) {
            this.mEncodedPrincipal = str;
            this.uri = str2;
        }

        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("principal", this.mEncodedPrincipal);
            jSONObject.put("uri", this.uri);
            return jSONObject;
        }

        public static ContentBlockingException fromJson(JSONObject jSONObject) throws JSONException {
            return new ContentBlockingException(jSONObject.getString("principal"), jSONObject.getString("uri"));
        }
    }

    public void addException(GeckoSession geckoSession) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("sessionId", geckoSession.getId());
        EventDispatcher.getInstance().dispatch("ContentBlocking:AddException", geckoBundle);
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public void removeException(GeckoSession geckoSession) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("sessionId", geckoSession.getId());
        EventDispatcher.getInstance().dispatch("ContentBlocking:RemoveException", geckoBundle);
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public void removeException(ContentBlockingException contentBlockingException) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("principal", contentBlockingException.mEncodedPrincipal);
        EventDispatcher.getInstance().dispatch("ContentBlocking:RemoveExceptionByPrincipal", geckoBundle);
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public GeckoResult<Boolean> checkException(GeckoSession geckoSession) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("sessionId", geckoSession.getId());
        return EventDispatcher.getInstance().queryBoolean("ContentBlocking:CheckException", geckoBundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ContentBlockingException> exceptionListFromBundle(GeckoBundle geckoBundle) {
        String[] stringArray = geckoBundle.getStringArray("principals");
        String[] stringArray2 = geckoBundle.getStringArray("uris");
        if (stringArray == null || stringArray2 == null) {
            throw new RuntimeException("Received invalid content blocking exception list");
        }
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (int i = 0; i < stringArray.length; i++) {
            arrayList.add(new ContentBlockingException(stringArray[i], stringArray2[i]));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public GeckoResult<List<ContentBlockingException>> saveExceptionList() {
        return EventDispatcher.getInstance().queryBundle("ContentBlocking:SaveList").map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.ContentBlockingController$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.exceptionListFromBundle((GeckoBundle) obj);
            }
        });
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public void restoreExceptionList(List<ContentBlockingException> list) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        String[] strArr = new String[list.size()];
        String[] strArr2 = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = list.get(i).mEncodedPrincipal;
            strArr2[i] = list.get(i).uri;
        }
        geckoBundle.putStringArray("principals", strArr);
        geckoBundle.putStringArray("uris", strArr2);
        EventDispatcher.getInstance().dispatch("ContentBlocking:RestoreList", geckoBundle);
    }

    @DeprecationSchedule(m318id = "content-blocking-exception", version = 93)
    public void clearExceptionList() {
        EventDispatcher.getInstance().dispatch("ContentBlocking:ClearList", null);
    }

    public static class Event {
        public static final int ALLOWED_TRACKING_CONTENT = 32;
        public static final int BLOCKED_CRYPTOMINING_CONTENT = 2048;
        public static final int BLOCKED_FINGERPRINTING_CONTENT = 64;
        public static final int BLOCKED_SOCIALTRACKING_CONTENT = 65536;
        public static final int BLOCKED_TRACKING_CONTENT = 4096;
        public static final int BLOCKED_UNSAFE_CONTENT = 16384;
        public static final int COOKIES_BLOCKED_ALL = 1073741824;
        public static final int COOKIES_BLOCKED_BY_PERMISSION = 268435456;
        public static final int COOKIES_BLOCKED_FOREIGN = 128;
        public static final int COOKIES_BLOCKED_SOCIALTRACKER = 16777216;
        public static final int COOKIES_BLOCKED_TRACKER = 536870912;
        public static final int COOKIES_LOADED = 32768;
        public static final int COOKIES_LOADED_SOCIALTRACKER = 524288;
        public static final int COOKIES_LOADED_TRACKER = 262144;
        public static final int COOKIES_PARTITIONED_FOREIGN = Integer.MIN_VALUE;
        public static final int LOADED_CRYPTOMINING_CONTENT = 2097152;
        public static final int LOADED_FINGERPRINTING_CONTENT = 1024;
        public static final int LOADED_LEVEL_1_TRACKING_CONTENT = 8192;
        public static final int LOADED_LEVEL_2_TRACKING_CONTENT = 1048576;
        public static final int LOADED_SOCIALTRACKING_CONTENT = 131072;
        public static final int REPLACED_TRACKING_CONTENT = 16;

        protected Event() {
        }
    }

    public static class LogEntry {
        public final List<BlockingData> blockingData;
        public final String origin;

        public static class BlockingData {
            public final boolean blocked;
            public final int category;
            public final int count;

            BlockingData(GeckoBundle geckoBundle) {
                this.category = geckoBundle.getInt("category");
                this.blocked = geckoBundle.getBoolean("blocked");
                this.count = geckoBundle.getInt("count");
            }

            protected BlockingData() {
                this.category = 0;
                this.blocked = false;
                this.count = 0;
            }
        }

        LogEntry(GeckoBundle geckoBundle) {
            this.origin = geckoBundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
            GeckoBundle[] bundleArray = geckoBundle.getBundleArray("blockData");
            ArrayList arrayList = new ArrayList(bundleArray.length);
            for (GeckoBundle geckoBundle2 : bundleArray) {
                arrayList.add(new BlockingData(geckoBundle2));
            }
            this.blockingData = Collections.unmodifiableList(arrayList);
        }

        protected LogEntry() {
            this.origin = null;
            this.blockingData = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<LogEntry> logFromBundle(GeckoBundle geckoBundle) {
        GeckoBundle[] bundleArray = geckoBundle.getBundleArray("log");
        ArrayList arrayList = new ArrayList(bundleArray.length);
        for (GeckoBundle geckoBundle2 : bundleArray) {
            arrayList.add(new LogEntry(geckoBundle2));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public GeckoResult<List<LogEntry>> getLog(GeckoSession geckoSession) {
        return geckoSession.getEventDispatcher().queryBundle("ContentBlocking:RequestLog").map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.ContentBlockingController$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.logFromBundle((GeckoBundle) obj);
            }
        });
    }
}
