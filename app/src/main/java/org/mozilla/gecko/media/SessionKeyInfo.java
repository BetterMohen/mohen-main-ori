package org.mozilla.gecko.media;

import android.os.Parcel;
import android.os.Parcelable;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionKeyInfo implements Parcelable {
    public static final Parcelable.Creator<SessionKeyInfo> CREATOR = new Parcelable.Creator<SessionKeyInfo>() { // from class: org.mozilla.gecko.media.SessionKeyInfo.1
        @Override // android.os.Parcelable.Creator
        public SessionKeyInfo createFromParcel(Parcel parcel) {
            return new SessionKeyInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SessionKeyInfo[] newArray(int i) {
            return new SessionKeyInfo[i];
        }
    };

    @WrapForJNI
    public byte[] keyId;

    @WrapForJNI
    public int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @WrapForJNI
    public SessionKeyInfo(byte[] bArr, int i) {
        this.keyId = bArr;
        this.status = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.keyId);
        parcel.writeInt(this.status);
    }

    private SessionKeyInfo(Parcel parcel) {
        this.keyId = parcel.createByteArray();
        this.status = parcel.readInt();
    }
}
