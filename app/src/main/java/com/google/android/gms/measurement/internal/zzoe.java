package com.google.android.gms.measurement.internal;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final enum zzoe extends Enum {
    public static final zzoe zza = null;
    public static final zzoe zzb = null;
    public static final zzoe zzc = null;
    public static final zzoe zzd = null;
    private static final /* synthetic */ zzoe[] zze = null;

    static {
        zzoe r3 = new zzoe("CONSENT", 0);
        zza = r3;
        zzoe r4 = new zzoe("LEGITIMATE_INTEREST", 1);
        zzb = r4;
        zzoe r5 = new zzoe("FLEXIBLE_CONSENT", 2);
        zzc = r5;
        zzoe r6 = new zzoe("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        zzd = r6;
        zze = new zzoe[]{r3, r4, r5, r6};
    }

    private zzoe(String r3, int r4) {
        super(r3, r4);
    }

    public static zzoe[] values() {
        return (zzoe[]) zze.clone();
    }
}
