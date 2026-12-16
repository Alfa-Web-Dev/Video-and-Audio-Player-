package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmy extends zzsh implements zztq {
    private static final zzmy zzb = null;
    private int zzd;
    private int zze;
    private Object zzf;
    private long zzg;

    static {
        zzmy r3 = new zzmy();
        zzb = r3;
        zzsh.zzG(zzmy.class, r3);
    }

    private zzmy() {
        this.zze = 0;
    }

    static /* synthetic */ zzmy zza() {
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
        return new zzmx(r7);
    L18:
        return new zzmy();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002:\u0000\u00035\u0000\u00048\u0000", new Object[]{"zzf", "zze", "zzd", "zzg"});
    L22:
        return (byte) 1;
    }
}
