package com.android.billingclient.api;

/* JADX INFO: loaded from: classes2.dex */
public final enum zzev extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ zzev[] f23780a = null;
    public static final zzev zza = null;
    public static final zzev zzb = null;
    public static final zzev zzc = null;
    public static final zzev zzd = null;
    public static final zzev zze = null;
    public static final zzev zzf = null;
    public static final zzev zzg = null;

    static {
        zzev r3 = new zzev("CANCEL", 0);
        zza = r3;
        zzev r4 = new zzev("RESTORE", 1);
        zzb = r4;
        zzev r5 = new zzev("PAUSE", 2);
        zzc = r5;
        zzev r6 = new zzev("RESUME", 3);
        zzd = r6;
        zzev r7 = new zzev("FIX_PAYMENT", 4);
        zze = r7;
        zzev r8 = new zzev("CONFIRM_PRICE_CHANGE", 5);
        zzf = r8;
        zzev r9 = new zzev("CONFIRM_PRICE_STEP_UP", 6);
        zzg = r9;
        f23780a = new zzev[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private zzev(String r3, int r4) {
        super(r3, r4);
    }

    public static zzev[] values() {
        return (zzev[]) f23780a.clone();
    }
}
