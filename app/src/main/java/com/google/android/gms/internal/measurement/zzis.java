package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzis extends zzmf implements zznn {
    private static final zzis zzg = null;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzis r3 = new zzis();
        zzg = r3;
        zzmf.zzcp(zzis.class, r3);
    }

    private zzis() {
    }

    public static zzil zzb() {
        return (zzil) zzg.zzck();
    }

    public static zzis zzc() {
        return zzg;
    }

    static /* synthetic */ zzis zze() {
        return zzg;
    }

    public final zzin zza() {
        zzin r3 = zzin.zzb(this.zze);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return zzin.zza;
    }

    final /* synthetic */ void zzd(zzin r3) {
        this.zze = r3.zza();
        this.zzb |= 2;
    }

    public final int zzf() {
        int r3 = zzir.zza(this.zzd);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    public final int zzg() {
        int r3 = zzip.zza(this.zzf);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    final /* synthetic */ void zzh(int r3) {
        this.zzd = r3 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzi(int r3) {
        this.zzf = r3 - 1;
        this.zzb |= 4;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r8, Object r9, Object r10) {
        int r11 = r8 - 1;
        if (r11 == 0) goto L22;
        if (r11 == 2) goto L20;
        if (r11 == 3) goto L18;
        byte[] r12 = null;
        if (r11 == 4) goto L16;
        if (r11 == 5) goto L13;
        throw null;
    L13:
        return zzg;
    L16:
        return new zzil(r12);
    L18:
        return new zzis();
    L20:
        return zzmf.zzcq(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", zziq.zza, "zze", zzim.zza, "zzf", zzio.zza});
    L22:
        return (byte) 1;
    }
}
