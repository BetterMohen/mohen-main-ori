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
@Metadata(m95d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B¿\u0001\b\u0007\u0012\u0016\b\u0001\u0010\u0002\u001a\u00020\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\u0016\b\u0001\u0010\u0006\u001a\u00020\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\u0018\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\u0018\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0007:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u0012\u0018\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\f\u0012\u0018\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f:\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u000e\u001a\u0002\b\u0012¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0007H\u0016R/\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0002\u0012\b\b\u0016\u0012\u0004\b\b(\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R/\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R1\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u0006\u0012\b\b\u0016\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R3\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\b\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR3\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\n\u0012\b\b\u0016\u0012\u0004\b\b(\u001d¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR1\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\f\u0012\b\b\u0016\u0012\u0004\b\b( ¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R3\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004\u0092\u0002\u0016\b\u0015\u0012\b\b\u0005\u0012\u0004\b\u0003\u0010\u000e\u0012\b\b\u0016\u0012\u0004\b\b(\"¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\b(.¨\u0006+"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/Extra;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "key", "", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Param;", "id", "type", "", "stringExtra", "booleanExtra", "", "intExtra", "byteArrayExtra", "", "longExtra", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;[BLjava/lang/Long;)V", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Constructor;", "getKey", "()Ljava/lang/String;", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Field;", "getter", "getType", "()I", "getStringExtra", "getBooleanExtra", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIntExtra", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getByteArrayExtra", "()[B", "getLongExtra", "()Ljava/lang/Long;", "Ljava/lang/Long;", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "java.com.google.android.gmscore.integ.client.dtdi.idl_src.com.google.android.gms.dtdi.core_core", "Lcom/google/android/gms/common/internal/safeparcel/SafeParcelable$Class;", DublinCoreProperties.CREATOR, "ExtraCreator"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
@SafeParcelable.Class(creator = "ExtraCreator")
public final class Extra extends AbstractSafeParcelable {

    @SafeParcelable.Field(getter = "getKey", m41id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getType", m41id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "getStringExtra", m41id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getBooleanExtra", m41id = 4)
    private final Boolean zzd;

    @SafeParcelable.Field(getter = "getIntExtra", m41id = 5)
    private final Integer zze;

    @SafeParcelable.Field(getter = "getByteArrayExtra", m41id = 6)
    private final byte[] zzf;

    @SafeParcelable.Field(getter = "getLongExtra", m41id = 7)
    private final Long zzg;
    public static final Parcelable.Creator<Extra> CREATOR = new zzk();

    @SafeParcelable.Constructor
    public Extra(@SafeParcelable.Param(m42id = 1) String key, @SafeParcelable.Param(m42id = 2) int i, @SafeParcelable.Param(m42id = 3) String str, @SafeParcelable.Param(m42id = 4) Boolean bool, @SafeParcelable.Param(m42id = 5) Integer num, @SafeParcelable.Param(m42id = 6) byte[] bArr, @SafeParcelable.Param(m42id = 7) Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.zza = key;
        this.zzb = i;
        this.zzc = str;
        this.zzd = bool;
        this.zze = num;
        this.zzf = bArr;
        this.zzg = l;
    }

    /* JADX INFO: renamed from: getBooleanExtra, reason: from getter */
    public final Boolean getZzd() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: getByteArrayExtra, reason: from getter */
    public final byte[] getZzf() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: getIntExtra, reason: from getter */
    public final Integer getZze() {
        return this.zze;
    }

    /* JADX INFO: renamed from: getKey, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: getLongExtra, reason: from getter */
    public final Long getZzg() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: getStringExtra, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: getType, reason: from getter */
    public final int getZzb() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getZza(), false);
        SafeParcelWriter.writeInt(dest, 2, getZzb());
        SafeParcelWriter.writeString(dest, 3, getZzc(), false);
        SafeParcelWriter.writeBooleanObject(dest, 4, getZzd(), false);
        SafeParcelWriter.writeIntegerObject(dest, 5, getZze(), false);
        SafeParcelWriter.writeByteArray(dest, 6, getZzf(), false);
        SafeParcelWriter.writeLongObject(dest, 7, getZzg(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }

    public /* synthetic */ Extra(String str, int i, String str2, Boolean bool, Integer num, byte[] bArr, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : bArr, (i2 & 64) != 0 ? null : l);
    }
}
