package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmk extends zzsh implements zztq {
    private static final zzmk zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzmk r3 = new zzmk();
        zzb = r3;
        zzsh.zzG(zzmk.class, r3);
    }

    private zzmk() {
    }

    static /* synthetic */ zzmk zza() {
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
        return new zzmj(r11);
    L18:
        return new zzmk();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဌ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", zziz.zza(), "zzh"});
    L22:
        return (byte) 1;
    }
}
