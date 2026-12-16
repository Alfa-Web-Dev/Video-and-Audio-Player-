package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzou extends Enum {
    public static final zzou zza = null;
    public static final zzou zzb = null;
    public static final zzou zzc = null;
    public static final zzou zzd = null;
    public static final zzou zze = null;
    public static final zzou zzf = null;
    public static final zzou zzg = null;
    public static final zzou zzh = null;
    public static final zzou zzi = null;
    private static final /* synthetic */ zzou[] zzj = null;

    static {
        zzou r3 = new zzou("INT", 0, 0);
        zza = r3;
        zzou r4 = new zzou("LONG", 1, 0L);
        zzb = r4;
        zzou r5 = new zzou("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r5;
        zzou r6 = new zzou("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r6;
        zzou r7 = new zzou("BOOLEAN", 4, Boolean.FALSE);
        zze = r7;
        zzou r8 = new zzou("STRING", 5, "");
        zzf = r8;
        zzou r9 = new zzou("BYTE_STRING", 6, zzlh.zzb);
        zzg = r9;
        zzou r10 = new zzou("ENUM", 7, null);
        zzh = r10;
        zzou r11 = new zzou("MESSAGE", 8, null);
        zzi = r11;
        zzj = new zzou[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private zzou(String r3, int r4, Object r5) {
        super(r3, r4);
    }

    public static zzou[] values() {
        return (zzou[]) zzj.clone();
    }
}
