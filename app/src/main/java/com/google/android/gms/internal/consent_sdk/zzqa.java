package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqa extends zzqm implements zzrr {
    private static final zzqa zzb = null;
    private long zzd;
    private int zze;

    static {
        zzqa r3 = new zzqa();
        zzb = r3;
        zzqm.zzz(zzqa.class, r3);
    }

    private zzqa() {
    }

    static /* bridge */ /* synthetic */ zzqa zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzpz r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzpy(r7);
    L18:
        return new zzqa();
    L20:
        return new zzrz(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
    L22:
        return (byte) 1;
    }
}
