package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhe extends zzmf implements zznn {
    private static final zzhe zzk = null;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zzhe r3 = new zzhe();
        zzk = r3;
        zzmf.zzcp(zzhe.class, r3);
    }

    private zzhe() {
    }

    public static zzhd zzh() {
        return (zzhd) zzk.zzck();
    }

    public static zzhe zzi() {
        return zzk;
    }

    static /* synthetic */ zzhe zzr() {
        return zzk;
    }

    public final boolean zza() {
        return this.zzd;
    }

    public final boolean zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    public final boolean zzg() {
        return this.zzj;
    }

    final /* synthetic */ void zzj(boolean r3) {
        this.zzb |= 1;
        this.zzd = r3;
    }

    final /* synthetic */ void zzk(boolean r3) {
        this.zzb |= 2;
        this.zze = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r9, Object r10, Object r11) {
        int r12 = r9 - 1;
        if (r12 == 0) goto L22;
        if (r12 == 2) goto L20;
        if (r12 == 3) goto L18;
        byte[] r13 = null;
        if (r12 == 4) goto L16;
        if (r12 == 5) goto L13;
        throw null;
    L13:
        return zzk;
    L16:
        return new zzhd(r13);
    L18:
        return new zzhe();
    L20:
        return zzmf.zzcq(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L22:
        return (byte) 1;
    }

    final /* synthetic */ void zzm(boolean r3) {
        this.zzb |= 4;
        this.zzf = r3;
    }

    final /* synthetic */ void zzn(boolean r3) {
        this.zzb |= 8;
        this.zzg = r3;
    }

    final /* synthetic */ void zzo(boolean r3) {
        this.zzb |= 16;
        this.zzh = r3;
    }

    final /* synthetic */ void zzp(boolean r3) {
        this.zzb |= 32;
        this.zzi = r3;
    }

    final /* synthetic */ void zzq(boolean r3) {
        this.zzb |= 64;
        this.zzj = r3;
    }
}
