package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzls extends Enum {
    public static final zzls zza = null;
    public static final zzls zzb = null;
    public static final zzls zzc = null;
    public static final zzls zzd = null;
    public static final zzls zze = null;
    public static final zzls zzf = null;
    private static final /* synthetic */ zzls[] zzh = null;
    private final int zzg;

    static {
        zzls r3 = new zzls("GOOGLE_ANALYTICS", 0, 0);
        zza = r3;
        zzls r4 = new zzls("GOOGLE_SIGNAL", 1, 1);
        zzb = r4;
        zzls r5 = new zzls("SGTM", 2, 2);
        zzc = r5;
        zzls r6 = new zzls("SGTM_CLIENT", 3, 3);
        zzd = r6;
        zzls r7 = new zzls("GOOGLE_SIGNAL_PENDING", 4, 4);
        zze = r7;
        zzls r8 = new zzls("UNKNOWN", 5, 99);
        zzf = r8;
        zzh = new zzls[]{r3, r4, r5, r6, r7, r8};
    }

    private zzls(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzg = r5;
    }

    public static zzls[] values() {
        return (zzls[]) zzh.clone();
    }

    public static zzls zzb(int r5) {
        zzls[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        zzls r7 = r3[r6];
        if (r7.zzg == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return zzf;
    }

    public final int zza() {
        return this.zzg;
    }
}
