package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B+\b\u0007\u0012\u001c\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003:\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u001a\u0002\b\t¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R5\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\f\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\r\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018¨\u0006\u0015"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/ScanResult;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "remoteDevices", "", "Lcom/google/android/gms/dtdi/core/RemoteDevice;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "<init>", "(Ljava/util/List;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getRemoteDevices", "()Ljava/util/List;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "ScanResultCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "ScanResultCreator")
public final class ScanResult extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getRemoteDevices", m41id = 1)
    private final List zza;
    public static final Parcelable.Creator<ScanResult> CREATOR = new zzs();

    @SafeParcelable.Constructor
    public ScanResult(@SafeParcelable.Param(m42id = 1) List<RemoteDevice> remoteDevices) {
        Intrinsics.checkNotNullParameter(remoteDevices, "remoteDevices");
        this.zza = remoteDevices;
    }

    public final List<RemoteDevice> getRemoteDevices() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeTypedList(dest, 1, getRemoteDevices(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
