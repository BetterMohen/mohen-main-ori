package com.google.android.gms.dtdi;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zza {
    public static final Feature zza;
    public static final Feature zzb;
    public static final Feature zzc;
    public static final Feature zzd;
    public static final Feature zze;
    public static final Feature zzf;
    public static final Feature zzg;
    public static final Feature[] zzh;

    static {
        Feature feature = new Feature("spatial_orchestration", 1L, true);
        zza = feature;
        Feature feature2 = new Feature("dtdi_pair_devices", 1L, true);
        zzb = feature2;
        Feature feature3 = new Feature("service_wakeup", 1L, true);
        zzc = feature3;
        Feature feature4 = new Feature("dtdi_cast", 1L, false);
        zzd = feature4;
        Feature feature5 = new Feature("cross_device_dtdi", 2L, true);
        zze = feature5;
        Feature feature6 = new Feature("dtdi_identity", 2L, true);
        zzf = feature6;
        Feature feature7 = new Feature("unnamed_gcore_g500", 1L, true);
        zzg = feature7;
        zzh = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7};
    }
}
