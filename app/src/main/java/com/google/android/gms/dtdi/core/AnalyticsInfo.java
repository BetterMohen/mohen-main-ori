package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0002$%B\u0087\u0001\b\u0007\u0012\u0016\b\u0001\u0010\u0003\u001a\u00020\u0004:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\u0007\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\u0016\b\u0001\u0010\t\u001a\u00020\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0006\u0012\u0016\b\u0001\u0010\n\u001a\u00020\u000b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\b\u0012\u0018\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\n\u001a\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u0096\u0080\u0004J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001eH\u0016R/\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0013\u0012\u0004\b\b(\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R/\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R/\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0013\u0012\u0004\b\b(\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R/\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\b\u0012\b\b\u0013\u0012\u0004\b\b(\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R1\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\n\u0012\b\b\u0013\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\b()¨\u0006&"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "genesisMillis", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "correlationId", "", "localEphemeralDeviceId", "regenerated", "", "parentCorrelationId", "<init>", "(J[B[BZ[B)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getGenesisMillis", "()J", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getCorrelationId", "()[B", "getLocalEphemeralDeviceId", "getRegenerated", "()Z", "getParentCorrelationId", "equals", "other", "", "hashCode", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Builder", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "AnalyticsInfoCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "AnalyticsInfoCreator")
public final class AnalyticsInfo extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getGenesisMillis", m41id = 1)
    private final long zza;

    @SafeParcelable.Field(getter = "getCorrelationId", m41id = 2)
    private final byte[] zzb;

    @SafeParcelable.Field(getter = "getLocalEphemeralDeviceId", m41id = 3)
    private final byte[] zzc;

    @SafeParcelable.Field(getter = "getRegenerated", m41id = 4)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "getParentCorrelationId", m41id = 5)
    private final byte[] zze;
    public static final Parcelable.Creator<AnalyticsInfo> CREATOR = new zzb();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/AnalyticsInfo$Builder;", "", "<init>", "()V", "genesisMillis", "", "Ljava/lang/Long;", "parentCorrelationId", "", "correlationId", "localEphemeralDeviceId", "regenerated", "", "Ljava/lang/Boolean;", "setGenesisMillis", "setParentCorrelationId", "setCorrelationId", "setLocalEphemeralDeviceId", "setRegenerated", "build", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Builder {
        private Long zza;
        private byte[] zzb;
        private byte[] zzc;
        private byte[] zzd;
        private Boolean zze;

        public final AnalyticsInfo build() {
            Long l = this.zza;
            if (l == null) {
                throw new IllegalStateException("Required value was null.");
            }
            long jLongValue = l.longValue();
            byte[] bArr = this.zzb;
            byte[] bArr2 = this.zzc;
            if (bArr2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            byte[] bArr3 = this.zzd;
            if (bArr3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Boolean bool = this.zze;
            if (bool != null) {
                return new AnalyticsInfo(jLongValue, bArr2, bArr3, bool.booleanValue(), bArr);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final Builder setCorrelationId(byte[] correlationId) {
            Intrinsics.checkNotNullParameter(correlationId, "correlationId");
            this.zzc = correlationId;
            return this;
        }

        public final Builder setGenesisMillis(long genesisMillis) {
            this.zza = Long.valueOf(genesisMillis);
            return this;
        }

        public final Builder setLocalEphemeralDeviceId(byte[] localEphemeralDeviceId) {
            Intrinsics.checkNotNullParameter(localEphemeralDeviceId, "localEphemeralDeviceId");
            this.zzd = localEphemeralDeviceId;
            return this;
        }

        public final Builder setParentCorrelationId(byte[] parentCorrelationId) {
            Intrinsics.checkNotNullParameter(parentCorrelationId, "parentCorrelationId");
            this.zzb = parentCorrelationId;
            return this;
        }

        public final Builder setRegenerated(boolean regenerated) {
            this.zze = Boolean.valueOf(regenerated);
            return this;
        }
    }

    @SafeParcelable.Constructor
    public AnalyticsInfo(@SafeParcelable.Param(m42id = 1) long j, @SafeParcelable.Param(m42id = 2) byte[] correlationId, @SafeParcelable.Param(m42id = 3) byte[] localEphemeralDeviceId, @SafeParcelable.Param(m42id = 4) boolean z, @SafeParcelable.Param(m42id = 5) byte[] bArr) {
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(localEphemeralDeviceId, "localEphemeralDeviceId");
        this.zza = j;
        this.zzb = correlationId;
        this.zzc = localEphemeralDeviceId;
        this.zzd = z;
        this.zze = bArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsInfo)) {
            return false;
        }
        AnalyticsInfo analyticsInfo = (AnalyticsInfo) other;
        if (this.zza != analyticsInfo.zza || !Arrays.equals(this.zzb, analyticsInfo.zzb) || !Arrays.equals(this.zzc, analyticsInfo.zzc) || this.zzd != analyticsInfo.zzd) {
            return false;
        }
        byte[] bArr = this.zze;
        if (bArr != null) {
            byte[] bArr2 = analyticsInfo.zze;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (analyticsInfo.zze != null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: getCorrelationId, reason: from getter */
    public final byte[] getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getGenesisMillis, reason: from getter */
    public final long getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: getLocalEphemeralDeviceId, reason: from getter */
    public final byte[] getZzc() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: getParentCorrelationId, reason: from getter */
    public final byte[] getZze() {
        return this.zze;
    }

    /* JADX INFO: renamed from: getRegenerated, reason: from getter */
    public final boolean getZzd() {
        return this.zzd;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Integer.valueOf(Arrays.hashCode(this.zzb)), Integer.valueOf(Arrays.hashCode(this.zzc)), Boolean.valueOf(this.zzd), Integer.valueOf(Arrays.hashCode(this.zze)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeLong(dest, 1, getZza());
        SafeParcelWriter.writeByteArray(dest, 2, getZzb(), false);
        SafeParcelWriter.writeByteArray(dest, 3, getZzc(), false);
        SafeParcelWriter.writeBoolean(dest, 4, getZzd());
        SafeParcelWriter.writeByteArray(dest, 5, getZze(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
