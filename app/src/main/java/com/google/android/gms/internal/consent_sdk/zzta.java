package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzta extends Enum {
    public static final zzta zza = null;
    public static final zzta zzb = null;
    public static final zzta zzc = null;
    public static final zzta zzd = null;
    public static final zzta zze = null;
    public static final zzta zzf = null;
    public static final zzta zzg = null;
    public static final zzta zzh = null;
    public static final zzta zzi = null;
    private static final /* synthetic */ zzta[] zzj = null;

    static {
        zzta r3 = new zzta("INT", 0, 0);
        zza = r3;
        zzta r4 = new zzta("LONG", 1, 0L);
        zzb = r4;
        zzta r5 = new zzta("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r5;
        zzta r6 = new zzta("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r6;
        zzta r7 = new zzta("BOOLEAN", 4, Boolean.FALSE);
        zze = r7;
        zzta r8 = new zzta("STRING", 5, "");
        zzf = r8;
        zzta r9 = new zzta("BYTE_STRING", 6, zzpm.zzb);
        zzg = r9;
        zzta r10 = new zzta("ENUM", 7, null);
        zzh = r10;
        zzta r11 = new zzta("MESSAGE", 8, null);
        zzi = r11;
        zzj = new zzta[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private zzta(String r3, int r4, Object r5) {
        super(r3, r4);
    }

    public static zzta[] values() {
        return (zzta[]) zzj.clone();
    }
}
