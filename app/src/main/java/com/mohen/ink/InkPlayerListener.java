package com.mohen.ink;

/* JADX INFO: loaded from: classes2.dex */
public interface InkPlayerListener {
    void onPlayCanceled(InkPlayer inkPlayer);

    void onPlayStarted(InkPlayer inkPlayer);

    void onPlayStopped(InkPlayer inkPlayer);

    void onPlayingPoint(InkPlayer inkPlayer, InkStroke inkStroke, InkPoint inkPoint, InkPoint inkPoint2);
}
