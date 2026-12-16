package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoo extends zzqm implements zzrr {
    private static final zzoo zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private zzqq zzg;

    static {
        zzoo r3 = new zzoo();
        zzb = r3;
        zzqm.zzz(zzoo.class, r3);
    }

    private zzoo() {
        this.zzg = zzqm.zzs();
    }

    static /* bridge */ /* synthetic */ zzoo zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r7, Object r8, Object r9) {
        int r10 = r7 - 1;
        if (r10 == 0) goto L22;
        if (r10 != 2) goto L7;
        zzqp r3 = zzom.zza;
        return zzqm.zzw(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ࠬ\u0003᠌\u0001", new Object[]{"zzd", "zze", "zzg", r3, "zzf", r3});
    L7:
        if (r10 == 3) goto L18;
        zzon r11 = null;
        if (r10 == 4) goto L16;
        if (r10 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzol(r11);
    L18:
        return new zzoo();
    L22:
        return (byte) 1;
    }
}
