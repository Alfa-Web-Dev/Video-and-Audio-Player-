package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzjz extends Enum implements zzgr {
    public static final zzjz zza = null;
    public static final zzjz zzb = null;
    public static final zzjz zzc = null;
    public static final zzjz zzd = null;
    public static final zzjz zze = null;
    public static final zzjz zzf = null;
    private static final /* synthetic */ zzjz[] zzg = null;
    private final int zzh;

    static {
        zzjz r3 = new zzjz("BROADCAST_ACTION_UNSPECIFIED", 0, 0);
        zza = r3;
        zzjz r4 = new zzjz("PURCHASES_UPDATED_ACTION", 1, 1);
        zzb = r4;
        zzjz r5 = new zzjz("LOCAL_PURCHASES_UPDATED_ACTION", 2, 2);
        zzc = r5;
        zzjz r6 = new zzjz("ALTERNATIVE_BILLING_ACTION", 3, 3);
        zzd = r6;
        zzjz r7 = new zzjz("IN_APP_BILLING_RESULT_UPDATE_ACTION", 4, 4);
        zze = r7;
        zzjz r8 = new zzjz("PLAY_BILLING_ACTIVITY_CREATED_ACTION", 5, 5);
        zzf = r8;
        zzg = new zzjz[]{r3, r4, r5, r6, r7, r8};
    }

    private zzjz(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzh = r5;
    }

    public static zzjz[] values() {
        return (zzjz[]) zzg.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final int zza() {
        return this.zzh;
    }
}
