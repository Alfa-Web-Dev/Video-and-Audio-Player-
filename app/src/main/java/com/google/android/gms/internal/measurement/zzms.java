package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzms extends Enum {
    public static final zzms zza = null;
    public static final zzms zzb = null;
    public static final zzms zzc = null;
    public static final zzms zzd = null;
    public static final zzms zze = null;
    public static final zzms zzf = null;
    public static final zzms zzg = null;
    public static final zzms zzh = null;
    public static final zzms zzi = null;
    public static final zzms zzj = null;
    private static final /* synthetic */ zzms[] zzl = null;
    private final Class zzk;

    static {
        zzms r3 = new zzms("VOID", 0, Void.class, Void.class, null);
        zza = r3;
        Class r4 = Integer.TYPE;
        zzms r5 = new zzms("INT", 1, r4, Integer.class, 0);
        zzb = r5;
        zzms r6 = new zzms("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r6;
        Float r10 = Float.valueOf(0.0f);
        zzms r7 = new zzms("FLOAT", 3, Float.TYPE, Float.class, r10);
        zzd = r7;
        Double r11 = Double.valueOf(0.0d);
        zzms r8 = new zzms("DOUBLE", 4, Double.TYPE, Double.class, r11);
        zze = r8;
        Boolean r12 = Boolean.FALSE;
        zzms r9 = new zzms("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        zzf = r9;
        zzms r13 = new zzms("STRING", 6, String.class, String.class, "");
        zzg = r13;
        zzms r14 = new zzms("BYTE_STRING", 7, zzlh.class, zzlh.class, zzlh.zzb);
        zzh = r14;
        zzms r15 = new zzms("ENUM", 8, r4, Integer.class, null);
        zzi = r15;
        zzms r16 = new zzms("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r16;
        zzl = new zzms[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private zzms(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.zzk = r6;
    }

    public static zzms[] values() {
        return (zzms[]) zzl.clone();
    }

    public final Class zza() {
        return this.zzk;
    }
}
