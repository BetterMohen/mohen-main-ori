package org.mozilla.gecko.gfx;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PanningPerfAPI {
    private static final int EXPECTED_FRAME_COUNT = 2048;
    private static final String LOGTAG = "GeckoPanningPerfAPI";
    private static long mFrameStartTime;
    private static List<Long> mFrameTimes;
    private static boolean mRecordingFrames;

    private static void initialiseRecordingArrays() {
        List<Long> list = mFrameTimes;
        if (list == null) {
            mFrameTimes = new ArrayList(2048);
        } else {
            list.clear();
        }
    }

    public static void startFrameTimeRecording() {
        if (mRecordingFrames) {
            Log.e(LOGTAG, "Error: startFrameTimeRecording() called while already recording!");
            return;
        }
        mRecordingFrames = true;
        initialiseRecordingArrays();
        mFrameStartTime = SystemClock.uptimeMillis();
    }

    public static List<Long> stopFrameTimeRecording() {
        if (!mRecordingFrames) {
            Log.e(LOGTAG, "Error: stopFrameTimeRecording() called when not recording!");
            return null;
        }
        mRecordingFrames = false;
        return mFrameTimes;
    }

    public static void recordFrameTime() {
        if (mRecordingFrames) {
            mFrameTimes.add(Long.valueOf(SystemClock.uptimeMillis() - mFrameStartTime));
        }
    }

    public static void startCheckerboardRecording() {
        throw new UnsupportedOperationException();
    }

    public static List<Float> stopCheckerboardRecording() {
        throw new UnsupportedOperationException();
    }
}
