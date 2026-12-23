package com.google.android.gms.internal.dtdi;

import com.google.android.gms.internal.dtdi.zzkb;
import com.google.android.gms.internal.dtdi.zzkg;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public class zzkb<MessageT extends zzkg<MessageT, BuilderT>, BuilderT extends zzkb<MessageT, BuilderT>> extends zziq<MessageT, BuilderT> {
    protected zzkg zza;
    private final zzkg zzb;

    protected zzkb(MessageT messaget) {
        this.zzb = messaget;
        if (messaget.zzr()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messaget.zzw();
    }

    private static void zza(zzkg zzkgVar, zzkg zzkgVar2) {
        zzlo.zza().zzb(zzkgVar.getClass()).zzd(zzkgVar, zzkgVar2);
    }

    protected final void zzm() {
        if (this.zza.zzr()) {
            return;
        }
        zzn();
    }

    protected void zzn() {
        zzkg zzkgVarZzw = this.zzb.zzw();
        zza(zzkgVarZzw, this.zza);
        this.zza = zzkgVarZzw;
    }

    @Override // com.google.android.gms.internal.dtdi.zzli
    public final boolean zzo() {
        return zzkg.zzb(this.zza, false);
    }

    @Override // com.google.android.gms.internal.dtdi.zziq
    /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzkb zzl() {
        zzkb zzkbVarZzL = this.zzb.zzL();
        zzkbVarZzL.zza = zzt();
        return zzkbVarZzL;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlg
    /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
    public MessageT zzt() {
        if (!this.zza.zzr()) {
            return (MessageT) this.zza;
        }
        this.zza.zzy();
        return (MessageT) this.zza;
    }

    public final MessageT zzr() {
        MessageT messaget = (MessageT) zzt();
        if (messaget.zzo()) {
            return messaget;
        }
        throw new zzlz(messaget);
    }

    public final zzkb zzs(zzkg zzkgVar) {
        zzkg zzkgVar2 = this.zzb;
        if (!zzkgVar2.getClass().isInstance(zzkgVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (zzkgVar2.equals(zzkgVar)) {
            return this;
        }
        zzm();
        zza(this.zza, zzkgVar);
        return this;
    }

    @Override // com.google.android.gms.internal.dtdi.zzli
    public final /* bridge */ /* synthetic */ zzlh zzu() {
        throw null;
    }
}
