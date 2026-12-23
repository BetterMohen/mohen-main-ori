package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#BA\b\u0007\u0012\u0018\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u0018\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u00022\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R1\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0010\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR1\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\b('¨\u0006$"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/RemoteAppScope;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "androidRoleScope", "Lcom/google/android/gms/dtdi/core/AndroidRoleScope;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "androidPackageScope", "Lcom/google/android/gms/dtdi/core/AndroidPackageScope;", "<init>", "(Lcom/google/android/gms/dtdi/core/AndroidRoleScope;Lcom/google/android/gms/dtdi/core/AndroidPackageScope;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "(Lcom/google/android/gms/dtdi/core/AndroidRoleScope;)V", "(Lcom/google/android/gms/dtdi/core/AndroidPackageScope;)V", "getAndroidRoleScope", "()Lcom/google/android/gms/dtdi/core/AndroidRoleScope;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getAndroidPackageScope", "()Lcom/google/android/gms/dtdi/core/AndroidPackageScope;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "RemoteAppScopeCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "RemoteAppScopeCreator")
public final /* data */ class RemoteAppScope extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(getter = "getAndroidRoleScope", m41id = 1)
    private final AndroidRoleScope androidRoleScope;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    @SafeParcelable.Field(getter = "getAndroidPackageScope", m41id = 2)
    private final AndroidPackageScope androidPackageScope;
    public static final Parcelable.Creator<RemoteAppScope> CREATOR = new zzp();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemoteAppScope(AndroidPackageScope androidPackageScope) {
        this(null, androidPackageScope);
        Intrinsics.checkNotNullParameter(androidPackageScope, "androidPackageScope");
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AndroidRoleScope getAndroidRoleScope() {
        return this.androidRoleScope;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AndroidPackageScope getAndroidPackageScope() {
        return this.androidPackageScope;
    }

    public final RemoteAppScope copy(@SafeParcelable.Param(m42id = 1) AndroidRoleScope androidRoleScope, @SafeParcelable.Param(m42id = 2) AndroidPackageScope androidPackageScope) {
        return new RemoteAppScope(androidRoleScope, androidPackageScope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteAppScope)) {
            return false;
        }
        RemoteAppScope remoteAppScope = (RemoteAppScope) other;
        return Intrinsics.areEqual(this.androidRoleScope, remoteAppScope.androidRoleScope) && Intrinsics.areEqual(this.androidPackageScope, remoteAppScope.androidPackageScope);
    }

    public final AndroidPackageScope getAndroidPackageScope() {
        return this.androidPackageScope;
    }

    public final AndroidRoleScope getAndroidRoleScope() {
        return this.androidRoleScope;
    }

    public int hashCode() {
        AndroidRoleScope androidRoleScope = this.androidRoleScope;
        int iHashCode = androidRoleScope == null ? 0 : androidRoleScope.hashCode();
        AndroidPackageScope androidPackageScope = this.androidPackageScope;
        return (iHashCode * 31) + (androidPackageScope != null ? androidPackageScope.hashCode() : 0);
    }

    public String toString() {
        AndroidRoleScope androidRoleScope = this.androidRoleScope;
        int length = String.valueOf(androidRoleScope).length();
        AndroidPackageScope androidPackageScope = this.androidPackageScope;
        StringBuilder sb = new StringBuilder(length + 54 + String.valueOf(androidPackageScope).length() + 1);
        sb.append("RemoteAppScope(androidRoleScope=");
        sb.append(androidRoleScope);
        sb.append(", androidPackageScope=");
        sb.append(androidPackageScope);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeParcelable(dest, 1, getAndroidRoleScope(), flags, false);
        SafeParcelWriter.writeParcelable(dest, 2, getAndroidPackageScope(), flags, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemoteAppScope(AndroidRoleScope androidRoleScope) {
        this(androidRoleScope, null);
        Intrinsics.checkNotNullParameter(androidRoleScope, "androidRoleScope");
    }

    @SafeParcelable.Constructor
    public RemoteAppScope(@SafeParcelable.Param(m42id = 1) AndroidRoleScope androidRoleScope, @SafeParcelable.Param(m42id = 2) AndroidPackageScope androidPackageScope) {
        this.androidRoleScope = androidRoleScope;
        this.androidPackageScope = androidPackageScope;
    }
}
