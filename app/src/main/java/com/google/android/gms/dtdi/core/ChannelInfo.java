package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.mohen.edu.main.response.JSONDataFlag;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002%&B=\b\u0007\u0012\u0016\b\u0001\u0010\u0003\u001a\u00020\u0004:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0003\u0010\u0007\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u001a\u0002\b\u000b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\n\u0010\u001c\u001a\u00020\bH\u0096\u0080\u0004J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0082\u0004J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J9\u0010#\u001a\u00020\u00002\u0016\b\u0003\u0010\u0003\u001a\u00020\u0004:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u00022\u0016\b\u0003\u0010\u0007\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004HÆ\u0001J\n\u0010$\u001a\u00020\u0004HÖ\u0081\u0004R/\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000e\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u000f\u0012\u0004\b\b(\f¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rRC\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004r\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0092\u0002\u0016\b\u000e\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u000f\u0012\u0004\b\b(\u0012¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\b(*¨\u0006'"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ChannelInfo;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "channelName", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "channelType", "", "<init>", "(Ljava/lang/String;I)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getChannelName", "()Ljava/lang/String;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getChannelType$annotations", "()V", "getChannelType", "()I", "Lkotlin/Deprecated;", JSONDataFlag.JSON_FLAG_MESSAGE, "This field is deprecated and channels can be used for both incoming and outgoing payloads.", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hashCode", "equals", "", "other", "", "component1", "component2", "copy", "toString", "ChannelType", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "ChannelInfoCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "ChannelInfoCreator")
public final /* data */ class ChannelInfo extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final int INCOMING_CHANNEL = 2;
    public static final int NO_CHANNEL_TYPE = 0;
    public static final int OUTGOING_CHANNEL = 1;

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(getter = "getChannelName", m41id = 1)
    private final String channelName;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    @SafeParcelable.Field(getter = "getChannelType", m41id = 2)
    private final int channelType;
    public static final Parcelable.Creator<ChannelInfo> CREATOR = new zzf();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Target({ElementType.PARAMETER})
    @Metadata(m95d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000Ê\u0001\u000e\b\u0003\u0012\n\b\u0004\u0012\u0006\b\n0\u00058\u0006Ê\u0001\u0012\b\u0007\u0012\u000e\b\b\u0012\n\b\fJ\u0006\b\n0\t8\n¨\u0006\u0002"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ChannelInfo$ChannelType;", "", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "VALUE_PARAMETER"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface ChannelType {
    }

    @SafeParcelable.Constructor
    public ChannelInfo(@SafeParcelable.Param(m42id = 1) String channelName, @SafeParcelable.Param(m42id = 2) int i) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.channelName = channelName;
        this.channelType = i;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getChannelType() {
        return this.channelType;
    }

    public final ChannelInfo copy(@SafeParcelable.Param(m42id = 1) String channelName, @SafeParcelable.Param(m42id = 2) int channelType) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return new ChannelInfo(channelName, channelType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelInfo)) {
            return false;
        }
        ChannelInfo channelInfo = (ChannelInfo) other;
        return Intrinsics.areEqual(this.channelName, channelInfo.channelName) && this.channelType == channelInfo.channelType;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public int hashCode() {
        return Objects.hash(this.channelName, Integer.valueOf(this.channelType));
    }

    public String toString() {
        String str = this.channelName;
        int length = String.valueOf(str).length();
        int i = this.channelType;
        StringBuilder sb = new StringBuilder(length + 38 + String.valueOf(i).length() + 1);
        sb.append("ChannelInfo(channelName=");
        sb.append(str);
        sb.append(", channelType=");
        sb.append(i);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getChannelName(), false);
        SafeParcelWriter.writeInt(dest, 2, getChannelType());
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
