package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgj extends zzmf implements zznn {
    private static final zzgj zzh = null;
    private int zzb;
    private String zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        zzgj r3 = new zzgj();
        zzh = r3;
        zzmf.zzcp(zzgj.class, r3);
    }

    private zzgj() {
        this.zzd = "";
    }

    static /* synthetic */ zzgj zzi() {
        return zzh;
    }

    public final String zza() {
        return this.zzd;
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

    public final boolean zze() {
        return this.zzf;
    }

    public final boolean zzf() {
        if ((this.zzb & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzg() {
        return this.zzg;
    }

    final /* synthetic */ void zzh(String r3) {
        r3.getClass();
        this.zzb |= 1;
        this.zzd = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L22;
        if (r6 == 2) goto L20;
        if (r6 == 3) goto L18;
        byte[] r7 = null;
        if (r6 == 4) goto L16;
        if (r6 == 5) goto L13;
        throw null;
    L13:
        return zzh;
    L16:
        return new zzgi(r7);
    L18:
        return new zzgj();
    L20:
        return zzmf.zzcq(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
    L22:
        return (byte) 1;
    }
}
