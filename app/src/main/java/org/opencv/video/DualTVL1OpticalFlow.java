package org.opencv.video;

/* JADX INFO: loaded from: classes3.dex */
public class DualTVL1OpticalFlow extends DenseOpticalFlow {
    private static native void delete(long j);

    protected DualTVL1OpticalFlow(long j) {
        super(j);
    }

    @Override // org.opencv.video.DenseOpticalFlow, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
