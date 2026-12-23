package org.mozilla.geckoview;

import org.mozilla.gecko.GeckoJavaSampler;

/* JADX INFO: loaded from: classes3.dex */
public class ProfilerController {
    private static final String LOGTAG = "ProfilerController";

    public boolean isProfilerActive() {
        return GeckoJavaSampler.isProfilerActive();
    }

    public Double getProfilerTime() {
        return GeckoJavaSampler.tryToGetProfilerTime();
    }

    public void addMarker(String str, Double d, Double d2, String str2) {
        GeckoJavaSampler.addMarker(str, d, d2, str2);
    }

    public void addMarker(String str, Double d, String str2) {
        GeckoJavaSampler.addMarker(str, d, null, str2);
    }

    public void addMarker(String str, Double d) {
        addMarker(str, d, null, null);
    }

    public void addMarker(String str, String str2) {
        addMarker(str, null, null, str2);
    }

    public void addMarker(String str) {
        addMarker(str, null, null, null);
    }
}
