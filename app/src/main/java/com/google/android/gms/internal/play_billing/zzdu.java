package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdu extends zzgp implements zzhs {
    private static final zzdu zzb = null;
    private int zzd;
    private int zze;
    private boolean zzf;

    static {
        zzdu r3 = new zzdu();
        zzb = r3;
        zzgp.zzB(zzdu.class, r3);
    }

    private zzdu() {
    }

    static /* bridge */ /* synthetic */ zzdu zza() {
        return zzb;
    }

    public static zzdu zzb() {
        return zzb;
    }

    public final boolean zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzdt r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzds(r7);
    L18:
        return new zzdu();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }

    public final int zze() {
        int r3 = this.zze;
        int r4 = 2;
        if (r3 == 0) goto L9;
        if (r3 == 1) goto L8;
        if (r3 == 2) goto L7;
        r4 = 0;
        goto L9
    L7:
        r4 = 4;
        goto L9
    L8:
        r4 = 3;
    L9:
        if (r4 != 0) goto L11;
        return 1;
    L11:
        return r4;
    }
}
