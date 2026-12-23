package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0002\u001e\u001fBC\b\u0007\u0012\u001c\b\u0001\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\b\u001a\u00020\t:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\u0003\u0010\u0004\u001a\u0002\b\f¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0082\u0004J\n\u0010\u001d\u001a\u00020\u0018H\u0096\u0080\u0004R5\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0007\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0010\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR/\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u000f\u0012\b\b\u0007\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\b(#¨\u0006 "}, m96d2 = {"Lcom/google/android/gms/dtdi/core/GetDevicesResult;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "devices", "", "Lcom/google/android/gms/dtdi/core/SelectedDevice;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "analyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "<init>", "(Ljava/util/List;Lcom/google/android/gms/dtdi/core/AnalyticsInfo;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getDevices", "()Ljava/util/List;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getAnalyticsInfo", "()Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "equals", "", "other", "", "hashCode", "Builder", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "GetDevicesResultCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "GetDevicesResultCreator")
public final class GetDevicesResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getDevices", m41id = 1)
    private final List zza;

    @SafeParcelable.Field(getter = "getAnalyticsInfo", m41id = 2)
    private final AnalyticsInfo zzb;
    public static final Parcelable.Creator<GetDevicesResult> CREATOR = new zzl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/GetDevicesResult$Builder;", "", "<init>", "()V", "devices", "", "Lcom/google/android/gms/dtdi/core/SelectedDevice;", "analyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "setDevices", "setAnalyticsInfo", "build", "Lcom/google/android/gms/dtdi/core/GetDevicesResult;", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Builder {
        private List zza;
        private AnalyticsInfo zzb;

        public final GetDevicesResult build() {
            List list = this.zza;
            if (list == null) {
                throw new IllegalStateException("Required value was null.");
            }
            AnalyticsInfo analyticsInfo = this.zzb;
            if (analyticsInfo != null) {
                return new GetDevicesResult(list, analyticsInfo);
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final Builder setAnalyticsInfo(AnalyticsInfo analyticsInfo) {
            Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
            this.zzb = analyticsInfo;
            return this;
        }

        public final Builder setDevices(List<SelectedDevice> devices) {
            Intrinsics.checkNotNullParameter(devices, "devices");
            this.zza = devices;
            return this;
        }
    }

    @SafeParcelable.Constructor
    public GetDevicesResult(@SafeParcelable.Param(m42id = 1) List<SelectedDevice> devices, @SafeParcelable.Param(m42id = 2) AnalyticsInfo analyticsInfo) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        Intrinsics.checkNotNullParameter(analyticsInfo, "analyticsInfo");
        this.zza = devices;
        this.zzb = analyticsInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetDevicesResult)) {
            return false;
        }
        GetDevicesResult getDevicesResult = (GetDevicesResult) other;
        return Intrinsics.areEqual(this.zza, getDevicesResult.zza) && Intrinsics.areEqual(this.zzb, getDevicesResult.zzb);
    }

    /* JADX INFO: renamed from: getAnalyticsInfo, reason: from getter */
    public final AnalyticsInfo getZzb() {
        return this.zzb;
    }

    public final List<SelectedDevice> getDevices() {
        return this.zza;
    }

    public int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeTypedList(dest, 1, getDevices(), false);
        SafeParcelWriter.writeParcelable(dest, 2, getZzb(), flags, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
