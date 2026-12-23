package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzl implements DynamiteModule.VersionPolicy {
    zzl() {
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.localVersion = iVersions.zzb(context, str);
        int i = 1;
        int iZza = iVersions.zza(context, str, true);
        selectionResult.remoteVersion = iZza;
        int i2 = selectionResult.localVersion;
        if (i2 != 0) {
            if (iZza < i2) {
                i = -1;
            }
        } else if (iZza == 0) {
            i = 0;
        } else {
            i2 = 0;
            if (iZza < i2) {
                i = -1;
            }
        }
        selectionResult.selection = i;
        return selectionResult;
    }
}
