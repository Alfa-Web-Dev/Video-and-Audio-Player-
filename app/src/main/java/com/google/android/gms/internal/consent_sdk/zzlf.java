package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlf extends zzqm implements zzrr {
    private static final zzlf zzb = null;
    private int zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private zzrk zzh;

    static {
        zzlf r3 = new zzlf();
        zzb = r3;
        zzqm.zzz(zzlf.class, r3);
    }

    private zzlf() {
        this.zzh = zzrk.zza();
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
    }

    static /* bridge */ /* synthetic */ zzlf zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r7, Object r8, Object r9) {
        int r10 = r7 - 1;
        if (r10 == 0) goto L22;
        if (r10 == 2) goto L20;
        if (r10 == 3) goto L18;
        zzli r11 = null;
        if (r10 == 4) goto L16;
        if (r10 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzld(r11);
    L18:
        return new zzlf();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u00042", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zzle.zza});
    L22:
        return (byte) 1;
    }
}
