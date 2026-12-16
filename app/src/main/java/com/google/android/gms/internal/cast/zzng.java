package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzng extends zzsh implements zztq {
    private static final zzng zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private zzsp zzh;

    static {
        zzng r3 = new zzng();
        zzb = r3;
        zzsh.zzG(zzng.class, r3);
    }

    private zzng() {
        this.zzh = zzsh.zzz();
    }

    static /* synthetic */ zzng zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzsh
    protected final Object zzb(int r7, Object r8, Object r9) {
        int r10 = r7 - 1;
        if (r10 == 0) goto L22;
        if (r10 == 2) goto L20;
        if (r10 == 3) goto L18;
        zzlu r11 = null;
        if (r10 == 4) goto L16;
        if (r10 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zznd(r11);
    L18:
        return new zzng();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zznf.class});
    L22:
        return (byte) 1;
    }
}
