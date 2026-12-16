package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzev extends zzqm implements zzrr {
    private static final zzev zzb = null;

    static {
        zzev r3 = new zzev();
        zzb = r3;
        zzqm.zzz(zzev.class, r3);
    }

    private zzev() {
    }

    static /* bridge */ /* synthetic */ zzev zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        zzez r7 = null;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzeu(r7);
    L18:
        return new zzev();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0000", null);
    L22:
        return (byte) 1;
    }
}
