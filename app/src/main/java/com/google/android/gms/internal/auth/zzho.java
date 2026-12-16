package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzho extends Enum {
    public static final zzho zza = null;
    public static final zzho zzb = null;
    public static final zzho zzc = null;
    public static final zzho zzd = null;
    public static final zzho zze = null;
    public static final zzho zzf = null;
    public static final zzho zzg = null;
    public static final zzho zzh = null;
    public static final zzho zzi = null;
    public static final zzho zzj = null;
    public static final zzho zzk = null;
    public static final zzho zzl = null;
    public static final zzho zzm = null;
    public static final zzho zzn = null;
    public static final zzho zzo = null;
    public static final zzho zzp = null;
    public static final zzho zzq = null;
    public static final zzho zzr = null;
    private static final /* synthetic */ zzho[] zzs = null;
    private final zzhp zzt;

    static {
        zzho r3 = new zzho("DOUBLE", 0, zzhp.zzd, 1);
        zza = r3;
        zzho r4 = new zzho("FLOAT", 1, zzhp.zzc, 5);
        zzb = r4;
        zzhp r5 = zzhp.zzb;
        zzho r6 = new zzho("INT64", 2, r5, 0);
        zzc = r6;
        zzho r7 = new zzho("UINT64", 3, r5, 0);
        zzd = r7;
        zzhp r11 = zzhp.zza;
        zzho r9 = new zzho("INT32", 4, r11, 0);
        zze = r9;
        zzho r12 = new zzho("FIXED64", 5, r5, 1);
        zzf = r12;
        zzho r8 = new zzho("FIXED32", 6, r11, 5);
        zzg = r8;
        zzho r14 = new zzho("BOOL", 7, zzhp.zze, 0);
        zzh = r14;
        zzho r10 = new zzho("STRING", 8, zzhp.zzf, 2);
        zzi = r10;
        zzhp r13 = zzhp.zzi;
        zzho r15 = new zzho("GROUP", 9, r13, 3);
        zzj = r15;
        zzho r16 = new zzho("MESSAGE", 10, r13, 2);
        zzk = r16;
        zzho r17 = new zzho("BYTES", 11, zzhp.zzg, 2);
        zzl = r17;
        zzho r18 = new zzho("UINT32", 12, r11, 0);
        zzm = r18;
        zzho r19 = new zzho("ENUM", 13, zzhp.zzh, 0);
        zzn = r19;
        zzho r110 = new zzho("SFIXED32", 14, r11, 5);
        zzo = r110;
        zzho r20 = new zzho("SFIXED64", 15, r5, 1);
        zzp = r20;
        zzho r21 = new zzho("SINT32", 16, r11, 0);
        zzq = r21;
        zzho r22 = new zzho("SINT64", 17, r5, 0);
        zzr = r22;
        zzs = new zzho[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzho(String r3, int r4, zzhp r5, int r6) {
        super(r3, r4);
        this.zzt = r5;
    }

    public static zzho[] values() {
        return (zzho[]) zzs.clone();
    }

    public final zzhp zza() {
        return this.zzt;
    }
}
