package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjd extends zzqm implements zzrr {
    private static final zzjd zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private String zzh;
    private String zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    static {
        zzjd r3 = new zzjd();
        zzb = r3;
        zzqm.zzz(zzjd.class, r3);
    }

    private zzjd() {
        this.zzh = "";
        this.zzi = "";
    }

    static /* bridge */ /* synthetic */ zzjd zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r14, Object r15, Object r16) {
        int r17 = r14 - 1;
        if (r17 == 0) goto L22;
        if (r17 == 2) goto L20;
        if (r17 == 3) goto L18;
        zzje r3 = null;
        if (r17 == 4) goto L16;
        if (r17 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zziy(r3);
    L18:
        return new zzjd();
    L20:
        return zzqm.zzw(zzb, "\u0004\b\u0000\u0001\u0001\n\b\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0003\u0004ဈ\u0004\u0005᠌\u0005\u0006င\u0002\t᠌\u0006\n᠌\u0007", new Object[]{"zzd", "zze", zzja.zza, "zzf", "zzh", "zzi", "zzj", zziz.zza, "zzg", "zzk", zzjb.zza, "zzl", zzjc.zza});
    L22:
        return (byte) 1;
    }
}
