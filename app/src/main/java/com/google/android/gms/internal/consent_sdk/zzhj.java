package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhj extends zzqm implements zzrr {
    private static final zzhj zzb = null;
    private int zzd;
    private Object zze;

    static {
        zzhj r3 = new zzhj();
        zzb = r3;
        zzqm.zzz(zzhj.class, r3);
    }

    private zzhj() {
        this.zzd = 0;
    }

    static /* bridge */ /* synthetic */ zzhj zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzhk r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzhe(r7);
    L18:
        return new zzhj();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzd", zzhi.class, zzhg.class});
    L22:
        return (byte) 1;
    }
}
