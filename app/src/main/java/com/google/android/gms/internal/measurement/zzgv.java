package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgv extends zzmf implements zznn {
    private static final zzgv zzi = null;
    private int zzb;
    private String zzd;
    private String zze;
    private String zzf;
    private int zzg;
    private String zzh;

    static {
        zzgv r3 = new zzgv();
        zzi = r3;
        zzmf.zzcp(zzgv.class, r3);
    }

    private zzgv() {
        this.zzd = "";
        this.zze = "";
        this.zzf = "";
        this.zzh = "";
    }

    public static zzgv zze() {
        return zzi;
    }

    static /* synthetic */ zzgv zzf() {
        return zzi;
    }

    public final String zza() {
        return this.zzd;
    }

    public final String zzb() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzh;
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
        return new zzgu(r11);
    L18:
        return new zzgv();
    L20:
        return zzmf.zzcq(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
    L22:
        return (byte) 1;
    }
}
