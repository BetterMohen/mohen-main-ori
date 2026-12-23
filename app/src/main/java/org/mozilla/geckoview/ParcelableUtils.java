package org.mozilla.geckoview;

import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
class ParcelableUtils {
    ParcelableUtils() {
    }

    public static void writeBoolean(Parcel parcel, boolean z) {
        parcel.writeByte(z ? (byte) 1 : (byte) 0);
    }

    public static boolean readBoolean(Parcel parcel) {
        return parcel.readByte() == 1;
    }
}
