package org.mozilla.gecko.media;

import android.media.MediaCodec;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.gecko.mozglue.SharedMemory;

/* JADX INFO: loaded from: classes3.dex */
final class SamplePool {
    private final Impl mInputs;
    private final Impl mOutputs;

    private static final class Impl {
        private final boolean mBufferless;
        private Map<Integer, SampleBuffer> mBuffers;
        private int mDefaultBufferSize;
        private final String mName;
        private int mNextBufferId;
        private final List<Sample> mRecycledSamples;

        private Impl(String str, boolean z) {
            this.mDefaultBufferSize = 4096;
            this.mRecycledSamples = new ArrayList();
            this.mNextBufferId = 0;
            this.mBuffers = new HashMap();
            this.mName = str;
            this.mBufferless = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultBufferSize(int i) {
            if (this.mBufferless) {
                throw new IllegalStateException("Setting buffer size of a bufferless pool is not allowed");
            }
            this.mDefaultBufferSize = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized Sample obtain(int i) {
            if (!this.mRecycledSamples.isEmpty()) {
                return this.mRecycledSamples.remove(0);
            }
            if (this.mBufferless) {
                return Sample.obtain();
            }
            return allocateSampleAndBuffer(i);
        }

        private Sample allocateSampleAndBuffer(int i) {
            int i2 = this.mNextBufferId;
            this.mNextBufferId = i2 + 1;
            try {
                this.mBuffers.put(Integer.valueOf(i2), new SampleBuffer(new SharedMemory(i2, Math.max(i, this.mDefaultBufferSize))));
                Sample sampleObtain = Sample.obtain();
                sampleObtain.bufferId = i2;
                return sampleObtain;
            } catch (IOException | NoSuchMethodException e) {
                this.mBuffers.remove(Integer.valueOf(i2));
                throw new UnsupportedOperationException(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized SampleBuffer getBuffer(int i) {
            return this.mBuffers.get(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void recycle(Sample sample) {
            if (this.mBufferless || isUsefulSample(sample)) {
                this.mRecycledSamples.add(sample);
            } else {
                disposeSample(sample);
            }
        }

        private boolean isUsefulSample(Sample sample) {
            return this.mBuffers.get(Integer.valueOf(sample.bufferId)).capacity() >= this.mDefaultBufferSize;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void clear() {
            Iterator<Sample> it = this.mRecycledSamples.iterator();
            while (it.hasNext()) {
                disposeSample(it.next());
            }
            this.mRecycledSamples.clear();
            Iterator<SampleBuffer> it2 = this.mBuffers.values().iterator();
            while (it2.hasNext()) {
                it2.next().dispose();
            }
            this.mBuffers.clear();
        }

        private void disposeSample(Sample sample) {
            if (sample.bufferId != -1) {
                this.mBuffers.remove(Integer.valueOf(sample.bufferId)).dispose();
            }
            sample.dispose();
        }

        protected void finalize() {
            clear();
        }
    }

    SamplePool(String str, boolean z) {
        this.mInputs = new Impl(str + " input sample pool", false);
        this.mOutputs = new Impl(str + " output sample pool", z);
    }

    void setInputBufferSize(int i) {
        this.mInputs.setDefaultBufferSize(i);
    }

    void setOutputBufferSize(int i) {
        this.mOutputs.setDefaultBufferSize(i);
    }

    Sample obtainInput(int i) {
        Sample sampleObtain = this.mInputs.obtain(i);
        sampleObtain.info.set(0, 0, 0L, 0);
        return sampleObtain;
    }

    Sample obtainOutput(MediaCodec.BufferInfo bufferInfo) {
        Sample sampleObtain = this.mOutputs.obtain(bufferInfo.size);
        sampleObtain.info.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        return sampleObtain;
    }

    void recycleInput(Sample sample) {
        sample.cryptoInfo = null;
        this.mInputs.recycle(sample);
    }

    void recycleOutput(Sample sample) {
        this.mOutputs.recycle(sample);
    }

    void reset() {
        this.mInputs.clear();
        this.mOutputs.clear();
    }

    SampleBuffer getInputBuffer(int i) {
        return this.mInputs.getBuffer(i);
    }

    SampleBuffer getOutputBuffer(int i) {
        return this.mOutputs.getBuffer(i);
    }
}
