package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzrh implements zzsb {
    private static final zzro zza = null;
    private final zzro zzb;

    static {
        zza = new zzrf();
    }

    public zzrh() {
        zzqi r3 = zzqi.zza();
        int r4 = zzpc.zza;
        zzrg r5 = new zzrg(new zzro[]{r3, zza});
        byte[] r6 = zzqs.zzb;
        this.zzb = r5;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsb
    public final zzsa zza(Class r9) {
        int r3 = zzsc.zza;
        if (zzqm.class.isAssignableFrom(r9) == true) goto L5;
        int r4 = zzpc.zza;
    L5:
        zzrn r5 = this.zzb.zzb(r9);
        if (r5.zzb() == true) goto L14;
        int r6 = zzpc.zza;
        zzrv r7 = zzrw.zza();
        zzrc r8 = zzrd.zza();
        zzsp r10 = zzsc.zzn();
        if ((r5.zzc() - 1) == 1) goto L11;
        zzqb r11 = zzqd.zza();
    L13:
        return zzrt.zzi(r9, r5, r7, r8, r10, r11, zzrm.zza());
    L11:
        r11 = null;
        goto L13
    L14:
        int r12 = zzpc.zza;
        return zzru.zzi(zzsc.zzn(), zzqd.zza(), r5.zza());
    }
}
