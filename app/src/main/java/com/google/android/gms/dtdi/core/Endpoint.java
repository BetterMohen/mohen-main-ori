package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBW\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u00020\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u001a\u0002\b\f¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003H\u0016R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0010\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR/\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R1\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0010\u0012\u0004\b\b(\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¨\u0006\u001b"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/Endpoint;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "type", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", DublinCoreProperties.IDENTIFIER, "", "verifier", "", "<init>", "(ILjava/lang/String;[B)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getType", "()I", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getIdentifier", "()Ljava/lang/String;", "getVerifier", "()[B", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "EndpointCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "EndpointCreator")
public final class Endpoint extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getType", m41id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getIdentifier", m41id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getVerifier", m41id = 3)
    private final byte[] zzc;
    public static final Parcelable.Creator<Endpoint> CREATOR = new zzj();

    @SafeParcelable.Constructor
    public Endpoint(@SafeParcelable.Param(m42id = 1) int i, @SafeParcelable.Param(m42id = 2) String identifier, @SafeParcelable.Param(m42id = 3) byte[] bArr) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.zza = i;
        this.zzb = identifier;
        this.zzc = bArr;
    }

    /* JADX INFO: renamed from: getIdentifier, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getType, reason: from getter */
    public final int getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: getVerifier, reason: from getter */
    public final byte[] getZzc() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeInt(dest, 1, getZza());
        SafeParcelWriter.writeString(dest, 2, getZzb(), false);
        SafeParcelWriter.writeByteArray(dest, 3, getZzc(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }

    public /* synthetic */ Endpoint(int i, String str, byte[] bArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : bArr);
    }
}
