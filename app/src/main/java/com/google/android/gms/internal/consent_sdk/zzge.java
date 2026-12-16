package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzge extends zzqm implements zzrr {
    private static final zzge zzb = null;
    private int zzd;
    private int zze;

    static {
        zzge r3 = new zzge();
        zzb = r3;
        zzqm.zzz(zzge.class, r3);
    }

    private zzge() {
    }

    static /* bridge */ /* synthetic */ zzge zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzgf r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzgc(r7);
    L18:
        return new zzge();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzgd.zza});
    L22:
        return (byte) 1;
    }
}
