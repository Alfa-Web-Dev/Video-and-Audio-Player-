package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzje extends zzmf implements zznn {
    private static final zzje zzj = null;
    private int zzb;
    private int zzd;
    private zzmo zze;
    private String zzf;
    private String zzg;
    private boolean zzh;
    private double zzi;

    static {
        zzje r3 = new zzje();
        zzj = r3;
        zzmf.zzcp(zzje.class, r3);
    }

    private zzje() {
        this.zze = zzmf.zzcv();
        this.zzf = "";
        this.zzg = "";
    }

    static /* synthetic */ zzje zzi() {
        return zzj;
    }

    public final List zza() {
        return this.zze;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final boolean zzc() {
        if ((this.zzb & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        if ((this.zzb & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        if ((this.zzb & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final double zzh() {
        return this.zzi;
    }

    public final int zzj() {
        int r3 = zzjd.zza(this.zzd);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    protected final Object zzl(int r10, Object r11, Object r12) {
        int r13 = r10 - 1;
        if (r13 == 0) goto L22;
        if (r13 == 2) goto L20;
        if (r13 == 3) goto L18;
        byte[] r14 = null;
        if (r13 == 4) goto L16;
        if (r13 == 5) goto L13;
        throw null;
    L13:
        return zzj;
    L16:
        return new zzjb(r14);
    L18:
        return new zzje();
    L20:
        return zzmf.zzcq(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", zzjc.zza, "zze", zzje.class, "zzf", "zzg", "zzh", "zzi"});
    L22:
        return (byte) 1;
    }
}
