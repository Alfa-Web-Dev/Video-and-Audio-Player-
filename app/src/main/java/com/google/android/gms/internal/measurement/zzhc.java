package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhc extends zzmf implements zznn {
    private static final zzhc zzk = null;
    private int zzb;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    static {
        zzhc r3 = new zzhc();
        zzk = r3;
        zzmf.zzcp(zzhc.class, r3);
    }

    private zzhc() {
        this.zzd = "";
        this.zze = "";
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
    }

    static /* synthetic */ zzhc zza() {
        return zzk;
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
        return new zzhb(r13);
    L18:
        return new zzhc();
    L20:
        return zzmf.zzcq(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L22:
        return (byte) 1;
    }
}
