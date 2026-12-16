package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgp extends zzmf implements zznn {
    private static final zzgp zzi = null;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zzgp r3 = new zzgp();
        zzi = r3;
        zzmf.zzcp(zzgp.class, r3);
    }

    private zzgp() {
        this.zzd = 14;
        this.zze = 11;
        this.zzf = 60;
        this.zzg = 13;
        this.zzh = 11;
    }

    static /* synthetic */ zzgp zza() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r7, Object r8, Object r9) {
        int r10 = r7 - 1;
        if (r10 == 0) goto L22;
        if (r10 == 2) goto L20;
        if (r10 == 3) goto L18;
        byte[] r11 = null;
        if (r10 == 4) goto L16;
        if (r10 == 5) goto L13;
        throw null;
    L13:
        return zzi;
    L16:
        return new zzgo(r11);
    L18:
        return new zzgp();
    L20:
        return zzmf.zzcq(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
