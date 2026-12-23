package org.mozilla.geckoview;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionFinder {
    private static final String LOGTAG = "GeckoSessionFinder";
    private static final List<Pair<Integer, String>> sFlagNames = Arrays.asList(new Pair(1, "backwards"), new Pair(8, "linksOnly"), new Pair(2, "matchCase"), new Pair(4, "wholeWord"));
    private final EventDispatcher mDispatcher;
    private int mDisplayFlags;

    private static void addFlagsToBundle(int i, GeckoBundle geckoBundle) {
        for (Pair<Integer, String> pair : sFlagNames) {
            if ((((Integer) pair.first).intValue() & i) != 0) {
                geckoBundle.putBoolean((String) pair.second, true);
            }
        }
    }

    static int getFlagsFromBundle(GeckoBundle geckoBundle) {
        int iIntValue = 0;
        if (geckoBundle == null) {
            return 0;
        }
        for (Pair<Integer, String> pair : sFlagNames) {
            if (geckoBundle.getBoolean((String) pair.second)) {
                iIntValue |= ((Integer) pair.first).intValue();
            }
        }
        return iIntValue;
    }

    SessionFinder(EventDispatcher eventDispatcher) {
        this.mDispatcher = eventDispatcher;
        setDisplayFlags(0);
    }

    public GeckoResult<GeckoSession.FinderResult> find(String str, int i) {
        GeckoBundle geckoBundle = new GeckoBundle(sFlagNames.size() + 1);
        geckoBundle.putString("searchString", str);
        addFlagsToBundle(i, geckoBundle);
        return this.mDispatcher.queryBundle("GeckoView:FindInPage", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.SessionFinder$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return SessionFinder.lambda$find$0((GeckoBundle) obj);
            }
        });
    }

    static /* synthetic */ GeckoSession.FinderResult lambda$find$0(GeckoBundle geckoBundle) throws Throwable {
        return new GeckoSession.FinderResult(geckoBundle);
    }

    public void clear() {
        this.mDispatcher.dispatch("GeckoView:ClearMatches", null);
    }

    public int getDisplayFlags() {
        return this.mDisplayFlags;
    }

    public void setDisplayFlags(int i) {
        this.mDisplayFlags = i;
        GeckoBundle geckoBundle = new GeckoBundle(3);
        geckoBundle.putBoolean("highlightAll", (i & 1) != 0);
        geckoBundle.putBoolean("dimPage", (i & 2) != 0);
        geckoBundle.putBoolean("drawOutline", (i & 4) != 0);
        this.mDispatcher.dispatch("GeckoView:DisplayMatches", geckoBundle);
    }
}
