package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zziu extends zzqm implements zzrr {
    private static final zziu zzb = null;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zziu r3 = new zziu();
        zzb = r3;
        zzqm.zzz(zziu.class, r3);
    }

    private zziu() {
    }

    static /* bridge */ /* synthetic */ zziu zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zziv r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzir(r7);
    L18:
        return new zziu();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", zzit.zza, "zzf", zzis.zza});
    L22:
        return (byte) 1;
    }
}
