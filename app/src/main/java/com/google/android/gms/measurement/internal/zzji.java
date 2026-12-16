package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzji extends Enum {
    public static final zzji zza = null;
    public static final zzji zzb = null;
    public static final zzji zzc = null;
    public static final zzji zzd = null;
    private static final /* synthetic */ zzji[] zzf = null;
    private final String zze;

    static {
        zzji r3 = new zzji("UNINITIALIZED", 0, "uninitialized");
        zza = r3;
        zzji r4 = new zzji("POLICY", 1, "eu_consent_policy");
        zzb = r4;
        zzji r5 = new zzji("DENIED", 2, "denied");
        zzc = r5;
        zzji r6 = new zzji("GRANTED", 3, "granted");
        zzd = r6;
        zzf = new zzji[]{r3, r4, r5, r6};
    }

    private zzji(String r3, int r4, String r5) {
        super(r3, r4);
        this.zze = r5;
    }

    public static zzji[] values() {
        return (zzji[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
