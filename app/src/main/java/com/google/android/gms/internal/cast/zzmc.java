package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmc extends zzsh implements zztq {
    private static final zzmc zzb = null;
    private int zzd;
    private int zze;
    private double zzf;
    private double zzg;
    private double zzh;
    private double zzi;

    static {
        zzmc r3 = new zzmc();
        zzb = r3;
        zzsh.zzG(zzmc.class, r3);
    }

    private zzmc() {
    }

    static /* synthetic */ zzmc zza() {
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
        return new zzmb(r11);
    L18:
        return new zzmc();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဋ\u0000\u0002က\u0001\u0003က\u0002\u0004က\u0003\u0005က\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L22:
        return (byte) 1;
    }
}
