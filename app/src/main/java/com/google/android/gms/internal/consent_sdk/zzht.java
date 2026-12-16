package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzht extends zzqm implements zzrr {
    private static final zzht zzb = null;

    static {
        zzht r3 = new zzht();
        zzb = r3;
        zzqm.zzz(zzht.class, r3);
    }

    private zzht() {
    }

    static /* bridge */ /* synthetic */ zzht zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        zzib r7 = null;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzhs(r7);
    L18:
        return new zzht();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0000", null);
    L22:
        return (byte) 1;
    }
}
