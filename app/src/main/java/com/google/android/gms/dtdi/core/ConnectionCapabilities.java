package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.zxing.decoding.Intents;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0004 !\"#BE\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u001e\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0082\u0004J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\u0016\b\u0003\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u00022\u001e\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004HÆ\u0001J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\r\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u000e\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR7\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\r\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\b('¨\u0006$"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "bandwidth", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "characteristics", "", "<init>", "(ILjava/util/List;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getBandwidth", "()I", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getCharacteristics", "()Ljava/util/List;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "hashCode", "equals", "", "other", "", "component1", "component2", "copy", "toString", "", "Bandwidth", "Characteristic", "Builder", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "ConnectionCapabilitiesCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "ConnectionCapabilitiesCreator")
public final /* data */ class ConnectionCapabilities extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: zza, reason: from toString */
    @SafeParcelable.Field(getter = "getBandwidth", m41id = 1)
    private final int bandwidth;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    @SafeParcelable.Field(getter = "getCharacteristics", m41id = 2)
    private final List characteristics;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ConnectionCapabilities> CREATOR = new zzg();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Target({ElementType.PARAMETER, ElementType.TYPE_USE})
    @Metadata(m95d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000Ê\u0001\u000e\b\u0004\u0012\n\b\u0005\u0012\u0006\b\n0\u00068\u0007Ê\u0001\u001a\b\b\u0012\u0016\b\t\u0012\u0012\b\fJ\u0006\b\n0\n8\u000bJ\u0006\b\n0\n8\f¨\u0006\u0003"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Bandwidth;", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "VALUE_PARAMETER", Intents.WifiConnect.TYPE}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Bandwidth {
        public static final int ANY = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.zza;
        public static final int HIGH = 2;
        public static final int LOW = 1;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
        @Metadata(m95d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Bandwidth$Companion;", "", "<init>", "()V", "ANY", "", "LOW", "HIGH", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
        public static final class Companion {
            public static final int ANY = 0;
            public static final int HIGH = 2;
            public static final int LOW = 1;
            static final /* synthetic */ Companion zza = new Companion();

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Builder;", "", "<init>", "()V", "bandwidth", "", "setBandwidth", "build", "Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Builder {
        private int zza;

        public final ConnectionCapabilities build() {
            return new ConnectionCapabilities(this.zza, null);
        }

        public final Builder setBandwidth(int bandwidth) {
            this.zza = bandwidth;
            return this;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Target({ElementType.PARAMETER, ElementType.TYPE_USE})
    @Metadata(m95d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000Ê\u0001\u000e\b\u0004\u0012\n\b\u0005\u0012\u0006\b\n0\u00068\u0007Ê\u0001\u001a\b\b\u0012\u0016\b\t\u0012\u0012\b\fJ\u0006\b\n0\n8\u000bJ\u0006\b\n0\n8\f¨\u0006\u0003"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Characteristic;", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "SOURCE", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "VALUE_PARAMETER", Intents.WifiConnect.TYPE}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.VALUE_PARAMETER, AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Characteristic {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.zza;
        public static final int NONE_SPECIFIED = 0;
        public static final int ONE_TO_MANY = 2;
        public static final int UDP = 1;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
        @Metadata(m95d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Characteristic$Companion;", "", "<init>", "()V", "NONE_SPECIFIED", "", "UDP", "ONE_TO_MANY", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
        public static final class Companion {
            public static final int NONE_SPECIFIED = 0;
            public static final int ONE_TO_MANY = 2;
            public static final int UDP = 1;
            static final /* synthetic */ Companion zza = new Companion();

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000¨\u0006\f"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ConnectionCapabilities$Companion;", "", "<init>", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "Lkotlin/jvm/JvmField;", "bandwidthToString", "", "bandwidth", "", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final String bandwidthToString(int bandwidth) {
            if (bandwidth == 0) {
                return "ANY";
            }
            if (bandwidth == 1) {
                return "LOW";
            }
            if (bandwidth == 2) {
                return "HIGH";
            }
            StringBuilder sb = new StringBuilder(String.valueOf(bandwidth).length() + 10);
            sb.append("UNKNOWN (");
            sb.append(bandwidth);
            sb.append(LatexConstant.Parenthesis_Right);
            return sb.toString();
        }
    }

    @SafeParcelable.Constructor
    public ConnectionCapabilities(@SafeParcelable.Param(m42id = 1) int i, @SafeParcelable.Param(m42id = 2) List<Integer> list) {
        this.bandwidth = i;
        this.characteristics = list;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBandwidth() {
        return this.bandwidth;
    }

    public final List<Integer> component2() {
        return this.characteristics;
    }

    public final ConnectionCapabilities copy(@SafeParcelable.Param(m42id = 1) int bandwidth, @SafeParcelable.Param(m42id = 2) List<Integer> characteristics) {
        return new ConnectionCapabilities(bandwidth, characteristics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ConnectionCapabilities) && this.bandwidth == ((ConnectionCapabilities) other).bandwidth;
    }

    public final int getBandwidth() {
        return this.bandwidth;
    }

    public final List<Integer> getCharacteristics() {
        return this.characteristics;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.bandwidth));
    }

    public String toString() {
        int i = this.bandwidth;
        int length = String.valueOf(i).length();
        List list = this.characteristics;
        StringBuilder sb = new StringBuilder(length + 51 + String.valueOf(list).length() + 1);
        sb.append("ConnectionCapabilities(bandwidth=");
        sb.append(i);
        sb.append(", characteristics=");
        sb.append(list);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeInt(dest, 1, getBandwidth());
        SafeParcelWriter.writeIntegerList(dest, 2, getCharacteristics(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
