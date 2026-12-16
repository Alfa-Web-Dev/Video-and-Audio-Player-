package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmc extends zzqm implements zzrr {
    private static final zzmc zzb = null;
    private int zzd;
    private boolean zze;

    static {
        zzmc r3 = new zzmc();
        zzb = r3;
        zzqm.zzz(zzmc.class, r3);
    }

    private zzmc() {
    }

    static /* bridge */ /* synthetic */ zzmc zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzmd r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzmb(r7);
    L18:
        return new zzmc();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
