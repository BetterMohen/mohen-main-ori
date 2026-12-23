package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.dtdi.core.WakeUpRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        com.google.android.gms.dtdi.core.zzu zzuVar = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        WakeUpRequest wakeUpRequest = null;
        IBinder iBinder3 = null;
        IBinder iBinder4 = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    zzuVar = (com.google.android.gms.dtdi.core.zzu) SafeParcelReader.createParcelable(parcel, header, com.google.android.gms.dtdi.core.zzu.CREATOR);
                    break;
                case 2:
                    iBinder = SafeParcelReader.readIBinder(parcel, header);
                    break;
                case 3:
                    iBinder2 = SafeParcelReader.readIBinder(parcel, header);
                    break;
                case 4:
                    wakeUpRequest = (WakeUpRequest) SafeParcelReader.createParcelable(parcel, header, WakeUpRequest.CREATOR);
                    break;
                case 5:
                    iBinder3 = SafeParcelReader.readIBinder(parcel, header);
                    break;
                case 6:
                    iBinder4 = SafeParcelReader.readIBinder(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzdx(zzuVar, iBinder, iBinder2, wakeUpRequest, iBinder3, iBinder4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdx[i];
    }
}
