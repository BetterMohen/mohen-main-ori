package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B%\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\n\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u000b\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¨\u0006\u0013"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ApiAvailability;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "isCrossDeviceSdkAvailable", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "<init>", "(Z)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "()Z", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "ApiAvailabilityCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "ApiAvailabilityCreator")
public final class ApiAvailability extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "isCrossDeviceSdkAvailable", m41id = 1)
    private final boolean zza;
    public static final Parcelable.Creator<ApiAvailability> CREATOR = new zze();

    @SafeParcelable.Constructor
    public ApiAvailability(@SafeParcelable.Param(m42id = 1) boolean z) {
        this.zza = z;
    }

    /* JADX INFO: renamed from: isCrossDeviceSdkAvailable, reason: from getter */
    public final boolean getZza() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeBoolean(dest, 1, getZza());
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
