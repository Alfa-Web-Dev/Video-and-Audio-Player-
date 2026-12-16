package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhc extends Enum {
    public static final zzhc zza = null;
    public static final zzhc zzb = null;
    public static final zzhc zzc = null;
    public static final zzhc zzd = null;
    public static final zzhc zze = null;
    public static final zzhc zzf = null;
    public static final zzhc zzg = null;
    public static final zzhc zzh = null;
    public static final zzhc zzi = null;
    public static final zzhc zzj = null;
    private static final /* synthetic */ zzhc[] zzk = null;
    private final Class zzl;

    static {
        zzhc r3 = new zzhc("VOID", 0, Void.class, Void.class, null);
        zza = r3;
        Class r4 = Integer.TYPE;
        zzhc r5 = new zzhc("INT", 1, r4, Integer.class, 0);
        zzb = r5;
        zzhc r6 = new zzhc("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r6;
        Float r10 = Float.valueOf(0.0f);
        zzhc r7 = new zzhc("FLOAT", 3, Float.TYPE, Float.class, r10);
        zzd = r7;
        Double r11 = Double.valueOf(0.0d);
        zzhc r8 = new zzhc("DOUBLE", 4, Double.TYPE, Double.class, r11);
        zze = r8;
        Boolean r12 = Boolean.FALSE;
        zzhc r9 = new zzhc("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        zzf = r9;
        zzhc r13 = new zzhc("STRING", 6, String.class, String.class, "");
        zzg = r13;
        zzhc r14 = new zzhc("BYTE_STRING", 7, zzfp.class, zzfp.class, zzfp.zza);
        zzh = r14;
        zzhc r15 = new zzhc("ENUM", 8, r4, Integer.class, null);
        zzi = r15;
        zzhc r16 = new zzhc("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzk = new zzhc[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private zzhc(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.zzl = r6;
    }

    public static zzhc[] values() {
        return (zzhc[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
