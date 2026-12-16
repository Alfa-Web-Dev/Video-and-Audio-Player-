package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoh extends zzsh implements zztq {
    private static final zzoh zzb = null;
    private int zzd;
    private long zze;
    private zzso zzf;
    private zzso zzg;

    static {
        zzoh r3 = new zzoh();
        zzb = r3;
        zzsh.zzG(zzoh.class, r3);
    }

    private zzoh() {
        this.zzf = zzsh.zzy();
        this.zzg = zzsh.zzy();
    }

    static /* synthetic */ zzoh zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzsh
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        zzlu r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzog(r7);
    L18:
        return new zzoh();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L22:
        return (byte) 1;
    }
}
