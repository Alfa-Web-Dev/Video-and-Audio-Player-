package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzlr extends Enum {
    public static final zzlr zza = null;
    public static final zzlr zzb = null;
    public static final zzlr zzc = null;
    public static final zzlr zzd = null;
    private static final /* synthetic */ zzlr[] zzf = null;
    private final int zze;

    static {
        zzlr r3 = new zzlr("UNKNOWN", 0, 0);
        zza = r3;
        zzlr r4 = new zzlr("SUCCESS", 1, 1);
        zzb = r4;
        zzlr r5 = new zzlr("FAILURE", 2, 2);
        zzc = r5;
        zzlr r6 = new zzlr("BACKOFF", 3, 3);
        zzd = r6;
        zzf = new zzlr[]{r3, r4, r5, r6};
    }

    private zzlr(String r3, int r4, int r5) {
        super(r3, r4);
        this.zze = r5;
    }

    public static zzlr[] values() {
        return (zzlr[]) zzf.clone();
    }

    public final int zza() {
        return this.zze;
    }
}
