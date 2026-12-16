package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzkp extends Enum implements zzmj {
    public static final zzkp zza = null;
    public static final zzkp zzb = null;
    public static final zzkp zzc = null;
    public static final zzkp zzd = null;
    public static final zzkp zze = null;
    public static final zzkp zzf = null;
    public static final zzkp zzg = null;
    public static final zzkp zzh = null;
    public static final zzkp zzi = null;
    public static final zzkp zzj = null;
    public static final zzkp zzk = null;
    public static final zzkp zzl = null;
    public static final zzkp zzm = null;
    private static final /* synthetic */ zzkp[] zzo = null;
    private final int zzn;

    static {
        zzkp r3 = new zzkp("IAB_TCF_PURPOSE_UNKNOWN", 0, 0);
        zza = r3;
        zzkp r4 = new zzkp("IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE", 1, 1);
        zzb = r4;
        zzkp r5 = new zzkp("IAB_TCF_PURPOSE_SELECT_BASIC_ADS", 2, 2);
        zzc = r5;
        zzkp r6 = new zzkp("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE", 3, 3);
        zzd = r6;
        zzkp r7 = new zzkp("IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS", 4, 4);
        zze = r7;
        zzkp r8 = new zzkp("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_CONTENT_PROFILE", 5, 5);
        zzf = r8;
        zzkp r9 = new zzkp("IAB_TCF_PURPOSE_SELECT_PERSONALISED_CONTENT", 6, 6);
        zzg = r9;
        zzkp r10 = new zzkp("IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE", 7, 7);
        zzh = r10;
        zzkp r11 = new zzkp("IAB_TCF_PURPOSE_MEASURE_CONTENT_PERFORMANCE", 8, 8);
        zzi = r11;
        zzkp r12 = new zzkp("IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS", 9, 9);
        zzj = r12;
        zzkp r13 = new zzkp("IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS", 10, 10);
        zzk = r13;
        zzkp r14 = new zzkp("IAB_TCF_PURPOSE_USE_LIMITED_DATA_TO_SELECT_CONTENT", 11, 11);
        zzl = r14;
        zzkp r15 = new zzkp("UNRECOGNIZED", 12, -1);
        zzm = r15;
        zzo = new zzkp[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
    }

    private zzkp(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzn = r5;
    }

    public static zzkp[] values() {
        return (zzkp[]) zzo.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final int zza() {
        if (this == zzm) goto L7;
        return this.zzn;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
