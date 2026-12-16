package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlh extends zzqm implements zzrr {
    private static final zzlh zzb = null;
    private int zzd;
    private int zze;
    private Object zzf;
    private String zzg;
    private String zzh;

    static {
        zzlh r3 = new zzlh();
        zzb = r3;
        zzqm.zzz(zzlh.class, r3);
    }

    private zzlh() {
        this.zze = 0;
        this.zzg = "";
        this.zzh = "";
    }

    static /* bridge */ /* synthetic */ zzlh zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzli r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzlg(r7);
    L18:
        return new zzlh();
    L20:
        return zzqm.zzw(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003;\u0000\u0004;\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
