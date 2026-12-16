package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzvh extends Enum {
    public static final zzvh zza = null;
    public static final zzvh zzb = null;
    public static final zzvh zzc = null;
    public static final zzvh zzd = null;
    public static final zzvh zze = null;
    public static final zzvh zzf = null;
    public static final zzvh zzg = null;
    public static final zzvh zzh = null;
    public static final zzvh zzi = null;
    private static final /* synthetic */ zzvh[] zzj = null;
    private final Object zzk;

    static {
        zzvh r3 = new zzvh("INT", 0, 0);
        zza = r3;
        zzvh r4 = new zzvh("LONG", 1, 0L);
        zzb = r4;
        zzvh r5 = new zzvh("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r5;
        zzvh r6 = new zzvh("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r6;
        zzvh r7 = new zzvh("BOOLEAN", 4, Boolean.FALSE);
        zze = r7;
        zzvh r8 = new zzvh("STRING", 5, "");
        zzf = r8;
        zzvh r9 = new zzvh("BYTE_STRING", 6, zzrm.zzb);
        zzg = r9;
        zzvh r10 = new zzvh("ENUM", 7, null);
        zzh = r10;
        zzvh r11 = new zzvh("MESSAGE", 8, null);
        zzi = r11;
        zzj = new zzvh[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private zzvh(String r3, int r4, Object r5) {
        super(r3, r4);
        this.zzk = r5;
    }

    public static zzvh[] values() {
        return (zzvh[]) zzj.clone();
    }
}
