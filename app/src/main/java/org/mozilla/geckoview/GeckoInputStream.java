package org.mozilla.geckoview;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
@WrapForJNI
class GeckoInputStream extends InputStream {
    private static final String LOGTAG = "GeckoInputStream";
    private LinkedList<ByteBuffer> mBuffers = new LinkedList<>();
    private boolean mClosed;
    private boolean mEOF;
    private boolean mHaveError;
    private long mReadTimeout;
    private boolean mResumed;
    private Support mSupport;

    private GeckoInputStream(Support support) {
        this.mSupport = support;
    }

    public void setReadTimeoutMillis(long j) {
        this.mReadTimeout = j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        super.close();
        this.mClosed = true;
        Support support = this.mSupport;
        if (support != null) {
            support.close();
            this.mSupport = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized int available() throws IOException {
        if (this.mClosed) {
            return 0;
        }
        ByteBuffer byteBufferPeekFirst = this.mBuffers.peekFirst();
        return byteBufferPeekFirst != null ? byteBufferPeekFirst.remaining() : 0;
    }

    private void ensureNotClosed() throws IOException {
        if (this.mClosed) {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        ensureNotClosed();
        byte[] bArr = new byte[4];
        int i = 0;
        while (i < 4) {
            long j = read(bArr, i, 4 - i);
            if (j < 0) {
                return -1;
            }
            i = (int) (((long) i) + j);
        }
        return ByteBuffer.wrap(bArr).getInt();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        ensureNotClosed();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.mEOF && this.mBuffers.size() == 0) {
            if (this.mReadTimeout > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= this.mReadTimeout) {
                throw new IOException("Timed out");
            }
            if (!this.mResumed) {
                this.mSupport.resume();
                this.mResumed = true;
            }
            try {
                wait(this.mReadTimeout);
            } catch (InterruptedException unused) {
            }
        }
        if (this.mEOF && this.mBuffers.size() == 0) {
            if (this.mHaveError) {
                throw new IOException("Unknown error");
            }
            return -1;
        }
        ByteBuffer byteBufferPeekFirst = this.mBuffers.peekFirst();
        int iMin = Math.min(i2, byteBufferPeekFirst.remaining());
        byteBufferPeekFirst.get(bArr, i, iMin);
        if (byteBufferPeekFirst.remaining() == 0) {
            this.mBuffers.removeFirst();
        }
        return iMin;
    }

    @WrapForJNI(calledFrom = "gecko")
    public synchronized void sendEof() {
        if (this.mEOF) {
            throw new IllegalStateException("Already have EOF");
        }
        this.mEOF = true;
        notifyAll();
    }

    @WrapForJNI(calledFrom = "gecko")
    public synchronized void sendError() {
        if (this.mEOF) {
            throw new IllegalStateException("Already have EOF");
        }
        this.mEOF = true;
        this.mHaveError = true;
        notifyAll();
    }

    @WrapForJNI(calledFrom = "gecko", exceptionMode = "nsresult")
    private synchronized void appendBuffer(byte[] bArr) throws IOException {
        ThreadUtils.assertOnGeckoThread();
        if (this.mClosed) {
            throw new IllegalStateException("Stream is closed");
        }
        if (this.mEOF) {
            throw new IllegalStateException("EOF, no more data expected");
        }
        this.mBuffers.add(ByteBuffer.wrap(bArr));
        notifyAll();
    }

    @WrapForJNI
    private static class Support extends JNIObject {
        /* JADX INFO: Access modifiers changed from: private */
        @WrapForJNI(dispatchTo = "gecko")
        public native void close();

        /* JADX INFO: Access modifiers changed from: private */
        @WrapForJNI(dispatchTo = "gecko")
        public native void resume();

        private Support() {
        }

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected void disposeNative() {
            throw new UnsupportedOperationException();
        }
    }
}
