package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0003&'(B[\b\u0007\u0012\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u0018\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u001a\u0002\b\f¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\\\u0010\u001f\u001a\u00020\u00002\u0018\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u00022\u0018\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u00042\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006HÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0007HÖ\u0081\u0004R1\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0010\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR3\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R1\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0010\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b*\u0012\b\b+\u0012\u0004\b\b(,¨\u0006)"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DeviceFilter;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "featureFilter", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "trustRelationshipFilter", "", "deviceBrandFilter", "Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getFeatureFilter", "()Ljava/lang/String;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getTrustRelationshipFilter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDeviceBrandFilter", "()Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;)Lcom/google/android/gms/dtdi/core/DeviceFilter;", "equals", "", "other", "", "hashCode", "TrustRelationshipType", "Builder", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "DeviceFilterCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "DeviceFilterCreator")
public final /* data */ class DeviceFilter extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getFeatureFilter", m41id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getTrustRelationshipFilter", m41id = 2)
    private final Integer zzb;

    @SafeParcelable.Field(getter = "getDeviceBrandFilter", m41id = 3)
    private final DeviceBrandFilter zzc;
    public static final Parcelable.Creator<DeviceFilter> CREATOR = new zzi();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DeviceFilter$Builder;", "", "<init>", "()V", "featureFilter", "", "trustRelationshipFilter", "", "Ljava/lang/Integer;", "deviceBrandFilter", "Lcom/google/android/gms/dtdi/core/DeviceBrandFilter;", "setFeatureFilter", "setTrustRelationshipFilter", "setDeviceBrandFilter", "build", "Lcom/google/android/gms/dtdi/core/DeviceFilter;", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Builder {
        private String zza;
        private Integer zzb;
        private DeviceBrandFilter zzc;

        public final DeviceFilter build() {
            return new DeviceFilter(this.zza, this.zzb, this.zzc);
        }

        public final Builder setDeviceBrandFilter(DeviceBrandFilter deviceBrandFilter) {
            Intrinsics.checkNotNullParameter(deviceBrandFilter, "deviceBrandFilter");
            this.zzc = deviceBrandFilter;
            return this;
        }

        public final Builder setFeatureFilter(String featureFilter) {
            Intrinsics.checkNotNullParameter(featureFilter, "featureFilter");
            this.zza = featureFilter;
            return this;
        }

        public final Builder setTrustRelationshipFilter(int trustRelationshipFilter) {
            this.zzb = Integer.valueOf(trustRelationshipFilter);
            return this;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Target({ElementType.PARAMETER})
    @Metadata(m95d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000Ê\u0001\u000e\b\u0004\u0012\n\b\u0005\u0012\u0006\b\n0\u00068\u0007Ê\u0001\u0012\b\b\u0012\u000e\b\t\u0012\n\b\fJ\u0006\b\n0\n8\u000b¨\u0006\u0003"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DeviceFilter$TrustRelationshipType;", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "VALUE_PARAMETER"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface TrustRelationshipType {
        public static final int CONTACTS = 2;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.zza;
        public static final int MY_DEVICES_ONLY = 1;
        public static final int PUBLIC = 3;
        public static final int UNSPECIFIED = 0;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
        @Metadata(m95d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DeviceFilter$TrustRelationshipType$Companion;", "", "<init>", "()V", "UNSPECIFIED", "", "MY_DEVICES_ONLY", "CONTACTS", "PUBLIC", "toString", "", "type", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
        public static final class Companion {
            public static final int CONTACTS = 2;
            public static final int MY_DEVICES_ONLY = 1;
            public static final int PUBLIC = 3;
            public static final int UNSPECIFIED = 0;
            static final /* synthetic */ Companion zza = new Companion();

            private Companion() {
            }

            public final String toString(int type) {
                if (type == 0) {
                    return "UNSPECIFIED";
                }
                if (type == 1) {
                    return "MY_DEVICES_ONLY";
                }
                if (type != 2) {
                    return type != 3 ? "UNKNOWN" : "PUBLIC";
                }
                return "CONTACTS";
            }
        }
    }

    @SafeParcelable.Constructor
    public DeviceFilter(@SafeParcelable.Param(m42id = 1) String str, @SafeParcelable.Param(m42id = 2) Integer num, @SafeParcelable.Param(m42id = 3) DeviceBrandFilter deviceBrandFilter) {
        this.zza = str;
        this.zzb = num;
        this.zzc = deviceBrandFilter;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeviceBrandFilter getZzc() {
        return this.zzc;
    }

    public final DeviceFilter copy(@SafeParcelable.Param(m42id = 1) String featureFilter, @SafeParcelable.Param(m42id = 2) Integer trustRelationshipFilter, @SafeParcelable.Param(m42id = 3) DeviceBrandFilter deviceBrandFilter) {
        return new DeviceFilter(featureFilter, trustRelationshipFilter, deviceBrandFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFilter)) {
            return false;
        }
        DeviceFilter deviceFilter = (DeviceFilter) other;
        return Intrinsics.areEqual(this.zza, deviceFilter.zza) && Intrinsics.areEqual(this.zzb, deviceFilter.zzb) && Intrinsics.areEqual(this.zzc, deviceFilter.zzc);
    }

    public final DeviceBrandFilter getDeviceBrandFilter() {
        return this.zzc;
    }

    public final String getFeatureFilter() {
        return this.zza;
    }

    public final Integer getTrustRelationshipFilter() {
        return this.zzb;
    }

    public int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.zzb;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        int i = iHashCode * 31;
        DeviceBrandFilter deviceBrandFilter = this.zzc;
        return ((i + iHashCode2) * 31) + (deviceBrandFilter != null ? deviceBrandFilter.hashCode() : 0);
    }

    public String toString() {
        String string;
        Integer num = this.zzb;
        if (num != null) {
            string = TrustRelationshipType.INSTANCE.toString(num.intValue());
        } else {
            string = null;
        }
        String str = this.zza;
        DeviceBrandFilter deviceBrandFilter = this.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 53 + String.valueOf(string).length() + 20 + String.valueOf(deviceBrandFilter).length() + 1);
        sb.append("DeviceFilter(featureFilter=");
        sb.append(str);
        sb.append(", trustRelationshipFilter=");
        sb.append(string);
        sb.append(", deviceBrandFilter=");
        sb.append(deviceBrandFilter);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getFeatureFilter(), false);
        SafeParcelWriter.writeIntegerObject(dest, 2, getTrustRelationshipFilter(), false);
        SafeParcelWriter.writeParcelable(dest, 3, getDeviceBrandFilter(), flags, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
