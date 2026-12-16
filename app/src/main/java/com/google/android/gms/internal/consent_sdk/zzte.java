package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzte extends zzqm implements zzrr {
    private static final zzte zzb = null;
    private String zzd;
    private long zze;
    private int zzf;

    static {
        zzte r3 = new zzte();
        zzb = r3;
        zzqm.zzz(zzte.class, r3);
    }

    private zzte() {
        this.zzd = "";
    }

    static /* bridge */ /* synthetic */ zzte zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zztd r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zztc(r7);
    L18:
        return new zzte();
    L20:
        return zzqm.zzw(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }
}
