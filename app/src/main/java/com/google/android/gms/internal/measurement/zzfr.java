package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfr extends zzmf implements zznn {
    private static final zzfr zzh = null;
    private int zzb;
    private int zzd;
    private String zze;
    private boolean zzf;
    private zzmo zzg;

    static {
        zzfr r3 = new zzfr();
        zzh = r3;
        zzmf.zzcp(zzfr.class, r3);
    }

    private zzfr() {
        this.zze = "";
        this.zzg = zzmf.zzcv();
    }

    public static zzfr zzh() {
        return zzh;
    }

    static /* synthetic */ zzfr zzi() {
        return zzh;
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

    public final String zzc() {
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

    public final List zzf() {
        return this.zzg;
    }

    public final int zzg() {
        return this.zzg.size();
    }

    public final int zzj() {
        int r3 = zzfq.zza(this.zzd);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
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
        return zzh;
    L16:
        return new zzfo(r11);
    L18:
        return new zzfr();
    L20:
        return zzmf.zzcq(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", zzfp.zza, "zze", "zzf", "zzg"});
    L22:
        return (byte) 1;
    }
}
