package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\n\u0010\u0014\u001a\u00020\u0003H\u0096\u0080\u0004J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0082\u0004J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J!\u0010\u001a\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002HÆ\u0001J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R9\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002 \b\u000b\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!¨\u0006\u001e"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/AndroidRoleScope;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "scope", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "<init>", "(I)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getScope", "()I", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "defaultValue", LatexConstant.Num_0, "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hashCode", "equals", "", "other", "", "component1", "copy", "toString", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "AndroidRoleScopeCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "AndroidRoleScopeCreator")
public final /* data */ class AndroidRoleScope extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(defaultValue = LatexConstant.Num_0, getter = "getScope", m41id = 1)
    private final int scope;
    public static final Parcelable.Creator<AndroidRoleScope> CREATOR = new zzd();

    @SafeParcelable.Constructor
    public AndroidRoleScope(@SafeParcelable.Param(m42id = 1) int i) {
        this.scope = i;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    public final AndroidRoleScope copy(@SafeParcelable.Param(m42id = 1) int scope) {
        return new AndroidRoleScope(scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AndroidRoleScope) && this.scope == ((AndroidRoleScope) other).scope;
    }

    public final int getScope() {
        return this.scope;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.scope));
    }

    public String toString() {
        int i = this.scope;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 24);
        sb.append("AndroidRoleScope(scope=");
        sb.append(i);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeInt(dest, 1, getScope());
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
