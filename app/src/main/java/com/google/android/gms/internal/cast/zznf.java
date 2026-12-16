package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zznf extends zzsh implements zztq {
    private static final zznf zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zznf r3 = new zznf();
        zzb = r3;
        zzsh.zzG(zznf.class, r3);
    }

    private zznf() {
    }

    static /* synthetic */ zznf zza() {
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
        return new zzne(r7);
    L18:
        return new zznf();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
