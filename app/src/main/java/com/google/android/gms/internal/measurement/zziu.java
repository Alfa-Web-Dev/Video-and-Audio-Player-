package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zziu extends zzmf implements zznn {
    private static final zziu zzj = null;
    private int zzb;
    private long zzd;
    private String zze;
    private String zzf;
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        zziu r3 = new zziu();
        zzj = r3;
        zzmf.zzcp(zziu.class, r3);
    }

    private zziu() {
        this.zze = "";
        this.zzf = "";
    }

    public static zzit zzm() {
        return (zzit) zzj.zzck();
    }

    static /* synthetic */ zziu zzv() {
        return zzj;
    }

    public final boolean zza() {
        if ((this.zzb & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final long zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zze;
    }

    public final boolean zzd() {
        if ((this.zzb & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String zze() {
        return this.zzf;
    }

    public final boolean zzf() {
        if ((this.zzb & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final long zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        if ((this.zzb & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final float zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        if ((this.zzb & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final double zzk() {
        return this.zzi;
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
        return zzj;
    L16:
        return new zzit(r12);
    L18:
        return new zziu();
    L20:
        return zzmf.zzcq(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L22:
        return (byte) 1;
    }

    final /* synthetic */ void zzn(long r3) {
        this.zzb |= 1;
        this.zzd = r3;
    }

    final /* synthetic */ void zzo(String r3) {
        r3.getClass();
        this.zzb |= 2;
        this.zze = r3;
    }

    final /* synthetic */ void zzp(String r3) {
        r3.getClass();
        this.zzb |= 4;
        this.zzf = r3;
    }

    final /* synthetic */ void zzq() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    final /* synthetic */ void zzr(long r3) {
        this.zzb |= 8;
        this.zzg = r3;
    }

    final /* synthetic */ void zzs() {
        this.zzb &= -9;
        this.zzg = 0;
    }

    final /* synthetic */ void zzt(double r3) {
        this.zzb |= 32;
        this.zzi = r3;
    }

    final /* synthetic */ void zzu() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
