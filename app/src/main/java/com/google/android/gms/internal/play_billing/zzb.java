package com.google.android.gms.internal.play_billing;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes3.dex */
final enum zzb extends Enum {
    public static final zzb zza = null;
    public static final zzb zzb = null;
    public static final zzb zzc = null;
    public static final zzb zzd = null;
    public static final zzb zze = null;
    public static final zzb zzf = null;
    public static final zzb zzg = null;
    public static final zzb zzh = null;
    public static final zzb zzi = null;
    public static final zzb zzj = null;
    public static final zzb zzk = null;
    public static final zzb zzl = null;
    public static final zzb zzm = null;
    public static final zzb zzn = null;
    public static final zzb zzo = null;
    private static final zzcd zzp = null;
    private static final /* synthetic */ zzb[] zzq = null;
    private final int zzr;

    static {
        zzb r3 = new zzb("RESPONSE_CODE_UNSPECIFIED", 0, -999);
        zza = r3;
        zzb r4 = new zzb("SERVICE_TIMEOUT", 1, -3);
        zzb = r4;
        zzb r5 = new zzb("FEATURE_NOT_SUPPORTED", 2, -2);
        zzc = r5;
        zzb r6 = new zzb("SERVICE_DISCONNECTED", 3, -1);
        zzd = r6;
        zzb r7 = new zzb("OK", 4, 0);
        zze = r7;
        zzb r8 = new zzb("USER_CANCELED", 5, 1);
        zzf = r8;
        zzb r9 = new zzb("SERVICE_UNAVAILABLE", 6, 2);
        zzg = r9;
        zzb r10 = new zzb("BILLING_UNAVAILABLE", 7, 3);
        zzh = r10;
        zzb r11 = new zzb("ITEM_UNAVAILABLE", 8, 4);
        zzi = r11;
        zzb r12 = new zzb("DEVELOPER_ERROR", 9, 5);
        zzj = r12;
        zzb r13 = new zzb(MediaError.ERROR_TYPE_ERROR, 10, 6);
        zzk = r13;
        zzb r14 = new zzb("ITEM_ALREADY_OWNED", 11, 7);
        zzl = r14;
        zzb r15 = new zzb("ITEM_NOT_OWNED", 12, 8);
        zzm = r15;
        zzb r16 = new zzb("EXPIRED_OFFER_TOKEN", 13, 11);
        zzn = r16;
        zzb r17 = new zzb("NETWORK_ERROR", 14, 12);
        zzo = r17;
        zzq = new zzb[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17};
        zzcc r18 = new zzcc();
        zzb[] r19 = values();
        int r20 = r19.length;
        int r110 = 0;
    L3:
        if (r110 >= r20) goto L5;
        zzb r21 = r19[r110];
        r18.zza(Integer.valueOf(r21.zzr), r21);
        r110 = r110 + 1;
        goto L3
    L5:
        zzp = r18.zzb();
    }

    private zzb(String r3, int r4, int r5) {
        super(r3, r4);
        this.zzr = r5;
    }

    public static zzb[] values() {
        return (zzb[]) zzq.clone();
    }

    static zzb zza(int r3) {
        zzcd r4 = zzp;
        Integer r5 = Integer.valueOf(r3);
        if (r4.containsKey(r5) == true) goto L7;
        return zza;
    L7:
        return (zzb) r4.get(r5);
    }
}
