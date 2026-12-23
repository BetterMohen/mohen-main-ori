package com.google.android.gms.dtdi.core;

import android.os.IBinder;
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
@Metadata(m95d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u008f\u0001\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u00020\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\u001c\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u001a\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0016R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0013\u0012\u0004\b\b(\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R/\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R1\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0013\u0012\u0004\b\b(\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R1\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\b\b\u0013\u0012\u0004\b\b(\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0012\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u0012\b\b\u0013\u0012\u0004\b\b(\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¨\u0006 "}, m96d2 = {"Lcom/google/android/gms/dtdi/core/RemoteDevice;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "token", "Landroid/os/IBinder;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "deviceName", "", "salt", "deduplicationId", "capabilities", "", "", "<init>", "(Landroid/os/IBinder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getToken", "()Landroid/os/IBinder;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getDeviceName", "()Ljava/lang/String;", "getSalt", "getDeduplicationId", "getCapabilities", "()Ljava/util/List;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "RemoteDeviceCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "RemoteDeviceCreator")
public final class RemoteDevice extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getToken", m41id = 1)
    private final IBinder zza;

    @SafeParcelable.Field(getter = "getDeviceName", m41id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getSalt", m41id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getDeduplicationId", m41id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getCapabilities", m41id = 5)
    private final List zze;
    public static final Parcelable.Creator<RemoteDevice> CREATOR = new zzq();

    @SafeParcelable.Constructor
    public RemoteDevice(@SafeParcelable.Param(m42id = 1) IBinder token, @SafeParcelable.Param(m42id = 2) String deviceName, @SafeParcelable.Param(m42id = 3) String str, @SafeParcelable.Param(m42id = 4) String str2, @SafeParcelable.Param(m42id = 5) List<Integer> capabilities) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.zza = token;
        this.zzb = deviceName;
        this.zzc = str;
        this.zzd = str2;
        this.zze = capabilities;
    }

    public final List<Integer> getCapabilities() {
        return this.zze;
    }

    /* JADX INFO: renamed from: getDeduplicationId, reason: from getter */
    public final String getZzd() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: getDeviceName, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getSalt, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: getToken, reason: from getter */
    public final IBinder getZza() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeIBinder(dest, 1, getZza(), false);
        SafeParcelWriter.writeString(dest, 2, getZzb(), false);
        SafeParcelWriter.writeString(dest, 3, getZzc(), false);
        SafeParcelWriter.writeString(dest, 4, getZzd(), false);
        SafeParcelWriter.writeIntegerList(dest, 5, getCapabilities(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
