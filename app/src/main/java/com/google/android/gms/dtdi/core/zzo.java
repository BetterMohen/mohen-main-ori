package com.google.android.gms.dtdi.core;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzo {
    private final List zza;

    public zzo(List apiSurfaces) {
        Intrinsics.checkNotNullParameter(apiSurfaces, "apiSurfaces");
        this.zza = apiSurfaces;
    }

    public final List zza() {
        return this.zza;
    }
}
