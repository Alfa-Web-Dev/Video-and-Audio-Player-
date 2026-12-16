package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmi extends zzqm implements zzrr {
    private static final zzmi zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        zzmi r3 = new zzmi();
        zzb = r3;
        zzqm.zzz(zzmi.class, r3);
    }

    private zzmi() {
    }

    static /* bridge */ /* synthetic */ zzmi zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r8, Object r9, Object r10) {
        int r11 = r8 - 1;
        if (r11 == 0) goto L22;
        if (r11 == 2) goto L20;
        if (r11 == 3) goto L18;
        zzmw r12 = null;
        if (r11 == 4) goto L16;
        if (r11 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzmg(r12);
    L18:
        return new zzmi();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", zzmh.zza, "zzf", zzmj.zza, "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
