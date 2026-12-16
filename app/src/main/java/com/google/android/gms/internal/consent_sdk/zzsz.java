package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzsz extends Enum {
    public static final zzsz zza = null;
    public static final zzsz zzb = null;
    public static final zzsz zzc = null;
    public static final zzsz zzd = null;
    public static final zzsz zze = null;
    public static final zzsz zzf = null;
    public static final zzsz zzg = null;
    public static final zzsz zzh = null;
    public static final zzsz zzi = null;
    public static final zzsz zzj = null;
    public static final zzsz zzk = null;
    public static final zzsz zzl = null;
    public static final zzsz zzm = null;
    public static final zzsz zzn = null;
    public static final zzsz zzo = null;
    public static final zzsz zzp = null;
    public static final zzsz zzq = null;
    public static final zzsz zzr = null;
    private static final /* synthetic */ zzsz[] zzs = null;
    private final zzta zzt;
    private final int zzu;

    static {
        zzsz r3 = new zzsz("DOUBLE", 0, zzta.zzd, 1);
        zza = r3;
        zzsz r4 = new zzsz("FLOAT", 1, zzta.zzc, 5);
        zzb = r4;
        zzta r5 = zzta.zzb;
        zzsz r6 = new zzsz("INT64", 2, r5, 0);
        zzc = r6;
        zzsz r7 = new zzsz("UINT64", 3, r5, 0);
        zzd = r7;
        zzta r11 = zzta.zza;
        zzsz r9 = new zzsz("INT32", 4, r11, 0);
        zze = r9;
        zzsz r12 = new zzsz("FIXED64", 5, r5, 1);
        zzf = r12;
        zzsz r8 = new zzsz("FIXED32", 6, r11, 5);
        zzg = r8;
        zzsz r14 = new zzsz("BOOL", 7, zzta.zze, 0);
        zzh = r14;
        zzsz r10 = new zzsz("STRING", 8, zzta.zzf, 2);
        zzi = r10;
        zzta r13 = zzta.zzi;
        zzsz r15 = new zzsz("GROUP", 9, r13, 3);
        zzj = r15;
        zzsz r16 = new zzsz("MESSAGE", 10, r13, 2);
        zzk = r16;
        zzsz r17 = new zzsz("BYTES", 11, zzta.zzg, 2);
        zzl = r17;
        zzsz r18 = new zzsz("UINT32", 12, r11, 0);
        zzm = r18;
        zzsz r19 = new zzsz("ENUM", 13, zzta.zzh, 0);
        zzn = r19;
        zzsz r110 = new zzsz("SFIXED32", 14, r11, 5);
        zzo = r110;
        zzsz r20 = new zzsz("SFIXED64", 15, r5, 1);
        zzp = r20;
        zzsz r21 = new zzsz("SINT32", 16, r11, 0);
        zzq = r21;
        zzsz r22 = new zzsz("SINT64", 17, r5, 0);
        zzr = r22;
        zzs = new zzsz[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzsz(String r3, int r4, zzta r5, int r6) {
        super(r3, r4);
        this.zzt = r5;
        this.zzu = r6;
    }

    public static zzsz[] values() {
        return (zzsz[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzta zzb() {
        return this.zzt;
    }
}
