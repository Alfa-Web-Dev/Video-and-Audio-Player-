package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzvg extends Enum {
    public static final zzvg zza = null;
    public static final zzvg zzb = null;
    public static final zzvg zzc = null;
    public static final zzvg zzd = null;
    public static final zzvg zze = null;
    public static final zzvg zzf = null;
    public static final zzvg zzg = null;
    public static final zzvg zzh = null;
    public static final zzvg zzi = null;
    public static final zzvg zzj = null;
    public static final zzvg zzk = null;
    public static final zzvg zzl = null;
    public static final zzvg zzm = null;
    public static final zzvg zzn = null;
    public static final zzvg zzo = null;
    public static final zzvg zzp = null;
    public static final zzvg zzq = null;
    public static final zzvg zzr = null;
    private static final /* synthetic */ zzvg[] zzs = null;
    private final zzvh zzt;

    static {
        zzvg r3 = new zzvg("DOUBLE", 0, zzvh.zzd, 1);
        zza = r3;
        zzvg r4 = new zzvg("FLOAT", 1, zzvh.zzc, 5);
        zzb = r4;
        zzvh r5 = zzvh.zzb;
        zzvg r6 = new zzvg("INT64", 2, r5, 0);
        zzc = r6;
        zzvg r7 = new zzvg("UINT64", 3, r5, 0);
        zzd = r7;
        zzvh r11 = zzvh.zza;
        zzvg r9 = new zzvg("INT32", 4, r11, 0);
        zze = r9;
        zzvg r12 = new zzvg("FIXED64", 5, r5, 1);
        zzf = r12;
        zzvg r8 = new zzvg("FIXED32", 6, r11, 5);
        zzg = r8;
        zzvg r14 = new zzvg("BOOL", 7, zzvh.zze, 0);
        zzh = r14;
        zzvg r10 = new zzvg("STRING", 8, zzvh.zzf, 2);
        zzi = r10;
        zzvh r13 = zzvh.zzi;
        zzvg r15 = new zzvg("GROUP", 9, r13, 3);
        zzj = r15;
        zzvg r16 = new zzvg("MESSAGE", 10, r13, 2);
        zzk = r16;
        zzvg r17 = new zzvg("BYTES", 11, zzvh.zzg, 2);
        zzl = r17;
        zzvg r18 = new zzvg("UINT32", 12, r11, 0);
        zzm = r18;
        zzvg r19 = new zzvg("ENUM", 13, zzvh.zzh, 0);
        zzn = r19;
        zzvg r110 = new zzvg("SFIXED32", 14, r11, 5);
        zzo = r110;
        zzvg r20 = new zzvg("SFIXED64", 15, r5, 1);
        zzp = r20;
        zzvg r21 = new zzvg("SINT32", 16, r11, 0);
        zzq = r21;
        zzvg r22 = new zzvg("SINT64", 17, r5, 0);
        zzr = r22;
        zzs = new zzvg[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzvg(String r3, int r4, zzvh r5, int r6) {
        super(r3, r4);
        this.zzt = r5;
    }

    public static zzvg[] values() {
        return (zzvg[]) zzs.clone();
    }

    public final zzvh zza() {
        return this.zzt;
    }
}
