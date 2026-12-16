package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzot extends Enum {
    public static final zzot zza = null;
    public static final zzot zzb = null;
    public static final zzot zzc = null;
    public static final zzot zzd = null;
    public static final zzot zze = null;
    public static final zzot zzf = null;
    public static final zzot zzg = null;
    public static final zzot zzh = null;
    public static final zzot zzi = null;
    public static final zzot zzj = null;
    public static final zzot zzk = null;
    public static final zzot zzl = null;
    public static final zzot zzm = null;
    public static final zzot zzn = null;
    public static final zzot zzo = null;
    public static final zzot zzp = null;
    public static final zzot zzq = null;
    public static final zzot zzr = null;
    private static final /* synthetic */ zzot[] zzu = null;
    private final zzou zzs;
    private final int zzt;

    static {
        zzot r3 = new zzot("DOUBLE", 0, zzou.zzd, 1);
        zza = r3;
        zzot r4 = new zzot("FLOAT", 1, zzou.zzc, 5);
        zzb = r4;
        zzou r5 = zzou.zzb;
        zzot r6 = new zzot("INT64", 2, r5, 0);
        zzc = r6;
        zzot r7 = new zzot("UINT64", 3, r5, 0);
        zzd = r7;
        zzou r11 = zzou.zza;
        zzot r9 = new zzot("INT32", 4, r11, 0);
        zze = r9;
        zzot r12 = new zzot("FIXED64", 5, r5, 1);
        zzf = r12;
        zzot r8 = new zzot("FIXED32", 6, r11, 5);
        zzg = r8;
        zzot r14 = new zzot("BOOL", 7, zzou.zze, 0);
        zzh = r14;
        zzot r10 = new zzot("STRING", 8, zzou.zzf, 2);
        zzi = r10;
        zzou r13 = zzou.zzi;
        zzot r15 = new zzot("GROUP", 9, r13, 3);
        zzj = r15;
        zzot r16 = new zzot("MESSAGE", 10, r13, 2);
        zzk = r16;
        zzot r17 = new zzot("BYTES", 11, zzou.zzg, 2);
        zzl = r17;
        zzot r18 = new zzot("UINT32", 12, r11, 0);
        zzm = r18;
        zzot r19 = new zzot("ENUM", 13, zzou.zzh, 0);
        zzn = r19;
        zzot r110 = new zzot("SFIXED32", 14, r11, 5);
        zzo = r110;
        zzot r20 = new zzot("SFIXED64", 15, r5, 1);
        zzp = r20;
        zzot r21 = new zzot("SINT32", 16, r11, 0);
        zzq = r21;
        zzot r22 = new zzot("SINT64", 17, r5, 0);
        zzr = r22;
        zzu = new zzot[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzot(String r3, int r4, zzou r5, int r6) {
        super(r3, r4);
        this.zzs = r5;
        this.zzt = r6;
    }

    public static zzot[] values() {
        return (zzot[]) zzu.clone();
    }

    public final zzou zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }
}
