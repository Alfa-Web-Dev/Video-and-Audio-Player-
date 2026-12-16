package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzjg extends Enum {
    public static final zzjg zza = null;
    public static final zzjg zzb = null;
    public static final zzjg zzc = null;
    public static final zzjg zzd = null;
    public static final zzjg zze = null;
    public static final zzjg zzf = null;
    public static final zzjg zzg = null;
    public static final zzjg zzh = null;
    public static final zzjg zzi = null;
    public static final zzjg zzj = null;
    public static final zzjg zzk = null;
    public static final zzjg zzl = null;
    public static final zzjg zzm = null;
    public static final zzjg zzn = null;
    public static final zzjg zzo = null;
    public static final zzjg zzp = null;
    public static final zzjg zzq = null;
    public static final zzjg zzr = null;
    private static final /* synthetic */ zzjg[] zzs = null;
    private final zzjh zzt;
    private final int zzu;

    static {
        zzjg r3 = new zzjg("DOUBLE", 0, zzjh.zzd, 1);
        zza = r3;
        zzjg r4 = new zzjg("FLOAT", 1, zzjh.zzc, 5);
        zzb = r4;
        zzjh r5 = zzjh.zzb;
        zzjg r6 = new zzjg("INT64", 2, r5, 0);
        zzc = r6;
        zzjg r7 = new zzjg("UINT64", 3, r5, 0);
        zzd = r7;
        zzjh r11 = zzjh.zza;
        zzjg r9 = new zzjg("INT32", 4, r11, 0);
        zze = r9;
        zzjg r12 = new zzjg("FIXED64", 5, r5, 1);
        zzf = r12;
        zzjg r8 = new zzjg("FIXED32", 6, r11, 5);
        zzg = r8;
        zzjg r14 = new zzjg("BOOL", 7, zzjh.zze, 0);
        zzh = r14;
        zzjg r10 = new zzjg("STRING", 8, zzjh.zzf, 2);
        zzi = r10;
        zzjh r13 = zzjh.zzi;
        zzjg r15 = new zzjg("GROUP", 9, r13, 3);
        zzj = r15;
        zzjg r16 = new zzjg("MESSAGE", 10, r13, 2);
        zzk = r16;
        zzjg r17 = new zzjg("BYTES", 11, zzjh.zzg, 2);
        zzl = r17;
        zzjg r18 = new zzjg("UINT32", 12, r11, 0);
        zzm = r18;
        zzjg r19 = new zzjg("ENUM", 13, zzjh.zzh, 0);
        zzn = r19;
        zzjg r110 = new zzjg("SFIXED32", 14, r11, 5);
        zzo = r110;
        zzjg r20 = new zzjg("SFIXED64", 15, r5, 1);
        zzp = r20;
        zzjg r21 = new zzjg("SINT32", 16, r11, 0);
        zzq = r21;
        zzjg r22 = new zzjg("SINT64", 17, r5, 0);
        zzr = r22;
        zzs = new zzjg[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzjg(String r3, int r4, zzjh r5, int r6) {
        super(r3, r4);
        this.zzt = r5;
        this.zzu = r6;
    }

    public static zzjg[] values() {
        return (zzjg[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzjh zzb() {
        return this.zzt;
    }
}
