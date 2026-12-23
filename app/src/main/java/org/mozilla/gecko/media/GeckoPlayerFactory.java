package org.mozilla.gecko.media;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoPlayerFactory {
    public static final ArrayList<BaseHlsPlayer> sPlayerList = new ArrayList<>();

    static synchronized BaseHlsPlayer getPlayer() {
        BaseHlsPlayer baseHlsPlayer;
        try {
            baseHlsPlayer = (BaseHlsPlayer) Class.forName("org.mozilla.gecko.media.GeckoHlsPlayer").newInstance();
            sPlayerList.add(baseHlsPlayer);
        } catch (Exception e) {
            Log.e("GeckoPlayerFactory", "Class GeckoHlsPlayer not found or failed to create", e);
            return null;
        }
        return baseHlsPlayer;
    }

    static synchronized BaseHlsPlayer getPlayer(int i) {
        for (BaseHlsPlayer baseHlsPlayer : sPlayerList) {
            if (baseHlsPlayer.getId() == i) {
                return baseHlsPlayer;
            }
        }
        Log.w("GeckoPlayerFactory", "No player found with id : " + i);
        return null;
    }

    static synchronized void removePlayer(BaseHlsPlayer baseHlsPlayer) {
        ArrayList<BaseHlsPlayer> arrayList = sPlayerList;
        if (arrayList.indexOf(baseHlsPlayer) >= 0) {
            arrayList.remove(baseHlsPlayer);
            Log.d("GeckoPlayerFactory", "HlsPlayer with id(" + baseHlsPlayer.getId() + ") is removed.");
        }
    }
}
