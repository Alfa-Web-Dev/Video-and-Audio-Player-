package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw extends zzmf implements zznn {
    private static final zzfw zzf = null;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        zzfw r3 = new zzfw();
        zzf = r3;
        zzmf.zzcp(zzfw.class, r3);
    }

    private zzfw() {
    }

    static /* synthetic */ zzfw zza() {
        return zzf;
    }

    public final int zzb() {
        int r3 = zzga.zza(this.zzd);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    public final int zzc() {
        int r3 = zzga.zza(this.zze);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 != 2) goto L7;
        zzmk r7 = zzfz.zza;
        return zzmf.zzcq(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", r7, "zze", r7});
    L7:
        if (r6 == 3) goto L18;
        byte[] r8 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzf;
    L16:
        return new zzfv(r8);
    L18:
        return new zzfw();
    L22:
        return (byte) 1;
    }
}
