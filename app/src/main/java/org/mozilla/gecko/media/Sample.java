package org.mozilla.gecko.media;

import android.media.MediaCodec;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class Sample implements Parcelable {
    public static final Parcelable.Creator<Sample> CREATOR;
    public static final Sample EOS;
    public static final int NO_BUFFER = -1;
    private static Sample sPool;
    private static int sPoolSize;
    public MediaCodec.CryptoInfo cryptoInfo;
    private Sample mNext;

    @WrapForJNI
    public long session;
    public int bufferId = -1;

    @WrapForJNI
    public MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    static {
        new MediaCodec.BufferInfo();
        Sample sample = new Sample();
        EOS = sample;
        sample.info.set(0, 0, Long.MIN_VALUE, 4);
        sPool = new Sample();
        sPoolSize = 1;
        CREATOR = new Parcelable.Creator<Sample>() { // from class: org.mozilla.gecko.media.Sample.1
            @Override // android.os.Parcelable.Creator
            public Sample createFromParcel(Parcel parcel) {
                return obtainSample(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public Sample[] newArray(int i) {
                return new Sample[i];
            }

            private Sample obtainSample(Parcel parcel) {
                Sample sampleObtain = Sample.obtain();
                sampleObtain.session = parcel.readLong();
                sampleObtain.bufferId = parcel.readInt();
                sampleObtain.readInfo(parcel);
                sampleObtain.readCrypto(parcel);
                return sampleObtain;
            }
        };
    }

    private Sample() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readInfo(Parcel parcel) {
        this.info.set(parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readCrypto(Parcel parcel) {
        if (parcel.readInt() == 0) {
            this.cryptoInfo = null;
            return;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        byte[] bArrCreateByteArray2 = parcel.createByteArray();
        int i = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int[] iArrCreateIntArray2 = parcel.createIntArray();
        int i2 = parcel.readInt();
        if (this.cryptoInfo == null) {
            this.cryptoInfo = new MediaCodec.CryptoInfo();
        }
        this.cryptoInfo.set(i2, iArrCreateIntArray, iArrCreateIntArray2, bArrCreateByteArray2, bArrCreateByteArray, i);
    }

    public Sample set(MediaCodec.BufferInfo bufferInfo, MediaCodec.CryptoInfo cryptoInfo) {
        setBufferInfo(bufferInfo);
        setCryptoInfo(cryptoInfo);
        return this;
    }

    public void setBufferInfo(MediaCodec.BufferInfo bufferInfo) {
        this.info.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
    }

    public void setCryptoInfo(MediaCodec.CryptoInfo cryptoInfo) {
        if (cryptoInfo == null) {
            this.cryptoInfo = null;
            return;
        }
        if (this.cryptoInfo == null) {
            this.cryptoInfo = new MediaCodec.CryptoInfo();
        }
        this.cryptoInfo.set(cryptoInfo.numSubSamples, cryptoInfo.numBytesOfClearData, cryptoInfo.numBytesOfEncryptedData, cryptoInfo.key, cryptoInfo.iv, cryptoInfo.mode);
    }

    @WrapForJNI
    public void dispose() {
        if (isEOS()) {
            return;
        }
        this.bufferId = -1;
        this.info.set(0, 0, 0L, 0);
        MediaCodec.CryptoInfo cryptoInfo = this.cryptoInfo;
        if (cryptoInfo != null) {
            cryptoInfo.set(0, null, null, null, null, 0);
        }
        synchronized (CREATOR) {
            this.mNext = sPool;
            sPool = this;
            sPoolSize++;
        }
    }

    public boolean isEOS() {
        return this == EOS || (this.info.flags & 4) != 0;
    }

    public static Sample obtain() {
        Sample sample;
        synchronized (CREATOR) {
            int i = sPoolSize;
            if (i > 0) {
                sample = sPool;
                sPool = sample.mNext;
                sample.mNext = null;
                sPoolSize = i - 1;
            } else {
                sample = new Sample();
            }
        }
        return sample;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.session);
        parcel.writeInt(this.bufferId);
        writeInfo(parcel);
        writeCrypto(parcel);
    }

    private void writeInfo(Parcel parcel) {
        parcel.writeInt(this.info.offset);
        parcel.writeInt(this.info.size);
        parcel.writeLong(this.info.presentationTimeUs);
        parcel.writeInt(this.info.flags);
    }

    private void writeCrypto(Parcel parcel) {
        if (this.cryptoInfo != null) {
            parcel.writeInt(1);
            parcel.writeByteArray(this.cryptoInfo.iv);
            parcel.writeByteArray(this.cryptoInfo.key);
            parcel.writeInt(this.cryptoInfo.mode);
            parcel.writeIntArray(this.cryptoInfo.numBytesOfClearData);
            parcel.writeIntArray(this.cryptoInfo.numBytesOfEncryptedData);
            parcel.writeInt(this.cryptoInfo.numSubSamples);
            return;
        }
        parcel.writeInt(0);
    }

    public static byte[] byteArrayFromBuffer(ByteBuffer byteBuffer, int i, int i2) {
        if (byteBuffer == null || byteBuffer.capacity() == 0 || i2 == 0) {
            return null;
        }
        if (byteBuffer.hasArray() && i == 0 && byteBuffer.array().length == i2) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[Math.min(i2 + i, byteBuffer.capacity()) - i];
        byteBuffer.position(i);
        byteBuffer.get(bArr);
        return bArr;
    }

    public String toString() {
        if (isEOS()) {
            return "EOS sample";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{ session#:").append(this.session).append(", buffer#").append(this.bufferId).append(", info=").append("{ offset=").append(this.info.offset).append(", size=").append(this.info.size).append(", pts=").append(this.info.presentationTimeUs).append(", flags=").append(Integer.toHexString(this.info.flags)).append(" }").append(" }");
        return sb.toString();
    }
}
