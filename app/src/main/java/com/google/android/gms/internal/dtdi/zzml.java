package com.google.android.gms.internal.dtdi;

import com.itextpdf.text.DocWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzml extends Exception {
    zzml(int i, int i2) {
        super(zziv.zza(i2, i, DocWriter.SPACE, "Unpaired surrogate at index ", " of "));
    }
}
