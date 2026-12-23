package com.mohen.ink;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkPlayer {
    private InkPoint currentPoint;
    private InkStroke currentStroke;
    private Handler handler;
    private InkPlayerListener listener;
    private long speed;
    private InkPlayerStatus status;
    private List<InkStroke> strokes;

    public InkPlayer() {
        this.handler = new Handler(Looper.getMainLooper());
        this.status = InkPlayerStatus.NOT_RUNNING;
        this.speed = 25L;
    }

    public InkPlayer(List<InkStroke> list) {
        this();
        if (list != null) {
            this.strokes = new ArrayList(list);
        }
    }

    public void setStrokes(List<InkStroke> list) {
        this.strokes = new ArrayList(list);
    }

    public void setListener(InkPlayerListener inkPlayerListener) {
        this.listener = inkPlayerListener;
    }

    public void start() {
        List<InkStroke> list;
        if (this.status == InkPlayerStatus.RUNNING || (list = this.strokes) == null || list.size() == 0) {
            return;
        }
        this.handler.postDelayed(new Runnable() { // from class: com.mohen.ink.InkPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                if (InkPlayer.this.status == InkPlayerStatus.STOPPED) {
                    InkPlayer.this.currentPoint = null;
                    InkPlayer.this.currentStroke = null;
                    if (InkPlayer.this.listener != null) {
                        InkPlayer.this.listener.onPlayStopped(InkPlayer.this);
                        return;
                    }
                    return;
                }
                if (InkPlayer.this.status == InkPlayerStatus.CANCELED) {
                    InkPlayer.this.currentPoint = null;
                    InkPlayer.this.currentStroke = null;
                    if (InkPlayer.this.listener != null) {
                        InkPlayer.this.listener.onPlayCanceled(InkPlayer.this);
                        return;
                    }
                    return;
                }
                if (InkPlayer.this.currentStroke != null) {
                    int iIndexOf = InkPlayer.this.currentStroke.getInkPoints().indexOf(InkPlayer.this.currentPoint);
                    if (iIndexOf >= InkPlayer.this.currentStroke.getInkPoints().size() - 1) {
                        int iIndexOf2 = InkPlayer.this.strokes.indexOf(InkPlayer.this.currentStroke);
                        if (iIndexOf2 >= InkPlayer.this.strokes.size() - 1) {
                            InkPlayer.this.status = InkPlayerStatus.STOPPED;
                            InkPlayer.this.currentPoint = null;
                            InkPlayer.this.currentStroke = null;
                            if (InkPlayer.this.listener != null) {
                                InkPlayer.this.listener.onPlayStopped(InkPlayer.this);
                                return;
                            }
                            return;
                        }
                        InkPlayer inkPlayer = InkPlayer.this;
                        inkPlayer.currentStroke = (InkStroke) inkPlayer.strokes.get(iIndexOf2 + 1);
                        InkPlayer inkPlayer2 = InkPlayer.this;
                        inkPlayer2.currentPoint = inkPlayer2.currentStroke.getInkPoints().get(0);
                        if (InkPlayer.this.listener != null) {
                            InkPlayerListener inkPlayerListener = InkPlayer.this.listener;
                            InkPlayer inkPlayer3 = InkPlayer.this;
                            inkPlayerListener.onPlayingPoint(inkPlayer3, inkPlayer3.currentStroke, InkPlayer.this.currentPoint, null);
                        }
                    } else {
                        InkPoint inkPoint = InkPlayer.this.currentPoint;
                        InkPlayer inkPlayer4 = InkPlayer.this;
                        inkPlayer4.currentPoint = inkPlayer4.currentStroke.getInkPoints().get(iIndexOf + 1);
                        if (InkPlayer.this.listener != null) {
                            InkPlayerListener inkPlayerListener2 = InkPlayer.this.listener;
                            InkPlayer inkPlayer5 = InkPlayer.this;
                            inkPlayerListener2.onPlayingPoint(inkPlayer5, inkPlayer5.currentStroke, inkPoint, InkPlayer.this.currentPoint);
                        }
                    }
                } else {
                    InkPlayer inkPlayer6 = InkPlayer.this;
                    inkPlayer6.currentStroke = (InkStroke) inkPlayer6.strokes.get(0);
                    InkPlayer inkPlayer7 = InkPlayer.this;
                    inkPlayer7.currentPoint = inkPlayer7.currentStroke.getInkPoints().get(0);
                    if (InkPlayer.this.listener != null) {
                        InkPlayerListener inkPlayerListener3 = InkPlayer.this.listener;
                        InkPlayer inkPlayer8 = InkPlayer.this;
                        inkPlayerListener3.onPlayingPoint(inkPlayer8, inkPlayer8.currentStroke, InkPlayer.this.currentPoint, null);
                    }
                }
                InkPlayer.this.handler.postDelayed(this, 1000 / InkPlayer.this.speed);
            }
        }, 1000 / this.speed);
        this.status = InkPlayerStatus.RUNNING;
        InkPlayerListener inkPlayerListener = this.listener;
        if (inkPlayerListener != null) {
            inkPlayerListener.onPlayStarted(this);
        }
    }

    public void stop() {
        this.currentPoint = null;
        this.currentStroke = null;
        if (this.status == InkPlayerStatus.RUNNING) {
            this.status = InkPlayerStatus.STOPPED;
            return;
        }
        this.status = InkPlayerStatus.STOPPED;
        InkPlayerListener inkPlayerListener = this.listener;
        if (inkPlayerListener != null) {
            inkPlayerListener.onPlayStopped(this);
        }
    }

    public void cancel() {
        this.currentPoint = null;
        this.currentStroke = null;
        if (this.status == InkPlayerStatus.RUNNING) {
            this.status = InkPlayerStatus.CANCELED;
            return;
        }
        this.status = InkPlayerStatus.CANCELED;
        InkPlayerListener inkPlayerListener = this.listener;
        if (inkPlayerListener != null) {
            inkPlayerListener.onPlayCanceled(this);
        }
    }
}
