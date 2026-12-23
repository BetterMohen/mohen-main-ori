package org.mozilla.thirdparty.com.google.android.exoplayer2.metadata.id3;

import org.mozilla.thirdparty.com.google.android.exoplayer2.metadata.Metadata;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* JADX INFO: renamed from: id */
    public final String f1807id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Id3Frame(String str) {
        this.f1807id = str;
    }

    public String toString() {
        return this.f1807id;
    }
}
