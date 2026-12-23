package com.google.android.gms.dtdi.analytics;

import com.google.android.gms.internal.dtdi.zzjf;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dJ\u0006\u0010\u0010\u001a\u00020\u0000J\u0014\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/Identifiers;", "", "parentCorrelationId", "Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "correlationId", "ephemeralDeviceId", "regenerated", "", "<init>", "(Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;Z)V", "getParentCorrelationId", "()Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "getCorrelationId", "getEphemeralDeviceId", "getRegenerated", "()Z", "regenerate", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "OpaqueId", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final /* data */ class Identifiers {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zza, reason: from toString */
    private final OpaqueId parentCorrelationId;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    private final OpaqueId correlationId;

    /* JADX INFO: renamed from: zzc, reason: from toString */
    private final OpaqueId ephemeralDeviceId;

    /* JADX INFO: renamed from: zzd, reason: from toString */
    private final boolean regenerated;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0013"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/Identifiers$Companion;", "", "<init>", "()V", "generateIdentifiers", "Lcom/google/android/gms/dtdi/analytics/Identifiers;", "parentCorrelationId", "Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "existingCorrelationId", "Lcom/google/android/gms/common/internal/Hide;", "fromParentAnalyticsInfo", "parentAnalyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "fromParentAnalyticsInfo$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "fromAnalyticsInfo", "analyticsInfo", "fromAnalyticsInfo$java_com_google_android_gmscore_integ_client_dtdi_dtdi", "generateId", "oldId", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final OpaqueId zza(OpaqueId opaqueId) {
            OpaqueId opaqueId2;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
            Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
            do {
                byteBufferWrap.clear();
                UUID uuidRandomUUID = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
                byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
                byte[] bArrArray = byteBufferWrap.array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                opaqueId2 = new OpaqueId(bArrArray);
            } while (Intrinsics.areEqual(opaqueId2, opaqueId));
            return opaqueId2;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0006\u0010\b\u001a\u00020\u0003J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\f\u001a\u00020\rH\u0096\u0080\u0004¨\u0006\u000f"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "", "id", "", "<init>", "([B)V", "toByteString", "Lcom/google/protobuf/ByteString;", "toByteArray", "equals", "", "other", "hashCode", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class OpaqueId {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final byte[] zza;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
        @Metadata(m95d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId$Companion;", "", "<init>", "()V", "fromByteString", "Lcom/google/android/gms/dtdi/analytics/Identifiers$OpaqueId;", "bs", "Lcom/google/protobuf/ByteString;", "fromByteArray", "bytes", "", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
        public static final class Companion {
            private Companion() {
                throw null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public final OpaqueId fromByteArray(byte[] bytes) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                byte[] bArrCopyOf = Arrays.copyOf(bytes, bytes.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return new OpaqueId(bArrCopyOf);
            }

            public final OpaqueId fromByteString(zzjf bs) {
                Intrinsics.checkNotNullParameter(bs, "bs");
                byte[] bArrZzk = bs.zzk();
                Intrinsics.checkNotNullExpressionValue(bArrZzk, "toByteArray(...)");
                return new OpaqueId(bArrZzk);
            }
        }

        public OpaqueId(byte[] id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.zza = id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpaqueId) && Arrays.equals(this.zza, ((OpaqueId) other).zza);
        }

        public int hashCode() {
            return Arrays.hashCode(this.zza);
        }

        public final byte[] toByteArray() {
            byte[] bArr = this.zza;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        public final zzjf toByteString() {
            zzjf zzjfVar = zzjf.zza;
            byte[] bArr = this.zza;
            zzjf zzjfVarZzj = zzjf.zzj(bArr, 0, bArr.length);
            Intrinsics.checkNotNullExpressionValue(zzjfVarZzj, "copyFrom(...)");
            return zzjfVarZzj;
        }
    }

    private Identifiers(OpaqueId opaqueId, OpaqueId opaqueId2, OpaqueId opaqueId3, boolean z) {
        this.parentCorrelationId = opaqueId;
        this.correlationId = opaqueId2;
        this.ephemeralDeviceId = opaqueId3;
        this.regenerated = z;
    }

    public /* synthetic */ Identifiers(OpaqueId opaqueId, OpaqueId opaqueId2, OpaqueId opaqueId3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(opaqueId, opaqueId2, opaqueId3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OpaqueId getParentCorrelationId() {
        return this.parentCorrelationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OpaqueId getCorrelationId() {
        return this.correlationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OpaqueId getEphemeralDeviceId() {
        return this.ephemeralDeviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRegenerated() {
        return this.regenerated;
    }

    public final Identifiers copy(OpaqueId parentCorrelationId, OpaqueId correlationId, OpaqueId ephemeralDeviceId, boolean regenerated) {
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(ephemeralDeviceId, "ephemeralDeviceId");
        return new Identifiers(parentCorrelationId, correlationId, ephemeralDeviceId, regenerated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Identifiers)) {
            return false;
        }
        Identifiers identifiers = (Identifiers) other;
        return Intrinsics.areEqual(this.parentCorrelationId, identifiers.parentCorrelationId) && Intrinsics.areEqual(this.correlationId, identifiers.correlationId) && Intrinsics.areEqual(this.ephemeralDeviceId, identifiers.ephemeralDeviceId) && this.regenerated == identifiers.regenerated;
    }

    public final OpaqueId getCorrelationId() {
        return this.correlationId;
    }

    public final OpaqueId getEphemeralDeviceId() {
        return this.ephemeralDeviceId;
    }

    public final OpaqueId getParentCorrelationId() {
        return this.parentCorrelationId;
    }

    public final boolean getRegenerated() {
        return this.regenerated;
    }

    public int hashCode() {
        return Objects.hash(this.parentCorrelationId, this.correlationId, this.ephemeralDeviceId, Boolean.valueOf(this.regenerated));
    }

    public final Identifiers regenerate() {
        return new Identifiers(null, Companion.zza(this.correlationId), Companion.zza(this.ephemeralDeviceId), true);
    }

    public String toString() {
        OpaqueId opaqueId = this.parentCorrelationId;
        int length = String.valueOf(opaqueId).length();
        OpaqueId opaqueId2 = this.correlationId;
        int length2 = String.valueOf(opaqueId2).length();
        OpaqueId opaqueId3 = this.ephemeralDeviceId;
        int length3 = String.valueOf(opaqueId3).length();
        boolean z = this.regenerated;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 20 + length3 + 14 + String.valueOf(z).length() + 1);
        sb.append("Identifiers(parentCorrelationId=");
        sb.append(opaqueId);
        sb.append(", correlationId=");
        sb.append(opaqueId2);
        sb.append(", ephemeralDeviceId=");
        sb.append(opaqueId3);
        sb.append(", regenerated=");
        sb.append(z);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }
}
