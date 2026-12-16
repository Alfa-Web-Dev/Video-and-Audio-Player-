package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkr extends zzgp implements zzhs {
    private static final zzkr zzb = null;
    private int zzd;
    private int zze;
    private String zzf;

    static {
        zzkr r3 = new zzkr();
        zzb = r3;
        zzgp.zzB(zzkr.class, r3);
    }

    private zzkr() {
        this.zzf = "";
    }

    static /* bridge */ /* synthetic */ zzkr zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzks r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzkp(r7);
    L18:
        return new zzkr();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzkq.zza, "zzf"});
    L22:
        return (byte) 1;
    }
}
