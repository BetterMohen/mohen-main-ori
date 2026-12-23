package org.mozilla.thirdparty.com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioListener {
    default void onAudioAttributesChanged(AudioAttributes audioAttributes) {
    }

    default void onAudioSessionId(int i) {
    }

    default void onVolumeChanged(float f) {
    }
}
