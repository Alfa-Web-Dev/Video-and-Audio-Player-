package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhp extends Enum {
    public static final zzhp zza = null;
    public static final zzhp zzb = null;
    public static final zzhp zzc = null;
    public static final zzhp zzd = null;
    public static final zzhp zze = null;
    public static final zzhp zzf = null;
    public static final zzhp zzg = null;
    public static final zzhp zzh = null;
    public static final zzhp zzi = null;
    private static final /* synthetic */ zzhp[] zzj = null;
    private final Object zzk;

    static {
        zzhp r3 = new zzhp("INT", 0, 0);
        zza = r3;
        zzhp r4 = new zzhp("LONG", 1, 0L);
        zzb = r4;
        zzhp r5 = new zzhp("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r5;
        zzhp r6 = new zzhp("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r6;
        zzhp r7 = new zzhp("BOOLEAN", 4, Boolean.FALSE);
        zze = r7;
        zzhp r8 = new zzhp("STRING", 5, "");
        zzf = r8;
        zzhp r9 = new zzhp("BYTE_STRING", 6, zzef.zzb);
        zzg = r9;
        zzhp r10 = new zzhp("ENUM", 7, null);
        zzh = r10;
        zzhp r11 = new zzhp("MESSAGE", 8, null);
        zzi = r11;
        zzj = new zzhp[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private zzhp(String r3, int r4, Object r5) {
        super(r3, r4);
        this.zzk = r5;
    }

    public static zzhp[] values() {
        return (zzhp[]) zzj.clone();
    }
}
