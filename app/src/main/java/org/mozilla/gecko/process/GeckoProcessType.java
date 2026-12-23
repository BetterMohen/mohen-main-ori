package org.mozilla.gecko.process;

import com.mohen.edu.main.note.NoteItem;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
@WrapForJNI
public enum GeckoProcessType {
    PARENT(NoteItem._NOTE_DEFAULT_NAME),
    PLUGIN("plugin"),
    CONTENT("tab"),
    IPDLUNITTEST("ipdlunittest"),
    GMPLUGIN("gmplugin"),
    GPU("gpu"),
    VR("vr"),
    RDD("rdd"),
    SOCKET("socket"),
    REMOTESANDBOXBROKER("sandboxbroker"),
    FORKSERVER("forkserver");

    private final String mGeckoName;

    GeckoProcessType(String str) {
        this.mGeckoName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mGeckoName;
    }

    @WrapForJNI
    private static final GeckoProcessType fromInt(int i) {
        return values()[i];
    }
}
