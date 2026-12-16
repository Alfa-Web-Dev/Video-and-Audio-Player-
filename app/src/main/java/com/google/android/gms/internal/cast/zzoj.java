package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoj extends zzsh implements zztq {
    private static final zzoj zzb = null;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        zzoj r3 = new zzoj();
        zzb = r3;
        zzsh.zzG(zzoj.class, r3);
    }

    private zzoj() {
    }

    static /* synthetic */ zzoj zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzsh
    protected final Object zzb(int r11, Object r12, Object r13) {
        int r14 = r11 - 1;
        if (r14 == 0) goto L22;
        if (r14 == 2) goto L20;
        if (r14 == 3) goto L18;
        zzlu r15 = null;
        if (r14 == 4) goto L16;
        if (r14 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzoi(r15);
    L18:
        return new zzoj();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဌ\u0004\u0006ဌ\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzjl.zza(), "zzj", zzjl.zza(), "zzk"});
    L22:
        return (byte) 1;
    }
}
