package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkw extends zzqm implements zzrr {
    private static final zzkw zzb = null;
    private zzqq zzd;

    static {
        zzkw r3 = new zzkw();
        zzb = r3;
        zzqm.zzz(zzkw.class, r3);
    }

    private zzkw() {
        this.zzd = zzqm.zzs();
    }

    static /* bridge */ /* synthetic */ zzkw zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzkz r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzku(r7);
    L18:
        return new zzkw();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzd", zzkv.zza});
    L22:
        return (byte) 1;
    }
}
