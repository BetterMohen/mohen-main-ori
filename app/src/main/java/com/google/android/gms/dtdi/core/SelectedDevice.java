package com.google.android.gms.dtdi.core;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&BW\b\u0007\u0012\u0016\b\u0001\u0010\u0003\u001a\u00020\u0004:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\u0007\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0006\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\u0016\b\u0003\u0010\u0003\u001a\u00020\u0004:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u00022\u0016\b\u0003\u0010\u0007\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u00042\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0006HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004R/\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0010\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0011\u0012\u0004\b\b(\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR/\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0010\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R1\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0010\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0011\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\u0002\b(Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\b(+¨\u0006'"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/SelectedDevice;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "token", "Landroid/os/IBinder;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "displayName", "", "remoteAppScope", "Lcom/google/android/gms/dtdi/core/RemoteAppScope;", "<init>", "(Landroid/os/IBinder;Ljava/lang/String;Lcom/google/android/gms/dtdi/core/RemoteAppScope;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getToken", "()Landroid/os/IBinder;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getDisplayName", "()Ljava/lang/String;", "getRemoteAppScope", "()Lcom/google/android/gms/dtdi/core/RemoteAppScope;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/annotation/KeepForSdk;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "SelectedDeviceCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "SelectedDeviceCreator")
public final /* data */ class SelectedDevice extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(getter = "getToken", m41id = 1)
    private final IBinder token;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    @SafeParcelable.Field(getter = "getDisplayName", m41id = 2)
    private final String displayName;

    /* JADX INFO: renamed from: zzc, reason: from toString */
    @SafeParcelable.Field(getter = "getRemoteAppScope", m41id = 3)
    private final RemoteAppScope remoteAppScope;
    public static final Parcelable.Creator<SelectedDevice> CREATOR = new zzt();

    @SafeParcelable.Constructor
    public SelectedDevice(@SafeParcelable.Param(m42id = 1) IBinder token, @SafeParcelable.Param(m42id = 2) String displayName, @SafeParcelable.Param(m42id = 3) RemoteAppScope remoteAppScope) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.token = token;
        this.displayName = displayName;
        this.remoteAppScope = remoteAppScope;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IBinder getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RemoteAppScope getRemoteAppScope() {
        return this.remoteAppScope;
    }

    public final SelectedDevice copy(@SafeParcelable.Param(m42id = 1) IBinder token, @SafeParcelable.Param(m42id = 2) String displayName, @SafeParcelable.Param(m42id = 3) RemoteAppScope remoteAppScope) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new SelectedDevice(token, displayName, remoteAppScope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedDevice)) {
            return false;
        }
        SelectedDevice selectedDevice = (SelectedDevice) other;
        return Intrinsics.areEqual(this.token, selectedDevice.token) && Intrinsics.areEqual(this.displayName, selectedDevice.displayName) && Intrinsics.areEqual(this.remoteAppScope, selectedDevice.remoteAppScope);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final RemoteAppScope getRemoteAppScope() {
        return this.remoteAppScope;
    }

    public final IBinder getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = (this.token.hashCode() * 31) + this.displayName.hashCode();
        RemoteAppScope remoteAppScope = this.remoteAppScope;
        return (iHashCode * 31) + (remoteAppScope == null ? 0 : remoteAppScope.hashCode());
    }

    public String toString() {
        IBinder iBinder = this.token;
        int length = String.valueOf(iBinder).length();
        String str = this.displayName;
        int length2 = String.valueOf(str).length();
        RemoteAppScope remoteAppScope = this.remoteAppScope;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 17 + String.valueOf(remoteAppScope).length() + 1);
        sb.append("SelectedDevice(token=");
        sb.append(iBinder);
        sb.append(", displayName=");
        sb.append(str);
        sb.append(", remoteAppScope=");
        sb.append(remoteAppScope);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeIBinder(dest, 1, getToken(), false);
        SafeParcelWriter.writeString(dest, 2, getDisplayName(), false);
        SafeParcelWriter.writeParcelable(dest, 3, getRemoteAppScope(), flags, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
