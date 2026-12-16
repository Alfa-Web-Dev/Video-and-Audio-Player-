package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public final class zzop extends zzsh implements zztq {
    private static final zzop zzb = null;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;
    private String zzh;
    private int zzi;
    private int zzj;
    private String zzk;

    static {
        zzop r3 = new zzop();
        zzb = r3;
        zzsh.zzG(zzop.class, r3);
    }

    private zzop() {
        this.zzh = "";
        this.zzk = "";
    }

    static /* synthetic */ zzop zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzsh
    protected final Object zzb(int r9, Object r10, Object r11) {
        int r12 = r9 - 1;
        if (r12 == 0) goto L22;
        if (r12 == 2) goto L20;
        if (r12 == 3) goto L18;
        zzlu r13 = null;
        if (r12 == 4) goto L16;
        if (r12 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzoo(r13);
    L18:
        return new zzop();
    L20:
        return zzsh.zzD(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
    L22:
        return (byte) 1;
    }
}
