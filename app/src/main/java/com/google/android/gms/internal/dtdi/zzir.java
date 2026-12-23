package com.google.android.gms.internal.dtdi;

import com.google.android.gms.internal.dtdi.zziq;
import com.google.android.gms.internal.dtdi.zzir;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzir<MessageType extends zzir<MessageType, BuilderType>, BuilderType extends zziq<MessageType, BuilderType>> implements zzlh {
    protected transient int zza = 0;

    private final String zzO(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
        sb.append("Serializing ");
        sb.append(name);
        sb.append(" to a ");
        sb.append(str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.dtdi.zzlh
    public final zzjf zzN() {
        try {
            int iZzD = zzD();
            zzjf zzjfVar = zzjf.zza;
            byte[] bArr = new byte[iZzD];
            zzji zzjiVar = new zzji(bArr, 0, iZzD, null);
            zzC(zzjiVar);
            zzjiVar.zzu();
            return new zzje(bArr);
        } catch (IOException e) {
            throw new RuntimeException(zzO("ByteString"), e);
        }
    }

    public final byte[] zzp() {
        try {
            int iZzD = zzD();
            if (iZzD == 0) {
                return zzkq.zza;
            }
            byte[] bArr = new byte[iZzD];
            zzji zzjiVar = new zzji(bArr, 0, iZzD, null);
            zzC(zzjiVar);
            zzjiVar.zzu();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(zzO("byte array"), e);
        }
    }

    int zzq(zzlr zzlrVar) {
        throw null;
    }
}
