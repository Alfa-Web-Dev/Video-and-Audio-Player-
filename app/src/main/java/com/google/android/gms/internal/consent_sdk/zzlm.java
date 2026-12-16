package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlm extends zzqm implements zzrr {
    private static final zzlm zzb = null;
    private int zzd;
    private String zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zzlm r3 = new zzlm();
        zzb = r3;
        zzqm.zzz(zzlm.class, r3);
    }

    private zzlm() {
        this.zze = "";
        this.zzf = "";
    }

    static /* bridge */ /* synthetic */ zzlm zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r8, Object r9, Object r10) {
        int r11 = r8 - 1;
        if (r11 == 0) goto L22;
        if (r11 == 2) goto L20;
        if (r11 == 3) goto L18;
        zzln r12 = null;
        if (r11 == 4) goto L16;
        if (r11 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzll(r12);
    L18:
        return new zzlm();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L22:
        return (byte) 1;
    }
}
