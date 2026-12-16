package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzjj extends Enum {
    public static final zzjj zza = null;
    public static final zzjj zzb = null;
    private static final /* synthetic */ zzjj[] zzd = null;
    private final zzjk[] zzc;

    static {
        zzjj r3 = new zzjj("STORAGE", 0, new zzjk[]{zzjk.zza, zzjk.zzb});
        zza = r3;
        zzjj r4 = new zzjj("DMA", 1, new zzjk[]{zzjk.zzc});
        zzb = r4;
        zzd = new zzjj[]{r3, r4};
    }

    private zzjj(String r3, int r4, zzjk... r5) {
        super(r3, r4);
        this.zzc = r5;
    }

    public static zzjj[] values() {
        return (zzjj[]) zzd.clone();
    }

    public final zzjk[] zza() {
        return this.zzc;
    }

    final /* synthetic */ zzjk[] zzb() {
        return this.zzc;
    }
}
