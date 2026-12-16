package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfl extends zzmf implements zznn {
    private static final zzfl zzi = null;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf;
    private String zzg;
    private String zzh;

    static {
        zzfl r3 = new zzfl();
        zzi = r3;
        zzmf.zzcp(zzfl.class, r3);
    }

    private zzfl() {
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
    }

    public static zzfl zzj() {
        return zzi;
    }

    static /* synthetic */ zzfl zzk() {
        return zzi;
    }

    public final boolean zza() {
        if ((this.zzb & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzb() {
        if ((this.zzb & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzc() {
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

    public final String zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        if ((this.zzb & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String zzi() {
        return this.zzh;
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
        return zzi;
    L16:
        return new zzfi(r12);
    L18:
        return new zzfl();
    L20:
        return zzmf.zzcq(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", zzfj.zza, "zze", "zzf", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }

    public final int zzm() {
        int r3 = zzfk.zza(this.zzd);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }
}
