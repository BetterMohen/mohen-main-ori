package com.google.android.gms.dtdi.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.mohen.edu.main.application.MoHenApplication;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0095\u0001\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u001c\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\u0016\b\u0001\u0010\t\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\u001e\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\u0018\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u001a\u0002\b\u0010¢\u0006\u0004\b\u000e\u0010\u000fB5\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\u000e\u0010\u0011J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0014\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0015\u0012\u0004\b\b(\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0014\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R/\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0014\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0015\u0012\u0004\b\b(\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R7\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0014\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\b\b\u0015\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R1\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0014\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u0012\b\b\u0015\u0012\u0004\b\b(\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bÊ\u0001\f\b$\u0012\b\b%\u0012\u0004\b\b(&¨\u0006#"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/WakeUpRequest;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", MoHenApplication.USER_BROADCAST_KEY_ACTION, "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "extras", "", "Lcom/google/android/gms/dtdi/core/Extra;", "reason", "scopes", "Lcom/google/android/gms/dtdi/core/RemoteAppScope;", "connectionCapabilities", "Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getAction", "()Ljava/lang/String;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getExtras", "()Ljava/util/List;", "getReason", "getScopes", "getConnectionCapabilities", "()Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "WakeUpRequestCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "WakeUpRequestCreator")
public final class WakeUpRequest extends AbstractSafeParcelable {
    public static final String ANALYTICS_INFO = "com.google.android.gms.dtdi.extra.ANALYTICS_INFO";
    public static final String ORIGIN_DEVICE = "com.google.android.gms.dtdi.extra.ORIGIN_DEVICE";

    @SafeParcelable.Field(getter = "getAction", m41id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getExtras", m41id = 2)
    private final List zzb;

    @SafeParcelable.Field(getter = "getReason", m41id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getScopes", m41id = 4)
    private final List zzd;

    @SafeParcelable.Field(getter = "getConnectionCapabilities", m41id = 5)
    private final ConnectionCapabilities zze;
    public static final Parcelable.Creator<WakeUpRequest> CREATOR = new zzw();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WakeUpRequest(String action, List<Extra> extras, String reason, List<RemoteAppScope> scopes) {
        this(action, extras, reason, scopes, new ConnectionCapabilities(0, null));
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
    }

    /* JADX INFO: renamed from: getAction, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: getConnectionCapabilities, reason: from getter */
    public final ConnectionCapabilities getZze() {
        return this.zze;
    }

    public final List<Extra> getExtras() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getReason, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    public final List<RemoteAppScope> getScopes() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getZza(), false);
        SafeParcelWriter.writeTypedList(dest, 2, getExtras(), false);
        SafeParcelWriter.writeString(dest, 3, getZzc(), false);
        SafeParcelWriter.writeTypedList(dest, 4, getScopes(), false);
        SafeParcelWriter.writeParcelable(dest, 5, getZze(), flags, false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public WakeUpRequest(@SafeParcelable.Param(m42id = 1) String action, @SafeParcelable.Param(m42id = 2) List<Extra> extras, @SafeParcelable.Param(m42id = 3) String reason, @SafeParcelable.Param(m42id = 4) List<RemoteAppScope> list, @SafeParcelable.Param(m42id = 5) ConnectionCapabilities connectionCapabilities) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.zza = action;
        this.zzb = extras;
        this.zzc = reason;
        this.zzd = list;
        this.zze = connectionCapabilities;
    }

    public /* synthetic */ WakeUpRequest(String str, List list, String str2, List list2, ConnectionCapabilities connectionCapabilities, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? new ConnectionCapabilities(0, null) : connectionCapabilities);
    }
}
