package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.dtdi.core.AlternateEndpoints;
import com.google.android.gms.dtdi.core.DeviceFilter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        DeviceFilter[] deviceFilterArr = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        AlternateEndpoints alternateEndpoints = null;
        int i = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                deviceFilterArr = (DeviceFilter[]) SafeParcelReader.createTypedArray(parcel, header, DeviceFilter.CREATOR);
            } else if (fieldId == 2) {
                iBinder = SafeParcelReader.readIBinder(parcel, header);
            } else if (fieldId == 3) {
                iBinder2 = SafeParcelReader.readIBinder(parcel, header);
            } else if (fieldId == 4) {
                i = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId != 7) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                alternateEndpoints = (AlternateEndpoints) SafeParcelReader.createParcelable(parcel, header, AlternateEndpoints.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzhv(deviceFilterArr, iBinder, iBinder2, i, alternateEndpoints);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzhv[i];
    }
}
