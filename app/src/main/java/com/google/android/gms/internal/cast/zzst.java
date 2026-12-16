package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzst extends Enum {
    public static final zzst zza = null;
    public static final zzst zzb = null;
    public static final zzst zzc = null;
    public static final zzst zzd = null;
    public static final zzst zze = null;
    public static final zzst zzf = null;
    public static final zzst zzg = null;
    public static final zzst zzh = null;
    public static final zzst zzi = null;
    public static final zzst zzj = null;
    private static final /* synthetic */ zzst[] zzk = null;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzst r3 = new zzst("VOID", 0, Void.class, Void.class, null);
        zza = r3;
        Class r4 = Integer.TYPE;
        zzst r5 = new zzst("INT", 1, r4, Integer.class, 0);
        zzb = r5;
        zzst r6 = new zzst("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r6;
        Float r10 = Float.valueOf(0.0f);
        zzst r7 = new zzst("FLOAT", 3, Float.TYPE, Float.class, r10);
        zzd = r7;
        Double r11 = Double.valueOf(0.0d);
        zzst r8 = new zzst("DOUBLE", 4, Double.TYPE, Double.class, r11);
        zze = r8;
        Boolean r12 = Boolean.FALSE;
        zzst r9 = new zzst("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        zzf = r9;
        zzst r13 = new zzst("STRING", 6, String.class, String.class, "");
        zzg = r13;
        zzst r14 = new zzst("BYTE_STRING", 7, zzrm.class, zzrm.class, zzrm.zzb);
        zzh = r14;
        zzst r15 = new zzst("ENUM", 8, r4, Integer.class, null);
        zzi = r15;
        zzst r16 = new zzst("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzk = new zzst[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private zzst(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.zzl = r5;
        this.zzm = r6;
        this.zzn = r7;
    }

    public static zzst[] values() {
        return (zzst[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}
