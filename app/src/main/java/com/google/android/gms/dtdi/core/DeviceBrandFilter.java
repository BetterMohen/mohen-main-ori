package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBM\b\u0007\u0012\u001e\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\u001e\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\u001e\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u00022\u001e\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0004HÖ\u0081\u0004R7\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\r\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u000e\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR7\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\r\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¨\u0006 "}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "manufacturers", "", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "models", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getManufacturers", "()Ljava/util/List;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getModels", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "DeviceBrandFilterCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "DeviceBrandFilterCreator")
public final /* data */ class DeviceBrandFilter extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(getter = "getManufacturers", m41id = 1)
    private final List manufacturers;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    @SafeParcelable.Field(getter = "getModels", m41id = 2)
    private final List models;
    public static final Parcelable.Creator<DeviceBrandFilter> CREATOR = new zzh();

    @SafeParcelable.Constructor
    public DeviceBrandFilter(@SafeParcelable.Param(m42id = 1) List<String> list, @SafeParcelable.Param(m42id = 2) List<String> list2) {
        this.manufacturers = list;
        this.models = list2;
    }

    public final List<String> component1() {
        return this.manufacturers;
    }

    public final List<String> component2() {
        return this.models;
    }

    public final DeviceBrandFilter copy(@SafeParcelable.Param(m42id = 1) List<String> manufacturers, @SafeParcelable.Param(m42id = 2) List<String> models) {
        return new DeviceBrandFilter(manufacturers, models);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceBrandFilter)) {
            return false;
        }
        DeviceBrandFilter deviceBrandFilter = (DeviceBrandFilter) other;
        return Intrinsics.areEqual(this.manufacturers, deviceBrandFilter.manufacturers) && Intrinsics.areEqual(this.models, deviceBrandFilter.models);
    }

    public final List<String> getManufacturers() {
        return this.manufacturers;
    }

    public final List<String> getModels() {
        return this.models;
    }

    public int hashCode() {
        List list = this.manufacturers;
        int iHashCode = list == null ? 0 : list.hashCode();
        List list2 = this.models;
        return (iHashCode * 31) + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        List list = this.manufacturers;
        int length = String.valueOf(list).length();
        List list2 = this.models;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(list2).length() + 1);
        sb.append("DeviceBrandFilter(manufacturers=");
        sb.append(list);
        sb.append(", models=");
        sb.append(list2);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeStringList(dest, 1, getManufacturers(), false);
        SafeParcelWriter.writeStringList(dest, 2, getModels(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
