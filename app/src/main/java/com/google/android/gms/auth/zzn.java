package com.google.android.gms.auth;

/* JADX INFO: loaded from: classes3.dex */
final enum zzn extends Enum {
    public static final zzn zza = null;
    public static final zzn zzb = null;
    public static final zzn zzc = null;
    private static final /* synthetic */ zzn[] zzd = null;

    static {
        zzn r3 = new zzn("LEGACY", 0);
        zza = r3;
        zzn r4 = new zzn("AUTH_INSTANTIATION", 1);
        zzb = r4;
        zzn r5 = new zzn("CALLER_INSTANTIATION", 2);
        zzc = r5;
        zzd = new zzn[]{r3, r4, r5};
    }

    private zzn(String r3, int r4) {
        super(r3, r4);
    }

    public static zzn[] values() {
        return (zzn[]) zzd.clone();
    }
}
