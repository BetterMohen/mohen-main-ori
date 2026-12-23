package org.mozilla.gecko.media;

import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.itextpdf.text.Annotation;
import com.itextpdf.text.html.HtmlTags;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class FormatParam implements Parcelable {
    public static final Parcelable.Creator<FormatParam> CREATOR = new Parcelable.Creator<FormatParam>() { // from class: org.mozilla.gecko.media.FormatParam.1
        @Override // android.os.Parcelable.Creator
        public FormatParam createFromParcel(Parcel parcel) {
            return new FormatParam(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FormatParam[] newArray(int i) {
            return new FormatParam[i];
        }
    };
    private static final String KEY_CONFIG_0 = "csd-0";
    private static final String KEY_CONFIG_1 = "csd-1";
    private MediaFormat mFormat;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaFormat asFormat() {
        return this.mFormat;
    }

    public FormatParam(MediaFormat mediaFormat) {
        this.mFormat = mediaFormat;
    }

    protected FormatParam(Parcel parcel) {
        this.mFormat = new MediaFormat();
        readFromParcel(parcel);
    }

    public void readFromParcel(Parcel parcel) {
        fromBundle(parcel.readBundle());
    }

    private void fromBundle(Bundle bundle) {
        if (bundle.containsKey(Annotation.MIMETYPE)) {
            this.mFormat.setString(Annotation.MIMETYPE, bundle.getString(Annotation.MIMETYPE));
        }
        if (bundle.containsKey(HtmlTags.WIDTH)) {
            this.mFormat.setInteger(HtmlTags.WIDTH, bundle.getInt(HtmlTags.WIDTH));
        }
        if (bundle.containsKey(HtmlTags.HEIGHT)) {
            this.mFormat.setInteger(HtmlTags.HEIGHT, bundle.getInt(HtmlTags.HEIGHT));
        }
        if (bundle.containsKey("channel-count")) {
            this.mFormat.setInteger("channel-count", bundle.getInt("channel-count"));
        }
        if (bundle.containsKey("sample-rate")) {
            this.mFormat.setInteger("sample-rate", bundle.getInt("sample-rate"));
        }
        if (bundle.containsKey(KEY_CONFIG_0)) {
            this.mFormat.setByteBuffer(KEY_CONFIG_0, ByteBuffer.wrap(bundle.getByteArray(KEY_CONFIG_0)));
        }
        if (bundle.containsKey(KEY_CONFIG_1)) {
            this.mFormat.setByteBuffer(KEY_CONFIG_1, ByteBuffer.wrap(bundle.getByteArray(KEY_CONFIG_1)));
        }
        if (bundle.containsKey("bitrate")) {
            this.mFormat.setInteger("bitrate", bundle.getInt("bitrate"));
        }
        if (bundle.containsKey("bitrate-mode")) {
            this.mFormat.setInteger("bitrate-mode", bundle.getInt("bitrate-mode"));
        }
        if (bundle.containsKey("color-format")) {
            this.mFormat.setInteger("color-format", bundle.getInt("color-format"));
        }
        if (bundle.containsKey("frame-rate")) {
            this.mFormat.setInteger("frame-rate", bundle.getInt("frame-rate"));
        }
        if (bundle.containsKey("i-frame-interval")) {
            this.mFormat.setInteger("i-frame-interval", bundle.getInt("i-frame-interval"));
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(toBundle());
    }

    private Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.mFormat.containsKey(Annotation.MIMETYPE)) {
            bundle.putString(Annotation.MIMETYPE, this.mFormat.getString(Annotation.MIMETYPE));
        }
        if (this.mFormat.containsKey(HtmlTags.WIDTH)) {
            bundle.putInt(HtmlTags.WIDTH, this.mFormat.getInteger(HtmlTags.WIDTH));
        }
        if (this.mFormat.containsKey(HtmlTags.HEIGHT)) {
            bundle.putInt(HtmlTags.HEIGHT, this.mFormat.getInteger(HtmlTags.HEIGHT));
        }
        if (this.mFormat.containsKey("channel-count")) {
            bundle.putInt("channel-count", this.mFormat.getInteger("channel-count"));
        }
        if (this.mFormat.containsKey("sample-rate")) {
            bundle.putInt("sample-rate", this.mFormat.getInteger("sample-rate"));
        }
        if (this.mFormat.containsKey(KEY_CONFIG_0)) {
            ByteBuffer byteBuffer = this.mFormat.getByteBuffer(KEY_CONFIG_0);
            bundle.putByteArray(KEY_CONFIG_0, Sample.byteArrayFromBuffer(byteBuffer, 0, byteBuffer.capacity()));
        }
        if (this.mFormat.containsKey(KEY_CONFIG_1)) {
            ByteBuffer byteBuffer2 = this.mFormat.getByteBuffer(KEY_CONFIG_1);
            bundle.putByteArray(KEY_CONFIG_1, Sample.byteArrayFromBuffer(byteBuffer2, 0, byteBuffer2.capacity()));
        }
        if (this.mFormat.containsKey("bitrate")) {
            bundle.putInt("bitrate", this.mFormat.getInteger("bitrate"));
        }
        if (this.mFormat.containsKey("bitrate-mode")) {
            bundle.putInt("bitrate-mode", this.mFormat.getInteger("bitrate-mode"));
        }
        if (this.mFormat.containsKey("color-format")) {
            bundle.putInt("color-format", this.mFormat.getInteger("color-format"));
        }
        if (this.mFormat.containsKey("frame-rate")) {
            bundle.putInt("frame-rate", this.mFormat.getInteger("frame-rate"));
        }
        if (this.mFormat.containsKey("i-frame-interval")) {
            bundle.putInt("i-frame-interval", this.mFormat.getInteger("i-frame-interval"));
        }
        return bundle;
    }
}
