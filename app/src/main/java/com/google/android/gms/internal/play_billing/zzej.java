package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzej extends zzgp implements zzhs {
    private static final zzej zzb = null;
    private int zzd;
    private int zze;
    private zzdu zzf;

    static {
        zzej r3 = new zzej();
        zzb = r3;
        zzgp.zzB(zzej.class, r3);
    }

    private zzej() {
    }

    static /* bridge */ /* synthetic */ zzej zzb() {
        return zzb;
    }

    public static zzej zzc(byte[] r3) throws zzhb {
        return (zzej) zzgp.zzt(zzb, r3);
    }

    public final zzdu zza() {
        zzdu r3 = this.zzf;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return zzdu.zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgp
    protected final Object zzd(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzei r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzb;
    L16:
        return new zzeh(r7);
    L18:
        return new zzej();
    L20:
        return zzgp.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L22:
        return (byte) 1;
    }

    public final boolean zze() {
        if ((this.zzd & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
