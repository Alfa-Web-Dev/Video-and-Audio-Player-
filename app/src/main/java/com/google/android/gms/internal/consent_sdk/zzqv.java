package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzqv extends Enum {
    public static final zzqv zza = null;
    public static final zzqv zzb = null;
    public static final zzqv zzc = null;
    public static final zzqv zzd = null;
    public static final zzqv zze = null;
    public static final zzqv zzf = null;
    public static final zzqv zzg = null;
    public static final zzqv zzh = null;
    public static final zzqv zzi = null;
    public static final zzqv zzj = null;
    private static final /* synthetic */ zzqv[] zzk = null;
    private final Class zzl;

    static {
        zzqv r3 = new zzqv("VOID", 0, Void.class, Void.class, null);
        zza = r3;
        Class r4 = Integer.TYPE;
        zzqv r5 = new zzqv("INT", 1, r4, Integer.class, 0);
        zzb = r5;
        zzqv r6 = new zzqv("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r6;
        Float r10 = Float.valueOf(0.0f);
        zzqv r7 = new zzqv("FLOAT", 3, Float.TYPE, Float.class, r10);
        zzd = r7;
        Double r11 = Double.valueOf(0.0d);
        zzqv r8 = new zzqv("DOUBLE", 4, Double.TYPE, Double.class, r11);
        zze = r8;
        Boolean r12 = Boolean.FALSE;
        zzqv r9 = new zzqv("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        zzf = r9;
        zzqv r13 = new zzqv("STRING", 6, String.class, String.class, "");
        zzg = r13;
        zzqv r14 = new zzqv("BYTE_STRING", 7, zzpm.class, zzpm.class, zzpm.zzb);
        zzh = r14;
        zzqv r15 = new zzqv("ENUM", 8, r4, Integer.class, null);
        zzi = r15;
        zzqv r16 = new zzqv("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzk = new zzqv[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private zzqv(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.zzl = r6;
    }

    public static zzqv[] values() {
        return (zzqv[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
