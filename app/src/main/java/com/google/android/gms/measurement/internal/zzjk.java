package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum zzjk extends Enum {
    public static final zzjk zza = null;
    public static final zzjk zzb = null;
    public static final zzjk zzc = null;
    public static final zzjk zzd = null;
    private static final /* synthetic */ zzjk[] zzf = null;
    public final String zze;

    static {
        zzjk r3 = new zzjk("AD_STORAGE", 0, "ad_storage");
        zza = r3;
        zzjk r4 = new zzjk("ANALYTICS_STORAGE", 1, "analytics_storage");
        zzb = r4;
        zzjk r5 = new zzjk("AD_USER_DATA", 2, "ad_user_data");
        zzc = r5;
        zzjk r6 = new zzjk("AD_PERSONALIZATION", 3, "ad_personalization");
        zzd = r6;
        zzf = new zzjk[]{r3, r4, r5, r6};
    }

    private zzjk(String r3, int r4, String r5) {
        super(r3, r4);
        this.zze = r5;
    }

    public static zzjk[] values() {
        return (zzjk[]) zzf.clone();
    }
}
