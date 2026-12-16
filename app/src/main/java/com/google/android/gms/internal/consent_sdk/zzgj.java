package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgj extends zzqm implements zzrr {
    private static final zzgj zzb = null;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzgj r3 = new zzgj();
        zzb = r3;
        zzqm.zzz(zzgj.class, r3);
    }

    private zzgj() {
    }

    static /* bridge */ /* synthetic */ zzgj zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzgi r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzgh(r7);
    L18:
        return new zzgj();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", zzee.zza(), "zzf", zzeg.zza()});
    L22:
        return (byte) 1;
    }
}
