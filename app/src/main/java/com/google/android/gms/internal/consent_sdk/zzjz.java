package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjz extends zzqm implements zzrr {
    private static final zzjz zzb = null;
    private int zzd;
    private int zze;
    private zzjx zzf;

    static {
        zzjz r3 = new zzjz();
        zzb = r3;
        zzqm.zzz(zzjz.class, r3);
    }

    private zzjz() {
    }

    static /* bridge */ /* synthetic */ zzjz zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzkb r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzjt(r7);
    L18:
        return new zzjz();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", zzjy.zza, "zzf"});
    L22:
        return (byte) 1;
    }
}
